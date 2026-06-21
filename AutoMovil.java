/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


/**
 *
 * @author elvis
 */
public class AutoMovil {

    private String marca;
    private String modelo;
    private int anio;
    private String color;
    private boolean encendido;

    public AutoMovil() {
    }
    
    

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isEncendido() {
        return encendido;
    }

    public void setEncendido(boolean encendido) {
        this.encendido = encendido;
    }

    

    public void encender(boolean encendido) {
        if (encendido == true) {
            System.out.println("El" + marca + "se ha encendido");
        } else {
            System.out.println("El auto esta apagado");
        }

    }

    public void apagar(boolean encendido) {
        if (encendido == false) {
            System.out.println("El motor del" + modelo + "se ha apagado");
        } else {
            System.out.println("El auto ya esta apagado");
        }

    }

    public void acelerar() {
        if (encendido) {
            System.out.println("El auto" + color + "gana velocidad");
        } else {
            System.out.println("no puedes acelerar el auto");
        }
    }

    public void frenar() {
        System.out.println("El auto esta detenido");

    }

  
    }
    
    
    
    
    

