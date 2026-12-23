<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Edit Employee</title>
    </head>
    <body>
        <h1>Edit Employee</h1>
        <form action="emp.controller" method="POST">
            <input type="hidden" name="action" value="edit">
            <table>
                <tr>
                    <td>ID :</td>
                    <td><input type="number" name="id" required></td>
                </tr>
                <tr>
                    <td>Name :</td>
                    <td><input type="text" name="name" required></td>
                </tr>
                <tr>
                    <td>Salary :</td>
                    <td><input type="number" name="salary" required></td>
                </tr>
                <tr>
                    <td>Designation :</td>
                    <td><input type="text" name="designation" required></td>
                </tr>
                <tr>
                    <td></td>
                    <td><input type="submit" value="Edit Save"></td>
                </tr>
            </table>
        </form>
    </body>
</html>