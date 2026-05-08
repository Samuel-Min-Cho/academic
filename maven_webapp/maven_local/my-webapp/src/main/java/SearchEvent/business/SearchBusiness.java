package SearchEvent.business;

import SearchEvent.helper.EventsXML;
import SearchEvent.helper.Event;
import SearchEvent.persistence.Event_CRUD;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class SearchBusiness {

    public EventsXML getEventsByQuery(String query) {
        System.out.println(query);

        // 1) create events : Event_CRUD
        // event =
        Set<Event> events = Event_CRUD.searchForEvents(query);
        Map<String, Event> allUsersEvents = new HashMap<String, Event>();
        System.out.println("&&&&&&&&&&&&&&&&&&&&&&" + events.size());
        for (Event event : events) {
            allUsersEvents.put(event.getCode(), event);
        }
        System.out.println("**********************" + allUsersEvents.size());

        // 2) set EventsXML
        EventsXML ev = new EventsXML();
        ev.setEvent(new ArrayList<Event>(allUsersEvents.values()));
        System.out.println("SEARCHBUSINESS : " + ev.getEvents().get(0).getFriends().get(0).getCode());
        return (ev);
    }

}
