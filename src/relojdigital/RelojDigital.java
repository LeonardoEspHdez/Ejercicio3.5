package relojdigital;

/**
 *
 * @author Leonardo
 */
public class RelojDigital {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ClockDisplay reloj = new ClockDisplay();
        
        // Ejemplo 3.14
        System.out.println("Hora inicial del reloj: " + reloj.getTime());
        
        // Ejemplo 3.15
        reloj.timeTick();
        System.out.println("Hora inicial del reloj: " + reloj.getTime());
        
        // Ejemplo 3.16
        reloj.setTime(12, 59);
        System.out.println("Hora inicial del reloj: " + reloj.getTime());
        
        reloj.timeTick();
        System.out.println("Hora inicial del reloj: " + reloj.getTime());
    }
    
}
