package servlet;
import java.io.IOException;
import java.time.LocalDate;

import dao.ReservationDAO;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Reservation;

public class ReservationServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        ReservationDAO dao = new ReservationDAO();

        if ("update".equals(action)) {
            Reservation r = new Reservation();
            r.setId(Integer.parseInt(request.getParameter("id")));
            r.setName(request.getParameter("name"));
            r.setPhone(request.getParameter("phone"));
            r.setRoomType(request.getParameter("roomType"));
            r.setCheckIn(LocalDate.parse(request.getParameter("checkIn")));
            r.setCheckOut(LocalDate.parse(request.getParameter("checkOut")));

            dao.updateReservation(r);
            response.sendRedirect("reservationList.jsp");
        } else {
            Reservation r = new Reservation();
            r.setName(request.getParameter("name"));
            r.setPhone(request.getParameter("phone"));
            r.setRoomType(request.getParameter("roomType"));
            r.setCheckIn(LocalDate.parse(request.getParameter("checkIn")));
            r.setCheckOut(LocalDate.parse(request.getParameter("checkOut")));

            dao.insertReservation(r);
            response.sendRedirect("reservationList.jsp");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        ReservationDAO dao = new ReservationDAO();

        if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            dao.deleteReservation(id);
            response.sendRedirect("reservationList.jsp");

        } else if ("edit".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            Reservation r = dao.getReservationById(id);
            request.setAttribute("reservation", r);
            RequestDispatcher rd = request.getRequestDispatcher("reservationEdit.jsp");
            rd.forward(request, response);
        }
    }
}
