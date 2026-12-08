package dev.ronaldotavares.java21.weekly;

import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;

/** Code snippets for the Portuguese weekly meeting on December 8, 2026. */
public class Portuguese20261208 {
    public static void main(String[] args) throws Exception {
        // The original lock example may hang. Run it in a separate JVM with
        // argument "lock"; do not repair its intentionally unbalanced unlock.
        if (args.length == 1 && "lock".equals(args[0])) {
            question5();
            return;
        }
        question1();
        question2();
        question3();
        question4();
        System.out.println("\nquestion5: run with argument 'lock' (may hang).");
        reserve1();
        reserve2();
    }

    // A: the successful break test increments i to 22; var-- then leaves 19.
    /*
     * Original question (English):
     * What will the following program print?
     * 
     * class Test{
     *    public static void main(String args[]){
     *       int var = 20, i=0;
     *       do{
     *          while(true){
     *          if( i++ > var) break;
     *          }
     *       }while(i<var--);
     *       System.out.println(var);
     *    }
     * }
     * 
     * A. 19
     * B. 20
     * C. 21
     * D. 22
     * E. It will enter an infinite loop.
     * F. It will not compile due to the variable named var.
     */
    private static void question1() {
        System.out.println("\nquestion1");
        LoopExample.Test.main(null);
    }

    static class LoopExample {
        static class Test{
           public static void main(String args[]){
              int var = 20, i=0;
              do{
                 while(true){
                 if( i++ > var) break;
                 }
              }while(i<var--);
              System.out.println(var);
           }
        }
    }

    // B: a b c 2 3 4 1, one value per line.
    /*
     * Original question (English):
     * What will the following program print?
     * 
     * public class InitTest{
     *    public InitTest(){
     *       s1 = sM1("1");
     *    }
     *    static String s1 = sM1("a");
     *    String s3 = sM1("2");{
     *       s1 = sM1("3");
     *    }
     *    static{
     *       s1 = sM1("b");
     *    }
     *    static String s2 = sM1("c");
     *    String s4 = sM1("4");
     *     public static void main(String args[]){
     *         InitTest it = new InitTest();
     *     }
     *     private static String sM1(String s){
     *        System.out.println(s);  return s;
     *     }
     * }
     * 
     * A. The program will not compile.
     * B. It will print : a b c 2 3 4 1
     * C. It will print : 2 3 4 1 a b c
     * D. It will print : 1 a 2 3 b c 4
     * E. It will print : 1 a b c 2 3 4
     */
    private static void question2() {
        System.out.println("\nquestion2");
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
           System.out.println(s);  return s;
        }
    }

    // A and C compile. Each alternative belongs to a separate namespace.
    // The original invalid alternatives are preserved in the question below.
    /*
     * Original question (English):
     * Identify the valid enum declarations.
     * 
     * A. enum Pets implements java.io.Serializable
     *     {
     *        DOG("D"), CAT("C"), FISH("F");
     *        String name;
     *        Pets(String s) { }
     *        public String getData(){ return name; }
     *     }
     * B. enum Pets
     *     {
     *        DOG("D"), CAT("C"), FISH("F");
     *        static String prefix = "I am ";
     *        String name;
     *        Pets(String s) { name = prefix + s;}
     *        public String getData(){ return name; }
     *     }
     * C. public enum Pets
     *     {
     *        DOG(1, "D"),
     *        CAT(2, "C")
     *        {
     *             public String getData(){ return type+name; }
     *        },
     *        FISH(3, "F");
     *        int type;
     *        String name;
     *        Pets(int t, String s) { this.name = s; this.type = t;}
     *        public String getData(){ return name+type; }
     *     }
     * D. enum Pets
     *     {
     *        String name;
     *        DOG("D"), CAT("C"), FISH("F");
     *        Pets(String s) { name = s;}
     *     }
     * E. enum Pets
     *     {
     *        DOG("D"), CAT("C"), FISH("F");
     *        String name;
     *        public Pets(String s) { }
     *        public String getData(){ return name; }
     *     }
     * F. enum Pets
     *     {
     *        DOG("D"), CAT("C"), FISH("F");
     *        var name;
     *        Pets(String s) { name = s; }
     *        public String getData(){ return (String) name; }
     *     }
     */
    private static void question3() {
        System.out.println("\nquestion3");
        System.out.println("A: " + EnumOptionA.Pets.DOG.getData());
        System.out.println("C: " + EnumOptionC.Pets.CAT.getData());
    }

    static class EnumOptionA {
        enum Pets implements java.io.Serializable
        {
           DOG("D"), CAT("C"), FISH("F");
           String name;
           Pets(String s) { }
           public String getData(){ return name; }
        }
    }

    static class EnumOptionC {
        public enum Pets
        {
           DOG(1, "D"),
           CAT(2, "C")
           {
                public String getData(){ return type+name; }
           },
           FISH(3, "F");
           int type;
           String name;
           Pets(int t, String s) { this.name = s; this.type = t;}
           public String getData(){ return name+type; }
        }
    }

    // A and C: Course::printPassPercent and comparisonCode::equals fit.
    // B is a valid method reference in isolation, but expects String, not Course.
    /*
     * Original question (English):
     * Given a Course class with appropriate constructor and methods and the following code:
     * 
     * List<Course> s1 = //create a list with a few Course objects
     * String testCategory = "Java";
     * Integer comparisonCode = 0;
     * long l = s1.stream()
     *         .peek(new Consumer<Course>(){
     *                     public void accept(Course c){
     *                          c.printPassPercent();
     *                     }})
     *         .map(c -> testCategory.compareToIgnoreCase(c.getCategory()))
     *         .filter(a->comparisonCode.equals(a))
     *         .count();
     * System.out.println(l);
     * 
     * Which of the method arguments can be changed to use method references?
     * 
     * A. Course::printPassPercent
     * B. testCategory::compareToIgnoreCase
     * C. comparisonCode::equals
     * D. comparisonCode::equals(0)
     * E. Integer::equals(comparisonCode)
     * F. Course::getId == comparisonCode
     */
    private static void question4() {
        System.out.println("\nquestion4");
        // Only the source's placeholder list initializer is replaced by fixtures.
        List<Course> s1 = List.of(new Course("Java"), new Course("SQL"));
        String testCategory = "Java";
        Integer comparisonCode = 0;
        long l = s1.stream()
                .peek(new Consumer<Course>(){
                            public void accept(Course c){
                                 c.printPassPercent();
                            }})
                .map(c -> testCategory.compareToIgnoreCase(c.getCategory()))
                .filter(a->comparisonCode.equals(a))
                .count();
        System.out.println(l);
    }

    // Fixture implementing the constructor/accessors assumed by the source.
    static class Course {
        private final String category;

        Course(String category) {
            this.category = category;
        }

        public String getCategory() {
            return category;
        }

        public void printPassPercent() {
            System.out.println("Pass percent for " + category);
        }
    }

    // C and D: either main prints an empty line, or main blocks on the lock.
    // This intentionally retains the original platform thread and missing unlock.
    /*
     * Original question (English):
     * Given:
     * 
     * class T extends Thread
     * {
     *    public static Lock lock = new ReentrantLock();
     * 
     *    public T(String name){ super(name); }
     * 
     *    static StringBuilder data = new StringBuilder();
     * 
     *    public void run()
     *    {
     *         if(lock.tryLock()){
     *             try{
     *                 lock.lock();
     *                 data.append("hello");
     *             }finally{
     *                 lock.unlock();
     *             }
     *         }
     *    }
     * }
     * public class TestClass
     * {
     *    public static void main(String args[]) throws Exception
     *    {
     *       T t1 = new T("T1");
     *       t1.start();
     *       try{
     *         t1.lock.lock();
     *         System.out.println(t1.data);
     *       }finally{
     *           t1.lock.unlock();
     *       }
     * 
     *    }
     * }
     * 
     * Identify correct statement(s) about the above code.
     * 
     * A. It may print hello and end.
     * B. It may print hello but the program will not end (i.e. it will hang).
     * C. It will never print hello.
     * D. The program will either hang or it will terminate after printing an empty string.
     * E. It may print an empty string and then hang.
     */
    private static void question5() throws Exception {
        System.out.println("\nquestion5");
        LockExample.TestClass.main(null);
    }

    static class LockExample {
        static class T extends Thread
        {
           public static Lock lock = new ReentrantLock();

           public T(String name){ super(name); }

           static StringBuilder data = new StringBuilder();

           public void run()
           {
                if(lock.tryLock()){
                    try{
                        lock.lock();
                        data.append("hello");
                    }finally{
                        lock.unlock();
                    }
                }
           }
        }
        public static class TestClass
        {
           public static void main(String args[]) throws Exception
           {
              T t1 = new T("T1");
              t1.start();
              try{
                t1.lock.lock();
                System.out.println(t1.data);
              }finally{
                  t1.lock.unlock();
              }

           }
        }
    }

    // C: FileNotFoundException is the most specific applicable overload.
    /*
     * Original question (English):
     * Consider the following code:
     * 
     * public class TestClass{
     *    public void method(Object o){
     *       System.out.println("Object Version");
     *    }
     *    public void method(java.io.FileNotFoundException s){
     *       System.out.println("java.io.FileNotFoundException Version");
     *    }
     *    public void method(java.io.IOException s){
     *       System.out.println("IOException Version");
     *    }
     *    public static void main(String args[]){
     *       TestClass tc = new TestClass();
     *       tc.method(null);
     *    }
     * }
     * 
     * What would be the output when the above program is compiled and run?
     * (Assume that FileNotFoundException is a subclass of IOException, which in turn is a subclass of Exception)
     * 
     * A. It will print Object Version
     * B. It will print java.io.IOException Version
     * C. It will print java.io.FileNotFoundException Version
     * D. It will not compile.
     * E. It will throw an exception at runtime.
     */
    private static void reserve1() {
        System.out.println("\nreserve1");
        OverloadExample.TestClass.main(null);
    }

    static class OverloadExample {
        public static class TestClass{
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
              TestClass tc = new TestClass();
              tc.method(null);
           }
        }
    }

    // E: a public static provider() method can replace the provider constructor.
    // This is the original module descriptor, not a simulated module-layer test.
    /*
     * Original question (English):
     * Given:
     * module abc.print{
     *    requires org.pdf;
     *    provides org.pdf.Print with com.abc.print.PrintImpl;
     * }
     * 
     * Identify correct statements about the above module.
     * 
     * A. org.pdf.Print must be an interface.
     * B. org.pdf.Print must be an interface or an abstract class.
     * C. com.abc.print.PrintImpl must have a no-args constructor.
     * D. com.abc.print.PrintImpl must implement (or extend) org.pdf.Print.
     * E. None of the above are correct.
     */
    private static void reserve2() {
        System.out.println("\nreserve2");
        System.out.println("""
                module abc.print{
                   requires org.pdf;
                   provides org.pdf.Print with com.abc.print.PrintImpl;
                }
                """);
        System.out.println("E. None of the above are correct.");
    }
}
