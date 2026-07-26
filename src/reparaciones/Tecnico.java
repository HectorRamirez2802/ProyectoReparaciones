package reparaciones;

public class Tecnico {

    private String nombre, correo, contraseña, tel;
    private int tecnicoID;
;

    public Tecnico(String nombre, String correo, String contraseña, String tel) {
        this.nombre = nombre;
        this.correo = correo;        
        this.contraseña = contraseña;
        this.tel = tel;
    }

    public Tecnico() {

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public int getTecnicoID() {
        return tecnicoID;
    }

    public void setTecnicoID(int tecnicoID) {
        this.tecnicoID = tecnicoID;
    }

}
