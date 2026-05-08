package myapp.SearchEvent.business;

import myapp.SearchEvent.helper.EventsXML;
import myapp.SearchEvent.helper.Event;
import myapp.SearchEvent.persistence.Event_CRUD;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SearchBusiness {

    private final Event_CRUD eventCrud;

    public SearchBusiness(Event_CRUD eventCrud) {
        this.eventCrud = eventCrud;
    }

    public EventsXML getEventsByQuery(String query) {
        // 1) Search query via CRUD
        // if class non-static -> must instantiate first
        Set<Event> events = eventCrud.searchForEvents(query);

        // 2) Map<EventCode, event>
        Map<String, Event> allUsersEvents = new HashMap<String, Event>();
        for (Event event : events) {
            allUsersEvents.put(event.getCode(), event);
        }
        System.out.println("Found Events #: " + allUsersEvents.size());

        // 3) wrap in EventsXML
        EventsXML ev = new EventsXML();
        ev.setEvents(new ArrayList<Event>(allUsersEvents.values()));

        // Null counter for both events & following friends
        if (!ev.getEvents().isEmpty() && !ev.getEvents().get(0).getFriends().isEmpty()) {
            System.out.println("SEARCHBUSINESS : " + ev.getEvents().get(0).getFriends().get(0).getCode());
        }

        return (ev);
    }
}
