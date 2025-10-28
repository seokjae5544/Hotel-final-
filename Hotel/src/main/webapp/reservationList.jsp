<%@ page import="java.util.*,dao.ReservationDAO,model.Reservation" %>
<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head>
<title>예약 목록</title>
</head>
<body>
<h2>호텔 예약 목록</h2>

<form method="get" action="reservationList.jsp">
    검색: <input type="text" name="keyword" value="<%=request.getParameter("keyword") != null ? request.getParameter("keyword") : ""%>">
    <input type="submit" value="검색">
    <a href="reservationList.jsp">전체보기</a>
</form>

<table border="1" cellpadding="5" cellspacing="0">
<tr>
    <th>ID</th>
    <th>이름</th>
    <th>전화번호</th>
    <th>객실</th>
    <th>체크인</th>
    <th>체크아웃</th>
    <th>수정/삭제</th>
</tr>

<%
    ReservationDAO dao = new ReservationDAO();
    String keyword = request.getParameter("keyword");
    List<Reservation> list = (keyword != null && !keyword.trim().isEmpty())
        ? dao.searchReservations(keyword)
        : dao.getAllReservations();

    for(Reservation r : list){
%>
<tr>
    <td><%=r.getId()%></td>
    <td><%=r.getName()%></td>
    <td><%=r.getPhone()%></td>
    <td><%=r.getRoomType()%></td>
    <td><%=r.getCheckIn()%></td>
    <td><%=r.getCheckOut()%></td>
    <td>
  		<a href="ReservationServlet?action=edit&id=<%=r.getId()%>">수정</a> |
  		<a href="ReservationServlet?action=delete&id=<%=r.getId()%>">삭제</a>
	</td>
</tr>
<%
    }
%>
</table>

<a href="index.jsp">홈으로</a> | 
<a href="reservationForm.jsp">예약하기</a>
</body>
</html>
