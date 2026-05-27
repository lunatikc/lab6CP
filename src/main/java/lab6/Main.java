package lab6;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.function.*;

public class Main {
    public static void main(String[] args) {
        // 1. Створення списку
        ArrayList<Planet> files = new ArrayList<>();
        files.add(new Planet(1, "report.pdf", 12000));
        files.add(new Planet(2, "photo.jpg", 850));
        files.add(new Planet(3, "archive.zip", 3000));
        files.add(new Planet(4, "notes.txt", 4500));
        System.out.println("=== 1. INITIAL LIST ===");
        files.forEach(System.out::println);
        // 2. Звичайний інтерфейс (анонімний клас)
        System.out.println("\n=== 2. CUSTOM INTERFACE (ANONYMOUS CLASS) ===");
        Printer<Planet> printerAnon = new Printer<Planet>() {
            @Override
            public void print(Planet f) {
                System.out.println("Anonymous print -> " + f.getName());
            }
        };
        files.forEach(printerAnon::print);
        // 3. Lambda-реалізація інтерфейсу
        System.out.println("\n=== 3. CUSTOM INTERFACE (LAMBDA) ===");
        Printer<Planet> printerLambda =
                f -> System.out.println("Lambda print -> " + f.getName());
        files.forEach(printerLambda::print);
        // 4. Сортування
        System.out.println("\n=== 4. SORT BY radius ===");
        files.sort(Comparator.comparingInt(Planet::getRadius));
        files.forEach(System.out::println);
        // 5. Фільтрація (size >= 100)
        System.out.println("\n=== 5. FILTER (radius >= 3000) ===");
        Predicate<Planet> largeFile =
                f -> f.getRadius() >= 3000;
        ArrayList<Planet> filtered = new ArrayList<>(files);
        filtered.removeIf(f -> !largeFile.test(f));
        filtered.forEach(System.out::println);
        // 6. Демонстрація стандартних інтерфейсів
        System.out.println("\n=== 6. FUNCTIONAL INTERFACES DEMO ===");
        // Function
        Function<Planet, Integer> getSize =
                Planet::getRadius;
        System.out.println("Sizes of filtered files:");
        filtered.forEach(f ->
                System.out.println(f.getName() + " -> " + getSize.apply(f) +
                        "MB"));
        // Consumer
        Consumer<Planet> namePrinter =
                f -> System.out.println("File name: " + f.getName());
        System.out.println("\nConsumer demo:");
        filtered.forEach(namePrinter);
        // Supplier
        Supplier<Planet> defaultFile =
                () -> new Planet(0, "default.txt", 10);
        System.out.println("\nSupplier demo:");
        System.out.println(defaultFile.get());
        // 7. Method reference
        System.out.println("\n=== 7. METHOD REFERENCE ===");
        filtered.forEach(System.out::println);
    }
}
