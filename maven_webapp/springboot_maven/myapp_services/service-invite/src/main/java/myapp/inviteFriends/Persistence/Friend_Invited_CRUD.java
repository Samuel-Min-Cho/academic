package myapp.inviteFriends.Persistence;

import myapp.inviteFriends.Helper.Friend;
import myapp.inviteFriends.Helper.Item;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Repository
public class Friend_Invited_CRUD {

    private final JdbcTemplate jdbcTemplate;
    private Item_Invited_CRUD itemCRUD;

    public Friend_Invited_CRUD(JdbcTemplate jdbcTemplate, Item_Invited_CRUD itemCRUD) {
        this.jdbcTemplate = jdbcTemplate;
        this.itemCRUD = itemCRUD;
    }

    // Add invited friend (code, friendName)
    public boolean addInvited(String code, String friendName) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate date = LocalDate.now();

        // Insert into InvitedFriend
        String query = "INSERT INTO InviteFriend (code, friendName, invitedDate) VALUES (?, ?, ?)";
        int rows = jdbcTemplate.update(query, code, friendName, date.format(formatter));

        System.out.println("InviteFriend Inserted");

        // Update Friends table to mark acceptance
        String updateQuery = "UPDATE Friends SET acceptance = true WHERE friendName = ?";
        jdbcTemplate.update(updateQuery, friendName);

        System.out.println("Update acceptance");

        return rows > 0;
    }

    // Overload addInvite (code, friendName, CustomDate)
    public boolean addInvited(String code, String friendName, String holdDate) {
        String sql = "INSERT INTO InviteFriend (code, friendName, invitedDate) VALUES (?, ?, ?)";
        int rows = jdbcTemplate.update(sql, code, friendName, holdDate);

        // Update Friends table to mark acceptance
        String updateQuery = "UPDATE Friends SET acceptance = true WHERE friendName = ?";
        jdbcTemplate.update(updateQuery, friendName);
        System.out.println("Update acceptance");

        return rows > 0;
    }

    // Get invited friend as a list
    public List<Friend> getFriend(String code, String friendName) {

        // string query = "select * from Friends WHERE code LIKE \'" + code + "\'";
        String query = "SELECT * FROM Friends WHERE code = ? AND friendName = ?";

        return jdbcTemplate.query(
                query,
                (rs, rowNum) -> mapRowToFriend(rs),
                code, friendName);
    }

    // in event resultset = set , her rs = list
    // just a cursor over rows from the db
    public Friend mapRowToFriend(ResultSet rs) throws SQLException {

        String code = rs.getString("code");
        String friendName = rs.getString("friendName");
        boolean acceptance = rs.getBoolean("acceptance");

        List<Item> items = itemCRUD.searchForItem(code, friendName);

        return new Friend(code, friendName, acceptance, items);
    }
}
