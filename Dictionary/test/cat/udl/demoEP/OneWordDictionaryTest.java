package cat.udl.demoEP;

import cat.udl.demoEP.exceptions.NotDefinedException;
import cat.udl.demoEP.testInterfaces.DictionaryInterfaceTest;
import cat.udl.demoEP.testInterfaces.NonEmptyDictionaryInterfaceTest;
import org.junit.jupiter.api.BeforeEach;

import java.util.List;

public class OneWordDictionaryTest implements NonEmptyDictionaryInterfaceTest {

    private Dictionary dict;

    @BeforeEach
    public void setUp() {
        dict = new DictionaryImpl();
        dict.defineWord("oneWord", "oneWord definition");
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
        return "oneWord";
    }

    @Override
    public List<String> getExistingDefinitions(String word) {
        return List.of("oneWord definition");
    }
}
