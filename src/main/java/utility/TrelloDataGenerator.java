package utility;

import net.datafaker.Faker;
import pojo.board.BoardDetails;
import pojo.board.LabelNames;
import pojo.board.Preferences;

import java.lang.reflect.Field;
import java.util.Random;

public class TrelloDataGenerator {

    private static final Faker FAKER = new Faker();
    private static final Random RANDOM = new Random();
    private static final int BOARD_NAME_LIMIT = 16384;
    private static final Field[] LABEL_FIELDS = LabelNames.class.getDeclaredFields();

    public String generateRandomName() {
        return FAKER.company().name();
    }

    public String generateTooLongName() {
        return FAKER.lorem().characters(BOARD_NAME_LIMIT + 1);
    }

    public String generateRandomColor() {
        if (LABEL_FIELDS.length == 0) {
            return "blue";
        }
        int randomIndex = RANDOM.nextInt(LABEL_FIELDS.length);
        return LABEL_FIELDS[randomIndex].getName();
    }

    public BoardDetails generateRandomBoard() {
        Preferences prefs = new Preferences();
        prefs.background = generateRandomColor();
        return new BoardDetails(generateRandomName(), FAKER.lorem().sentence(), prefs);
    }

}