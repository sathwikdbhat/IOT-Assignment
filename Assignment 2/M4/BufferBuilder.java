public class BufferBuilder {
    public static void main(String[] args) {
        String s = "Java";
        s.concat(" Rules"); 
        System.out.println("String: " + s);

        StringBuilder sb = new StringBuilder("Java");
        sb.append(" Rules");
        System.out.println("StringBuilder: " + sb);

        StringBuffer sbf = new StringBuffer("Java");
        sbf.append(" Rules");
        System.out.println("StringBuffer: " + sbf);
    }
}