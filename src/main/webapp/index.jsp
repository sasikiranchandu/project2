<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Registration</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">

</head>
<body>

	<div class="container-fluid bg-light p-5">

		<h1 class="text-center mb-4">Employee Registration</h1>

		<div class="row justify-content-center">
			<div class="col-md-4">

				<form action="RegisterC" method="post">

					<div class="mb-3">
						<label class="form-label">Employee ID</label> <input type="text"
							class="form-control" name="eid" required>
					</div>
					<div class="mb-3">
						<label class="form-label">password </label> <input type="password"
							class="form-control" name="password" required>
					</div>

					<div class="mb-3">
						<label class="form-label">Employee Name</label> <input type="text"
							class="form-control" name="ename" required>
					</div>

					<div class="mb-3">
						<label class="form-label">Age</label> <input type="text"
							class="form-control" name="age" required>
					</div>

					<div class="mb-3">
						<label class="form-label">Email</label> <input type="mail"
							class="form-control" name="email" required>
					</div>

					<div class="text-center">
						<button type="submit" class="btn btn-primary">Register</button>
					</div>
             <a href="./login.jsp" >already register click to login</a>
				</form>

			</div>
		</div>

	</div>

</body>
</html>
