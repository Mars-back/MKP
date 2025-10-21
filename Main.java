import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        final String INITIAL_TEXT = "Це повідомлення      для демонстрації патерну Декоратор.";
        Scanner scanner = new Scanner(System.in);

        while (true)
        {
            System.out.println("\n=== Система обробки повідомлень (Декоратор) ===");
            System.out.println("1. Поетапна демонстрація (Стиснення -> Шифрування -> Час -> Автор)");
            System.out.println("2. Створити повідомлення з індивідуальним набором декораторів");
            System.out.println("0. Вихід");
            System.out.print("Ваш вибір: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> runSequentialDemo(INITIAL_TEXT);
                case "2" -> runCustomDemo(INITIAL_TEXT, scanner);
                case "0" -> {
                    System.out.println("Завершення роботи.");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Невірний вибір. Спробуйте ще раз.");
            }
        }
    }

    private static void runSequentialDemo(String initialText)
    {
        System.out.println("--------------------------------------------------");
        System.out.println("Початковий текст: '" + initialText + "'");

        // 1. Створення базового повідомлення
        Message message = new ChatMessage(initialText);
        System.out.println("\nБазове повідомлення:\n" + message.getContent());

        // Крок 1: Стиснення
        message = new CompressionDecorator(message);
        System.out.println("\nКрок 1: Застосовано стиснення (видалення зайвих пробілів)");
        System.out.println("Результат: " + message.getContent());

        // Крок 2: Шифрування (char_code * 3)
        message = new EncryptionDecorator(message);
        System.out.println("\nКрок 2: Застосовано шифрування (char_code * 3)");
        System.out.println("Результат: " + message.getContent());

        // Крок 3: Додавання дати та часу
        message = new TimestampDecorator(message);
        System.out.println("\nКрок 3: Додано дату та час");
        System.out.println("Результат: " + message.getContent());

        // Крок 4: Додавання автора
        message = new AuthorDecorator(message);
        System.out.println("\nКрок 4: Додано ПІБ автора");
        System.out.println("Фінальний результат: " + message.getContent());
        System.out.println("--------------------------------------------------");
    }

    private static void runCustomDemo(String initialText, Scanner scanner)
    {
        System.out.println("\nОберіть декоратори для застосування (введіть літери в порядку, наприклад 'etca'):");
        System.out.println("e - Шифрування, c - Стиснення, t - Час/Дата, a - Автор");
        System.out.print("Послідовність (наприклад, 'tca'): ");
        String sequence = scanner.nextLine().toLowerCase();

        Message message = new ChatMessage(initialText);
        System.out.println("\nБазове повідомлення: " + message.getContent());

        for (int i = 0; i < sequence.length(); i++)
        {
            char key = sequence.charAt(i);
            String decoratorName = "";

            switch (key)
            {
                case 'e' -> {
                    message = new EncryptionDecorator(message);
                    decoratorName = "Шифрування (EncryptionDecorator)";
                }
                case 'c' -> {
                    message = new CompressionDecorator(message);
                    decoratorName = "Стиснення (CompressionDecorator)";
                }
                case 't' -> {
                    message = new TimestampDecorator(message);
                    decoratorName = "Час/Дата (TimestampDecorator)";
                }
                case 'a' -> {
                    message = new AuthorDecorator(message);
                    decoratorName = "Автор (AuthorDecorator)";
                }
            }

            System.out.printf("Крок %d (%c): Застосовано %s%n", i + 1, key, decoratorName);
            System.out.println("Результат: " + message.getContent());
        }
    }
}