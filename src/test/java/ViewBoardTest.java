import io.restassured.response.Response;
import org.testng.annotations.Test;
import pojo.board.BoardDetails;
import utility.BaseTest;
import utility.TrelloDataGenerator;

import static utility.TrelloBoardAssertions.*;
import static utility.TrelloRestClient.sendCreateBoardRequest;
import static utility.TrelloRestClient.sendGetBoardByIdRequest;

public class ViewBoardTest extends BaseTest {
    TrelloDataGenerator generator = new TrelloDataGenerator();

    @Test
    public void boardCannotBeSelectedByIncorrectId() {
        String boardId = generator.generateRandomName();
        Response response = sendGetBoardByIdRequest(boardId);

        assertRequestError(response);
        assertJRequestError(response);
    }

    @Test
    public void boardCanBeSelectedByCorrectId() {
        String boardName = generator.generateRandomName();
        BoardDetails board = sendCreateBoardRequest(boardName).as(BoardDetails.class);
        Response response = sendGetBoardByIdRequest(board.id);
        BoardDetails obtainedBoard = response.as(BoardDetails.class);

        assertRequestIsSuccessful(response);
        assertJRequestIsSuccessful(response);
        assertBoardIsCreatedCorrectly(board.name, obtainedBoard.name);
        assertJBoardIsCreatedCorrectly(board.name, obtainedBoard.name);
        assertBoardIsCreatedCorrectly(board.id, obtainedBoard.id);
        assertBoardIsCreatedCorrectly(board.id, obtainedBoard.id);
    }

}