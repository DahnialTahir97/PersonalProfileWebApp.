<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.personalprofile.bean.ProfileBean" %>
<%!
private String esc(String s){if(s==null)return "";return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;").replace("\"","&quot;").replace("'","&#x27;").replace("\r\n","<br>").replace("\n","<br>");}
%><% ProfileBean p=(ProfileBean)request.getAttribute("profile");if(p==null){response.sendRedirect("index.html");return;}String initial=p.getName().trim().isEmpty()?"?":p.getName().trim().substring(0,1).toUpperCase(); %>
<!DOCTYPE html><html lang="en"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width,initial-scale=1"><title><%=esc(p.getName())%> | MySpace</title><link rel="stylesheet" href="css/style.css"></head>
<body><div class="site-wrap result-container"><header class="header"><a class="logo" href="index.html">my<span>space.</span></a><a href="profiles">All profiles →</a></header><main class="result-main"><section class="profile-result">
<div class="result-status">✓ PROFILE SAVED TO DATABASE</div>
<%if(p.getPhotoData()!=null){%><img class="profile-photo-large" src="profile-photo?id=<%=p.getId()%>" alt="Profile photo"><%}else{%><div class="result-avatar"><%=esc(initial)%></div><%}%>
<p class="eyebrow">NICE TO MEET YOU</p><h1><%=esc(p.getName())%></h1><p class="result-program"><%=esc(p.getProgram())%></p>
<div class="result-details"><div class="result-detail"><span>STUDENT ID</span><strong><%=esc(p.getStudentId())%></strong></div><div class="result-detail"><span>EMAIL ADDRESS</span><strong><%=esc(p.getEmail())%></strong></div></div>
<div class="result-section"><h2>About Me</h2><p><%=esc(p.getIntroduction())%></p></div><div class="result-section"><h2>My Hobbies</h2><div class="result-hobbies"><%if(p.getHobbies()!=null&&!p.getHobbies().trim().isEmpty()){for(String h:p.getHobbies().split(",")){%><span><%=esc(h.trim())%></span><%}}else{%><em>No hobbies selected</em><%}%></div></div>
<a class="back-button" href="index.html">Create another profile</a></section></main></div></body></html>
