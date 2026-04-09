package com.edu.uce.negocio;

public class Pedido {
 private String cliente;
 private String producto;
 private double total;
 private String correo;

 
    public Pedido (){

    }


    //Constructor sobre-escrito
    public Pedido(String cliente, String correo, String producto, double total) {
        this.cliente = cliente;
        this.correo = correo;
        this.producto = producto;
        this.total = total;
    }

    // Metodos set y get
    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }


 
}
