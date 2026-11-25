package cat.udl.demoEP;

import cat.udl.demoEP.exceptions.AlreadyDefinedException;
import cat.udl.demoEP.exceptions.NotDefinedException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DictionaryImpl implements Dictionary {

    private final Map<String, List<String>> dict;

    public DictionaryImpl() {
        this.dict = new HashMap<>();
    }

    @Override
    public void defineWord(String word, String definition) {
        List<String> defs;
        if (dict.containsKey(word)) {
            defs = dict.get(word);
            if (defs.contains(definition))
                throw new AlreadyDefinedException("Definició ja inclosa per la paraula " + word + " al diccionari!");
            defs.add(definition);
        } else {
            defs = new ArrayList<>();
            defs.add(definition);
            dict.put(word, defs);
        }
    }

    @Override
    public List<String> getDefinitions(String word) throws NotDefinedException {
        if (!dict.containsKey(word))
            throw new NotDefinedException("La paraula " + word + " no està inclosa al diccionari!");
        return new ArrayList<>(dict.get(word));
    }
}
