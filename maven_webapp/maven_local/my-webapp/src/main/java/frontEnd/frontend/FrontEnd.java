/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package frontEnd.frontend;

import frontEnd.business.Business;
import frontEnd.helper.EventsXML;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.AbstractMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author student
 */
@WebServlet(name = "FrontEnd", urlPatterns = {"/FrontEnd"})
public class FrontEnd extends HttpServlet {

    Authenticate autho;

    public FrontEnd() {
        autho = new Authenticate();
    }

    private final String authenticationCookieName = "login_token";

    // Returns Entry <token, username> IF two things are ture:
    // 1) token exists in a cookie:
    //      cookie.getName = login_token / getVal = token
    // 2) token != empty && verify(token.getKey == true)
    private Map.Entry<String, String> isAuthenticated(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        String token = "";

        // 1) Fetch token from cookies in the req.
        try {
            for (Cookie cookie : cookies) {
                System.out.println("cookie name: "+ cookie.getName());
                if (cookie.getName().equals(authenticationCookieName))
                    token = cookie.getValue();
                    System.out.println("token value:" + token);
            }
        } catch (Exception e) {
            System.err.println("Cookies exception throw");
        }

        // 2) If token is not empty, verify token at Authrization.java
        if (!token.isEmpty())
            try {
                // verify returns Entry<boolen, String> : <key (existence), username>
                // getKey = boolean = existence / getValue = string = username
                // If getKEy = true, create Entry <string, string> : token, username
                if (this.autho.verify(token).getKey()) { // if token exists
                    Map.Entry<String, String> entry = new AbstractMap
                        .SimpleEntry<String, String>(token, this.autho.verify(token).getValue());
                    return entry;
                }
            } catch (UnsupportedEncodingException ex) {
                Logger.getLogger(FrontEnd.class.getName()).log(Level.SEVERE, null, ex);
            }
        Map.Entry<String, String> entry = new AbstractMap.SimpleEntry<String, String>("", "");

        // entry = <string, string> : <token, username>
        return entry;

    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)

            throws ServletException, IOException {

            // 1) Authenticate: returns Map <token, username>
            String token = isAuthenticated(request).getKey();
            String uname = isAuthenticated(request).getValue();
            System.out.println("token: " + token);
            System.out.println("uname: " + uname);

            String hiddenParam = request.getParameter("pageName");
            String query = " ";

            switch (hiddenParam) {
                // If the username and the password is authenticated. Not performed in this project.
                // create token via authentication.java class
                // create a cookie with the token: <login_token, token>
                // add a cookie to the response
                // forward to jsp
                case "login":
                    String username = request.getParameter("username");
                    String password = request.getParameter("psw");
                    System.out.println("user: " + username + "psw" + password);

                    boolean isAuthenticated = Business.isAuthenticated(username, password);
                    if (isAuthenticated) { // TRUE by default
                        token = autho.createJWT("FrontEnd", username, 100000); // <issuer, username, lifetime(100000ms)>
                        Cookie newCookie = new Cookie(authenticationCookieName, token);
                        response.addCookie(newCookie); // packing cookie in a response to a user
                        RequestDispatcher requestDispatcher = request
                            .getRequestDispatcher("frontpageWithLogin.jsp"); // jsp can view the response
                        // forwarding - not redirecting(starting a new browser)
                        requestDispatcher.forward(request, response);
                    }
                    break;

                // set eventResult req attirbute & forwared to frontpagewlogin.jsp
                case "search":
                // 1) fetch query from req
                    EventsXML result;
                    query = request.getParameter("query"); // text box beside submit button
                    System.out.println("QUERY : " + query);

                // 2) Check existance of a token then business.getservice
                    if (token.isEmpty()) { // empty token = frontpage W/O login .jsp
                        result = retreiveServicesFromBackend(query, null, hiddenParam); // business.getService(eventName, token, search )

                        // initialize eventResults
                        request.setAttribute("eventResults", result); // append result as eventResults in req
                        RequestDispatcher requestDispatcher = request
                            .getRequestDispatcher("frontpageWithoutLogin.jsp"); // forward to jsp
                        requestDispatcher.forward(request, response);
                    } else { // token exists -> fetch username from req
                        request.setAttribute("username", uname);
                        result = retreiveServicesFromBackend(query, token, hiddenParam);
                        request.setAttribute("eventResults", result);
                        RequestDispatcher requestDispatcher = request
                            .getRequestDispatcher("frontpageWithLogin.jsp");
                        requestDispatcher.forward(request, response);
                    }
                    break;

                case "invite": // set update req attribute & forward to update.jsp
                // 1) Fetch code & friendName
                    String code = request.getParameter("code");
                    String friendName = request.getParameter("friendName");
                    System.out.println("INVITE:" + code + "," + friendName);

                // 2) Business.invitePost
                    String update = Business.invitePost(code, friendName);

                    // initialize update & forward to jsp
                    request.setAttribute("update", update);
                    RequestDispatcher requestDispatcher = request.getRequestDispatcher("update.jsp");
                    requestDispatcher.forward(request, response);
                    break;
            }

    }


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        processRequest(request, response);
    }

    private EventsXML retreiveServicesFromBackend(String query, String token, String hiddenParam) {
        try {
            return (Business.getServices(query, token, hiddenParam));
        } catch (IOException ex) {
            Logger.getLogger(FrontEnd.class.getName()).log(Level.SEVERE, null, ex);
            return (null);
        }
    }

}
