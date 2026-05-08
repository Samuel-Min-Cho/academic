package myapp.reInviteFriends.Persistence;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository("re_Friend_Invited_CRUD")
public class Friend_Invited_CRUD {
    public boolean isInvited(String code, String friendName) throws SQLException{
        boolean result;
        String q = "select * from inviteFriend "
            + " WHERE code LIKE '" + code + "'" + "friendName LIKE '" + friendName + "';";
        return true;
    }

    public boolean addInvited(String code, String friendName, String date) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate localDate = LocalDate.parse(date, formatter);
        String q = "insert into inviteFriend "
            + "(code, friendName, invitedDate) values "
            + "('" + code + "', "
            + "'" + friendName + "', "
            + "'" + date + "');";
        System.out.println(q);
        return true;

    }
}
