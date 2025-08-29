import java.util.ArrayList;
public class lec39a {
    static ArrayList<String> getSSQ(String s){
     ArrayList<String> ans = new ArrayList<>();
     // Base Case
     if(s.length() == 0){
        ans.add(" ");
        return ans;
     }

     //Self Work
       char curr =s.charAt(0);
        ArrayList<String> smallAns = getSSQ(s.substring(1));

    for(String ss : smallAns){
        ans.add(ss);
        ans.add(curr + ss);
    } 
    return ans;
}

  
public static void main(String[] args) {
    String a="abc";
   System.out.println( getSSQ(a));
   }
}
