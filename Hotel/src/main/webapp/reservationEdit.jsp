<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="model.Reservation" %>
<html>
<head><title>예약 수정</title></head>
<body>
<%
    Reservation r = (Reservation)request.getAttribute("reservation");
%>
<h2>예약 수정</h2>
<form action="ReservationServlet" method="post">
    <input type="hidden" name="action" value="update">
    <input type="hidden" name="id" value="<%=r.getId()%>">

    이름: <input type="text" name="name" value="<%=r.getName()%>"><br>
    전화번호: <input type="text" name="phone" value="<%=r.getPhone()%>"><br>
    객실 종류:
    <select name="roomType">
        <option value="Single" <%=r.getRoomType().equals("Single")?"selected":""%>>싱글룸(￦60,000)</option>
        <option value="Double" <%=r.getRoomType().equals("Double")?"selected":""%>>더블룸(￦90,000)</option>
        <option value="Suite" <%=r.getRoomType().equals("Suite")?"selected":""%>>스위트룸(￦150,000)</option>
    </select><br>
    체크인: <input type="date" name="checkIn" value="<%=r.getCheckIn()%>"><br>
    체크아웃: <input type="date" name="checkOut" value="<%=r.getCheckOut()%>"><br>

    <input type="submit" value="수정 완료">
</form>

<a href="reservationList.jsp">목록으로</a>
</body>
</html>
