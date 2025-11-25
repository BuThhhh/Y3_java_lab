package Abstrac;

public class main {
    public static void main(String[] args) {
        student stu = new student();
        stu.create();
        stu.read();

        teacher tec = new teacher();
        tec.update();
        tec.delete();
        tec.read();
    }
}
