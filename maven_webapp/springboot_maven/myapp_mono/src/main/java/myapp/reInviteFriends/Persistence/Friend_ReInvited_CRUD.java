package myapp.reInviteFriends.Persistence;

import myapp.reInviteFriends.Helper.ReInvited;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class Friend_ReInvited_CRUD {

    private final JdbcTemplate jdbcTemplate;

    public Friend_ReInvited_CRUD(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    public ReInvited getReInvited(String code, String friendName) {

        String sql = """
            SELECT code, friendName, invitedDate
            FROM inviteFriend
            WHERE code = ? AND friendName = ?
            """;

        return jdbcTemplate.queryForObject(
                sql,
                (rs, rowNum) -> new ReInvited(
                    rs.getString("code"),
                    rs.getString("friendName"),
                    rs.getDate("invitedDate").toString()
                    ),
                code,
                friendName
                );
    }

    public boolean reInvite(String code, String friendName) {

        String sql = """
            INSERT INTO reinviteFriend (code, friendName, num)
            VALUES (?, ?, ?)
            """;

        int rows = jdbcTemplate.update(
                sql,
                code,
                friendName,
                1
                );

        return rows > 0;
    }
}
