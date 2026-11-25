package cat.udl.demoEP.testInterfaces;

import cat.udl.demoEP.Dictionary;
import cat.udl.demoEP.exceptions.AlreadyDefinedException;
import cat.udl.demoEP.exceptions.NotDefinedException;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public interface DictionaryInterfaceTest {

    Dictionary getDictionary();
    String getNonExistingWord();

    @Test
    default void getDefinitions_wordNotDefined_throwNotDefinedException () throws NotDefinedException {
        Dictionary dict = getDictionary();
        assertThrows(NotDefinedException.class, () -> dict.getDefinitions(getNonExistingWord()));
    }

    @Test
    default void defineWord_newWordWithDefinition_getDefinitionsSizeOne () throws NotDefinedException {
        Dictionary dict = getDictionary();
        String newWord = getNonExistingWord();
        dict.defineWord(newWord, "Definició genèrica");
        assertEquals(List.of("Definició genèrica"), dict.getDefinitions(newWord));
    }

    @Test
    default void defineWord_newWordWithTwoDefinitions_getDefinitionsSizeTwo () throws NotDefinedException {
        Dictionary dict = getDictionary();
        String newWord = getNonExistingWord();
        dict.defineWord(newWord, "Definició genèrica 1");
        dict.defineWord(newWord, "Definició genèrica 2");
        assertEquals(List.of("Definició genèrica 1", "Definició genèrica 2"), dict.getDefinitions(newWord));
    }

    @Test
    default void defineWord_newWordWithDefinitionAddSameDefinition_throwAlreadyDefinedException() {
        Dictionary dict = getDictionary();
        String newWord = getNonExistingWord();
        dict.defineWord(newWord, "Definició genèrica");
        assertThrows(AlreadyDefinedException.class, () -> dict.defineWord(newWord, "Definició genèrica"));
    }

}
