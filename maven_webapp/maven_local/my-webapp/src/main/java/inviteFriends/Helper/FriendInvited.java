/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package inviteFriends.Helper;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author student
 */
@XmlRootElement(name = "friend")
@XmlAccessorType(XmlAccessType.FIELD)
public class FriendInvited {

    String code;
    String friendName;
    Boolean Acceptance;
    private String date;


    public FriendInvited(String code, String friendName, String date) {
        this.code = code;
        this.date = date;
        this.friendName = friendName;
    }

    public FriendInvited() {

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
