import io.restassured.response.Response;
import org.testng.annotations.Test;
import pojo.board.BoardDetails;
import utility.BaseTest;
import utility.TrelloDataGenerator;

import static utility.TrelloBoardAssertions.*;
import static utility.TrelloRestClient.sendCreateBoardRequest;
import static utility.TrelloRestClient.sendUpdateBoardNameByIdRequest;

public class UpdateBoardTest extends BaseTest {
    TrelloDataGenerator generator = new TrelloDataGenerator();

    @Test
    public void boardNameCanBeChangedToOtherValidName() {
        String boardName = generator.generateRandomName();
        String newBoardName = generator.generateRandomName();
        BoardDetails board = sendCreateBoardRequest(boardName).as(BoardDetails.class);
        BoardDetails updatedBoard = sendUpdateBoardNameByIdRequest(board.id, newBoardName).as(BoardDetails.class);

        assertBoardIsCreatedCorrectly(updatedBoard.name, newBoardName);
        assertJBoardIsCreatedCorrectly(updatedBoard.name, newBoardName);
    }

    @Test
    public void boardNameCannotBeChangedToInvalidName() {
        String boardName = generator.generateRandomName();
        String newBoardName = "";

        BoardDetails board = sendCreateBoardRequest(boardName).as(BoardDetails.class);
        Response response = sendUpdateBoardNameByIdRequest(board.id, newBoardName);

        assertRequestError(response);
        assertJRequestError(response);
    }

}
