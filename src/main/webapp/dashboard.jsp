<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<%
    if (session.getAttribute("user") == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    if (request.getAttribute("stats") == null) {
        response.sendRedirect(request.getContextPath() + "/dashboard");
        return;
    }
%>
<c:set var="activePage" value="dashboard"/>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>Dashboard | Blood Bank System</title>
    <%@ include file="/WEB-INF/jspf/head.jspf" %>
</head>
<body class="app">
    <%@ include file="/WEB-INF/jspf/header.jspf" %>

    <main class="container">
        <div class="welcome">
            <div>
                <h2>Welcome, <c:out value="${sessionScope.user.username}"/>!</h2>
                <p>Role: <span class="role-chip"><c:out value="${sessionScope.user.role}"/></span></p>
            </div>
            <div class="quick-actions">
                <a class="btn" href="${pageContext.request.contextPath}/donor?action=new">➕ Add Donor</a>
                <a class="btn btn-ghost" href="${pageContext.request.contextPath}/request?action=new">➕ New Request</a>
            </div>
        </div>

        <!-- Summary cards -->
        <div class="kpi-grid">
            <a class="kpi donors" href="${pageContext.request.contextPath}/donor?action=list">
                <span class="kpi-icon">👥</span>
                <div class="kpi-label">Registered Donors</div>
                <div class="kpi-value">${stats.totalDonors}</div>
                <div class="kpi-note">View all donors →</div>
            </a>
            <a class="kpi stock" href="${pageContext.request.contextPath}/inventory">
                <span class="kpi-icon">🩸</span>
                <div class="kpi-label">Units in Stock</div>
                <div class="kpi-value">${stats.totalUnits}</div>
                <div class="kpi-note">Across all blood groups →</div>
            </a>
            <a class="kpi pending" href="${pageContext.request.contextPath}/request?action=list">
                <span class="kpi-icon">⏳</span>
                <div class="kpi-label">Pending Requests</div>
                <div class="kpi-value">${stats.pendingRequests}</div>
                <div class="kpi-note">${stats.pendingUnits} units requested →</div>
            </a>
            <a class="kpi low ${stats.lowStockGroups > 0 ? 'alert-on' : ''}" href="${pageContext.request.contextPath}/inventory">
                <span class="kpi-icon">⚠️</span>
                <div class="kpi-label">Low / Empty Stock</div>
                <div class="kpi-value">${stats.lowStockGroups}</div>
                <div class="kpi-note">Blood groups under <%= com.bloodbank.util.Constants.LOW_STOCK_THRESHOLD %> units →</div>
            </a>
        </div>

        <div class="dash-grid">
            <!-- Blood group overview: donors + inventory + pending demand -->
            <section class="card flush">
                <div class="card-head">
                    <h3>Blood Group Overview</h3>
                    <a href="${pageContext.request.contextPath}/inventory">Manage inventory</a>
                </div>
                <div style="overflow-x:auto">
                <table>
                    <thead>
                        <tr>
                            <th>Group</th>
                            <th class="num">Donors</th>
                            <th>Units in stock</th>
                            <th class="num">Pending demand</th>
                            <th>Status</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="row" items="${stats.groupRows}">
                            <tr>
                                <td><span class="blood-badge"><c:out value="${row.group}"/></span></td>
                                <td class="num">${row.donors}</td>
                                <td>
                                    <div class="units-cell">
                                        <strong>${row.units}</strong>
                                        <div class="bar" style="flex:1"><span class="${row.statusClass}" style="width:${row.barPercent}%"></span></div>
                                    </div>
                                </td>
                                <td class="num">${row.pendingUnits}</td>
                                <td><span class="status ${row.statusClass}">${row.status}</span></td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
                </div>
            </section>

            <div class="dash-col">
                <!-- Request status -->
                <section class="card">
                    <div class="card-head">
                        <h3>Blood Requests</h3>
                        <a href="${pageContext.request.contextPath}/request?action=list">View all (${stats.totalRequests})</a>
                    </div>
                    <div class="stack" title="Request status split">
                        <span class="seg-pending" style="width:${stats.pendingPct}%"></span>
                        <span class="seg-approved" style="width:${stats.approvedPct}%"></span>
                        <span class="seg-rejected" style="width:${stats.rejectedPct}%"></span>
                    </div>
                    <ul class="legend">
                        <li><span><span class="dot seg-pending"></span>Pending</span><strong>${stats.pendingRequests}</strong></li>
                        <li><span><span class="dot seg-approved"></span>Approved</span><strong>${stats.approvedRequests}</strong></li>
                        <li><span><span class="dot seg-rejected"></span>Rejected</span><strong>${stats.rejectedRequests}</strong></li>
                    </ul>
                </section>

                <!-- Latest requests -->
                <section class="card">
                    <div class="card-head"><h3>Latest Requests</h3></div>
                    <c:choose>
                        <c:when test="${empty stats.recentRequests}">
                            <p class="muted" style="margin:0">No blood requests yet.</p>
                        </c:when>
                        <c:otherwise>
                            <ul class="recent">
                                <c:forEach var="r" items="${stats.recentRequests}">
                                    <li>
                                        <div>
                                            <div class="who"><c:out value="${r.recipientName}"/></div>
                                            <div class="meta"><c:out value="${r.bloodGroup}"/> · ${r.quantity} units · <fmt:formatDate value="${r.requestDate}" pattern="yyyy-MM-dd"/></div>
                                        </div>
                                        <span class="status ${r.status}"><c:out value="${r.status}"/></span>
                                    </li>
                                </c:forEach>
                            </ul>
                        </c:otherwise>
                    </c:choose>
                </section>
            </div>
        </div>
    </main>

    <%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>
