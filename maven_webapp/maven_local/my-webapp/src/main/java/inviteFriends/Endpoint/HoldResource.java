/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package inviteFriends.Endpoint;

import inviteFriends.Business.InviteFriend;
import inviteFriends.Helper.FriendInvited;

import java.io.IOException;
import java.sql.SQLException;
import java.io.StringWriter;
import java.util.logging.Level;
import java.util.logging.Logger;

import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;


/**
 *
 * @author student
 */
@Path("invite")
public class HoldResource {

    @Context
    private UriInfo context;


    /**
     * Creates a new instance of SearchResource
     */
    public HoldResource() {
    }

    @GET
    @Produces(MediaType.APPLICATION_XML)
    @Path("isInvited/{code}/{friendName}")
    public String getXml(@PathParam("code") String code, @PathParam("friendName") String friendName) {
        //@PathParam("friendName") String friendName
        System.out.println(code);

        InviteFriend invite = new InviteFriend();
        FriendInvited friend = invite.getFriend(code, friendName);
        if (friend == null) {
            return (null);
        }

        // Marshalling
        JAXBContext jaxbContext;
        try {
            System.out.println("MARSHALLIZING");
            jaxbContext = JAXBContext.newInstance(FriendInvited.class);

            Marshaller jaxbMarshaller = jaxbContext.createMarshaller();

            jaxbMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
            StringWriter sw = new StringWriter();
            jaxbMarshaller.marshal(friend, sw);

            return (sw.toString());

        } catch (JAXBException ex) {
            Logger.getLogger(HoldResource.class.getName()).log(Level.SEVERE, null, ex);
            return ("Errrrorororororor");
        }
    }

    @POST
    @Produces(MediaType.TEXT_HTML)
    @Path("update")
    public String update(@FormParam("code") String code, @FormParam("friendName") String friendName) throws ClassNotFoundException, SQLException,  IOException, InterruptedException {
        System.out.println("POST : code : " + code + ", friendName : " + friendName);
        InviteFriend invite = new InviteFriend();
        boolean bs = invite.Invite(code, friendName);
        if (bs) {
            return ("Inserted");
        } else {
            return ("Not inserted");
        }

    }
}
