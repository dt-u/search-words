package engine;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Result implements Comparable<Result>  {
    private Doc doc;
    private List<Match> matches;

    public Result(Doc d, List<Match> matches) {
        this.doc = d;
        this.matches = matches;

    }
    //
    public List<Match> getMatches() {
        return matches;
    }
//
public int getTotalFrequency() {
    return matches.size();
}


    public double getAverageFirstIndex() {
        if (matches ==null || matches.isEmpty()) {
            return 0.0;
        }
        double totalIndex = 0;
        for (Match match : matches) {
            totalIndex += match.getFirstIndex();
        }
        return totalIndex / matches.size();
    }


   public String htmlHighlight() {
        String title = doc.getTitle().toString();
        String body = doc.getBody().toString();

        // Using a list to store matches and highlight them sequentially
        for (Match match : matches) {
            Word word = match.getWord();
            String wordPattern = "\\b" + word + "\\b"; // Use word boundaries

            // Highlight matched words in the title
            title = title.replaceAll("(?i)" + wordPattern, "<u>$0</u>");

            // Highlight matched words in the body
            body = body.replaceAll("(?i)" + wordPattern, "<b>$0</b>");
        }

        // Return the final formatted HTML
        return "<h1>" + title + "</h1><p>" + body + "</p>";
    }




    public Doc getDoc() {
        return doc;
    }

    @Override
    public int compareTo(Result o) {
        // Compare by match count, total frequency, and average first index
        if (this.getMatches().size() != o.getMatches().size()) {
            return Integer.compare(o.getMatches().size(), this.getMatches().size()); // Descending order
        }
        if (this.getTotalFrequency() != o.getTotalFrequency()) {
            return Integer.compare(o.getTotalFrequency(), this.getTotalFrequency()); // Descending order
        }
        return Double.compare(this.getAverageFirstIndex(), o.getAverageFirstIndex()); // Ascending order
    }
    @Override
    public String toString() {
        return "Result{" +
                "document=" + doc +
                ", matches=" + matches +
                '}';
    }

}

