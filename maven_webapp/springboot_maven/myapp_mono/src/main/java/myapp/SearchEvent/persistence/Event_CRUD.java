package myapp.SearchEvent.persistence;

import myapp.SearchEvent.helper.Event;
import myapp.SearchEvent.helper.Friend;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.HashSet;
import java.util.Set;
import java.util.ArrayList;
import java.util.List;

@Repository
public class Event_CRUD {

    private final JdbcTemplate jdbcTemplate; // template from springboot
    private Friend_CRUD friendCRUD ;

    public Event_CRUD (JdbcTemplate jdbcTemplate, Friend_CRUD friendCRUD){
        this.jdbcTemplate = jdbcTemplate;
        this.friendCRUD = friendCRUD;
    }

    public Set<Event> searchForEvents(String eventName) {

        Set<Event> events = new HashSet<Event>();
        String query = "SELECT * FROM Event WHERE eventName = ?";

        // return List<T>
        events.addAll(
                // jdbcTemplate: connection / exe / close
                // query (string sql, obj[] args, RowMappter<T> rowMapper)
                // lambda rowmapper<T>: given a single row from ResultSet -> convert to obj
                jdbcTemplate.query(
                    query,
                    (rs, rowNum)-> mapRowToEvent(rs),
                    eventName));
        System.out.println(events);
        return events;
    }

    private Event mapRowToEvent(ResultSet rs) throws SQLException {
        String code = rs.getString("code");
        String userName = rs.getString("userName");
        String eventName = rs.getString("eventName");
        java.util.Date date = rs.getDate("dateCreated");

        List<Friend> friends = friendCRUD.searchForFriends(code);

        return new Event(code, userName, eventName, date, new ArrayList<>(friends));
    }

    /* what lambda does
       new RowMapper<Event>() {
       @Override
       public Event mapRow(ResultSet rs, int rowNum) throws SQLException {
       return mapRowToEvent(rs);
       }
       }
       */
}
