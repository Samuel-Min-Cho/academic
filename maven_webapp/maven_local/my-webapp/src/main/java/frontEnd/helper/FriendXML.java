/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package frontEnd.helper;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author student
 */
@XmlRootElement(name = "friends")
@XmlAccessorType(XmlAccessType.FIELD)
public class FriendXML {

    String code;
    String friendName;
    String date;

    public FriendXML(String code, String friendName, String date) {
        this.code = code;
        this.date = date;
        this.friendName = friendName;
    }

    public FriendXML() {

    }

    public String getCode() {
        return code;
    }

    public String getDate() {
        return date;
    }

    public String getFriendName() {
        return friendName;
    }

}
