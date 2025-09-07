public class Main {
    public static void main(String[] args) {
        Elevador e = new Elevador((byte)10, (byte)20);
        e.setPessoasElevador((byte)3);
        e.subir();
        e.subir();
        e.entra();
        System.out.println(e.toString());

    }
}
