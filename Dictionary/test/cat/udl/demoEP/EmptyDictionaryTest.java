package cat.udl.demoEP;

import cat.udl.demoEP.testInterfaces.DictionaryInterfaceTest;
import cat.udl.demoEP.testInterfaces.EmptyDictionaryInterfaceTest;
import org.junit.jupiter.api.BeforeEach;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmptyDictionaryTest implements EmptyDictionaryInterfaceTest {

    private Dictionary dict;

    @BeforeEach
    public void setUp() {
        dict = new DictionaryImpl();
    }

    @Override
    public Dictionary getDictionary() {
        return dict;
    }

    @Override
    public String getNonExistingWord() {
        return "nonExistingWord";
    }
}
