import java.util.Scanner;

public class principal {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n=0;
        System.out.println("Ingresa la dimension de la matriz");
        n= sc.nextInt();
        objmatrices[][] M= new objmatrices[n][n];
        
        metodo c =new metodo();
        M =c.llenarmatriz1(M);
        M =c.llenarmatriz2(M);
       //c.fusionar(M, M);

       objmatrices[] fusionado = c.fusionar(M,M); 
       c.mostrarInventario(fusionado);
        

    }
}
