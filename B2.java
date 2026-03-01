import java.util.*;

public class B2 {
    public static void main(String[] args) {
        Set<String> waitingList = new LinkedHashSet<>();

        waitingList.add("Nguyễn Văn A – Yên Bái");
        waitingList.add("Trần Thị B – Thái Bình");
        waitingList.add("Nguyễn Văn A – Yên Bái");
        waitingList.add("Lê Văn C – Hưng Yên");

        System.out.println("Danh sách gọi khám:");
        for (String name : waitingList) {
            System.out.println(name);
        }
    }
}