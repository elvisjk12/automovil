/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author elvis
 */
public class HondaCivic extends AutoMovil {

    public HondaCivic() {
        super();
        System.out.println("Constructor de honda civic");
    }

    @Override
    public void acelerar() {
        System.out.println("El vehiculo esta muy rrapido");
    }

    @Override
    public void encender(boolean encendido)  {
        System.out.println("Tablero digital Eco Assist activado.");
    }
    
    public void apagar(){
         System.out.println("El tablero digital esta apagado.");
    }
    
    @Override
    public void frenar(){
        System.out.println("El vehiculo esta detenido");
    }
    
}


