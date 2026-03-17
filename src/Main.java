import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {

//        EXERCISE 1
//        System.out.println("Inserisci il numero di parole che vuoi inserire");
        Scanner scanner = new Scanner(System.in);

//
//        int arrayLenght = Integer.parseInt(scanner.nextLine());
//
//        HashSet<String> list1 = new HashSet<>();
//        for (int i = 0; i < arrayLenght; i++) {
//            System.out.println("Inserisci la parola");
//            String inputWord = scanner.nextLine();
//            if (list1.add(inputWord)) {
//                list1.add(inputWord);
//            } else {
//                System.out.println("La parola: " + inputWord + " è già stata inserita");
//            }
//        }
//        System.out.println("hai salvato " + list1.size() + " parole diverse");
//        System.out.println(list1.stream().toList());

//        EXERCISE 2
//        ArrayList<Integer> randomNums = randomNums(10);
//        System.out.println(randomNums.stream().toList());
//        System.out.println(randomNumsPlus(randomNums));
//        randomNumsSelection(randomNums, true);
//        randomNumsSelection(randomNums, false);

    }

    //        EXERCISE 2
    public static ArrayList<Integer> randomNums(int numberOfRandoms) {
        ArrayList<Integer> randomNums = new ArrayList<>();
        Random random = new Random();
        for (int i = 0; i < numberOfRandoms; i++) {
            randomNums.add(random.nextInt(0, 100));
        }
        return randomNums;
    }

    public static ArrayList<Integer> randomNumsPlus(ArrayList<Integer> randomNums) {
        for (int i = randomNums.size() - 1; i >= 0; i--) {
            int n = randomNums.get(i);
            randomNums.add(n);
        }
        return randomNums;
    }

    public static void randomNumsSelection(ArrayList<Integer> randomNums, boolean evenOdd) {
        ArrayList<Integer> numbers = new ArrayList<>();
        if (evenOdd) {
            for (int i = 0; i < randomNums.size(); i++) {
                int evenTest = randomNums.get(i) % 2;
                if (evenTest == 0) {
                    numbers.add(randomNums.get(i));
                }
            }
            System.out.println("I numeri pari sono: " + numbers.stream().toList());
        } else {
            for (int i = 0; i < randomNums.size(); i++) {
                int evenTest = randomNums.get(i) % 2;
                if (evenTest == 1) {
                    numbers.add(randomNums.get(i));
                }
            }
            System.out.println("I numeri dispari sono: " + numbers.stream().toList());
        }
    }
}
