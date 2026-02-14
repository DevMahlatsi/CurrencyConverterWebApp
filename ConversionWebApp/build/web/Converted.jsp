<%-- 
    Document   : Converted.jsp
    Created on : 14 Feb 2026, 18:15:28
    Author     : user
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Answer Page</title>
    </head>
    <body>
        
        <%
            String results[] = (String[])request.getAttribute("results");
            
            double newAmount = Double.parseDouble(results[0]);
            String amount = results[1];
            String toCurrency = results[2];
            
            %>
       <div style="padding: 10px;display: flex; border: black solid 1px ; flex-direction: column; align-items: center">
            <h1 style="text-align: center">
                Currency Converter Web App
            </h1>
            <form style="font-size: 16px" action="ConvertServelet.do" method="post">
                <label for="amount"> Enter amount: </label>
                <br/>
                <br/>
                <input type="text" id="amount" name="amount" value="<%=amount%>" />
                <br/>
                <br/>
                <br/>
                
                <label for="toCurrency">Convert:</label>
                <br/>
                <br/>
                <select id="toCurrency" name="toCurrency" v >
                    <option value="dollar">To Dollar ($)</option>
                    <option value="rand">To Rand (R)</option>
                </select>
                <br/>
                <br/>
                <br/>
                <input style="padding: 20px; border: none; justify-self: center; display: inline-block ;color: white;background-color: lightgreen; text-align: center" type="submit" value="Convert"/>
                <br/>
                <br/>
                <br/>
                <input type="text" value="<%=newAmount%>"/>
            </form>
        </div>
    </body>
</html>
