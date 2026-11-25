package cat.udl.demoEP;

import cat.udl.demoEP.exceptions.NotDefinedException;

import java.util.List;

public interface Dictionary {
    void defineWord(String word, String definition);
    List<String> getDefinitions(String word) throws NotDefinedException;
}
