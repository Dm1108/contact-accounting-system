package school.sorokin.javacore;

import java.util.Scanner;

public class ContactAccountingSystem {

    private static final String[] phoneNumbers = new String[5];
    private static final String[] names = new String[5];
    private static final Scanner scanner = new Scanner(System.in);
    private static int phoneNumbersCount = 0;
    private static int namesCount = 0;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nВарианты выбора действия: \n" +
                    "1. Добавить контакт \n" +
                    "2. Просмотреть все контакты \n" +
                    "3. Найти контакт \n" +
                    "4. Удалить контакт \n" +
                    "5. Выйти");
            System.out.println("\nВведите цифру для выбора действия: ");
            while (true) {
                if (scanner.hasNextInt()) {
                    int number = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Вы ввели цифру : " + number);
                    switch (number) {
                        case 1:
                            addContact();
                            break;
                        case 2:
                            printContact(names, phoneNumbers);
                            break;
                        case 3:
                            System.out.println(findContact());
                            break;
                        case 4:
                            deleteContact();
                            break;
                        case 5:
                            System.out.println("Выход из программы");
                            System.exit(0);
                            break;
                        default:
                            System.out.println("Вы ввели цифру не из диапазона от 1 до 5. Введите цифру от 1 до 5");
                            break;
                    }
                    break;
                } else {
                    System.out.println("Вы ввели не число. Повторите ввод числа");
                    scanner.next();
                }
            }
        }
    }

    private static void addContact() {
        if (namesCount < names.length) {
            while (true) {
                System.out.println("Введите имя: ");
                String name = scanner.nextLine();
                if (name.isBlank()) {
                    System.out.println("Вы не напечатали имя. Повторите ввод имени");
                } else {
                    names[namesCount] = name;
                    namesCount++;
                    break;
                }
            }
        } else {
            System.out.println("Количество имен максимально. Новое имя добавить нельзя");
        }

        if (phoneNumbersCount < phoneNumbers.length) {
            while (true) {
                System.out.println("Введите номер телефона:");
                String phoneNumber = scanner.nextLine();
                if (phoneNumber.isBlank()) {
                    System.out.println("Вы не напечатали номер телефона. Повторите ввод номера телефона");
                } else {
                    phoneNumbers[phoneNumbersCount] = phoneNumber;
                    phoneNumbersCount++;
                    break;
                }
            }
        } else {
            System.out.println("Количество номеров телефонов максимально. Новый номер телефона добавить нельзя");
        }
    }

    private static void printContact(String[] names, String[] phoneNumbers) {
        for (int i = 0; i < namesCount; i++) {
            System.out.println((i + 1) + ". " + names[i] + " - " + phoneNumbers[i]);
        }
    }

    private static String findContact() {
        System.out.println("Введите имя: ");
        String name = scanner.nextLine();
        int index = 0;
        boolean isFound = false;
        for (int i = 0; i < names.length; i++) {
            if (names[i] != null && names[i].equalsIgnoreCase(name)) {
                index = i;
                isFound = true;
                break;
            }
        }
        return (isFound) ? (names[index] + " - " + phoneNumbers[index]) : ("Контакт с именем " + name + " не найден");
    }

    private static void deleteContact() {
        System.out.println("Введите имя для контакта, который нужно удалить");
        String name = scanner.nextLine();
        boolean isFound = false;
        int index = 0;
        for (int i = 0; i < names.length - 1; i++) {
            if (names[i] != null && names[i].equals(name)) {
                names[i] = null;
                phoneNumbers[i] = null;
                index = i;
                phoneNumbersCount--;
                namesCount--;
                isFound = true;
            }
        }

        String result = (isFound) ? "Контакт для удаления: " + name : "Имени " + name + " в списке контактов нет";
        System.out.println(result);

        if (isFound) {
            for (int i = index; i < names.length - 1; i++) {
                names[i] = names[i + 1];
                names[i + 1] = null;
                phoneNumbers[i] = phoneNumbers[i + 1];
                phoneNumbers[i + 1] = null;
            }
        }
    }
}

