package myapp.inviteFriends.Endpoint;

import myapp.inviteFriends.Business.InviteBusiness;
import myapp.inviteFriends.Helper.Friend;
import myapp.inviteFriends.Helper.FriendsXML;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;

import java.io.StringWriter;
import org.springframework.http.ResponseEntity;
import java.util.List;

@RestController
@RequestMapping("/invite")
public class InviteResource {

    private final InviteBusiness inviteBusiness;

    // Spring will inject InviteFriend (make it @Service in business layer)
    public InviteResource(InviteBusiness inviteBusiness) {
        this.inviteBusiness = inviteBusiness;
    }

    /**
     * GET endpoint for checking if a friend is invited
     * URL: /invite/{code}/{friendName}
     * Produces: XML automatically (or JSON if configured)
     */
    @GetMapping(value = "/{code}/{friendName}", produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> getFriend(@PathVariable String code,
            @PathVariable String friendName,
            @RequestParam(required = false) String token) throws JAXBException {
        System.out.println("Checking invite for code=" + code + ", friend=" + friendName + ", token=" + token);
        List<Friend> friends = inviteBusiness.getFriend(code, friendName);

        if (friends.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        // wrap list in a container class for JAXB
        FriendsXML friendsXML = new FriendsXML(friends);

        JAXBContext context = JAXBContext.newInstance(FriendsXML.class);
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

        StringWriter writer = new StringWriter();
        marshaller.marshal(friendsXML, writer);

        ResponseEntity<String> response = ResponseEntity
                .ok()
                .contentType(MediaType.APPLICATION_XML)
                .body(writer.toString());

        String xml = response.getBody();
        System.out.println("/invite/code/friendName \n" + xml);

        return response;
    }

    /**
     * POST endpoint to invite a friend
     * URL: /invite/update
     * Consumes: form-data
     * Produces: plain text
     */
    @PostMapping(value = "/update", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE, produces = MediaType.TEXT_PLAIN_VALUE)
    public String updateFriend(@RequestParam String code,
            @RequestParam String friendName) {
        System.out.println("POST: code=" + code + ", friendName=" + friendName);

        boolean inserted = inviteBusiness.invite(code, friendName);

        return inserted ? "Inserted" : "Not inserted";
    }
}
