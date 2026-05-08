<%@page import="java.util.Arrays"%>
<%@page import="myapp.frontEnd.helper.Event"%>
<%@page import="myapp.frontEnd.helper.Friend"%>
<%@page import="myapp.frontEnd.helper.EventsXML"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css">
        <style>
            * {box-sizing: border-box;}

            body {
                margin: 0;
                font-family: Arial, Helvetica, sans-serif;
            }

            .topnav {
                overflow: hidden;
                background-color: #e9e9e9;
            }

            .topnav a {
                float: left;
                display: block;
                color: black;
                text-align: center;
                padding: 14px 16px;
                text-decoration: none;
                font-size: 17px;
            }

            .topnav a:hover {
                background-color: #ddd;
                color: black;
            }

            .topnav a.active {
                background-color: #2196F3;
                color: white;
            }

            .topnav .login-container {
                float: right;
            }

            .topnav input[type=text] {
                padding: 6px;
                margin-top: 8px;
                font-size: 17px;
                border: none;
                width:120px;
            }

            .topnav .login-container button {
                float: right;
                padding: 6px 10px;
                margin-top: 8px;
                margin-right: 16px;
                background-color: #555;
                color: white;
                font-size: 17px;
                border: none;
                cursor: pointer;
            }

            .topnav .login-container button:hover {
                background-color: green;
            }

            .invited-btn {
                background-color: #ccc;
                color: #666;
                border: none;
                padding: 6px 12px;
                cursor: not-allowed;
                opacity: 0.7;
            }

            @media screen and (max-width: 600px) {
                .topnav .login-container {
                    float: none;
                }
                .topnav a, .topnav input[type=text], .topnav .login-container button {
                    float: none;
                    display: block;
                    text-align: left;
                    width: 100%;
                    margin: 0;
                    padding: 14px;
                }
                .topnav input[type=text] {
                    border: 1px solid #ccc;
                }
            }

            table {
                font-family: arial, sans-serif;
                border-collapse: collapse;
                width: 60%;
            }

            td, th {
                border: 1px solid #dddddd;
                text-align: left;
                padding: 15px;
            }

            tr:nth-child(even) {
                background-color: #dddddd;
            }

        </style>
    </head>
    <body>

        <div class="topnav">
            Hello <%=request.getAttribute("username")%>

        </div>

        <div style="padding-left:16px">
            <h2>Search Books</h2>
            <form action="FrontEnd" method="post">
                <input type="hidden" name="pageName" value="search"/>
                Search in Event Name
                <input type="text"  name="query">
                <input type="submit">
            </form>
        </div>
        <div style="padding-left:16px">
            <p></p>
            <form action="FrontEnd" method="post">
                <table>
                    <tr><th></th><th>code</th><th>Event Name</th><th>Date Created</th></tr>
                    <%  EventsXML events = (EventsXML) request.getAttribute("eventResults");
                    if (events != null) {
                    int i = 0;
                    for (Event event : events.getEvents()) {
                    i++;%>
                    <tr>
                        <td><%=i%></td>
                        <td> <%=event.getCode()%> </td>
                        <td><%=event.getEventName()%></td>
                        <td><%=event.getDate()%></td>
                    </tr>
                    <%  }
                    }
                    %>
                </table>

                <div style="margin: 20px 0;"></div>

                <table>
                    <tr><th>Friend Name</th><th>Acceptance</th><th></th></tr>
                    <% if (events != null) {
                    int i = 0;
                    for (Event event : events.getEvents()) {
                    for (Friend friend : event.getFriends()) {
                    i++;
                    %>
                    <tr>
                        <td><%= friend.getFriendName() %> </td>
                        <td><%= String.valueOf(friend.getAcceptance()) %></td>

                        <td>
                            <% if (friend.getAcceptance() == false) { %>
                            <form method="post" action="/invite/update">
                                <input type="hidden" name="pageName" value="invite"/>
                                <input type="hidden" name="code" value="<%= event.getCode() %>"/>
                                <input type="hidden" name="friendName" value="<%= friend.getFriendName() %>"/>
                                <input type="hidden" name="query" value="<%= request.getAttribute("queryP") %>"/>
                                <input type="submit" value="Invite" onclick="this.disabled=true; this.value='Invited'; this.form.submit();"/> 
                            </form>
                            <% } else { %>
                            <button class="invited-btn" disabled>Invited</button>
                            <% } %>
                        </td>
                    </tr>

                    <%  }
                    }
                    }
                    %>
                </table>

            </form>

        </div>
    </body>
</html>

