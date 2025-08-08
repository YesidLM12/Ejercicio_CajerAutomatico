package Ejercicio_CajerAutomatico.Packcage;

public class Users {

     private String nombreUsuario;
     private String password;
     private double saldo;


    //Constructor
     public  Users (String nombreUsuario, String password, double saldo) {
         this.nombreUsuario = nombreUsuario;
         this.password = password;
         this.saldo = saldo;
     }

     //Getters
     public String getNombreUsuario() {
         return nombreUsuario;
    }

    public String getPassword(){
         return  password;
    }

    public  double getSaldo(){
         return saldo;
    }

    //Setters
    public void setSaldo(double saldo){
         this.saldo = saldo;
    }
}
