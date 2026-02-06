public class StringManipultion {


    public static void main(int n, String str) {

        String result = "";
        for (int i = 1; i <= n; i++) {
            result = result + str;
        }
        result = result.toUpperCase();


        System.out.println(result);
        System.out.println("Length: " + result.length());
    }
}