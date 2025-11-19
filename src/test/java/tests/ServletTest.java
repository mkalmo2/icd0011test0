package tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import runner.Points;
import runner.PointsCounterExtension;
import servlet.MyServlet;
import util.ServletTester;

import java.util.List;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

@ExtendWith(PointsCounterExtension.class)
public class ServletTest {

    ServletTester tester = new ServletTester(List.of(MyServlet.class));

    @Test
    @Points(9)
    public void canParseInputJsonAndConstructOutputJson() {

        String json = """
           [{"key1":null}, {"key1":null}, {"key1":null}]""";

        ServletTester.Response response = tester.makePostRequest("/api/mapper", json);

        String actual = removeWs(response.content());

        assertThat(actual, equalTo("{\"count\":3}"));
    }

    @Test
    @Points(16)
    public void canParseComplexInputJson() {

        String json = """
           [{"key1":{"key2":[1,5,7]}}, {"key3":{"key2":[8]}}]""";

        ServletTester.Response response = tester.makePutRequest("/api/mapper", json);

        String actual = removeWs(response.content());

        assertThat(actual, equalTo("21"));
    }

    private String removeWs(String input) {
        return input.replaceAll("[\n\r ]", "");
    }


}