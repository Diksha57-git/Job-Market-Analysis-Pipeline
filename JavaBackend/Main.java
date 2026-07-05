package JavaBackend;
import java.io.IOException;
import com.opencsv.exceptions.CsvValidationException;

public class Main {
    public static void main(String args[])throws IOException, CsvValidationException{
        String inputPath = "data/raw_data.csv";
        String outputPath = "data/cleaned_jobs.csv";

        FilePipeline pipeline = new FilePipeline();

        System.out.println("[INFO] Data Pipeline Starting...");
        System.out.println("[INFO] Reading from: " + inputPath);

        try{
            pipeline.ProcessPipeline(inputPath,outputPath);
            System.out.println("[SUCCESS] Processing complete!");
            System.out.println("[INFO] Clean data saved to: " + outputPath);
        }
        catch (IOException e) {
            System.out.println("[ERROR] A file handling error occurred!");
            e.printStackTrace();
        }
    }
    
}
