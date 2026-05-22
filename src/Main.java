import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Solicitar cantidad de espacios
        System.out.print("Ingrese la cantidad de espacios del parqueadero: ");
        int n = sc.nextInt();

        // Arreglos
        int[] numeroEspacio = new int[n];
        String[] tipoPermitido = new String[n];
        String[] estado = new String[n];

        // Registrar información de cada espacio
        for (int i = 0; i < n; i++) {

            System.out.println("\nEspacio " + (i + 1));

            System.out.print("Numero del espacio: ");
            numeroEspacio[i] = sc.nextInt();

            System.out.print("Tipo permitido (carro/moto): ");
            tipoPermitido[i] = sc.next();

            System.out.print("Estado (disponible/ocupado): ");
            estado[i] = sc.next();
        }

        // Solicitar cantidad de vehículos
        System.out.print("\nCantidad de vehiculos que desean ingresar: ");
        int cantidadVehiculos = sc.nextInt();

        // Contadores
        int carrosAsignados = 0;
        int motosAsignadas = 0;
        int noIngresaron = 0;

        // Registrar vehículos
        for (int i = 0; i < cantidadVehiculos; i++) {

            System.out.println("\nVehiculo " + (i + 1));

            System.out.print("Placa: ");
            String placa = sc.next();

            System.out.print("Tipo de vehiculo (carro/moto): ");
            String tipoVehiculo = sc.next();

            sc.nextLine();

            System.out.print("Nombre del propietario: ");
            String propietario = sc.nextLine();

            boolean asignado = false;

            // Buscar espacio disponible
            for (int j = 0; j < n; j++) {

                if (tipoPermitido[j].equalsIgnoreCase(tipoVehiculo)
                        && estado[j].equalsIgnoreCase("disponible")) {

                    estado[j] = "ocupado";

                    System.out.println("Vehiculo con placa " + placa
                            + " asignado al espacio "
                            + numeroEspacio[j]);

                    asignado = true;

                    if (tipoVehiculo.equalsIgnoreCase("carro")) {
                        carrosAsignados++;
                    } else {
                        motosAsignadas++;
                    }

                    break;
                }
            }

            // Si no encontró espacio
            if (!asignado) {
                System.out.println("No hay espacio disponible para el vehiculo " + placa);
                noIngresaron++;
            }
        }

        // Mostrar estado final
        System.out.println("\n===== ESTADO FINAL DEL PARQUEADERO =====");

        int disponibles = 0;

        for (int i = 0; i < n; i++) {

            System.out.println("Espacio: " + numeroEspacio[i]
                    + " | Tipo: " + tipoPermitido[i]
                    + " | Estado: " + estado[i]);

            if (estado[i].equalsIgnoreCase("disponible")) {
                disponibles++;
            }
        }

        // Resultados finales
        System.out.println("\nEspacios disponibles: " + disponibles);
        System.out.println("Carros asignados correctamente: " + carrosAsignados);
        System.out.println("Motos asignadas correctamente: " + motosAsignadas);
        System.out.println("Vehiculos que no pudieron ingresar: " + noIngresaron);

        sc.close();
    }
}