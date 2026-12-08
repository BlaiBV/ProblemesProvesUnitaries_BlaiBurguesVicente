package cat.udl.demoEP;

import cat.udl.demoEP.testInterfaces.NonEmptyDictionaryInterfaceTest;
import org.junit.jupiter.api.BeforeEach;

import java.util.List;
import java.util.Objects;

public class PlentyDictionaryTest implements NonEmptyDictionaryInterfaceTest {

    private Dictionary dict;

    @BeforeEach
    public void setUp() {
        dict = new DictionaryImpl();
        dict.defineWord("firstWord", "firstWord definition");
        dict.defineWord("firstWord", "firstWord definition 2");
        dict.defineWord("secondWord", "secondWord definition");
        dict.defineWord("thirdWord", "thirdWord definition");
    }

    @Override
    public Dictionary getDictionary() {
        return dict;
    }

    @Override
    public String getNonExistingWord() {
        return "nonExistingWord";
    }

    @Override
    public String getExistingWord() {
        return "firstWord";
    }

    @Override
    public List<String> getExistingDefinitions(String word) {
        if (Objects.equals(word, "firstWord")) {
            return List.of("firstWord definition", "firstWord definition 2");
        } else if (Objects.equals(word, "secondWord")) {
            return List.of("secondWord definition");
        } else if (Objects.equals(word, "thirdWord")) {
            return List.of("thirdWord definition");
        }
        return null;
    }
}
