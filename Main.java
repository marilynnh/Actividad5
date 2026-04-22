package actividad5_orellana;

public class Main {

	public static void main(String[] args) {

		//Libro 1 (constructor vacio)
				Libro Libro1 = new Libro();
			
			
				Libro1.setAutor("Antoine de Saint Exupéry");
		        Libro1.setTitulo("El principito");
		        Libro1.setCodigo(292390298);
		        Libro1.setEjemplares(1);
			
		       Libro1.prestamo();
		       Libro1.prestamo();
		       Libro1.prestamo();


		        //LIBRO 2 (COPIA)
		        
		        Libro Libro2 = new Libro(Libro1);
		        
		        //LIBRO 3 (CON PARAMETROS)
		        
		        Libro Libro3 = new Libro("Coraline","Neil Gaiman",234950000 , 11);
		        
			    //LIBRO 4 (CON PARAMETROS)
		  
		        Libro Libro4 = new Libro("Romeo y Julieta","Shekepears",1234567890 , 5);
		        
		        //LIBRO 5 (SIN PARAMETROS)
		       
		        Libro Libro5 = new Libro();
				Libro5.setAutor("Aaron Beauregard´s");
		        Libro5.setTitulo("Playground");
		        Libro5.setCodigo(293843985);
		        Libro5.setEjemplares(20);
		        
		      System.out.println("PEDIDO");
		         
		      //prestamo
		        
		        System.out.println("Cliente desea el libro:");
		        Libro2.mostrarDatos();
		       
		        if (Libro2.prestamo()) {

		            System.out.println("Préstamo realizado correctamente");

		        } else {

		            System.out.println("No hay ejemplares disponibles");

		        }

		        System.out.println("Ejemplares después del préstamo: " + Libro2.getEjemplares());
		        

		        // DEVOLUCIONES
		        Libro2.devolucion();


		        // CAMBIAR DATOS CON SETTERS
		        Libro3.setAutor("Shakespare");


		        // MOSTRAR LOS 5 LIBROS AL FINAL
		       System.out.println("Libros:");
		        Libro1.mostrarDatos();
		        Libro2.mostrarDatos();
		        Libro3.mostrarDatos();
		        Libro4.mostrarDatos();
		        Libro5.mostrarDatos();
		
	}

}
