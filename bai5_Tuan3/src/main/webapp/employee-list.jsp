<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Employees List</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container my-4">
<div class="mb-3">
    <img src="images/banner.png" alt="banner" class="img-fluid rounded" style="height:210px;object-fit:cover;width:100%">
</div>

<h2 class="mb-3">Employees List</h2>
<p>
    <a href="employees?action=new&deptId=${deptId}">Add Employee</a>
    &nbsp;|&nbsp;
    <a href="departments">Department</a>
</p>

<table class="table table-bordered align-middle">
    <thead class="table-light">
    <tr>
        <th style="width:100px">ID</th>
        <th>Name Employee</th>
        <th style="width:150px">Salary</th>
        <th style="width:100px">Dept</th>
        <th style="width:160px">Action</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="e" items="${employees}">
        <tr>
            <td>${e.id}</td>
            <td>${e.name}</td>
            <td>${e.salary}</td>
            <td>${e.departmentId}</td>
            <td>
                <a href="employees?action=edit&id=${e.id}&deptId=${deptId}">Edit</a> |
                <a href="employees?action=delete&id=${e.id}&deptId=${deptId}"
                   onclick="return confirm('Delete this employee?')">Delete</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>
