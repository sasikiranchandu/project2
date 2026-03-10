<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>login Page</title>


<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

</head>
<body>

<div class="container-fluid bg-light p-5">

    <h1 class="text-center mb-4">login Form</h1>

    <div class="row justify-content-center">
        <div class="col-md-4">

            <form action="Logincontroller" method="post" name="login">

               <div class="mb-3">
						<label class="form-label">Employee ID</label> <input type="text"
							class="form-control" name="eid" required>
					</div>

                <div class="mb-3">
                    <label class="form-label">Password</label>
                    <input type="password" class="form-control" name="password" required>
                </div>

                <div class="text-center">
                    <button type="submit" class="btn btn-primary">login</button>
                </div>
					<a href="./index.jsp"> register !!! click to register page</a>

            </form>

        </div>
    </div>

</div>

</body>
</html>
