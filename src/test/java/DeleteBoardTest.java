import io.restassured.response.Response;
import org.testng.annotations.Test;
import pojo.board.BoardDetails;
import utility.BaseTest;
import utility.TrelloDataGenerator;

import static utility.TrelloBoardAssertions.*;
import static utility.TrelloRestClient.sendCreateBoardRequest;
import static utility.TrelloRestClient.sendDeleteBoardByIdRequest;

public class DeleteBoardTest extends BaseTest {
    TrelloDataGenerator generator = new TrelloDataGenerator();

    @Test
    public void boardCanBeDeletedByValidId() {
        String boardName = generator.generateRandomName();
        BoardDetails board = sendCreateBoardRequest(boardName).as(BoardDetails.class);
        Response response = sendDeleteBoardByIdRequest(board.id);

        assertRequestIsSuccessful(response);
        assertJRequestIsSuccessful(response);
    }

    @Test
    public void boardCannotBeDeletedByInvalidId() {
        String boardId = generator.generateRandomName();
        Response response = sendDeleteBoardByIdRequest(boardId);

        assertRequestError(response);
        assertJRequestError(response);
    }

}