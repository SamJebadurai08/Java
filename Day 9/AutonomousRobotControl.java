public class AutonomousRobotControl {
    
}
abstract class RobotModule {

    final int moduleId;

    RobotModule(int id) {
        moduleId = id;
    }

    void initialize() {
        System.out.println("Module initialized");
    }

    abstract void execute();

    void display() {
        System.out.println("Module ID: " + moduleId);
    }
}

class Navigation extends RobotModule {

    Navigation(int id) {
        super(id);
    }

    void execute() {
        System.out.println("Robot is navigating");
    }
}

class ObjectDetection extends RobotModule {

    ObjectDetection(int id) {
        super(id);
    }

    void execute() {
        System.out.println("Detecting objects");
    }
}

class ObstacleAvoidance extends RobotModule {

    ObstacleAvoidance(int id) {
        super(id);
    }

    void execute() {
        System.out.println("Avoiding obstacles");
    }
}

class AutonomousRobotControlApp {
    public static void main(String[] args) {

        RobotModule[] modules = {
            new Navigation(101),
            new ObjectDetection(102),
            new ObstacleAvoidance(103)
        };

        for (RobotModule r : modules) {

            r.display();
            r.initialize();
            r.execute();

            System.out.println();
        }
    }
}