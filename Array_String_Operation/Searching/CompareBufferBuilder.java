public class CompareBufferBuilder {
    public static void main(String[] args) {

        int limit = 1000000;

        long start1 = System.nanoTime();
        StringBuffer sbf = new StringBuffer();
        for (int i = 0; i < limit; i++) {
            sbf.append("hello");
        }
        long end1 = System.nanoTime();
        long bufferTime = end1 - start1;

        long start2 = System.nanoTime();
        StringBuilder sbd = new StringBuilder();
        for (int i = 0; i < limit; i++) {
            sbd.append("hello");
        }
        long end2 = System.nanoTime();
        long builderTime = end2 - start2;

        System.out.println("StringBuffer time: " + bufferTime);
        System.out.println("StringBuilder time: " + builderTime);
    }
}
