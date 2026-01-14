public class Student{
    int roll;
    String name;
    String sClass;
    float marks;

    public Student(int roll, String name, String sClass, float marks){
        this.roll=roll;
        this.name=name;
        this.sClass=sClass;
        this.marks=marks;
    }

    @Override
    public String toString(){
        return roll+","+name+","+sClass+","+marks;
    }
}