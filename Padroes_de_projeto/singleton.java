public class singleton {
    private static singleton uniqueInstance;

    private singleton() {
        System.out.println("Instância Singleton criada!");
    }

    public static synchronized singleton getInstance() {
        if (uniqueInstance == null) {
            uniqueInstance = new singleton();
        }
        return uniqueInstance;
    }

    public void showMessage() {
        System.out.println("Olá! Eu sou o único Singleton!");
    }

    public static void main(String[] args) {
        singleton s1 = singleton.getInstance();
        singleton s2 = singleton.getInstance();

        s1.showMessage();

        System.out.println(s1 == s2);
    }
}