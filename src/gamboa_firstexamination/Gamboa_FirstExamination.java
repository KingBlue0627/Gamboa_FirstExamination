
package gamboa_firstexamination;
import java.util.Scanner;
public class Gamboa_FirstExamination {
    Scanner scn = new Scanner(System.in);
    List head;
    
    public void add(String name, String add, int grade, String gender, float GWA){
        List newNode = new List(name, add, grade, gender, GWA);
        if (head == null){
            head = newNode;
            return;
        }
        List current = head;
        while (current.next != null){
            current = current.next;
        }
        current.next = newNode;
    }
    
    public String remove(String name){
        List temp = head,prev = null;
        String removed;
        if (head == null){
            System.out.println("No data to remove");
            return "error";
        }
        if (head.next == null&&head.name.equals(name)){
            removed = head.name;
            head = null;
            return removed;
        }
        while(temp!=null && !temp.name.equalsIgnoreCase(name)){
            prev = temp;
 
            if (temp.next==null){
                System.out.println("No student matched entered name");
                return "error";
            }
            temp = temp.next;
        }
        removed = temp.name;
        if(temp.next!=null){
            prev.next = temp.next;
        } else {
            prev.next = null;
        }
        return removed;
    }
    
    public void display(){
        if (head==null){
            System.out.println("No data");
            return;
        }
        List current = head;
        System.out.println();
        while(current!=null){
            System.out.println(getData(current));
            current = current.next;
        }
    }
    
    public String getData(List list){
        String data = "Name: " + list.name + "\n" +
               "Address: " + list.add + "\n" +
               "Grade Level: " + list.grade + "\n" +
               "Gender: " + list.gender + "\n" +
               "GWA: " + list.GWA + "\n" +
               "Remarks: " + list.remarks + "\n";
        return data;
    }
    
    public void gwaSorted(){
        boolean sorted;
        List end = null;
        if (head==null||head.next==null){
            if (head!=null&&head.next==null){
                display();
            } else {
                System.out.println("Not enough data");
            }
            return;
        }
        do{
            List current = head, prev = null;
            sorted = false;
            while (current.next != end){
                List next = current.next;
                if (current.GWA < next.GWA){
                    sorted = true;
                    if (prev == null){
                        head = next;
                    } else {
                        prev.next = next;
                    }
                current.next = next.next;
                next.next = current;
                prev = next;
                } else {
                prev = current;
                current = current.next;
                }
            }
            end = current;
        }while(sorted);
        display();
    }
    
    public void nameSorted(){
        boolean sorted;
        List end = null;
        if (head==null||head.next==null){
            if (head!=null&&head.next==null){
                display();
            } else {
                System.out.println("Not enough data");
            }
            return;
        }
        do{
            List current = head, prev = null;
            sorted = false;
            while (current.next != end){
                List next = current.next;
                if (letterValue(String.valueOf(current.name.charAt(0))) > letterValue(String.valueOf(next.name.charAt(0)))){
                    sorted = true;
                    if (prev == null){
                        head = next;
                    } else {
                        prev.next = next;
                    }
                    current.next = next.next;
                    next.next = current;
                    prev = next;
                } else {
                    prev = current;
                    current = current.next;
                }
            }
            end = current;
        }while(sorted);
        display();
    }
    
    public int letterValue(String letter){
        switch (letter){
            case "a":case "A": return 1;
            case "b":case "B": return 2;
            case "c":case "C": return 3;
            case "d":case "D": return 4;
            case "e":case "E": return 5;
            case "f":case "F": return 6;
            case "g":case "G": return 7;
            case "h":case "H": return 8;
            case "i":case "I": return 9;
            case "j":case "J": return 10;
            case "k":case "K": return 11;
            case "l":case "L": return 12;
            case "m":case "M": return 13;
            case "n":case "N": return 14;
            case "o":case "O": return 15;
            case "p":case "P": return 16;
            case "q":case "Q": return 17;
            case "r":case "R": return 18;
            case "s":case "S": return 19;
            case "t":case "T": return 20;
            case "u":case "U": return 21;
            case "v":case "V": return 22;
            case "w":case "W": return 23;
            case "x":case "X": return 24;
            case "y":case "Y": return 25;
            case "z":case "Z": return 26;
        }
        return 0;
    }
    
    public boolean addUI(){
        boolean loop = false;
        String name;
        String add;
        int grade = 0;
        String gender;
        float GWA = 0;
                
        System.out.print("Name: ");
        name = scn.nextLine();
        System.out.print("Address: ");
        add = scn.nextLine();
        System.out.print("Grade Level: ");
        do {
            try {
                grade = scn.nextInt();
                scn.nextLine();
                break;
            } catch (Exception e) {
                System.out.println("PLease input a number");
                System.out.print("Grade Level: ");
                scn.nextLine();
                loop = true;
            }
        } while(loop);
        System.out.print("Gender: ");
        String gen = scn.nextLine();
        if (gen.equalsIgnoreCase("M")||gen.equalsIgnoreCase("male")||gen.equalsIgnoreCase("man")||gen.equalsIgnoreCase("boy")){
            gender = "Male";
        } else if(gen.equalsIgnoreCase("F")||gen.equalsIgnoreCase("female")||gen.equalsIgnoreCase("woman")||gen.equalsIgnoreCase("girl")){
            gender = "Female";
        } else {
            gender = "Unspecified";
        }
        System.out.print("GWA: ");
        do {
            try {
                GWA = scn.nextFloat();
                scn.nextLine();
                while (GWA<0||GWA>100){
                    if (GWA<0){
                        System.out.println("GWA must be higher than 0");
                    } else if (GWA>100){
                        System.out.println("GWA must be less than 100");
                    }
                    System.out.print("GWA: ");
                    GWA = scn.nextFloat();
                    scn.nextLine();
                }
                break;
            } catch (Exception e) {
                System.out.println("Please input a number");
                System.out.print("GWA: ");
                scn.nextLine();
                loop = true;
            }
        } while(loop);
        System.out.println();
        
        add(name, add, grade, gender, GWA);
        return false;
    }
    
    public void removeUI(){
        String name;
        System.out.print("Enter name of student to be removed: ");
        name = scn.nextLine();
        String student = remove(name);
        if (!student.equalsIgnoreCase("error")){
            System.out.println("Successfully removed " + student);
        }
    }
        
    public boolean UI(){
        int choice;
        System.out.print("""
                         [1]Add Student
                         [2]Remove Student
                         [3]Display
                         [0]Exit
                         Choice:  """);
        try {
            choice = scn.nextInt();
            scn.nextLine();
        } catch (Exception e) {
            System.out.println("Invalid Input");
            scn.nextLine();
            return true;
        }
        switch(choice){
            case 1:
                boolean loop = true;
                while(loop){
                    loop = addUI();
                }
                return true;
            case 2:
                removeUI();
                return true;
            case 3:
                if (head==null){
                    System.out.println("No data");
                    return true;
                }
                System.out.println();
                System.out.print("""
                                 [1]Show all students
                                 [2]Sort by GWA
                                 [3]Sort by Name (First Letter)
                                 [0]Exit
                                 Choice:  """);
                int choose = scn.nextInt();
                scn.nextLine();
                switch(choose){
                    case 1:
                        display();
                        return true;
                    case 2:
                        gwaSorted();
                        return true;
                    case 3:
                        nameSorted();
                        return true;
                    default:
                        display();
                        return true;
                }
            default:
                return false;
        }
    }
    
    public static void main(String[] args) {
        Gamboa_FirstExamination run = new Gamboa_FirstExamination();
        boolean loop = true;
        while(loop){
            loop = run.UI();
        }
    }
}
