import java.util.Scanner;

public class Romano {

public static void main(String[] args) {
        int num;
        Scanner leer = new Scanner(System.in);

        System.out.println("Escribe un número entre el 1 y el 3999: ");
        num = leer.nextInt();

        if (num < 1 || num >= 4000) { //Rango de los numeros romanos
            System.out.println("Sale del rango");
        }else { 
            System.out.println(convertirANumeroRomano(num));
    }
    //System.out.println(romano);
        }  
    
    public static String convertirANumeroRomano(int numero) {
        int aux = numero; //toma el valor de número para poder modificarlo sin afectar a lo
        String romano = "";

        for (int i=0; i < String.valueOf(numero).length(); i++){ //el int lo convierte a cadena de texto y al mismo tiempo obtenemos la longitud del numero
                
                int valorAEvaluar = aux %10; //guarda el último número (devuelve el residuo) de aux para después poder comparar
                aux/=10; //para eliminar al último dígito que ya se evaluo, de derecha a izquierda, unidades, decenas, centenas...

                switch(i) {

                    case 0: 
                            switch (valorAEvaluar) { //UNIDADES
                                case 1: case 2: case 3: //valores en unidades del 1 al 3
                                for (int j = valorAEvaluar; j > 0; j--) { //Si el numero que llego es de 1 a 3 imprime, el j-- es que cuando llegue a cero este termine
                                    romano = "I" + romano;
                                }
                                break;

                                case 4:
                                    romano = "IV" + romano; //para que se mantenga enfrente independientemente de lo que contenga +romano
                                break;
                                
                                case 5: case 6: case 7: case 8:
                                  for (int j = valorAEvaluar; j > 5; j--) { //este se detiene cuando los numeros sean menores a 5
                                    romano = "I" + romano; //Agrega una unidad, estos se agregan a la izq
                                }
                                romano = "V" + romano; //Este va al inicio (derecha)
                                break;

                                case 9: 
                                    romano = "IX" + romano;
                                break;
                            }
                    break;

                    case 1: //DECENAS
                            switch (valorAEvaluar) {
                                 case 1: case 2: case 3:
                                 for (int j = valorAEvaluar; j > 0; j--) { 
                                    romano = "X" + romano;
                                }
                                break;   

                                case 4:
                                romano = "XL" + romano;
                                break;

                                case 5: case 6: case 7: case 8:
                                for (int j = valorAEvaluar; j > 5; j--) { //este se detiene cuando los numeros sean menores a 5
                                    romano = "X" + romano; //Agrega una unidad, estos se agregan a la izq
                                }
                                romano = "L" + romano;
                                break;

                                case 9:
                                    romano = "XC" + romano;
                                break;
                            }
                    break;

                    case 2: //CENTENAS, C
                            switch(valorAEvaluar) {
                                case 1: case 2: case 3:
                                 for (int j = valorAEvaluar; j > 0; j--) { 
                                    romano = "C" + romano;
                                }
                                break;

                                case 4:
                                romano = "CD" + romano; 
                                break;

                                case 5: case 6: case 7: case 8:
                                for (int j = valorAEvaluar; j > 5; j--) { 
                                    romano = "C" + romano; //Agrega una unidad, estos se agregan a la izq
                                }
                                romano = "D" + romano;
                                break;

                                case 9:
                                romano = "CM" + romano; 
                                break; 
                            }
                    break;

                    case 3: //MILES
                            switch(valorAEvaluar) {
                                case 1: case 2: case 3:
                                 for (int j = valorAEvaluar; j > 0; j--) { 
                                    romano = "M" + romano;
                                }
                                break;
                            }
                    break;
                }                            
                        }
                        return romano;

    }

}