package padaria.adapter;

public class Main {

    public static void main(String[] args) {

        Cliente cliente = new Cliente();

        cliente.setTamanhoCafe("Grande");

        System.out.println(cliente.getTamanhoCafe());
        System.out.println(cliente.getMl() + "ml");
    }
}