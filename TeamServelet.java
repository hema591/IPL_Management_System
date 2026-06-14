package dao;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/TeamServelet")
public class TeamServelet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String teamName = request.getParameter("teamName");
        String captain = request.getParameter("captain");
        String homeCity = request.getParameter("homeCity");

        Team team = new Team();

        team.setTeamName(teamName);
        team.setCaptain(captain);
        team.setHomeCity(homeCity);

        Teamdao dao = new Teamdao();

        if (dao.addTeam(team)) {
            response.sendRedirect("dashboard.jsp");
        } else {
            response.sendRedirect("error.jsp");
        }
    }
}