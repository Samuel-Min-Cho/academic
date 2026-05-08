package myapp.inviteFriends.Helper;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;

import java.util.List;

@XmlRootElement(name = "friendXML")
@XmlAccessorType(XmlAccessType.FIELD)
public class FriendsXML {

    @XmlElementWrapper(name = "friends")
    @XmlElement(name = "friend")
    private List<Friend> friends;

    public FriendsXML() {
    }

    public FriendsXML(List<Friend> friends) {
        this.friends = friends;
    }

    public List<Friend> getFriends() {
        return friends;
    }

    public void setFriends(List<Friend> friends) {
        this.friends = friends;
    }
}
