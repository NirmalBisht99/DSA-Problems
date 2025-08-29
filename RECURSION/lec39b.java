public class lec39b {
    static void printSSQ(String s , String currAns){
        //Base Case
        if(s.length() == 0){
            System.out.print(currAns + " ");
            return;
        } 
        char curr = s.charAt(0);  //a
        String remString =s.substring(1);  //bc

        
        // currchar  chooses to be parrt of currAns
        printSSQ(remString, currAns + curr);   // bc,a

        //currchar -> does not choose to be a part of currAns
        printSSQ(remString, currAns);  // bc , " "
    }
 
    public static void main(String[] args) {
        printSSQ("abc", " ");
    }
}
