package myapp.frontEnd.helper;

import java.util.List; // interface
import java.util.ArrayList; // actual obj
import java.util.Date;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlAttribute;

@XmlRootElement(name = "event")
@XmlAccessorType(XmlAccessType.FIELD)
public class Event {

    @XmlElement
    private String code;
    @XmlElement
    private String userName;
    @XmlElement
    private String eventName;

    @XmlElement(name = "date")
    private Date dateCreated;

    @XmlElementWrapper(name = "friends")
    @XmlElement(name = "friend")
    private List<Friend> friends;

    public Event() {
    }

    public Event(String code, String userName, String eventName, Date dateCreated, List<Friend> friends) {
        this.code = code;
        this.userName = userName;
        this.eventName = eventName;
        this.dateCreated = dateCreated;
        this.friends = friends;
    }

    public List<Friend> getFriends() {
        return friends;
    }

    public void setFriends(List<Friend> fr) {
        friends = fr;
    }

    public void addFreinds(List<Friend> friends) {
        for (Friend f : friends) {
            this.friends.add(new Friend(f.getCode(), f.getFriendName(), f.getAcceptance(), f.getItems()));
        }
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String EventName) {
        this.eventName = EventName;
    }

    public Date getDate() {
        return dateCreated;
    }

    public void setDate(Date date) {
        this.dateCreated = date;
    }

}
