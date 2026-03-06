public class Main {

    public static void main(String[] args) {

        PedirDatos pd = new PedirDatos();

        System.out.println("1 Crear Mago");
        System.out.println("2 Crear Guerrero");
        System.out.println("3 Mostrar total de personajes");

        int opcion = pd.pedirEntero("Elige una opción",1,3);

        if(opcion == 1){

            String nombre = pd.pedirCadna("Nombre");
            int edad = pd.pedirEntero("Edad");
            String raza = pd.pedirCadna("Raza");
            int nivel = pd.pedirEntero("Nivel");
            String tipoMagia = pd.pedirCadna("Tipo de magia");
            int mana = pd.pedirEntero("Mana");

            Mago mago = new Mago(nombre,edad,raza,nivel,tipoMagia,mana);

            mago.mostrarInfo();
            mago.saludar();
            mago.lanzarHechizo();
            mago.mostrarMana();

        }
        else if(opcion == 2){

            String nombre = pd.pedirCadna("Nombre");
            int edad = pd.pedirEntero("Edad");
            String raza = pd.pedirCadna("Raza");
            int nivel = pd.pedirEntero("Nivel");
            String arma = pd.pedirCadna("Arma");
            int fuerza = pd.pedirEntero("Fuerza");

            Guerrero guerrero = new Guerrero(nombre,edad,raza,nivel,arma,fuerza);

            guerrero.mostrarInfo();
            guerrero.saludar();
            guerrero.atacar();
            guerrero.entrenarFuerza();
            guerrero.mostrarFuerza();

        }
        else{

            System.out.println("Total de personajes creados: " + Personaje.totalPersonajes);

        }
    }
}