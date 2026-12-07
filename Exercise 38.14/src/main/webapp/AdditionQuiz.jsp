<%-- 
    Document   : AdditionQuiz
    Author     : busiedbog
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.Random"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Addition Quiz</title>
        <style>
            .correct {
                color: green;
                font-weight: bold;
            }
            .wrong {
                color: #b00020;
                font-weight: bold;
            }
        </style>
    </head>
    <body>
        <h2>Addition Quiz</h2>

        <%
            int numQuestions = 10;
            boolean isSubmitted = "POST".equalsIgnoreCase(request.getMethod())
                    && request.getParameter("submitted") != null;

            if (!isSubmitted) {
                Random rand = new Random();
        %>
        <form method="post" action="AdditionQuiz.jsp">
            <table>
                <%
                    for (int i = 0; i < numQuestions; i++) {
                        int a = rand.nextInt(50) + 1;
                        int b = rand.nextInt(50) + 1;
                %>
                <tr>
                    <td>
                        <label for="guess<%= i%>"><%= a%> + <%= b%> = </label>
                    </td>
                    <td>
                        <input type="number" id="guess<%= i%>" name="guess<%= i%>" required />
                        <input type="hidden" name="a<%= i%>" value="<%= a%>" />
                        <input type="hidden" name="b<%= i%>" value="<%= b%>" />
                    </td>
                </tr>
                <%
                    }
                %>
            </table>
            <input type="hidden" name="submitted" value="true" />
            <button type="submit">Submit Answers</button>
        </form>
        <%
        } else {
            int score = 0;
        %>
        <table>
            <tr>
                <th>Question</th>
                <th>Your Answer</th>
                <th>Result</th>
            </tr>
            <%
                for (int i = 0; i < numQuestions; i++) {
                    int a = Integer.parseInt(request.getParameter("a" + i));
                    int b = Integer.parseInt(request.getParameter("b" + i));
                    int expected = a + b;

                    String rawGuess = request.getParameter("guess" + i);
                    Integer userGuess = null;
                    boolean isCorrect = false;

                    if (rawGuess != null && !rawGuess.trim().isEmpty()) {
                        try {
                            userGuess = Integer.parseInt(rawGuess.trim());
                            isCorrect = (userGuess == expected);
                            if (isCorrect) {
                                score++;
                            }
                        } catch (NumberFormatException e) {
                            // do nothing, just treat it as incorrect
                        }
                    }
            %>
            <tr>
                <td><%= a%> + <%= b%> = <%= expected%></td>
                <td><%= (userGuess != null) ? userGuess : (rawGuess != null ? rawGuess : "")%></td>
                <td class="<%= isCorrect ? "correct" : "wrong"%>">
                    <%= isCorrect ? "Correct" : "Wrong (Answer: " + expected + ")"%>
                </td>
            </tr>
            <%
                }
            %>
        </table>
        <p><strong>Total Score: <%= score%> out of <%= numQuestions%></strong></p>
        <p><a href="AdditionQuiz.jsp">Try Another</a></p>
        <%
            }
        %>
    </body>
</html>