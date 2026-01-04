package engine;
import java.util.ArrayList;
import java.util.List;

public class Doc {
    private List<Word> title;
    private List<Word> body;
    private int expectedLength;

    //Create Constructor that takes the conntent of the document
    public Doc(String content) {
        if (content == null || content.trim().isEmpty() || content.split("\n").length < 2) {
            throw new IllegalArgumentException("Content must have at least two lines.");
        }
        String[] lineText = content.split("\n", 2);
        this.title = parseLine(lineText[0]);
        this.body = parseLine(lineText[1]);
        this.expectedLength = 1;

        // Check for unexpected empty lists
        if (title.isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        if (body.isEmpty()) {
            throw new IllegalArgumentException("Body cannot be empty.");
        }
    }

    // Method
    private List<Word> parseLine(String line) {
        List<Word> words = new ArrayList<>();
        for (String wordText : line.split("\\s+ ")) {
            if (!wordText.trim().isEmpty()) {          // Check for non-empty words
                Word word = Word.createWord(wordText);
                if (word != null) {
                    words.add(word);
                }
            }
        }
        return words;
    }

    public List<Word> getTitle() {
        return title;
    }

    public List<Word> getBody() {
        return body;
    }

    // Equals method to check two Doc
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;

        if (o == null || getClass() != o.getClass()) return false;

        Doc doc = (Doc) o;
        return title.equals(doc.title) && body.equals(doc.body);
    }
}