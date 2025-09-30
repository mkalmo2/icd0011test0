package servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Arrays;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@WebServlet("/api/mapper")
public class MyServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws IOException {

        response.getWriter().print("Hello!");
    }

    @Override
    protected void doPut(HttpServletRequest request,
                       HttpServletResponse response) throws IOException {

        String inputJson = request.getReader().lines().collect(Collectors.joining());

        A[] input = new ObjectMapper().readValue(inputJson, A[].class);

        int sum = Arrays.stream(input)
                .flatMap(e -> Stream.of(e.getKey1(), e.getKey3()))
                .filter(Objects::nonNull)
                .flatMap(e -> e.getKey2().stream())
                .mapToInt(k -> k)
                .sum();

        String output = new ObjectMapper().writeValueAsString(sum);

        response.getWriter().println(output);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                       HttpServletResponse response) throws IOException {

        String inputJson = request.getReader().lines().collect(Collectors.joining());

        A[] input = new ObjectMapper().readValue(inputJson, A[].class);

        String output = new ObjectMapper()
                .writeValueAsString(new C(input.length));

        response.getWriter().println(output);
    }

}

