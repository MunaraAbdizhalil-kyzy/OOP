public class Person {
    String fio;
    int age;
    String nation;
    String gender;
    String profession;
    boolean holostoi;

    public String run(){
        return this.fio + "может бегать";
    }
    public String speak(){
        return this.fio + "может говорить";
    }
    public int birthDate(){
        return 2026 - this.age;
    }
}
