class University {
    String name;
    String address;

    public University(String name, String address) {
        this.name = name;
        this.address = address;
    }
    
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
    }
}

class Student extends University {
    String major;

    public Student(String name, String address, String major) {
        super(name, address);
        this.major = major;
    }

    public void displayStudentInfo() {
        displayInfo();
        System.out.println("Major: " + major);
    }
}