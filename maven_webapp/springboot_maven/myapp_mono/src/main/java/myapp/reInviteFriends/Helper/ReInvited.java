package myapp.reInviteFriends.Helper;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

    @XmlRootElement(name = "friendRe")
    @XmlAccessorType(XmlAccessType.FIELD)
    public class ReInvited {

        private  String code;
        private String friendName;
        private   Boolean Acceptance;
        private String date;

        int num;


        public ReInvited(String code, String friendName, String date) {
            this.code = code;
            this.date = date;
            this.friendName = friendName;
        }

        public ReInvited() {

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

