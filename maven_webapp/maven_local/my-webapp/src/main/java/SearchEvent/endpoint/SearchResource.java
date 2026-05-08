/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package SearchEvent.endpoint;

import SearchEvent.business.SearchBusiness;
import SearchEvent.helper.EventsXML;

import java.io.StringWriter;
import java.util.logging.Level;
import java.util.logging.Logger;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.UriInfo;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;

// query: path parameter placeholder
@Path("search")
public class SearchResource {

    // can use to build metadata about URL / query parameters / path segments / base URI
    // toolkit for req specific info
    @Context
    private UriInfo context;

    // Jakarta.rs creates a new instance per req by default
    public SearchResource() {
    }

    @GET // reading resources
    @Path("{query}")
    @Produces(MediaType.APPLICATION_XML + ";charset=utf-8") // response media type = XML
    public String getXml(@PathParam("query") String query) {
        System.out.println(query); // EventName

        // 1) create SearchBusiness
        SearchBusiness search = new SearchBusiness();

        // 2) event = <code / userName / EventName / date / friends>
        //      friend = <code, friendName, itmes>
        //      items = <code, name, pricce, friendName>
        EventsXML events = search.getEventsByQuery(query);
        System.out.println(events.getEvents().get(0).getFriends().get(0).getCode());
        System.out.println(">>>>>>>>>>>>>>>>>>" + events);

        // 3) Marshall the events in xml format
        JAXBContext jaxbContext;
        try {
            jaxbContext = JAXBContext.newInstance(EventsXML.class); // EventsXML class instance
            Marshaller jaxbMarshaller = jaxbContext.createMarshaller();
            jaxbMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
            StringWriter sw = new StringWriter(); // will contain the xml format of events objs
            jaxbMarshaller.marshal(events, sw);
            System.out.println(sw.toString());

            return (sw.toString());

        } catch (JAXBException ex) {
            Logger.getLogger(SearchResource.class.getName()).log(Level.SEVERE, null, ex);
            return ("error happened");
        }
    }

    @PUT
    @Consumes(MediaType.APPLICATION_XML)
    public void putXml(String content) {
    }
}
