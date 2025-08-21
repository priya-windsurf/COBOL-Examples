import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MergeSortProcessor {
    
    private static final FixedWidthFileReader fileReader = new FixedWidthFileReader();
    private static final FixedWidthFileWriter fileWriter = new FixedWidthFileWriter();
    
    public static void main(String[] args) {
        try {
            createTestData();
            mergeAndDisplayFiles();
            sortAndDisplayFile();
            System.out.println("Done.");
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void createTestData() throws IOException {
        System.out.println("Creating test data files...");
        
        List<CustomerRecord> eastRecords = new ArrayList<>();
        eastRecords.add(new CustomerRecord(1, "last-1", "first-1", 5423, "comment-1"));
        eastRecords.add(new CustomerRecord(5, "last-5", "first-5", 12323, "comment-5"));
        eastRecords.add(new CustomerRecord(10, "last-10", "first-10", 653, "comment-10"));
        eastRecords.add(new CustomerRecord(50, "last-50", "first-50", 5050, "comment-50"));
        eastRecords.add(new CustomerRecord(25, "last-25", "first-25", 7725, "comment-25"));
        eastRecords.add(new CustomerRecord(75, "last-75", "first-75", 1175, "comment-75"));
        
        try {
            fileWriter.writeRecords("test-file-1.txt", eastRecords);
        } catch (IOException e) {
            System.err.println("Failed to open file for output: " + e.getMessage());
            throw e;
        }
        
        List<CustomerRecord> westRecords = new ArrayList<>();
        westRecords.add(new CustomerRecord(999, "last-999", "first-999", 1610, "comment-99"));
        westRecords.add(new CustomerRecord(3, "last-03", "first-03", 3331, "comment-03"));
        westRecords.add(new CustomerRecord(30, "last-30", "first-30", 8765, "comment-30"));
        westRecords.add(new CustomerRecord(85, "last-85", "first-85", 4567, "comment-85"));
        westRecords.add(new CustomerRecord(24, "last-24", "first-24", 247, "comment-24"));
        
        try {
            fileWriter.writeRecords("test-file-2.txt", westRecords);
        } catch (IOException e) {
            System.err.println("Failed to open file for output: " + e.getMessage());
            throw e;
        }
    }
    
    private static void mergeAndDisplayFiles() throws IOException {
        System.out.println("Merging and sorting files...");
        
        List<CustomerRecord> file1Records;
        List<CustomerRecord> file2Records;
        
        try {
            file1Records = fileReader.readRecords("test-file-1.txt");
            file2Records = fileReader.readRecords("test-file-2.txt");
        } catch (IOException e) {
            System.err.println("Error opening input files: " + e.getMessage());
            throw e;
        }
        
        List<CustomerRecord> mergedRecords = new ArrayList<>();
        mergedRecords.addAll(file1Records);
        mergedRecords.addAll(file2Records);
        
        mergedRecords.sort(Comparator.comparingInt(CustomerRecord::getCustomerId));
        
        try {
            fileWriter.writeRecords("merge-output.txt", mergedRecords);
        } catch (IOException e) {
            System.err.println("Error opening merged output file: " + e.getMessage());
            throw e;
        }
        
        for (CustomerRecord record : mergedRecords) {
            System.out.println(record);
        }
    }
    
    private static void sortAndDisplayFile() throws IOException {
        System.out.println("Sorting merged file on descending contract id....");
        
        List<CustomerRecord> mergedRecords;
        
        try {
            mergedRecords = fileReader.readRecords("merge-output.txt");
        } catch (IOException e) {
            System.err.println("Error opening merged file: " + e.getMessage());
            throw e;
        }
        
        mergedRecords.sort(Comparator.comparingInt(CustomerRecord::getContractId).reversed());
        
        try {
            fileWriter.writeRecords("sorted-contract-id.txt", mergedRecords);
        } catch (IOException e) {
            System.err.println("Error opening sorted output file: " + e.getMessage());
            throw e;
        }
        
        for (CustomerRecord record : mergedRecords) {
            System.out.println(record);
        }
    }
}
