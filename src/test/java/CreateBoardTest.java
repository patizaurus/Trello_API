import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pojo.board.BoardDetails;
import utility.BaseTest;
import utility.TrelloDataGenerator;

import static utility.TrelloBoardAssertions.*;
import static utility.TrelloRestClient.*;

public class CreateBoardTest extends BaseTest {
    TrelloDataGenerator generator = new TrelloDataGenerator();

    @DataProvider(name = "random-board-names-and-colors")
    public Object[][] generateRandomNamesAndColors() {
        int numberOfBoards = 3;
        Object[][] data = new Object[numberOfBoards][2];
        for (int i = 0; i < numberOfBoards; i++) {
            data[i][0] = generator.generateRandomName();
            data[i][1] = generator.generateRandomColor();
        }
        return data;
    }

    @Test
    public void boardWithValidNameIsCorrectlyCreated() {
        String boardName = generator.generateRandomName();
        Response response = sendCreateBoardRequest(boardName);
        BoardDetails board = response.as(BoardDetails.class);

        assertRequestIsSuccessful(response);
        assertJRequestIsSuccessful(response);
        assertBoardIsCreatedCorrectly(board.getName(), boardName);
        assertJBoardIsCreatedCorrectly(board.getName(), boardName);
    }

    @Test
    public void boardWithInvalidNameCannotBeCreated() {
        Response response = sendCreateBoardRequest("");

        assertRequestError(response);
        assertJRequestError(response);
    }

    @Test
    public void boardWithTooLongNameCannotBeCreated() {
        String boardName = generator.generateTooLongName();
        Response response = sendCreateBoardRequest(boardName);

        assertTooLongRequestError(response);
        assertJTooLongRequestError(response);
    }

    @DataProvider(name = "invalid-board-colors")
    public Object[][] generateInvalidColors() {
        return new Object[][]{
                {""},
                {generator.generateRandomName()}
        };
    }

    @Test(dataProvider = "random-board-names-and-colors")
    public void boardWithValidColorIsCorrectlyCreated(String boardName, String color) {
        Response response = sendCreateBoardWithBackgroundRequest(boardName, color);
        BoardDetails board = response.as(BoardDetails.class);

        assertRequestIsSuccessful(response);
        assertJRequestIsSuccessful(response);
        assertBoardIsCreatedCorrectly(board.getPrefs().background, color);
        assertJBoardIsCreatedCorrectly(board.getPrefs().background, color);
    }

    @Test(dataProvider = "invalid-board-colors")
    public void boardWithInvalidColorCannotBeCreated(String color) {
        String boardName = generator.generateRandomName();
        Response response = sendCreateBoardWithBackgroundRequest(boardName, color);

        assertServerError(response);
        assertJServerError(response);
    }

    @Test
    public void boardWithManyFieldsIsCorrectlyCreated() {
        BoardDetails board_initial = generator.generateRandomBoard();
        Response response = sendCreateBoardWithManyFieldsRequest(board_initial);
        BoardDetails board_result = response.as(BoardDetails.class);

        assertRequestIsSuccessful(response);
        assertJRequestIsSuccessful(response);
        assertBoardIsCreatedCorrectly(board_initial, board_result);
        assertJBoardIsCreatedCorrectly(board_initial, board_result);
    }

}
