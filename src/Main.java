import entities.Ex3;

import java.util.*;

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
        ArrayList<Integer> randomNums = randomNums(10);
        System.out.println(randomNums.stream().toList());
        System.out.println(randomNumsPlus(randomNums));
        randomNumsSelection(randomNums, true);
        randomNumsSelection(randomNums, false);

//        EXERCISE 3
//        HashMap<String, String> contacts = new HashMap<>();
//        Ex3 contact1 = new Ex3("marco", "3459428237");
//        Ex3 contact2 = new Ex3("luca", "343453454");
//        Ex3 contact3 = new Ex3("paola", "3459645656");
//        Ex3 contact4 = new Ex3("francesca", "3451233455");
//
//        addContact(contacts, contact1);
//        addContact(contacts, contact2);
//        addContact(contacts, contact3);
//        addContact(contacts, contact4);
//        removeContactByName(contacts, "Luca");
//        searchByTelNum(contacts, "3459645656");
//        searchByName(contacts, "Paola");
//        printContacts(contacts);

    }

    //        EXERCISE 2
    public static ArrayList<Integer> randomNums(int numberOfRandoms) {
        ArrayList<Integer> randomNums = new ArrayList<>();
        Random random = new Random();
        for (int i = 0; i < numberOfRandoms; i++) {
            randomNums.add(random.nextInt(0, 100));
        }
        Collections.sort(randomNums);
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

    //    EXERCISE 3 // I METODI DOVEVANO ESSERE FATTI DENTRO LA CLASSE!!!
    public static void addContact(HashMap<String, String> contacts, Ex3 newContact) {
        contacts.put(newContact.getName(), newContact.getTelNum());
        System.out.println(contacts);
    }

    public static void removeContactByName(HashMap<String, String> contacts, String name) {
        contacts.remove(name.toLowerCase());
        System.out.println(contacts);
    }

    public static void searchByTelNum(HashMap<String, String> contacts, String telNum) {
        Set<String> keyList = contacts.keySet();
        for (String key : keyList)
            if (Objects.equals(contacts.get(key), telNum)) {
                System.out.println("Il numero: " + contacts.get(key));
                System.out.println("Appartiene a " + key);
            }
    }

    public static void searchByName(HashMap<String, String> contacts, String name) {
        System.out.println("Il numero di " + name + " è:");
        String relativeNum = contacts.get(name.toLowerCase());
        if (relativeNum != null) System.out.println(relativeNum);
    }

    public static void printContacts(HashMap<String, String> contacts) {
        Set<String> keyList = contacts.keySet();
        for (String key : keyList) {
            System.out.println("--------------------------");
            System.out.println("Nome: " + key);
            System.out.println("Numero: " + contacts.get(key));

        }
    }

}
