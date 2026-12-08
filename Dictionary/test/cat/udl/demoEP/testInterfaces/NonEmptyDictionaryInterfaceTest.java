package cat.udl.demoEP.testInterfaces;

import cat.udl.demoEP.Dictionary;
import cat.udl.demoEP.DictionaryImpl;
import cat.udl.demoEP.exceptions.AlreadyDefinedException;
import cat.udl.demoEP.exceptions.NotDefinedException;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public interface NonEmptyDictionaryInterfaceTest extends DictionaryInterfaceTest {

    String getExistingWord();
    List<String> getExistingDefinitions(String word);

    @Test
    default void getDefinitions_wordAlreadyDefined_returnsDefinitions() throws NotDefinedException {
        Dictionary dict = getDictionary();
        String existingWord = getExistingWord();
        assertEquals(getExistingDefinitions(existingWord),dict.getDefinitions(existingWord));
    }

    @Test
    default void defineWord_definitionAlreadyExists_throwsAlreadyDefinedException() {
        Dictionary dict = getDictionary();
        String existingWord = getExistingWord();
        String existingDefinition = getExistingDefinitions(existingWord).get(0);
        assertThrows(AlreadyDefinedException.class, () -> dict.defineWord(existingWord, existingDefinition));
    }

    @Test
    default void defineWord_newDefinitionAddedToExistingWord_newDefinitionStored() throws NotDefinedException {
        Dictionary dict = getDictionary();
        String existingWord = getExistingWord();
        List<String> al = new ArrayList<>(getExistingDefinitions(existingWord));
        dict.defineWord(existingWord, "new definition");
        al.add("new definition");
        assertEquals(al, dict.getDefinitions(existingWord));
    }

    @Test
    default void defineWord_newWordDefined_alreadyDefinedWordHasSameDefinitions() throws NotDefinedException {
        Dictionary dict = getDictionary();
        String existingWord = getExistingWord();
        String nonExistingWord = getNonExistingWord();
        dict.defineWord(nonExistingWord, "new definition");
        assertEquals(getExistingDefinitions(existingWord), dict.getDefinitions(existingWord));
    }



//    @Test
//    default void getDefinitions_wordNotDefined_throwNotDefinedException () throws NotDefinedException {
//        Dictionary dict = getDictionary();
//        assertThrows(NotDefinedException.class, () -> dict.getDefinitions(getNonExistingWord()));
//    }

}
