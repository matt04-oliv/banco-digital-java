public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco("Banco Digital");
        new Menu(banco).iniciar();
    }
}