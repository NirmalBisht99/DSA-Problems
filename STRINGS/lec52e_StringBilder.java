public class lec52e_StringBilder {
    public static void main(String[] args) {
        StringBuilder str = new StringBuilder("Hello");
        str.append(" World");
        System.out.println(str);

        str.setCharAt(0, 'm');
        System.out.println(str);

        str.insert(1, 'e');
        System.out.println(str);

        str.deleteCharAt(3);
        System.out.println(str);
    
        str.reverse();
        System.out.println(str);
    }
}
