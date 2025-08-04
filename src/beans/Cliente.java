package beans;

public class Cliente {

    int id;
    String nombre;
    String direccion;
    String correo;
    String telefono;
    double saldo;

    public int getId(){
        return id;
    }
    public void setId(int idd){
        id = idd;
    }
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nom){
       nombre = nom;
    }
    public String getDireccion(){
        return direccion;
    }
    public void setDireccion(String dir){
        direccion = dir;
    }
    public String getCorreo(){
        return correo;
    }
    public void setCorreo(String cor){
        correo = cor;
    }
    public String getTelefono(){
        return telefono;
    }
    public void setTelefono(String tel){
        telefono = tel;
    }
    public Double getSaldo(){
        return saldo;
    }
    public void setSaldo(Double sal){
        saldo = sal;
    }
    }

