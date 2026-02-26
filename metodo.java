import java.util.Scanner;

public class metodo {
    Scanner sc =new Scanner(System.in);
    
    public objmatrices[][] llenarmatriz1(objmatrices[][]m1)
    {
        System.out.println("****** Llenando la matriz #1 ******");
        for (int i = 0; i < m1.length; i++) {
            for (int j = 0; j < m1.length; j++) {
                objmatrices o = new objmatrices();
                System.out.println("Ingresa el nombre del producto");
                o.setNomProducto(sc.next());
                System.out.println("Digita el precio del producto");
                o.setPrecioProducto(sc.nextDouble());
                System.out.println("Cantidad del producto");
                o.setCantitdad(sc.nextInt());
                m1[i][j] = o;
                System.out.println();
                               
            }            
        }
        System.out.println(" ***************************************** ");
        return m1;
        
    }
    public objmatrices[][] llenarmatriz2(objmatrices[][]m)
    {
        System.out.println("****** Llenando la matriz #2 ******");
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                objmatrices o = new objmatrices();
                System.out.println("Ingresa el nombre del producto");
                o.setNomProducto(sc.next());
                System.out.println("Digita el precio del producto");
                o.setPrecioProducto(sc.nextDouble());
                System.out.println("Cantidad del producto");
                o.setCantitdad(sc.nextInt());
                m[i][j] = o;
                System.out.println();

                               
            }            
        }
         System.out.println(" ***************************************** ");
        return m;

    }
    

      
   
}