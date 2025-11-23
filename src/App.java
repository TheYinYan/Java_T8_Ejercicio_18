public class App {
    public static String aBinario(int num) {
        String binario = "";

        while (num > 0) {
            binario = (num % 2)+binario;
            num = num / 2;
        }
        return binario;
    }

    public static void main(String[] args) throws Exception {
        int num = Integer.parseInt(System.console().readLine("Introduzcae un número Decimal: "));
        System.out.println(aBinario(num));
    }
}