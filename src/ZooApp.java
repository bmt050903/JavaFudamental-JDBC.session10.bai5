import java.util.Scanner;


public class ZooApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Dog dog = new Dog("Buddy", 3, true);
        Cat cat = new Cat("Mimi", 2, true);
        Elephant elephant = new Elephant("Dumbo", 10, false);


        do {
            System.out.println("================== ZOO MANAGEMENT MENU ===============");
            System.out.println("1. Tao doi tuong va hien thi thong tin");
            System.out.println("2. Kiem tra Overriding: makeSound()");
            System.out.println("3. Kiem tra Overloading: eat()");
            System.out.println("4. Kiem tra da hinh runtime (Animal array)");
            System.out.println("5. Goi phuong thuc dac trung tung loai");
            System.out.println("0. Thoat");
            System.out.println("===============================");
            System.out.print("Chon chuc nang: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("--- THÔNG TIN CÁC ĐỘNG VẬT ---");
                    dog.showInfo();
                    cat.showInfo();
                    elephant.showInfo();
                    break;
                case 2:
                    System.out.println("--- OVERRIDING: makeSound() ---");
                    dog.makeSound();
                    cat.makeSound();
                    elephant.makeSound();
                    break;
                case 3:
                    System.out.println("--- OVERLOADING: eat() ---");
                    dog.eat();
                    dog.eat("meat");
                    cat.eat("fish");
                    elephant.eat();
                    break;
                case 4:
                    System.out.println("--- POLYMORPHISM RUNTIME ---");
                    Animal[] animals = {dog, cat, elephant};
                    for (int i = 0; i < animals.length; i++) {
                        animals[i].makeSound();
                    }
                    break;
                case 5:
                    System.out.println("--- PHUONG THUC RIENG CUA TUNG LOAI ---");
                    dog.fetchBall();
                    cat.climbTree();
                    elephant.sprayWater();
                    break;
                case 0:
                    System.out.println("Thoat");
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        }while (true);
    }
}
