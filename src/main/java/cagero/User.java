package cagero;
import java.util.Scanner;
public class User {
    private String id;
    private String userName;
    private String email;
    private String password;
    private double balance;

    public User() {}


    public User(String id, String userName, String email, String password, double balance) {
        this.id = id;
        this.userName = userName;
        this.email = email;
        this.password = password;
        this.balance = balance;
    }


    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }



    public void displayUserInfo() {
        System.out.println("\n=== Información del Usuario ===");
        System.out.println("ID: " + this.id);
        System.out.println("Usuario: " + this.userName);
        System.out.println("Email: " + this.email);
        System.out.println("Saldo: $" + this.balance);
        System.out.println("------------------------------");
    }


    public static User inputUserData(Scanner sc) {
        User nuevoUsuario = new User();

        System.out.println("--- Registro de Nuevo Usuario ---");
        System.out.print("Ingrese ID: ");
        nuevoUsuario.setId(sc.nextLine());

        System.out.print("Ingrese Nombre de Usuario: ");
        nuevoUsuario.setUserName(sc.nextLine());

        System.out.print("Ingrese Email: ");
        nuevoUsuario.setEmail(sc.nextLine());

        System.out.print("Ingrese Password: ");
        nuevoUsuario.setPassword(sc.nextLine());

        System.out.print("Ingrese Saldo Inicial: ");
        nuevoUsuario.setBalance(sc.nextDouble());
        sc.nextLine(); // Limpiar el buffer después de leer un double

        return nuevoUsuario;
    }
}

