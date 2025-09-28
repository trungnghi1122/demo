<%@ page contentType="text/html; charset=UTF-8" %>
<!doctype html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Department Information</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <style>.banner{width:100%; height:210px; border:1px solid #e5e5e5; border-radius:10px; overflow:hidden}</style>
</head>
<body class="container my-4">
<div class="banner mb-3">
  <embed src="images/banner.png" type="application/pdf" width="100%" height="210px"/>
</div>

<h3 class="mb-3">Department Information</h3>

<form action="departments" method="post" class="col-6">
  <input type="hidden" name="id" value="${department.id}">
  <div class="mb-3">
    <label class="form-label">Name:</label>
    <input type="text" name="name" class="form-control" value="${department.name}" required>
  </div>
  <button class="btn btn-primary">Save</button>
  <a class="btn btn-light" href="departments">Back</a>
</form>
</body>
</html>
