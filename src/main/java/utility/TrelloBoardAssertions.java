package utility;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;
import pojo.board.BoardDetails;

import static org.assertj.core.api.Assertions.assertThat;
import static org.testng.Assert.assertEquals;

public class TrelloBoardAssertions {

    @Step("Verify string values match (TestNG) - Expected: '{0}', Actual: '{1}'")
    public static void assertBoardIsCreatedCorrectly(String expectedValue, String actualValue) {
        assertEquals(expectedValue, actualValue);
    }

    @Step("Verify string values match (AssertJ) - Expected: '{0}', Actual: '{1}'")
    public static void assertJBoardIsCreatedCorrectly(String expectedValue, String actualValue) {
        assertThat(expectedValue)
                .as("Check that the string value matches the expected value")
                .isEqualTo(actualValue);
    }

    @Step("Verify board details match (TestNG)")
    public static void assertBoardIsCreatedCorrectly(BoardDetails expectedBoard, BoardDetails actualBoard) {
        assertEquals(
                expectedBoard.name,
                actualBoard.name,
                "Check Trello board name");
        assertEquals(
                expectedBoard.desc,
                actualBoard.desc,
                "Check Trello board description");
        if (expectedBoard.prefs != null && actualBoard.prefs != null) {
            assertEquals(
                    expectedBoard.prefs.background,
                    actualBoard.prefs.background,
                    "Check Trello board background preference");
        }
    }

    @Step("Verify board details match (AssertJ)")
    public static void assertJBoardIsCreatedCorrectly(BoardDetails board_initial, BoardDetails board_result) {
        assertThat(board_initial.name)
                .as("Check Trello board name")
                .isEqualTo(board_result.name);
        assertThat(board_initial.desc)
                .as("Check Trello board description")
                .isEqualTo(board_result.desc);
        if (board_initial.prefs != null && board_result.prefs != null) {
            assertThat(board_result.prefs.background)
                    .as("Check Trello board background preference")
                    .isEqualTo(board_initial.prefs.background);
        }
    }

    @Step("Verify API request is successful with status 200 (TestNG)")
    public static void assertRequestIsSuccessful(Response response) {
        assertEquals(
                response.getStatusCode(),
                HttpStatus.SC_OK,
                "Check that response status is 200 OK");
    }

    @Step("Verify API request is successful with status 200 (AssertJ)")
    public static void assertJRequestIsSuccessful(Response response) {
        assertThat(response.getStatusCode())
                .as("Check that response status is 200 OK")
                .isEqualTo(HttpStatus.SC_OK);
    }

    @Step("Verify API request returns 400 Bad Request error (TestNG)")
    public static void assertRequestError(Response response) {
        assertEquals(
                response.getStatusCode(),
                HttpStatus.SC_BAD_REQUEST,
                "Check that response status is 400 Bad Request");
    }

    @Step("Verify API request returns 400 Bad Request error (AssertJ)")
    public static void assertJRequestError(Response response) {
        assertThat(response.getStatusCode())
                .as("Check that response status is 400 Bad Request")
                .isEqualTo(HttpStatus.SC_BAD_REQUEST);
    }

    @Step("Verify API request returns 414 URI Too Long error (TestNG)")
    public static void assertTooLongRequestError(Response response) {
        assertEquals(
                response.getStatusCode(),
                HttpStatus.SC_REQUEST_URI_TOO_LONG,
                "Check that response status is 414 URI Too Long");
    }

    @Step("Verify API request returns 414 URI Too Long error (AssertJ)")
    public static void assertJTooLongRequestError(Response response) {
        assertThat(response.getStatusCode())
                .as("Check that response status is 414 URI Too Long")
                .isEqualTo(HttpStatus.SC_REQUEST_URI_TOO_LONG);
    }

    @Step("Verify API request returns 500 Server Error (TestNG)")
    public static void assertServerError(Response response) {
        assertEquals(
                response.getStatusCode(),
                HttpStatus.SC_INTERNAL_SERVER_ERROR,
                "Check that response status is 500 Internal Server Error");
    }

    @Step("Verify API request returns 500 Server Error (AssertJ)")
    public static void assertJServerError(Response response) {
        assertThat(response.getStatusCode())
                .as("Check that response status is 500 Internal Server Error")
                .isEqualTo(HttpStatus.SC_INTERNAL_SERVER_ERROR);
    }

}