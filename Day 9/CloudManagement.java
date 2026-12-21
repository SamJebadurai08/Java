public class CloudManagement {
    
}
abstract class File {

    double size;

    static final double MAX_SIZE = 1000;

    File(double size) {
        this.size = size;
    }

    static boolean validate(double size) {
        return size > 0 && size <= MAX_SIZE;
    }

    abstract double calculateCost();

    void display() {
        System.out.println("File Size: " + size + " MB");
        System.out.println("Storage Cost: " + calculateCost());
    }
}

class ImageFile extends File {

    ImageFile(double size) {
        super(size);
    }

    double calculateCost() {
        return size * 2;
    }
}

class VideoFile extends File {

    VideoFile(double size) {
        super(size);
    }

    double calculateCost() {
        return size * 5;
    }
}

class DocumentFile extends File {

    DocumentFile(double size) {
        super(size);
    }

    double calculateCost() {
        return size * 1;
    }
}

class CloudManagementApp {
    public static void main(String[] args) {

        File[] files = {
            new ImageFile(100),
            new VideoFile(200),
            new DocumentFile(50)
        };

        for (File f : files) {

            if (File.validate(f.size)) {
                f.display();
            } else {
                System.out.println("Invalid file size");
            }

            System.out.println();
        }
    }
}