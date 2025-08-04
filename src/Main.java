import beans.Cliente;

public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.


        Cliente cl1 = new Cliente();
        cl1.setId(1);
        String idCliente = String.valueOf(cl1.getId());
        System.out.println("El ID del cliente: "+idCliente);

        cl1.setNombre("Manuela");
        String nombreCliente = cl1.getNombre();
        System.out.println("El nombre del cliente "+nombreCliente);

        cl1.setDireccion("Cra 81A #113 - 50 Interior301");
        String direccionCliente = cl1.getDireccion();
        System.out.println("La direccion del cliente: "+direccionCliente);

        cl1.setCorreo("manuelav329@gmail.com");
        String correoCliente = cl1.getCorreo();
        System.out.println("El correo del cliente: "+correoCliente);

        cl1.getSaldo();
        Double saldoCliente = cl1.getSaldo();
        System.out.println("El saldo del cliente: "+saldoCliente);
    }
    }
