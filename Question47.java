public class Question47 {
    public static void main(String[] args) {
        Student student = new Student();
        student.setName("Meshal");
        student.setAge(19);
        System.out.println("Name: " + student.getName());
        System.out.println("Age: " + student.getAge());

        student.setAge(-5);
        System.out.println("Age after invalid update: " + student.getAge());
    }
}

class Student {
    private String name;
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) {
            System.out.println("Invalid age. Age cannot be below 0.");
        } else {
            this.age = age;
        }
    }
}
