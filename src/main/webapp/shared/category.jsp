<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div class="card mb-3">
    <h3 class="card-header">Category</h3>  
    <div class="list-group">
        <c:forEach var="tl" items="${dstheloai}">
           <a href="${pageContext.request.contextPath}/san-pham?maloai=${tl.maloai}" 
               class="list-group-item list-group-item-action ${param.maloai == tl.maloai ? 'active' : ''}">
                <i class="bi bi-arrow-right-circle"></i> ${tl.tenloai}
            </a>    
        </c:forEach>
    </div>
</div>
