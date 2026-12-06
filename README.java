import java.util.Scanner;

public class Main {

    static String[] ones = {
            "нөл", "бир", "эки", "үч", "төрт",
            "беш", "алты", "жети", "сегиз", "тогуз"
    };

    static String[] tens = {
            "", "он", "жыйырма", "отуз", "кырк",
            "элүү", "алтымыш", "жетимиш", "сексен", "токсон"
    };

    static String convert(int n) {
        String result = "";

        if (n < 10) {
            result = ones[n];
        }
        else if (n < 100) {
            result = tens[n / 10];
            if (n % 10 != 0)
                result += " " + ones[n % 10];
        }
        else if (n < 1000) {
            result = ones[n / 100] + " жүз";
            if (n / 100 == 1)
                result = "жүз";
            if (n % 100 != 0)
                result += " " + convert(n % 100);
        }
        else if (n < 1000000) {
            result = convert(n / 1000) + " миң";
            if (n / 1000 == 1)
                result = "миң";
            if (n % 1000 != 0)
                result += " " + convert(n % 1000);
        }
        else {
            result = "бир миллион";
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Сан киргизиңиз: ");
        int n = in.nextInt();

        if (n >= 0 && n <= 1000000) {
            String answer = convert(n);
            System.out.println(answer);
        } else {
            System.out.println("Ката!");
        }


    }
}

