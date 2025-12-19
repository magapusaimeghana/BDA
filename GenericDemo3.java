class PairUtil {
    public <K, V> void printPair(K key, V value) {
        System.out.println(key + " : " + value);
    }
}
public class GenericDemo3 {
    public static void main(String[] args) {
        PairUtil pu = new PairUtil();
        pu.printPair("Age", 25);
        pu.printPair(1001, "Student");
    }
}
