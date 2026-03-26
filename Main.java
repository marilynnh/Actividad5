package actividad5_orellana;

public class Main {

	public static void main(String[] args) {
		
		//Libro constructor vacio
		
		Libro Libro1 = new Libro();

		Libro1.setAutor("Antoine de Saint Exupéry");
        Libro1.setTitulo("El principito");
        Libro1.setCodigo(292390298);
        Libro1.setEjemplares(0);
	
        Libro Libro2 = new Libro(Libro1);
        
        Libro Libro3 = new Libro("Coraline","Neil Gaiman",234950000 , 11);
	
        Libro Libro4 = new Libro(Libro2);
        
        Libro Libro5 = new Libro();

		Libro5.setAutor("Aaron Beauregard´s");
        Libro5.setTitulo("Playground");
        Libro5.setCodigo(293843985);
        Libro5.setEjemplares(20);
        
      
        // DEVOLUCIONES
        Libro2.devolucion();


        // CAMBIAR DATOS CON SETTERS
        Libro3.setAutor("Shakespare");
        Libro5.setTitulo("La Odisea");


        // MOSTRAR LOS 5 LIBROS AL FINAL
        Libro1.mostrarDatos();
        Libro2.mostrarDatos();
        Libro3.mostrarDatos();
        Libro4.mostrarDatos();
        Libro5.mostrarDatos();

       //prestamo
        
        System.out.println("Ejemplares antes del préstamo: " + Libro2.getEjemplares());

        if (Libro2.prestamo()) {

            System.out.println("Préstamo realizado correctamente");

        } else {

            System.out.println("No hay ejemplares disponibles");

        }

        System.out.println("Ejemplares después del préstamo: " + Libro2.getEjemplares());

     
    }
        
        
	}


