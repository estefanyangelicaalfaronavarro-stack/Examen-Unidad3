import java.util.Scanner;

public class PedirDatos{

    private final Scanner sc;

    public PedirDatos(){
        this.sc = new Scanner(System.in);
    }

    public String pedirCadna(String mensaje){
        while(true){
            System.out.println(mensaje+": ");
            String cadenaTemporal = sc.nextLine().trim();

            if(!cadenaTemporal.isEmpty()){
                return cadenaTemporal;
            }
            System.out.println("Error el campo no puede estar vacío");
        }
    }

    public int pedirEntero(String mensaje){
        return pedirEntero(mensaje,1,Integer.MAX_VALUE);
    }

    public int pedirEntero(String mensaje,int min, int max){
        while(true){
            System.out.println(mensaje+": ");
            try {
                int numeroTemporal = Integer.parseInt(sc.nextLine().trim());
                if (numeroTemporal >= min && numeroTemporal <= max) {
                    return numeroTemporal;
                }
                System.out.println("Error el número debe estar entre "+min+" y "+max);
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida, por favor ingresa un número entero");
            }
        }
    }
}