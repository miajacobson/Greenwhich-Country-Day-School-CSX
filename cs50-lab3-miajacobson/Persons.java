// Skeleton classes for UML diagramming assignment.

// ==============================================
 import java.util.ArrayList;
 import java.util.List;

 public class Course {
    private String name;
    private Professor teacher;
    private final List<Student> students;

    public Course(String name, Professor teacher) {
      this.name = name;
      this.students = new ArrayList<>();
      this.teacher = teacher;
    }

    public void addStudent(Student student) {
      this.students.add(student);
    }

    public void removeStudent(Student student) {
      this.students.remove(student);
    }
}
// ==============================================
public class Person {
    private final String name;
    private final int ID;

    public Person(String name, int ID) {
      this.name = name;
      this.ID = ID;
    }
}

// ==============================================
 import java.util.ArrayList;
 import java.util.List;

public class Professor extends Person {
    private String title;
    private final List<Student> adviseeList;
    
    public Professor(String name, int ID, String title) {
        super(name, ID);
        this.title = title;
        this.adviseeList = new ArrayList<>();
    }

    public void addStudent(Student student) {
        this.adviseeList.add(student);
    }

    public void removeStudent(Student student) {
        this.adviseeList.remove(student);
    }
}

// ==============================================
public class Student extends Person {
    private final Degree degree;

    public Student(String name, int ID, Degree degree) {
      super(name, ID);
      this.degree = degree;
    }
}

// ==============================================
public class UGStudent extends Student {
    private final int classYear;

    public UGStudent(String name, int ID, int classYear) {
      super(name, ID, Degree.BACHELOR);
      this.classYear = classYear;
    }
}

// ==============================================
public class GStudent extends Student {
    private Professor advisor;

    public GStudent(String name, int ID, Degree degree) {
      super(name, ID, degree);
      advisor = null;
    }
    public void setAdvisor(Professor advisor) {
      this.advisor = advisor;
    }
}

// ==============================================
public enum Degree {
    BACHELOR,
    MASTER,
    DOCTORATE
}
