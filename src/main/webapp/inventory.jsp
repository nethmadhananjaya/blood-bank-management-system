<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<c:set var="activePage" value="inventory"/>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>Blood Inventory | Blood Bank System</title>
    <%@ include file="/WEB-INF/jspf/head.jspf" %>
</head>
<body class="app">
    <%@ include file="/WEB-INF/jspf/header.jspf" %>

    <main class="container narrow">
        <div class="page-title center"><h2>Blood Inventory</h2></div>

        <c:if test="${not empty message}"><div class="alert alert-success"><c:out value="${message}"/></div></c:if>
        <c:if test="${not empty error}"><div class="alert alert-error"><c:out value="${error}"/></div></c:if>

        <section class="card">
            <%-- ONE form around the whole table:
                 - the small "Update" button on a row sends singleGroup=<group> and saves only that row
                 - the big "Update All" button saves every row at once --%>
            <form id="inventoryForm" action="${pageContext.request.contextPath}/inventory" method="post">
                <%-- Invisible first button so pressing Enter in a box means "Update All" --%>
                <button type="submit" class="sr-only" tabindex="-1" aria-hidden="true">Update all</button>

                <div class="table-container" style="box-shadow:none">
                    <table>
                        <thead>
                            <tr>
                                <th>Blood Group</th>
                                <th class="num">Available Units</th>
                                <th class="num">Update Units</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="inv" items="${inventories}">
                                <tr>
                                    <td><strong><c:out value="${inv.bloodGroup}"/></strong></td>
                                    <td class="num">${inv.availableUnits}</td>
                                    <td class="num">
                                        <span class="inv-cell">
                                            <input type="number" name="units_<c:out value='${inv.bloodGroup}'/>" value="${inv.availableUnits}" data-original="${inv.availableUnits}" min="0" required aria-label="Units for ${inv.bloodGroup}">
                                            <button type="submit" name="singleGroup" value="<c:out value='${inv.bloodGroup}'/>" class="btn btn-sm btn-ghost">Update</button>
                                        </span>
                                    </td>
                                </tr>
                            </c:forEach>
                            <c:if test="${empty inventories}">
                                <tr><td colspan="3" class="empty">No inventory records available.</td></tr>
                            </c:if>
                        </tbody>
                    </table>
                </div>

                <c:if test="${not empty inventories}">
                    <div class="bulk-bar">
                        <div class="bulk-meta">
                            <span>Row "Update" saves that blood group only.</span>
                            <span id="changeCount">No unsaved changes</span>
                        </div>
                        <button type="submit" name="mode" value="all" class="btn btn-lg">Update All Inventory</button>
                    </div>
                </c:if>
            </form>
        </section>
    </main>

    <%@ include file="/WEB-INF/jspf/footer.jspf" %>

    <script>
        (function () {
            var inputs = document.querySelectorAll('#inventoryForm input[type="number"]');
            var counter = document.getElementById('changeCount');
            function refresh() {
                var changed = 0;
                inputs.forEach(function (i) {
                    var dirty = i.value !== i.getAttribute('data-original');
                    i.closest('tr').classList.toggle('changed', dirty);
                    if (dirty) changed++;
                });
                if (counter) counter.textContent = changed === 0 ? 'No unsaved changes'
                    : changed + (changed === 1 ? ' group changed' : ' groups changed') + ' - not saved yet';
            }
            inputs.forEach(function (i) { i.addEventListener('input', refresh); });
        })();
    </script>
</body>
</html>
