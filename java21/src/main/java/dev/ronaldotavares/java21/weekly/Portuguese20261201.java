package dev.ronaldotavares.java21.weekly;

import java.io.BufferedReader;
import java.io.FileReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.MessageFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Locale;
import java.util.ResourceBundle;

/** Code snippets for the Portuguese weekly meeting on December 1, 2026. */
public class Portuguese20261201 {
    public static void main(String[] args) throws Exception {
        question1();
        question2();
        question3();
        question4();
        question5();
        reserve1();
        reserve2();
    }

    // B and E compile. Covering both conditions with guards does not establish
    // exhaustiveness; a null case does not cover the remaining non-null inputs.
    private static void question1() {
        System.out.println("\nquestion1");
        PointPatterns patterns = new PointPatterns();
        System.out.println("B: " + patterns.testPoint2(new Point(2, 1)));
        System.out.println("E: " + patterns.testPoint4(new Point(1, 2)));
        try {
            patterns.testPoint2(null);
        } catch (NullPointerException exception) {
            System.out.println("B with null: " + exception.getClass().getSimpleName());
        }
    }

    record Point(int x, int y){};

    static class PointPatterns {
        public boolean testPoint2(Point p){
            return switch(p){
                case Point(var x, var y) when x>y -> true;
                default -> false;
            };
        }

        public boolean testPoint4(Point p){
            return switch(p){
                case Point p1 when p1.x()>p1.y() -> true;
                case Point(var x, var y) -> false;
            };
        }

        // The original non-compiling alternatives are kept commented out.
        // A:
        // public boolean testPoint1(Point p){
        //     return switch(p){
        //         case Point(var x, var y) when x>y -> true;
        //         null -> false;
        //     };
        // }
        // C:
        // public boolean testPoint3(Point p){
        //     return switch(p){
        //         case Point(var x, var y) when x>y -> true;
        //         case Point(var x, var y) when x<=y -> false;
        //     };
        // }
        // D:
        // public boolean testPoint5(Point p){
        //     return switch(p){
        //         case Point(var x, var y) when x>y -> true;
        //         case Point(var x, var y) when x<=y -> false;
        //         case null -> false;
        //     };
        // }
    }

    // B: Comparator.compare takes two objects; Comparable.compareTo takes one.
    private static void question2() {
        System.out.println("\nquestion2");
        SortTest.main(null);
    }

    static class Person{
        String name;
        String dob;
        public Person(String name, String dob){
            this.name = name; this.dob = dob;
        }
    }

    static class SortTest {
        public static void main(String[] args) {
            ArrayList<Person> al = new ArrayList<>();
            al.add(new Person("Paul", "01012000"));
            al.add(new Person("Peter", "01011990"));
            al.add(new Person("Patrick", "01012002"));

            // Original option B inserted at INSERT CODE HERE.
            Collections.sort(al, new Comparator<Person>(){
                public int compare(Person o1, Person o2) {
                    return o1.dob.compareTo(o2.dob);
                }
            });

            for(Person a : al) System.out.println(a.name+" "+ a.dob);
        }
        // A and C use Comparable but implement compare(Person, Person).
        // C and D also call String.compare, which does not exist.
        // The source compares dob strings, not parsed dates; retain that behavior.
    }

    // C: fr_FR is not a fallback candidate for fr. The default en_GB search
    // finds the English bundle, while currency formatting also uses en_GB.
    private static void question3() {
        System.out.println("\nquestion3");
        Locale original = Locale.getDefault();
        Locale display = Locale.getDefault(Locale.Category.DISPLAY);
        Locale format = Locale.getDefault(Locale.Category.FORMAT);
        try {
            showBalance("Bob");
        } finally {
            Locale.setDefault(original);
            Locale.setDefault(Locale.Category.DISPLAY, display);
            Locale.setDefault(Locale.Category.FORMAT, format);
        }
    }

    public static void showBalance(String ownerName){
        Locale.setDefault(Locale.of("en", "GB"));
        // Only the bundle base name is namespaced to avoid loading the previous
        // meeting's msgs_fr.properties and msgs_en_GB.properties by accident.
        ResourceBundle rb = ResourceBundle.getBundle("weekly.portuguese20261201.msgs", Locale.of("fr"));
        String message = rb.getString("accountinfo");
        message = MessageFormat.format(message, ownerName, NumberFormat.getCurrencyInstance().format(100));
        System.out.println(message);
    }

    // C: wrap FileReader in BufferedReader and use readLine().
    private static void question4() throws Exception {
        System.out.println("\nquestion4");
        Path file = Files.createTempFile("weekly-reader-", ".txt");
        try {
            Files.writeString(file, "AB\nCD");
            reader(file.toString());
            System.out.println("Using BufferedReader.readLine():");
            try (var fr = new FileReader(file.toFile());
                 var br = new BufferedReader(fr)) {
                String line;
                while ((line = br.readLine()) != null) {
                    System.out.println(line);
                }
            }
        } finally {
            Files.deleteIfExists(file);
        }
    }

    // The original method, unchanged. read() returns int character values.
    public static void reader(String fileName1) throws Exception{
        try (var fr = new FileReader(fileName1);) {
            int charRead = 0;
            while ((charRead = fr.read()) != -1) {
                System.out.println("Read char " + charRead);
            }
        }
    }

    // B: static initialization in textual order, then instance initialization,
    // then the constructor. Keep all assignments and blocks in their original order.
    private static void question5() {
        System.out.println("\nquestion5");
        InitTest.main(null);
    }

    public static class InitTest{
        public InitTest(){
            s1 = sM1("1");
        }
        static String s1 = sM1("a");
        String s3 = sM1("2");{
            s1 = sM1("3");
        }
        static{
            s1 = sM1("b");
        }
        static String s2 = sM1("c");
        String s4 = sM1("4");
        public static void main(String args[]){
            InitTest it = new InitTest();
        }
        private static String sM1(String s){
            System.out.println(s); return s;
        }
    }

    // C: null matches all overloads; FileNotFoundException is most specific.
    private static void reserve1() {
        System.out.println("\nreserve1");
        OverloadTest.main(null);
    }

    public static class OverloadTest{
        public void method(Object o){
            System.out.println("Object Version");
        }
        public void method(java.io.FileNotFoundException s){
            System.out.println("java.io.FileNotFoundException Version");
        }
        public void method(java.io.IOException s){
            System.out.println("IOException Version");
        }
        public static void main(String args[]){
            OverloadTest tc = new OverloadTest();
            tc.method(null);
        }
    }

    // E: a modular provider can use public static provider() rather than a
    // public no-arg constructor, and need not itself be a subtype of the service.
    private static void reserve2() {
        System.out.println("\nreserve2");
        // A module declaration belongs in module-info.java, not in this class.
        System.out.println("""
                module abc.print{
                   requires org.pdf;
                   provides org.pdf.Print with com.abc.print.PrintImpl;
                }
                """);
        System.out.println("E. None of the above are correct.");
        System.out.println("The service need not be an interface or an abstract class.");
        System.out.println("A public static provider() method can supply the service.");
        System.out.println("The provider class then needs neither a no-arg constructor nor service inheritance.");
        // This helper illustrates a provider method, not an actual module layer.
        System.out.println("Illustrative factory result: " + PrintImpl.provider().getClass().getSimpleName());
    }

    public static class Print { }

    public static class PrintImpl {
        private PrintImpl(String ignored) { }

        public static Print provider() {
            return new Print();
        }
    }
}
