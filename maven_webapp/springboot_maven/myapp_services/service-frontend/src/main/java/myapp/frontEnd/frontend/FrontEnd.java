package myapp.frontEnd.frontend;

import myapp.frontEnd.business.Business;
import myapp.frontEnd.helper.EventsXML;
import myapp.frontEnd.helper.Event;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.AbstractMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

import io.jsonwebtoken.*;

@Controller
@RequestMapping("/FrontEnd")
public class FrontEnd {

    private final Authenticate autho = new Authenticate();
    private final String authenticationCookieName = "login_token";
    private Business business;

    public FrontEnd(Business business) {
        this.business = business;
    }

    // --- authentication ---
    private Map.Entry<String, String> isAuthenticated(String token) {
        if (token != null && !token.isEmpty()) {
            try {
                Map.Entry<Boolean, String> result = autho.verify(token);
                if (result.getKey()) {
                    return new AbstractMap.SimpleEntry<>(token, result.getValue());
                }
            } catch (UnsupportedEncodingException ex) {
                System.out.println("Authentication Failure: " + ex);
            }
        }
        return new AbstractMap.SimpleEntry<>("", "");
    }

    // --- Login handler ---
    @PostMapping(params = "pageName=login")
    public String login(@RequestParam String username,
            @RequestParam("psw") String password,
            HttpServletResponse response,
            Model model) {

        boolean userVerified = business.verifyUser(username, password);

        if (userVerified) {
            String token = autho.createJWT("FrontEnd", username, 100000);
            Cookie cookie = new Cookie(authenticationCookieName, token);
            cookie.setPath("/");
            cookie.setHttpOnly(true);
            response.addCookie(cookie);

            model.addAttribute("username", username);
            return "frontpageWithLogin";
        }

        return "frontpageWithoutLogin";
    }

    // --- Search handler ---
    // FrontEnd -> auth.isAuthenticated -> retreiveServicesFromBackend (FrontEnd)
    // -> business.getServices
    // -> restTemplate.getForEntity + searchResponse -> search/gamenight +
    // invite/path
    @PostMapping(params = "pageName=search")
    public String search(@RequestParam String query,
            @CookieValue(name = "login_token", required = false) String token,
            Model model) {

        Map.Entry<String, String> auth = isAuthenticated(token);
        String uname = auth.getValue();

        String url = "search/" + query;

        EventsXML result = retreiveServicesFromBackend(query, auth.getKey(), "search");

        System.out.println("Result: ");
        for (Event event : result.getEvents()) {
            System.out.println("Code: " + event.getCode());
            System.out.println("EventName: " + event.getEventName());
        }

        if (!auth.getKey().isEmpty()) {
            model.addAttribute("username", uname);
            model.addAttribute("eventResults", result);
            return "frontpageWithLogin";
        } else {
            model.addAttribute("eventResults", result);
            return "frontpageWithoutLogin";
        }
    }

    // --- Invite handler ---
    @PostMapping(params = "pageName=invite")
    public String invite(@RequestParam String code,
            @RequestParam String friendName,
            @CookieValue(name = "login_token", required = false) String token,
            Model model) {

        Map.Entry<String, String> auth = isAuthenticated(token);
        String uname = auth.getValue();

        String update = business.invitePost(code, friendName);

        model.addAttribute("username", uname);
        model.addAttribute("update", update);
        return "update";
    }

    // --- Backend parsing ---
    private EventsXML retreiveServicesFromBackend(String query, String token, String hiddenParam) {
        try {
            return business.getServices(query, token, hiddenParam);
        } catch (IOException ex) {
            Logger.getLogger(FrontEnd.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

}
