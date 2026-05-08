/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package frontEnd.business;

import frontEnd.helper.Event;
import frontEnd.helper.EventsXML;
import frontEnd.helper.Friend;
import frontEnd.helper.FriendXML;

import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;

import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.client.WebTarget;
import jakarta.ws.rs.core.MediaType;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;

import org.apache.commons.io.IOUtils;

/**
 *
 * @author student
 */
public class Business {

    public static boolean isAuthenticated(String username, String password) {
        return true;
    }

    public static String invitePost(String code, String friendName) {
        System.out.println("InvitePost");
        Client updateClient = ClientBuilder.newClient();
      //  String inviteService = System.getenv("inviteService");
        Entity<String> requestBody =
            Entity.entity("code=" + code + "&friendName=" + friendName, MediaType.APPLICATION_FORM_URLENCODED);

       // WebTarget inviteWeb = updateClient.target("http://" + inviteService + "/InvitedFriends/webresources/invite").path("update");

        WebTarget inviteWeb =  updateClient.target("http://localhost:8080/InvitedFriends/webresources/invite").path("update");
        InputStream responseStream = inviteWeb.request(MediaType.TEXT_HTML).post(requestBody, InputStream.class);
        String output = responseStream.toString();
        System.out.println(output);
        return output;

//        WebTarget updateWeb
//                = updateClient.target("http://localhost:8080/InvitedFriends/webresources/invite/isInvited");
//         InputStream is
//                = updateWeb.path("update").request(MediaType.APPLICATION_XML).post(requestBody);
    }

    // SEARCH &&  INVITE WEB_RESOURCES services
    // Display both events and invitation on the page
    public static EventsXML getServices(String query, String token, String hiddenParam) throws IOException {
        System.out.println(query); //eventName
        Client searchclient = ClientBuilder.newClient();

        // System.getenv: credentials / API keys / server ports
        // It fetches the value under the parameter name tag from the yaml file
        // String searchService = System.getenv("searchService");
        // String inviteService = System.getenv("inviteService");

        //  WebTarget searchwebTarget = searchclient.target("http://" + searchService + "/SearchEvent/webresources/search");

        // 1) Request query to server and fetch info in XML format
        WebTarget searchwebTarget = searchclient.target("http://localhost:8080/webresources/search/");

        // Request query / XML transport
        InputStream is = searchwebTarget
            .path(query) // append url with query
            .request(MediaType.APPLICATION_XML) // request in xml format
            .get(InputStream.class); // raw inputstream data
        String xml = IOUtils.toString(is, "utf-8"); // apache common io converting inputstream data to string var
        System.out.println(xml);

        // XML to Java = unmarshalling
        EventsXML events = eventxmltoObjects(xml); //within this class

        if (token != null) { // if it is logged in
            Client holdclient = ClientBuilder.newClient();
            // WebTarget holdwebTarget = holdclient.target("http://" + inviteService + "/InvitedFriends/webresources/invite/isInvited");
            WebTarget holdwebTarget = holdclient.target("http://localhost:8080/InvitedFriends/webresources/invite/isInvited");
            for (Event event : events.getEvents()) {
                System.out.println(event.getEventName());
                for (Friend friend : event.getFriends()) {
                    String code = event.getCode();
                    String friendName = friend.getUser();

                    System.out.println("CODE : " + code + " Name : " + friendName);
                    String path = code + "/" + friendName;
                    System.out.println(path);

                    FriendXML a = null;
                    try {
                        InputStream holddata = holdwebTarget
                                .path(path)
                                .queryParam("token", token)
                                .request(MediaType.APPLICATION_XML)
                                .get(InputStream.class);
                        a = friendInvitedXmltoObjects(IOUtils.toString(holddata, "utf-8"));
                        if (a != null) {
                            friend.setAcceptance(true);
                            friend.setDate(a.getDate());
                            System.out.println(friend.getAccepatnce());
                        } else {
                            friend.setAcceptance(false);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        friend.setAcceptance(false);
                    }
                    // Handle 404 error

                }
            }
        }
        return (events);
    }

// Unmarshalling ----------------------------------------------------------------------------------------------
    private static EventsXML eventxmltoObjects(String xml) { //xml = string var of inputstream raw data
        JAXBContext jaxbContext;
        try {
            jaxbContext = JAXBContext.newInstance(EventsXML.class); //find  annotation(@xmlrootelement/@xmlelement) inside EventsXML class
            Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
            EventsXML events = (EventsXML) jaxbUnmarshaller.unmarshal(new StringReader(xml));
            return events;
        } catch (JAXBException e) {
            e.printStackTrace();
        }
        return null;
    }

    private static FriendXML friendInvitedXmltoObjects(String xml) {
        JAXBContext jaxbContext;
        try {
            jaxbContext = JAXBContext.newInstance(FriendXML.class);
            Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
            FriendXML friend = (FriendXML) jaxbUnmarshaller.unmarshal(new StringReader(xml));
            return friend;
        } catch (JAXBException e) {
            e.printStackTrace();
        }
        return null;
    }
}
