package myapp.SearchEvent.persistence;

import myapp.SearchEvent.helper.Friend;
import myapp.SearchEvent.helper.Item;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.List;

@Repository
public class Friend_CRUD {

    private final JdbcTemplate jdbcTemplate;
    private Item_CRUD itemCRUD;

    public Friend_CRUD(JdbcTemplate jdbcTemplate, Item_CRUD itemCRUD) {
        this.jdbcTemplate = jdbcTemplate;
        this.itemCRUD = itemCRUD;
    }

    public List<Friend> searchForFriends(String code) {

        // string query = "select * from Friends WHERE code LIKE \'" + code + "\'";
        String query = "SELECT * FROM Friends WHERE code = ?";

        return jdbcTemplate.query(
                query,
                (rs, rowNum) -> mapRowToFriend(rs),
                code);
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
