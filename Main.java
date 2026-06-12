public class Main {
    public static void main(String[] args) {
        // Inheritance
        Student myStudent = new Student("Ihsan", "Bandung", "Computer Science");
        myStudent.displayStudentInfo();

        // Polymorphism
        // Overloading
        HitungKeliling keliling = new HitungKeliling();

        System.out.println("Keliling bangun datar 3 sisi: " + keliling.hitung(2, 3, 4));
        System.out.println("Keliling bangun datar 4 sisi: " + keliling.hitung(2, 3, 4, 5));
        
        // Overriding
        Pahlawan pahlawan1 = new Spiderman();
        Pahlawan pahlawan2 = new Superman();

        pahlawan1.menyerang();
        pahlawan2.menyerang();
    }
}