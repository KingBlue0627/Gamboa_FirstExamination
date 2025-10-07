
package gamboa_firstexamination;

public class List {
    List next;
    String name;
    String add;
    int grade;
    String gender;
    float GWA;
    String remarks;
    public List(String name, String add,int grade, String gender, float GWA){
        this.next = null;
        this.name = name;
        this.add = add;
        this.grade = grade;
        this.gender = gender;
        this.GWA = GWA;
        if (GWA>=75){
            this.remarks = "PASSED";
        } else {
            this.remarks = "FAILED";
        }
    }
}
