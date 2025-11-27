import java.util.Scanner;
// 1. Crea la clase ValidadorPerfilUsuario
public class ValidadorPerfilUsuario {
    public static void main(String[] args) {
        // 1. Inicializa el objeto Scanner
        Scanner sc = new Scanner(System.in);
        /*2. Declara las siguientes variables para almacenar la entrada del usuario:
        nombreUsuario (String), edad (int), saldoCuenta (double), y esPremium (boolean) */
        String nombreUsuario;
        int edad;
        double saldoCuenta;
        boolean esPremium;
        //3. Utiliza el Scanner para solicitar y capturar los valores para cada una de esas cuatro variables
        System.out.print("Ingrese su nombre de usuario: ");
        nombreUsuario = sc.nextLine();
        System.out.print("Ingrese su edad: ");
        edad = sc.nextInt();
        System.out.print("Ingrese el saldo de su cuenta: ");
        saldoCuenta = sc.nextDouble();
        System.out.print("¿Es usuario premium? (true/false): ");
        esPremium = sc.nextBoolean();
        //4. Asegúrate de manejar la limpieza deL buffer del Scanner si es necesario
        sc.nextLine();
        // 2. Lógica de Validación (Reglas de Acceso)
        //Declara y asigna las siguientes variables booleanas usando los operadores lógicos y comparativos
        // 2.1. Acceso exclusivo: Será true si la edad es mayor o igual a 18 Y si el usuario esPremium
        boolean accesoExclusivo = (edad >= 18) && esPremium;
        // 2.2 Califica promoción: Será true si el saldoCuenta es mayor a 1000 O si la edad es menor de 25
        boolean calificaPromocion = (saldoCuenta > 1000) || (edad < 25);
        /* 2.3. Será true si el saldoCuenta es igual a 0 O si el nombreUsuario NO es igual a
        "invitado". (Recuerda usar .equals() para comparar Strings)*/
        boolean perfilIncompleto = (saldoCuenta == 0) || !nombreUsuario.equals("invitado");
        /* 2.4. Será true si NO tiene perfilIncompleto Y (si tiene accesoExclusivo O si
        calificaPromocion). Perfil activo total: NO perfilIncompleto Y (accesoExclusivo O calificaPromocion) */
        boolean perfilActivoTotal = !perfilIncompleto && (accesoExclusivo || calificaPromocion);
        //Output
        System.out.println("\n========== VALIDACIÓN DE PERFIL ==========");
        System.out.println("Nombre de usuario: " + nombreUsuario);
        System.out.println("Edad: " + edad);
        System.out.println("Saldo de cuenta: " + saldoCuenta);
        System.out.println("Es premium: " + esPremium);
        System.out.println("------------------------------------------");
        System.out.println("Acceso exclusivo: " + accesoExclusivo);
        System.out.println("Califica para promoción: " + calificaPromocion);
        System.out.println("Perfil incompleto: " + perfilIncompleto);
        System.out.println("Perfil activo total: " + perfilActivoTotal);
        System.out.println("==========================================");
    }
}
