package myapp.SearchEvent.endpoint;

import myapp.SearchEvent.business.SearchBusiness;
import myapp.SearchEvent.helper.EventsXML;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;

import java.io.StringWriter;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/search")
public class SearchResource {

    private SearchBusiness searchBusiness;

    public SearchResource(SearchBusiness searchBusiness) {
        this.searchBusiness = searchBusiness;
    }

    /**
     * GET: retrieve events by query.
     * URL: /api/search/{query}
     * Produces: XML
     */
    @GetMapping(value = "/{query}", produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> getxml(@PathVariable String query) throws JAXBException {
        System.out.println("Received query[SearchResource]: " + query);
        EventsXML events = searchBusiness.getEventsByQuery(query);

        // marshal manually
        JAXBContext context = JAXBContext.newInstance(EventsXML.class);
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

        StringWriter writer = new StringWriter();
        marshaller.marshal(events, writer);
        String xmlOutput = writer.toString();

        return ResponseEntity
                .ok()
                .contentType(MediaType.APPLICATION_XML)
                .body(xmlOutput);
    }

    /**
     * PUT endpoint to receive XML payload.
     * URL: /api/search
     * Consumes: XML
     */
    @PutMapping(consumes = MediaType.APPLICATION_XML_VALUE)
    public void putXml(@RequestBody String content) {
        // receive incoming xml payload
        System.out.println("Received xml content: " + content);
    }
}
