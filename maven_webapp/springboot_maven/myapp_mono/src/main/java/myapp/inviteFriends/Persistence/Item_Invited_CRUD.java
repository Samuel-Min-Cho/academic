
package myapp.inviteFriends.Persistence;

import myapp.inviteFriends.Helper.Item;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class Item_Invited_CRUD {

    private JdbcTemplate jdbcTemplate;

    public Item_Invited_CRUD(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Item> searchForItem(String code, String friendName) {

        // String query = "select * from Item WHERE friendName LIKE \'" + friendname +
        // "\' AND code LIKE \'" + code + "\'";
        String query = "SELECT * FROM Item WHERE friendName = ? AND code = ?";

        // query (sql, Obj[]{p1,p2}, rowMapper) -> deprecated
        // new: query (sql, rowMapper, p1, p2)
        return jdbcTemplate.query(
                query,
                (rs, rowNum) -> mapRowToItem(rs),
                friendName,
                code);
    }

    public Item mapRowToItem(ResultSet rs) throws SQLException {

        String code = rs.getString("code");
        String name = rs.getString("itemName");
        double price = rs.getDouble("itemPrice");
        String friendName = rs.getString("friendName");

        return new Item(code, name, price, friendName);
    }
}
