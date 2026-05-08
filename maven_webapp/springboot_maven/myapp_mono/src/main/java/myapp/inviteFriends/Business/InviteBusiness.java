package myapp.inviteFriends.Business;

import myapp.inviteFriends.Helper.Friend;
import myapp.inviteFriends.Persistence.Friend_Invited_CRUD;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import java.io.IOException;
import java.util.List;

@Service
public class InviteBusiness {

    private Friend_Invited_CRUD friendCrud;

    public InviteBusiness (Friend_Invited_CRUD friendCrud){
        this.friendCrud = friendCrud;
    }

    public List<Friend> getFriend(String code, String friendName) {
        return friendCrud.getFriend(code, friendName);
    }

    public boolean invite(String code, String friendName) {
        boolean success = friendCrud.addInvited(code, friendName);

        if (success){
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate date = LocalDate.now();
            String message = "invite:" + code + ":" + friendName + ":" + date.format(formatter);
            try {
                Messaging.sendmessage(message);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return success;

    }

}
