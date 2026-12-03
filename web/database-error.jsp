<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%!
private String esc(String s){if(s==null)return "";return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;").replace("\"","&quot;").replace("'","&#x27;");}
%><% String message=(String)request.getAttribute("errorMessage"); if(message==null)message="An unexpected error occurred."; %>
<!DOCTYPE html><html lang="en"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width,initial-scale=1"><title>Database Notice | MySpace</title><link rel="stylesheet" href="css/style.css"></head>
<body><div class="site-wrap"><main class="result-main"><section class="profile-result"><div class="result-status">PROFILE NOT SAVED</div><h1>Something needs attention</h1><p><%=esc(message)%></p><p>Check the database configuration and try again.</p><a class="back-button" href="index.html">Back to profile form</a><a class="back-button" href="profiles">View profiles</a></section></main></div></body></html>
