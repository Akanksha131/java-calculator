class school{
    private String name;
    private int age;
    private char grade;
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public char getGrade() {
        return grade;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public void setGrade(char grade) {
        this.grade = grade;
    }
    public school(){
         name="Akanksha";
        age=26;
        grade='A';
    }

}

class student{
    public static void main(String args[])
    {
       school sch=new school();
       System.out.println(sch.getName());
       System.out.println(sch.getGrade());
       System.out.println(sch.getAge());
       sch.setName("Arun");
       sch.setAge(27);
       sch.setGrade('B');
      System.out.println(sch.getName());
       System.out.println(sch.getAge());
       System.out.println(sch.getGrade());

    }
}