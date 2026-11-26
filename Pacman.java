import java.util.Scanner;



public class Pacman {

    
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Bienvenido a Pacman \nSelecciona dificultad\n\n1.Facil\n2.Normal\n3.Dificil");

        int elec = sc.nextInt();
    
        do{
            System.out.println("Numero erroneo, vuelva a introducir");
            elec = sc.nextInt();
            
        }while(elec<1||elec>3);

        switch(elec){
            case 1:
                System.out.println("\nHas elegido la opcion Facil");

                break;
            case 2 :
                System.out.println("\nHas elegido la opcion Normal");
                break;
            case 3:
                System.out.println("Has elegido la opcion Dificil");
                break;
        }  

    

    }

    public static char[][] crearLaberinto(int filas, int columnas){
        char[][] mapa = 
        {{'#','#','#','#','#','#','#','#','#','#','#','#','#','#','#','#','#','#','#','#','#'}
        ,{'#','.','.','.','.','.','.','#','.','.','.','.','.','.','.','.','.','.','.','.','#'}
        ,{'#','.','#','.','#','#','.','#','.','#','#','#','#','#','.','#','#','#','#','#','#'}
        ,{'#','.','#','.','#','#','.','.','.','.','.','.','.','#','.','#','.','.','.','#','#'}
        ,{'#','.','#','.','#','#','.','#','.','#','.','#','.','#','.','#','.','#','.','#','#'}
        ,{'#','.','#','.','#','#','.','#','.','#','.','#','.','#','.','#','.','#','.','#','#'}
        ,{'#','.','#','.','#','#','.','#','.','#','.','#','.','#','.','#','.','#','.','#','#'}
        ,{'#','.','#','.','#','#','.','.','.','#','.','#','.','#','.','#','.','.','.','#','#'}
        ,{'#','.','#','.','.','.','.','#','.','#','.','#','.','#','.','#','.','#','.','#','#'}
        ,{'#','.','.','.','#','#','.','#','.','#','.','.','.','#','.','#','.','#','.','#','#'}
        ,{'#','.','#','.','#','#','.','#','.','#','.','#','.','#','.','#','.','#','.','#','#'}
        ,{'#','.','#','.','#','#','.','#','.','#','.','#','.','#','.','#','.','#','.','#','#'}
        ,{'#','.','#','.','#','#','.','#','.','#','.','#','.','#','.','#','.','#','.','#','#'}
        ,{'#','.','#','.','.','.','.','.','.','#','.','#','.','#','.','#','.','#','.','#','#'}
        ,{'#','.','#','.','#','#','.','#','.','.','.','#','.','#','.','#','.','.','.','#','#'}
        ,{'#','.','.','.','#','#','.','#','#','.','#','#','.','#','.','#','.','#','.','#','#'}
        ,{'#','.','#','.','#','#','.','#','#','.','#','#','.','#','.','#','.','#','.','#','#'}
        ,{'#','.','#','.','.','.','.','#','#','.','#','#','.','#','.','#','.','#','.','#','#'}
        ,{'#','.','#','.','#','#','.','#','#','.','#','#','.','#','.','.','.','#','.','.','#'}
        ,{'#','.','.','.','#','#','.','#','.','.','.','.','.','.','#','#','.','#','#','#','#'}
        ,{'#','#','#','#','#','#','#','#','#','#','#','#','#','#','#','#','#','#','#','#','#'}
        

        };
        return mapa;
    }
    
    public static void mostrarLaberinto(char[][] laberinto, byte [] prota, byte[][] enemigos){
        for
    
    
    }
    
    
    public static void posicionarPersonajes(char[][] laberinto, byte [] prota, byte[][] enemigos){
        
        laberinto = crearLaberinto();
        
    
                
    }
    
    public static boolean moverJugador(char[][] laberinto, char direccion, byte [] prota){
        
    }
    
    public static boolean moverEnemigos(char[][] laberinto, byte[][] enemigos){
        
    }
    
    public static char[][] movimiento_p (char[][] p){
        
        char[][] mapa = cuadro();
        
        for(int x = 0;x<mapa.length;x++)
            for(int y = 0;y<mapa.length;y++)
                
    }
   public static char[][] facil(char[][]mapa){
 
    mapa = cuadro();
    
    



    return facil;
   }
}    
