/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package reInviteFriends.Endpoint;

import reInviteFriends.Business.ReInviteFriend;
import reInviteFriends.Helper.ReInvited;

import java.io.StringWriter;
import java.util.logging.Level;
import java.util.logging.Logger;

import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.UriInfo;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;

/**
 *
 * @author student
 */
@Path("reInvite")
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
        ReInviteFriend invite = new ReInviteFriend();
        ReInvited friend = invite.getFriend(code, friendName);
        if (friend == null) {
            return (null);
        }
        JAXBContext jaxbContext;
        try {
            System.out.println("MARSHALLIZING");
            jaxbContext = JAXBContext.newInstance(ReInvited.class);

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
    public String update(@FormParam("code") String code, @FormParam("friendName") String friendName) {
        System.out.println("POST : code : " + code + ", friendName : " + friendName);
        ReInviteFriend invite = new ReInviteFriend();
        boolean bs = invite.ReInvite(code, friendName);
        if (bs) {
            return ("Inserted");
        } else {
            return ("Not inserted");
        }

    }
}
