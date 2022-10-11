package servlet;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/transform")
public class MyServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws IOException {

        response.getWriter().print("Hello!");
    }

    @Override
    public void doPost(HttpServletRequest request,
                       HttpServletResponse response) throws IOException {

        String inputJson = request.getReader().lines().collect(Collectors.joining());

        A input = new ObjectMapper().readValue(inputJson, A.class);

        int sum = input.getKey1()
                .getKey2()
                .stream()
                .mapToInt(each -> each)
                .sum();

        String output = new ObjectMapper().writeValueAsString(sum);

        response.getWriter().println(output);
    }

    @Override
    public void doPut(HttpServletRequest request,
                       HttpServletResponse response) throws IOException {

        String inputJson = request.getReader().lines().collect(Collectors.joining());

        A input = new ObjectMapper().readValue(inputJson, A.class);

        List<Integer> values = input.getKey1()
                .getKey2()
                .stream()
                .toList();

        String output = new ObjectMapper()
                .writeValueAsString(new C(values));

        response.getWriter().println(output);
    }

}

