<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title> Sua sinh vien</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
            margin: 0;
            padding: 20px;
        }
        h2 {
            color: #333;
            text-align: center;
            margin-bottom: 20px;
        }
        form {
            width: 500px;
            margin: 0 auto;
            background: #fff;
            padding: 20px;
            border-radius: 10px;
            box-shadow: 0 4px 10px rgba(0, 0, 0, 0.2);
        }
        div {
            margin-bottom: 20px;
        }
        label {
            display: block;
            font-weight: bold;
            margin-bottom: 8px;
            color: #555;
        }
        input[type="text"], input[type="email"], input[type="number"], input[type="radio"] {
            width: 100%;
            padding: 12px;
            border: 1px solid #ccc;
            border-radius: 5px;
            box-sizing: border-box;
            font-size: 14px;
        }
        input[type="radio"] {
            width: auto;
            margin-right: 5px;
        }
        input[type="submit"] {
            background-color: #28a745;
            color: white;
            border: none;
            padding: 12px 15px;
            border-radius: 5px;
            cursor: pointer;
            width: 100%;
            font-size: 16px;
            transition: background-color 0.3s ease;
        }
        input[type="submit"]:hover {
            background-color: #218838;
        }
        .error {
            color: red;
            font-size: 0.9em;
            margin-top: 5px;
        }
    </style>
</head>
<body>
<h2> Cập nhật sinh viên</h2>
<form:form modelAttribute="student">
    <div>
        <form:label path="studentName">Tên Sinh Viên:</form:label>
        <form:input path="studentName"/>
        <form:errors path="studentName" cssClass="error"/>
    </div>
    <div>
        <form:label path="email">Email:</form:label>
        <form:input path="email"/>
        <form:errors path="email" cssClass="error"/>
    </div>
    <div>
        <form:label path="ageMark">Điểm Số:</form:label>
        <form:input path="ageMark" type="number" step="0.01"/>
        <form:errors path="ageMark" cssClass="error"/>
    </div>
    <div>
        <form:label path="isStudying">Tình Trạng:</form:label>
        <div>
            <form:radiobutton path="isStudying" value="true"/> Đang Học
            <form:radiobutton path="isStudying" value="false"/> Đã Nghỉ
        </div>
    </div>
    <div>
        <input type="submit" value="Cập Nhật"/>
    </div>
</form:form>

</body>
</html>
