package reparaciones;

import java.util.Date;

public class Trabajo {
    
    private int trabajoID, clienteID, tecnicoID, presupuesto;
    private String descripcion, modelo, caracteristicas, solucion;
    private Date fecha_recibido, fecha_entregado;
    
    public Trabajo(int clienteID,int tecnicoID, String descripcion, String modelo, String caracteristicas, int presupuesto, String solucion, Date fR, Date fE){
        this.clienteID = clienteID;
        this.tecnicoID = tecnicoID;
        this.descripcion = descripcion;
        this.modelo = modelo;
        this.caracteristicas = caracteristicas;
        this.presupuesto = presupuesto;
        this.solucion = solucion;
        this.fecha_recibido = fR;
        this.fecha_entregado = fE;
    }
    
    public Trabajo(){
        
    }

    public int getTrabajoID() {
        return trabajoID;
    }

    public void setTrabajoID(int trabajoID) {
        this.trabajoID = trabajoID;
    }

    public int getClienteID() {
        return clienteID;
    }

    public void setClienteID(int clienteID) {
        this.clienteID = clienteID;
    }

    public int getTecnicoID() {
        return tecnicoID;
    }

    public void setTecnicoID(int tecnicoID) {
        this.tecnicoID = tecnicoID;
    }

    public int getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(int presupuesto) {
        this.presupuesto = presupuesto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCaracteristicas() {
        return caracteristicas;
    }

    public void setCaracteristicas(String caracteristicas) {
        this.caracteristicas = caracteristicas;
    }

    public String getSolucion() {
        return solucion;
    }

    public void setSolucion(String solucion) {
        this.solucion = solucion;
    }

    public Date getFecha_recibido() {
        return fecha_recibido;
    }

    public void setFecha_recibido(Date fecha_recibido) {
        this.fecha_recibido = fecha_recibido;
    }

    public Date getFecha_entregado() {
        return fecha_entregado;
    }

    public void setFecha_entregado(Date fecha_entregado) {
        this.fecha_entregado = fecha_entregado;
    }

}
