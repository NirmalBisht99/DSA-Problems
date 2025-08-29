import java.util.*;

public class a_adj_Matrix{
    int V ; 
    int [][] adjMatrix;

    public a_adj_Matrix(int V){
        this.V = V;
        adjMatrix = new int[V][V];
    }

    public void addEdge(int u , int v){
        adjMatrix[u][v] = 1 ;
        adjMatrix[v][u] = 1 ;
    }

    public void printMatrix(){
        System.out.println("\nAdjacency Matrix : ");
        for(int i=0;i<V ; i++){
            for(int j=0;j<V;j++){
                System.out.print(adjMatrix[i][j] + " ");
            }
            System.out.println();
        }
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of vertices: ");
        int V = sc.nextInt();

        a_adj_Matrix g = new a_adj_Matrix(V);


        System.out.println("Enter number of Edges");
        int E = sc.nextInt();

        System.out.println("Enter " + E + "edges (in format : u v ): " );

        for(int i=0;i<E;i++){
            int u = sc.nextInt();
            int v=sc.nextInt();

            if(u<V && v<V){
                    g.addEdge(u,v);
            }
            else{
                System.out.println("Invalid Edge");
                i--;
            }
        }

        g.printMatrix();


        sc.close();
    }
}