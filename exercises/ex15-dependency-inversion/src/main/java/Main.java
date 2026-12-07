public class Main {
    public static void main(String[] args) {
        Manager m = new Manager();
        m.setWorker(new SuperWorker());
        System.out.println(m.manage());
    }
}
