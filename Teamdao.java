package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Teamdao {

    public boolean addTeam(Team t) {

        try {

            Connection con = DBconnection.getConnection();

            String sql =
            "insert into teams(team_name,captain,home_city) values(?,?,?)";

            PreparedStatement ps =
            con.prepareStatement(sql);

            ps.setString(1, t.getTeamName());
            ps.setString(2, t.getCaptain());
            ps.setString(3, t.getHomeCity());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}