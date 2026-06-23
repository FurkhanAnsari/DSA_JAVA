public class stringBuilders {
    public static void main(String[] args) {
        String s = "hello";
        StringBuilder sb = new StringBuilder("animutyam");

//        System.out.println(sb.reverse());
        System.out.println(sb.replace(2,4,s));
        sb.delete(2,7);
        System.out.println(sb);
        System.out.println(sb.deleteCharAt(5));
    }
}
