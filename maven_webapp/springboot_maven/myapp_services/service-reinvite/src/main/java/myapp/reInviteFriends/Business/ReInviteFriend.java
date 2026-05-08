package myapp.reInviteFriends.Business;

import myapp.reInviteFriends.Persistence.Friend_ReInvited_CRUD;
import myapp.reInviteFriends.Helper.ReInvited;

import org.springframework.stereotype.Service;

@Service
public class ReInviteFriend {
    private Friend_ReInvited_CRUD reinvitedCRUD;

    public ReInvited getFriend (String code, String friendName) {
        ReInvited friend = reinvitedCRUD.getReInvited(code, friendName);
        return (friend);
    }

    public boolean ReInvite (String code, String friendName) {
        return (reinvitedCRUD.reInvite(code, friendName));
    }
}
