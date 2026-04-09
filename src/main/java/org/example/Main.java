import org.example.Trie;

public class Main {
    public static void main(String[] args) {

        Trie trie = new Trie();

        trie.insert("casa");
        trie.insert("casa");
        trie.insert("carro");
        trie.insert("carne");
        trie.insert("camino");
        trie.insert("carro");

        // SEARCH
        System.out.println(trie.search("carro")); // true
        System.out.println(trie.search("carta")); // false

        // PREFIX
        System.out.println(trie.startsWith("car")); // true

        // AUTOCOMPLETE
        System.out.println(trie.autocomplete("ca"));

        // TOP K
        System.out.println(trie.autocomplete("ca", 2));
        System.out.println(trie.autocomplete("car", 2));
        System.out.println(trie.autocomplete("c", 3));
        System.out.println(trie.autocomplete("c", 5));
    }
}