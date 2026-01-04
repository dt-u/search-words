package engine;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Engine {
    private List<Doc> documents ;
    public Engine(){
        this.documents=new ArrayList<>();
    }

    public int loadDocs(String dirname) {
        File folder = new File(dirname);
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".txt"));
        if (files == null) {
            return 0;
        }

        for (File file : files) {
            if (file.isFile()) {
                try {
                    String content = new String(Files.readAllBytes(file.toPath()));
                    documents.add(new Doc(content)); // Corrected to pass only content to Doc constructor
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return documents.size();
    }

    public Doc[] getDocs() {
        return documents.toArray(new Doc[0]);
    }
//
   public List<Result> search(Query q) {
        List<Result> results = new ArrayList<>();
        for (Doc doc : documents) {
            List<Match> matches = q.matchAgainst(doc);
            if (!matches.isEmpty() ) {
                results.add(new Result(doc, matches));
            }
        }
        results.sort((r1, r2) -> Integer.compare(r2.getTotalFrequency(), r1.getTotalFrequency()));
        return results;
    }



    //
public String htmlResult(List<Result> results) {
    return results.stream()
            .map(Result::htmlHighlight)
            .collect(Collectors.joining("\n"));
}


}

