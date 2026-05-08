package myapp.inviteFriends.Helper;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlElement;

@XmlRootElement(name = "friend")
@XmlAccessorType(XmlAccessType.FIELD)
public class Friend {

    @XmlElement
    private String code;
    @XmlElement
    private String friendName;
    @XmlElement
    private boolean acceptance;
    @XmlElement
    private LocalDate date;

    @XmlElementWrapper(name = "items")
    @XmlElement(name = "item")
    private List<Item> items = new ArrayList<>();

    public Friend() {
    }

    public Friend(String code, String friendName, boolean acceptance, List<Item> items) {
        this.code = code;
        this.friendName = friendName;
        this.items = items;
        this.acceptance = acceptance;
        this.date = null;
    }

    public String getCode() {
        return code;
    }

    public String getFriendName() {
        return friendName;
    }

    public String getDate() {
        if (date == null) {
            return "N/A";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String now = date.format(formatter);
        return now;
    }

    public List<Item> getItems() {
        return items;
    }

    public void addItems(List<Item> items) {
        for (Item i : items) {
            this.items.add(new Item(i.getCode(), i.getName(), i.getPrice(), i.getFriendName()));
        }
    }

    public boolean getAcceptance() {
        return acceptance;
    }

    public void setAcceptance(boolean acceptance) {
        this.acceptance = acceptance;
    }
}
