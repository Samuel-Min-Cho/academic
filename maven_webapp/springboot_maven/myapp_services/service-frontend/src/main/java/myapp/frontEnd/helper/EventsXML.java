package myapp.frontEnd.helper;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlElement;

import java.util.List;

@XmlRootElement(name = "EventsXML")
@XmlAccessorType(XmlAccessType.FIELD)
public class EventsXML {

    @XmlElementWrapper(name = "events") // outer wrapper
    @XmlElement(name = "event") // inner repeated element
    private List<Event> events;

    public EventsXML() {
    }

    public EventsXML(List<Event> events) {
        this.events = events;
    }

    public List<Event> getEvents() {
        return events;
    }

    public void setEvents(List<Event> ev) {
        events = ev;
    }
}
