import java.io.RandomAccessFile;
import java.util.Stack;

class Ulyanov7_6 {
    public static void main(String[] args) throws Exception {
        Stack<Long> offsets = new Stack<>();
        try (RandomAccessFile file = new RandomAccessFile("input01.bin", "r")) {
            while (file.getFilePointer() < file.length()) {
                offsets.push(file.getFilePointer());
                file.readUTF();
            }
            long[] index = offsets.stream().mapToLong(Long::longValue).toArray();
            int record = args.length == 0 ? 1 : Integer.parseInt(args[0]);
            if (record < 1 || record > index.length) {
                System.out.println("Такого запису немає.");
                return;
            }
            file.seek(index[record - 1]);
            System.out.println(file.readUTF());
        }
    }

}
