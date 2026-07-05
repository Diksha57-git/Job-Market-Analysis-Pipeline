package JavaBackend;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvValidationException;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FilePipeline {

    public void ProcessPipeline(String inputPath, String outputPath)
            throws IOException, CsvValidationException {

        DataValidator validator = new DataValidator();

        try (
                CSVReader reader = new CSVReader(new FileReader(inputPath));
                CSVWriter writer = new CSVWriter(new FileWriter(outputPath))
        ) {

            // Skip original header
            reader.readNext();

            // Write new header
            writer.writeNext(new String[]{
                    "Job Title",
                    "Company",
                    "Salary",
                    "Location"
            });

            String[] columns;

            while ((columns = reader.readNext()) != null) {

                if (columns.length < 6)
                    continue;

                String Title = validator.CleanText(columns[0]);
                String Company = validator.CleanText(columns[4]);
                Double Salary = validator.CleanSalary(columns[1]);
                String Location = validator.CleanText(columns[5]);

                if (Title.isEmpty() || Company.isEmpty() || Location.isEmpty())
                    continue;

                Job cleanJob = new Job(Title, Company, Salary, Location);

                writer.writeNext(new String[]{
                        cleanJob.getTitle(),
                        cleanJob.getCompany(),
                        String.valueOf(cleanJob.getSalary()),
                        cleanJob.getLocation()
                });
            }
        }
    }
}
