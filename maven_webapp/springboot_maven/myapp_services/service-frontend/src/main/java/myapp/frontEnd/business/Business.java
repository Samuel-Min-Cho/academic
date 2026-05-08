package myapp.frontEnd.business;

import myapp.frontEnd.helper.Event;
import myapp.frontEnd.helper.EventsXML;
import myapp.frontEnd.helper.Friend;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.io.StringReader;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;

import jakarta.annotation.PostConstruct;

@Service
public class Business {

    private final RestTemplate restTemplate;

    private final String searchServiceUrl;
    private final String inviteServiceUrl;

    // URLs injected from application.properties
    public Business(RestTemplate restTemplate,
            @Value("${service.search}") String searchServiceUrl,
            @Value("${service.invite}") String inviteServiceUrl) {
        this.restTemplate = restTemplate;
        this.searchServiceUrl = searchServiceUrl;
        this.inviteServiceUrl = inviteServiceUrl;
    }

    @PostConstruct
    public void debug() {
        System.out.println("Injected searchServiceUrl = " + searchServiceUrl);
    }

    public boolean verifyUser(String username, String password) {
        return true; // replace with real logic if needed
    }

    public String invitePost(String code, String friendName) {

        // http://localhost:8080/invite/update
        String url = inviteServiceUrl + "/update";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        String body = "code=" + code + "&friendName=" + friendName;
        HttpEntity<String> request = new HttpEntity<>(body, headers);
        ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);

        System.out.println("response: " + response.getBody());

        return response.getBody();
    }

    // Searching service
    public EventsXML getServices(String query, String token, String hiddenParam) throws IOException {
        System.out.println("Query: " + query);

        // Fetch events from search service in XML
        String searchUrl = searchServiceUrl + "/" + query;
        System.out.println("SearchURL: " + searchUrl);

        ResponseEntity<String> searchResponse = restTemplate.getForEntity(searchUrl, String.class);
        String xml = searchResponse.getBody();

        System.out.println("XML: " + xml);

        // Unmarshall
        EventsXML events = xmlToEvents(xml);

        System.out.println("After Unmarshall");
        for (Event event : events.getEvents()) {
            System.out.println("Code: " + event.getCode());
            System.out.println("EventName: " + event.getEventName());
        }

        if (token != null) { // user logged in, fetch invitation info
            for (Event event : events.getEvents()) {
                for (Friend friend : event.getFriends()) {
                    String path = event.getCode() + "/" + friend.getFriendName();
                    try {
                        // http://localhost:8080/invite/eventCode/friendName
                        String inviteUrl = inviteServiceUrl + "/" + path;

                        // Request & response
                        ResponseEntity<String> holdResponse = restTemplate.getForEntity(inviteUrl, String.class);
                        String fxml = holdResponse.getBody();
                        System.out.println(fxml);

                    } catch (Exception e) {
                        e.printStackTrace();
                        // friend.setAcceptance(false);
                    }
                }
            }
        }
        return events;
    }

    // --- Unmarshallers ---
    private EventsXML xmlToEvents(String xml) {
        try {
            JAXBContext context = JAXBContext.newInstance(EventsXML.class);
            Unmarshaller unmarshaller = context.createUnmarshaller();
            return (EventsXML) unmarshaller.unmarshal(new StringReader(xml));
        } catch (JAXBException e) {
            e.printStackTrace();
        }
        return null;
    }

}
