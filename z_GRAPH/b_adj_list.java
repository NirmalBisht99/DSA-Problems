import java.util.*;

public class b_adj_list {
  int V ;
  List<List<Integer>> adjList;

public  b_adj_list(int V){
  this.V = V;
  adjList = new ArrayList<>();

  for(int i=0;i<V; i++){
    adjList.add(new ArrayList<>());
  }
}
  public void addEdge(int u ,int v){
    adjList.get(u).add(v);
    adjList.get(v).add(u);
  }

  public void printList(){
    System.out.println("\nAdjacency List: ");
    
    for(int i=0;i<V;i++){
      System.out.print(i + "->");
      for(int n : adjList.get(i)){
        System.out.print(n + " ");
      }
      System.out.println();
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter no of vertices: ");
     int V = sc.nextInt();

   b_adj_list g = new b_adj_list(V);

   System.out.println("Enter no of Edges");
   int E = sc.nextInt();

   System.out.println("Enter " + E + " edges (in form : u v)");
   for(int i=0 ;i<E ; i++){
    int u=sc.nextInt();
    int v = sc.nextInt();

    if(u<V && v<V){
      g.addEdge(u, v);
    }
    else{
      System.out.println("Invalid Edge");
      i--;
    }
   }
   g.printList();

   sc.close();

    }
}
