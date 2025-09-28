<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    // Redirect to student list page as the first page
    response.sendRedirect(request.getContextPath() + "/student-list");
%>