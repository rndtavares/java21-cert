package dev.ronaldotavares.java21.weekly;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;

/** Code snippets for the English weekly meeting on November 26, 2026. */
public class English20261126 {
    public static void main(String[] args) throws Exception {
        question1();
        question2();
        question3();
        question4();
        question5();
        reserve1();
        reserve2();
    }

    // The last reference is removed at //5. Eligibility does not force collection.
    private static void question1() {
        System.out.println("\nquestion1");
        System.out.println(new GarbageCollectionTest().getObject());
    }

    static class GarbageCollectionTest {
        public Object getObject(){
            Object obj = new String("aaaaa");   //1
            Object objArr[] = new Object[1]; //2
            objArr[0] = obj; //3
            obj = null;      //4
            objArr[0] = null;//5
            return obj;      //6
        }
    }

    // Exact Integer match, then primitive widening to long. Answers A and D.
    private static void question2() {
        System.out.println("\nquestion2");
        OverloadTest.main(null);
        // B: removing the Integer and long overloads selects int... for both calls.
        // C: removing Long leaves Integer and long selected, not int....
        // D: keeping only probe(Long) makes both calls fail to compile.
        // E: keeping long and Long selects long for both calls.
    }

    static class OverloadTest {
        void probe(int... x) { System.out.println("In ..."); } //1
        void probe(Integer x) { System.out.println("In Integer"); } //2
        void probe(long x) { System.out.println("In long"); } //3
        void probe(Long x) { System.out.println("In LONG"); } //4

        public static void main(String[] args){
            Integer a = 4; new OverloadTest().probe(a); //5
            int b = 4; new OverloadTest().probe(b); //6
        }
    }

    // C and D compile. The original alternatives use empty lists, so executing
    // get(0) throws; the harness catches that without adding elements to the code.
    private static void question3() {
        System.out.println("\nquestion3");
        try {
            ArrayList<SUV> al3 = new ArrayList<>();
            Drivable d1 = al3.get(0);
        } catch (IndexOutOfBoundsException exception) {
            System.out.println("C compiles; empty-list get(0): " + exception.getClass().getSimpleName());
        }
        try {
            ArrayList<SUV> al4 = new ArrayList<>();
            Car c2 = al4.get(0);
        } catch (IndexOutOfBoundsException exception) {
            System.out.println("D compiles; empty-list get(0): " + exception.getClass().getSimpleName());
        }

        // The following original alternatives do not compile:
        // A: ArrayList<Vehicle> al1 = new ArrayList<>(); SUV s = al1.get(0);
        // B: ArrayList<Drivable> al2 = new ArrayList<>(); Car c1 = al2.get(0);
        // E: ArrayList<Vehicle> al5 = new ArrayList<>(); Drivable d2 = al5.get(0);
    }

    abstract static class Vehicle{ }
    interface Drivable{ }
    static class Car extends Vehicle implements Drivable{ }
    static class SUV extends Car { }

    // E: relativize cannot combine a relative path with an absolute path.
    private static void question4() {
        System.out.println("\nquestion4");
        try {
            Path p1 = Paths.get("photos/goa");
            Path p2 = Paths.get("/index.html");
            Path p3 = p1.relativize(p2);
            System.out.println(p3);
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getClass().getName());
        }
    }

    // A and C compile. Runtime arguments cannot remove the checked exception
    // declared by m2() from compile-time analysis of the try block.
    private static void question5() {
        System.out.println("\nquestion5");
        // Run with one argument, as stipulated in the question. A compiles but
        // does not catch the unchecked exception; C compiles and catches it.
        try {
            Scrap.main(new String[]{"argument"});
        } catch (IndexOutOfBoundsException exception) {
            System.out.println("A compiles; m3() throws " + exception.getClass().getSimpleName());
        }
        ScrapOptionC.main(new String[]{"argument"});
        System.out.println("C compiles and catches IndexOutOfBoundsException.");
        // B and D catch FileNotFoundException, not the declared IOException.
        // E catches only RuntimeException and leaves IOException unhandled.
        // F has an inner ordinary try with neither catch nor finally: invalid.
    }

    // Original snippet with option A inserted at INSERT CODE HERE.
    static class Scrap {
        public static void main(String[] args) {
            try{
                if(args.length == 0) m2(); else m3();
            }
            catch(IOException e){ }
        }

        public static void m2() throws IOException {
            throw new FileNotFoundException(); }

        public static void m3() throws IndexOutOfBoundsException{
            throw new IndexOutOfBoundsException(); }
    }

    // Same snippet, independently compiled with option C inserted.
    static class ScrapOptionC {
        public static void main(String[] args) {
            try{
                if(args.length == 0) m2(); else m3();
            }
            catch(IOException|IndexOutOfBoundsException e){ }
        }

        public static void m2() throws IOException {
            throw new FileNotFoundException(); }

        public static void m3() throws IndexOutOfBoundsException{
            throw new IndexOutOfBoundsException(); }
    }

    // C: Debt inherits Instrument.reset(), which Bond can invoke via super.
    private static void reserve1() {
        System.out.println("\nreserve1");
        ZCBond.main(null);
    }

    interface Instrument{
        default void reset(){
            System.out.println("In Instrument");
        }
    }

    static class Debt implements Instrument{ }

    static class Bond extends Debt{
        public void reset(){
            super.reset();
            System.out.println("In Bond");
        }
    }

    static class ZCBond extends Bond{
        ZCBond(){
            reset();
        }
        public void reset(){
            super.reset();
            System.out.println("In ZCBond");
        }

        public static void main(String args[]){
            Instrument i = new ZCBond();
        }
    }

    // C: defaultReadObject restores id, but the transient date remains null
    // until it is assigned manually. Only the Windows path is adapted here.
    private static void reserve2() throws IOException, ClassNotFoundException {
        System.out.println("\nreserve2");
        Path file = Files.createTempFile("weekly-data-", ".ser");
        try {
            Data d = new Data(10, LocalDate.of(2024, 10, 10));
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file.toFile()));
            oos.writeObject(d); oos.close();

            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file.toFile()))) {
                d = (Data) ois.readObject();
                System.out.println(d);
            }
        } finally {
            Files.deleteIfExists(file);
        }
    }

    static class Data implements Serializable{
        int id = 20;
        static LocalDate dummyDate = LocalDate.of(2000, 01, 01);
        transient LocalDate ld = LocalDate.of(2010, 01, 01);

        private void readObject(ObjectInputStream stream)
              throws IOException, ClassNotFoundException {
            System.out.println("in readObject before " +id+" "+ld);
            stream.defaultReadObject();
            System.out.println("in readObject after " + id+" "+ld);
            ld = dummyDate;
        }
        public Data(int id, LocalDate ld){
            this.id = id; this.ld = ld;
        }
        public String toString(){
            return "Data "+id+" "+ld;
        }
    }
}
