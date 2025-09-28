<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!Doctype html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Departments List</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container my-4">
<div class="mb-3">
    <img src="images/banner.png" alt="banner" class="img-fluid rounded" style="height:210px;object-fit:cover;width:100%">
</div>

<h2 class="mb-3">Departments List</h2>
<p><a href="departments?action=new" class="link-primary">Add Department</a></p>

<form class="row g-2 mb-3" action="departments" method="get">
    <input type="hidden" name="action" value="search">
    <div class="col-auto">
        <label class="col-form-label">Tìm phòng ban:</label>
    </div>
    <div class="col-auto">
        <input type="text" name="kw" class="form-control" value="${kw}">
    </div>
    <div class="col-auto">
        <button class="btn btn-outline-secondary" type="submit">Search</button>
    </div>
</form>

<table class="table table-bordered align-middle">
    <thead class="table-light">
    <tr>
        <th style="width:100px">DEPT ID</th>
        <th>Name Department</th>
        <th style="width:260px">Action</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="d" items="${departments}">
        <tr>
            <td>${d.id}</td>
            <td>${d.name}</td>
            <td>
                <a href="departments?action=edit&id=${d.id}">Edit</a> |
                <a href="departments?action=delete&id=${d.id}" onclick="return confirm('Delete this department?')">Delete</a> |
                <a href="employees?deptId=${d.id}">Employees</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>
