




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

    // 1 function
    static String getOne(int n) {
        return ones[n];
    }

    // 2 function
    static String getTen(int n) {
        return tens[n];
    }

    // 3 function
    static String convertOnes(int n) {
        return getOne(n);
    }

    // 4 function
    static String convertTens(int n) {
        String result = getTen(n / 10);

        if (n % 10 != 0) {
            result += " " + getOne(n % 10);
        }

        return result;
    }

    // 5 function
    static String convertHundreds(int n) {
        String result = "";

        if (n / 100 == 1) {
            result = "жүз";
        } else {
            result = getOne(n / 100) + " жүз";
        }

        if (n % 100 != 0) {
            result += " " + convert(n % 100);
        }

        return result;
    }

    // 6 function
    static String convertThousands(int n) {
        String result = "";

        if (n / 1000 == 1) {
            result = "миң";
        } else {
            result = convert(n / 1000) + " миң";
        }

        if (n % 1000 != 0) {
            result += " " + convert(n % 1000);
        }

        return result;
    }

    // 7 function
    static String convertMillion() {
        return "бир миллион";
    }

    // 8 function
    static String convert(int n) {

        if (n < 10) {
            return convertOnes(n);
        }

        if (n < 100) {
            return convertTens(n);
        }

        if (n < 1000) {
            return convertHundreds(n);
        }

        if (n < 1000000) {
            return convertThousands(n);
        }

        return convertMillion();
    }

    // 9 function
    static boolean isValid(int n) {
        return n >= 0 && n <= 1000000;
    }

    // 10 function
    static void printResult(int n) {
        System.out.println("Сөз менен: " + convert(n));
    }

    // 11 function
    static void startProgram() {
        Scanner in = new Scanner(System.in);

        System.out.print("Санды киргизиңиз: ");
        int n = in.nextInt();

        if (isValid(n)) {
            printResult(n);
        } else {
            System.out.println("Ката! 0 - 1000000 арасында сан киргизиңиз.");
        }


    }

    public static void main(String[] args) {
        startProgram();
    }
}
