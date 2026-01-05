package club;

import java.util.Scanner;
import club.Socio.Tipo;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int op;
        Club c = new Club();

        String cedula, nombre, autorizado, concepto;
        double valor;
        int indice;
        int tipo;

        do{
            System.out.println("\n1. Afiliar un socio al club.");
            System.out.println("2. Registrar una persona autorizada por un socio.");
            System.out.println("3. Pagar una factura.");
            System.out.println("4. Registrar un consumo en la cuenta de un socio");
            System.out.println("5. Aumentar fondos de la cuenta de un socio");
            System.out.println("6. Salir");
            System.out.print("Ingrese una opcion: ");

            op = Integer.parseInt(sc.next());

            try {
                switch (op){

                    case 1:{
                        System.out.print("Ingrese cedula: ");
                        cedula = sc.next();
                        System.out.print("Ingrese nombre: ");
                        nombre = sc.next();
                        System.out.print("Tipo (1 = VIP, 2 = REGULAR): ");
                        tipo = sc.nextInt();

                        if (tipo == 1) {
                            c.afiliarSocio(cedula, nombre, Tipo.VIP);
                        } else {
                            c.afiliarSocio(cedula, nombre, Tipo.REGULAR);
                        }

                        System.out.println("Socio afiliado correctamente.");
                    }break;

                    case 2:{
                        System.out.print("Ingrese cedula del socio: ");
                        cedula = sc.next();
                        System.out.print("Ingrese nombre del autorizado: ");
                        autorizado = sc.next();

                        c.agregarAutorizadoSocio(cedula, autorizado);
                        System.out.println("Autorizado agregado correctamente.");
                    }break;

                    case 3:{
                        System.out.print("Ingrese cedula del socio: ");
                        cedula = sc.next();

                        System.out.println("Facturas del socio:");
                        for (int i = 0; i < c.darFacturasSocio(cedula).size(); i++) {
                            System.out.println(i + ". " + c.darFacturasSocio(cedula).get(i));
                        }

                        System.out.print("Ingrese indice de la factura a pagar: ");
                        indice = sc.nextInt();

                        c.pagarFacturaSocio(cedula, indice);
                        System.out.println("Factura pagada correctamente.");
                    }break;

                    case 4:{
                        System.out.print("Ingrese cedula del socio: ");
                        cedula = sc.next();
                        System.out.print("Nombre de quien realiza el consumo: ");
                        nombre = sc.next();
                        System.out.print("Concepto del consumo: ");
                        concepto = sc.next();
                        System.out.print("Valor del consumo: ");
                        valor = sc.nextDouble();

                        c.registrarConsumo(cedula, nombre, concepto, valor);
                        System.out.println("Consumo registrado correctamente.");
                    }break;

                    case 5:{
                        System.out.print("Ingrese cedula del socio: ");
                        cedula = sc.next();
                        System.out.print("Ingrese valor a aumentar: ");
                        valor = sc.nextDouble();

                        c.aumentarFondosSocio(cedula, valor);
                        System.out.println("Fondos aumentados correctamente.");
                    }break;

                    case 6:{
                        System.out.println("Gracias!");
                    }break;

                    default:
                        System.out.println("Opcion invalida");
                }

            } catch (ClubException e) {
                System.out.println("ERROR: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("ERROR inesperado: " + e.getMessage());
            }

        }while(op!=6);
    }
}
