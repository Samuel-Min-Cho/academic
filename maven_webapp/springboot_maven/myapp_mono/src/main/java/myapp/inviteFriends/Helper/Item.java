
package myapp.inviteFriends.Helper;

import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlAccessType;

@XmlRootElement(name = "item")
@XmlAccessorType(XmlAccessType.FIELD)
public class Item {

    @XmlElement
    private String code;
    @XmlElement
    private String name;
    @XmlElement
    private Double price;
    @XmlElement
    private String friendname;

    public Item(String code, String name, double price, String friendname) {
        this.code = code;
        this.name = name;
        this.price = price;
        this.friendname = friendname;
    }

    public Item() {
    }

    public String getCode() {
        return code;
    }

    public String getFriendName() {
        return friendname;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
