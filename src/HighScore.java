import java.io.*;
import java.util.*;

public class HighScore {

    static String FILE = "highscore.txt";

    public static ArrayList<Integer> loadScores(){
        ArrayList<Integer> scores = new ArrayList<>();
        try{
            File file = new File(FILE);
            if(!file.exists()) file.createNewFile();

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while((line = br.readLine()) != null){
                scores.add(Integer.parseInt(line));
            }
            br.close();
        }catch(Exception e){}
        return scores;
    }

    public static void saveScore(int newScore){
        ArrayList<Integer> scores = loadScores();
        scores.add(newScore);

        Collections.sort(scores, Collections.reverseOrder());

        if(scores.size() > 5){
            scores = new ArrayList<>(scores.subList(0,5));
        }

        try{
            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE));
            for(int s : scores){
                bw.write(s + "");
                bw.newLine();
            }
            bw.close();
        }catch(Exception e){}
    }
}