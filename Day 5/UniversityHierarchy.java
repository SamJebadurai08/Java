
class Institution {

    Institution() {
        System.out.println("Institution created");
    }

    void close() {
        System.out.println("Institution cleaned up");
    }
}

class College extends Institution {

    College() {
        super();
        System.out.println("College created");
    }

    void close() {
        System.out.println("College cleaned up");
        super.close();
    }
}

class Department extends College {

    Department() {
        super();
        System.out.println("Department created");
    }

    void close() {
        System.out.println("Department cleaned up");
        super.close();
    }
}

public class UniversityHierarchy {

    public static void main(String[] args) {

        Department d = new Department();

        System.out.println("\nCleaning up:");

        d.close();
    }
}
