import javax.swing.JOptionPane; // importando librearia JOptionPane 

public class practica1 {
    public static void main(String[] args) {
        
        // Inicialización y asignación de variables //

        String nombre = JOptionPane.showInputDialog(null, "Nombre del jugador:");
        int edad = Integer.parseInt(JOptionPane.showInputDialog(null, "Edad:"));
        int numero = Integer.parseInt(JOptionPane.showInputDialog(null, "Número de camiseta:"));
        String posicion = JOptionPane.showInputDialog(null, "Posición (ej. Delantero, Defensa):");
        String titular = JOptionPane.showInputDialog(null, "¿Es banca o titular? (banca/titular):");
        
        // Union de información // 
        String jugadorData = "Ficha del jugador:\n"
                + "Nombre: " + nombre + "\n"
                + "Edad: " + edad + "\n"
                + "Número: " + numero + "\n"
                + "Posición: " + posicion + "\n"
                + "Estado: " + titular;
                
        JOptionPane.showMessageDialog(null, jugadorData); // Muestra el resultado
    }
}
