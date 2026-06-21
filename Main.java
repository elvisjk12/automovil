

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author elvis
 */
public class Main {

    public static void main(String[] args) {
        AutoMovil miAuto = new AutoMovil();
        System.out.println();
        miAuto.setAnio(2025);
        miAuto.encender(true);
        miAuto.apagar(false);
        miAuto.frenar();
        miAuto.acelerar();

        System.out.println();

    }
}

