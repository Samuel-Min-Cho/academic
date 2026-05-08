package myapp.SearchEvent.helper;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlElement;

import java.util.List;

// EventsXML, a warpper/Data Transfer Obj(DTO) to separte from the actual domain obj
// control over serialization -> only chosen data exposed / hide internal
// abstraction from the viewer
// Structural flexibility

@XmlRootElement(name = "EventsXML")
@XmlAccessorType(XmlAccessType.FIELD)
public class EventsXML {

    @XmlElementWrapper(name = "events")
    @XmlElement(name = "event") // each <events> element is mapped to Event
    private List<Event> events;

    public List<Event> getEvents() {
        return events;
    }

    public void setEvents(List<Event> ev) {
        events = ev;
    }
}
