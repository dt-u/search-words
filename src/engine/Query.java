package engine;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Query {
    private List<Word> keywords;

    public Query(String searchPhrase) {
        if(searchPhrase !=null&& !searchPhrase.trim().isEmpty()) {
            this.keywords = extractKeywords(searchPhrase);
        } else {
            this.keywords= new ArrayList<>();
        }

    }
   private List<Word> extractKeywords(String searchPhrase){
        List<Word>  keyList = new ArrayList<>();
        if(searchPhrase !=null){
            for(String word : searchPhrase.split("\\s+")){
                if(!word.isEmpty()){
                    keyList.add( Word.createWord(word.trim()));
                }
            }
        }
        return keyList;
    }


    public List<Word> getKeywords() {

        return keywords;
    }

  public List<Match> matchAgainst(Doc d) {
        List<Match> matches = new ArrayList<>();
        List<Word> bodyWords = d.getBody(); // Assume this returns a List<Word>

        if(bodyWords !=null) {
            for (Word keyword : keywords) {
                int position = bodyWords.indexOf(keyword);
                if (position != -1) {
                    matches.add(new Match(d,keyword,1, position));
                }
            }
            matches.sort(Comparator.comparingInt(Match::getFirstIndex));
        }
        return matches;
    }

  }

