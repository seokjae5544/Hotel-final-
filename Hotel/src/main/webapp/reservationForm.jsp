<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head><title>예약 등록</title></head>
<body>
<h2>호텔 예약 입력</h2>
<form action="ReservationServlet" method="post">
    이름: <input type="text" name="name"><br>
    전화번호: <input type="text" name="phone"><br>
    객실 종류: 
    <select name="roomType">
        <option value="Single">싱글룸(￦60,000)</option>
        <option value="Double">더블룸(￦90,000)</option>
        <option value="Suite">스위트룸(￦150,000)</option>
    </select><br>
    체크인 날짜: <input type="date" name="checkIn"><br>
    체크아웃 날짜: <input type="date" name="checkOut"><br>
    <input type="submit" value="예약 등록">
</form>
</body>
</html>
