package myapp.reInviteFriends.Endpoint;

import myapp.reInviteFriends.Business.ReInviteFriend;
import myapp.reInviteFriends.Helper.ReInvited;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reInvite")
public class HoldResource {

    private final ReInviteFriend invite = new ReInviteFriend();

    @GetMapping(value = "/isInvited/{code}/{friendName}", produces = MediaType.APPLICATION_XML_VALUE)
    public ReInvited getXml(@PathVariable String code, @PathVariable String friendName) {
        System.out.println("Code: " + code + ", Friend: " + friendName);
        return invite.getFriend(code, friendName);
    }

    @PostMapping(value = "/update", produces = MediaType.TEXT_PLAIN_VALUE)
    public String update(@RequestParam String code, @RequestParam String friendName) {
        System.out.println("POST : code : " + code + ", friendName : " + friendName);
        boolean success = invite.ReInvite(code, friendName);
        return success ? "Inserted" : "Not inserted";
    }
}

