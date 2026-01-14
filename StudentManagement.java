import java.io.*;
import java.util.*;

public class StudentManagement{
    static Scanner sc = new Scanner(System.in);
    static String currentFile = null;

    static void menu(){
        System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
        System.out.println("Active File: "+(currentFile == null? "None":currentFile));
        System.out.println("1. Create new CSV file");
        System.out.println("2. Add student");
        System.out.println("3. Update student");
        System.out.println("4. Search student by roll");
        System.out.println("5. Delete particular student");
        System.out.println("6. View all students");
        System.out.println("7. Delete entire file");
        System.out.println("8. Switch file");
        System.out.println("9. Exit");
        System.out.print("Enter choice: ");
    }

    static void createFile() {
        try {
            System.out.println("Enter the file name: ");
            String fileName = sc.next();
            currentFile = fileName+ ".csv";
            File file = new File(currentFile);
            if(file.createNewFile()){
                try(BufferedWriter bw = new BufferedWriter(new FileWriter(file))){
                    bw.write("roll,name,class,marks");
                    bw.newLine();
                }
                System.out.println("File created: "+currentFile);
            }else{
                currentFile = file.getName();
                System.out.println("File already exists. Switched to: "+currentFile);
            }
        } catch (Exception e) {
            System.out.println("Error creating file: "+e.getMessage());
        }
    }

    static void switchFile(){
        File dir = new File(".");
        File[] files = dir.listFiles((d,name)->name.endsWith(".csv"));

        if(files == null || files.length == 0){
            System.out.println("No CSV files found");
            return;
        }

        System.out.println("Available CSV files");
        for(int i=0;i<files.length;i++){
            System.out.println((i+1)+"."+files[i].getName());
        }

        System.out.println("Choose file number: ");
        int choice= sc.nextInt();

        if(choice<1 || choice>files.length){
            System.out.println("Invalid Selection");
            return;
        }

        currentFile = files[choice-1].getName();
        System.out.println("Switched to file: "+currentFile);
    }

    static List<Student> loadData() throws IOException {
        List<Student> list = new ArrayList<>();
        BufferedReader br = new BufferedReader (new FileReader(currentFile));
        String line;
        br.readLine();

        while((line = br.readLine()) != null){
            String[] data= line.split(",");
            list.add(new Student(
                Integer.parseInt(data[0]),
                data[1],
                data[2],
                Float.parseFloat(data[3])
            ));
        }
        br.close();
        return list;
    }

    static void saveData(List<Student> list) throws IOException{
        BufferedWriter bw = new BufferedWriter(new FileWriter(currentFile));
        bw.write("roll,name,class,marks");
        bw.newLine();

        for(Student s : list){
            bw.write(s.toString());
            bw.newLine();
        }
        bw.close();
    }

    static void addStudent() throws IOException{
        List<Student> list = loadData();
        
        System.out.println("Roll: ");
        int roll = sc.nextInt();
        sc.nextLine();

        for(Student s : list){
            if(s.roll == roll){
                System.out.println("Roll number is already exists");
                return;
            }
        }

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Class: ");
        String cls = sc.nextLine();

        System.out.print("Marks: ");
        float marks = sc.nextFloat();

        if(name.isEmpty() || cls.isEmpty()){
            System.out.println("Fields cannot be empty");
            return;
        }

        list.add(new Student(roll,name,cls,marks));
        saveData(list);
        System.out.println("Student added sucessfully.");
    }

    static void updateStudent() throws IOException{
        List<Student> list = loadData();
        System.out.print("Enter roll to update: ");
        int roll = sc.nextInt();
        sc.nextLine();

        for(Student s : list){
            if(s.roll == roll){
                System.out.print("New Name: ");
                s.name = sc.nextLine();

                System.out.print("New Class: ");
                s.sClass = sc.nextLine();

                System.out.print("New Marks: ");
                s.marks = sc.nextFloat();

                saveData(list);
                System.out.println("Student updated.");
                return;
            }
        }
        System.out.println("Student not found");
    }

    static void deleteStudent() throws IOException{
        List<Student> list = loadData();
        System.out.println("Enter roll to delete: ");
        int roll = sc.nextInt();

        list.removeIf(s -> s.roll == roll);
        saveData(list);
        System.out.println("Student deleted (if existed).");
    }

    static void viewAll() throws IOException{
        List<Student> list = loadData();
        for(Student s : list){
            System.out.println(s);
        }
    }

    static void searchStudent() throws IOException{
        List<Student> list = loadData();
        System.out.println("Enter roll to search: ");
        int roll = sc.nextInt();

        for(Student s : list){
            if(s.roll == roll){
                System.out.println("Found: "+s);
                return;
            }
        }
        System.out.println("Student not found.");
    }

    static void deleteFile(){
        File dir = new File(".");
        File[] files = dir.listFiles((d,name)-> name.endsWith(".csv"));

        if(files == null || files.length ==0){
            System.out.println("No CSV file found");
            return;
        }

        System.out.println("Available CSV files");
        for(int i=0;i<files.length;i++){
            System.out.println((i+1)+"."+files[i].getName());
        }

        System.out.print("Choose file number to delete: ");
        int choice = sc.nextInt();

        if (choice < 1 || choice > files.length) {
            System.out.println("Invalid selection.");
            return;
        }

        File selectedFile = files[choice-1];

        selectedFile.delete();
        if(selectedFile.getName().equals(currentFile)){
            currentFile = null;
        }
        System.out.println("File deleted successfully");
    }

    public static void main(String[] args) throws Exception{
        while(true){
            menu();
            int choice = sc.nextInt();

            if(choice == 9) break;
            if (currentFile == null && choice != 1 && choice != 8 && choice !=7){
                System.out.println("Creat or select a file");
                continue;
            }

            switch(choice){
                case 1 -> createFile();
                case 2 -> addStudent();
                case 3 -> updateStudent();
                case 4 -> searchStudent();
                case 5 -> deleteStudent();
                case 6 -> viewAll();
                case 7 -> deleteFile();
                case 8 -> switchFile();
                default -> System.out.println("Invalid choice");
            }
        }
    }
}