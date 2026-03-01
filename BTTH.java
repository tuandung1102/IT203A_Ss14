import java.util.*;

public class BTTH {

    // ========== ABSTRACT CLASS ==========
    public static abstract class Person {
        protected String id;
        protected String name;
        protected int age;

        public Person(String id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }

        public String getId() { return id; }
        public String getName() { return name; }
        public int getAge() { return age; }

        public abstract void displayInfo();
    }

    // ========== PATIENT CLASS ==========
    public static class Patient extends Person implements Comparable<Patient> {
        private String phone;

        public Patient(String id, String name, int age, String phone) {
            super(id, name, age);
            this.phone = phone;
        }

        public void setName(String name) { this.name = name; }
        public void setAge(int age) { this.age = age; }
        public void setPhone(String phone) { this.phone = phone; }

        public String getPhone() { return phone; }

        @Override
        public int compareTo(Patient o) {
            return this.name.compareToIgnoreCase(o.name);
        }

        @Override
        public void displayInfo() {
            System.out.println(id + " - " + name + " - " + age + " - " + phone);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof Patient)) return false;
            Patient p = (Patient) obj;
            return id.equals(p.id);
        }

        @Override
        public int hashCode() {
            return id.hashCode();
        }
    }

    // ========== INTERFACE ==========
    public interface Manageable<T> {
        void add(T t);
        void update(String id);
        void delete(String id);
        void displayAll();
    }

    // ========== MEDICAL RECORD ==========
    public static class MedicalRecord {
        private String recordId;
        private String diagnosis;
        private String date;

        public MedicalRecord(String recordId, String diagnosis, String date) {
            this.recordId = recordId;
            this.diagnosis = diagnosis;
            this.date = date;
        }

        public String getRecordId() { return recordId; }
        public String getDiagnosis() { return diagnosis; }
        public String getDate() { return date; }

        public void display() {
            System.out.println(recordId + " - " + diagnosis + " - " + date);
        }
    }

    // ========== SERVICE ==========
    public static class PatientService implements Manageable<Patient> {
        private Set<Patient> patients = new HashSet<>();
        private Map<String, List<MedicalRecord>> recordMap = new HashMap<>();
        private Scanner sc;

        public PatientService(Scanner sc) {
            this.sc = sc;
        }

        @Override
        public void add(Patient p) {
            if (patients.contains(p)) {
                System.out.println("ID đã tồn tại!");
                return;
            }
            patients.add(p);
            System.out.println("Thêm thành công!");
        }

        @Override
        public void update(String id) {
            for (Patient p : patients) {
                if (p.getId().equalsIgnoreCase(id)) {
                    System.out.print("Tên mới: ");
                    p.setName(sc.nextLine());
                    System.out.print("Tuổi mới: ");
                    p.setAge(Integer.parseInt(sc.nextLine()));
                    System.out.print("SĐT mới: ");
                    p.setPhone(sc.nextLine());
                    System.out.println("Cập nhật thành công!");
                    return;
                }
            }
            System.out.println("Không tìm thấy bệnh nhân!");
        }

        @Override
        public void delete(String id) {
            patients.removeIf(p -> p.getId().equalsIgnoreCase(id));
            recordMap.remove(id);
            System.out.println("Xóa thành công!");
        }

        @Override
        public void displayAll() {
            if (patients.isEmpty()) {
                System.out.println("Danh sách trống!");
                return;
            }
            patients.forEach(Patient::displayInfo);
        }

        public void addRecord() {
            System.out.print("Nhập ID bệnh nhân: ");
            String pid = sc.nextLine();

            boolean exists = false;
            for (Patient p : patients) {
                if (p.getId().equalsIgnoreCase(pid)) {
                    exists = true;
                    break;
                }
            }
            if (!exists) {
                System.out.println("Không tồn tại bệnh nhân!");
                return;
            }

            System.out.print("Mã hồ sơ: ");
            String rid = sc.nextLine();
            System.out.print("Chẩn đoán: ");
            String dia = sc.nextLine();
            System.out.print("Ngày khám: ");
            String date = sc.nextLine();

            recordMap.putIfAbsent(pid, new ArrayList<>());
            recordMap.get(pid).add(new MedicalRecord(rid, dia, date));

            System.out.println("Thêm hồ sơ thành công!");
        }

        public void viewRecord() {
            System.out.print("Nhập ID bệnh nhân: ");
            String pid = sc.nextLine();
            List<MedicalRecord> list = recordMap.get(pid);
            if (list == null || list.isEmpty()) {
                System.out.println("Không có hồ sơ!");
                return;
            }
            list.forEach(MedicalRecord::display);
        }

        public void deleteRecord() {
            System.out.print("Nhập ID bệnh nhân: ");
            String pid = sc.nextLine();
            List<MedicalRecord> list = recordMap.get(pid);
            if (list == null) {
                System.out.println("Không có hồ sơ!");
                return;
            }
            System.out.print("Nhập mã hồ sơ cần xóa: ");
            String rid = sc.nextLine();
            list.removeIf(r -> r.getRecordId().equalsIgnoreCase(rid));
            System.out.println("Xóa thành công!");
        }

        public void searchPatient() {
            System.out.print("Nhập ID hoặc tên: ");
            String key = sc.nextLine().toLowerCase();
            patients.stream()
                    .filter(p -> p.getId().toLowerCase().contains(key)
                            || p.getName().toLowerCase().contains(key))
                    .forEach(Patient::displayInfo);
        }

        public void sortMenu() {
            List<Patient> list = new ArrayList<>(patients);
            System.out.println("1. Theo tên");
            System.out.println("2. Theo tuổi");
            System.out.println("3. Theo ID");
            System.out.print("Chọn: ");
            int c = Integer.parseInt(sc.nextLine());

            switch (c) {
                case 1:
                    Collections.sort(list);
                    break;
                case 2:
                    list.sort(Comparator.comparingInt(Patient::getAge));
                    break;
                case 3:
                    list.sort(Comparator.comparing(Patient::getId));
                    break;
                default:
                    System.out.println("Sai lựa chọn!");
                    return;
            }
            list.forEach(Patient::displayInfo);
        }
    }

    // ========== MAIN ==========
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PatientService service = new PatientService(sc);

        while (true) {
            System.out.println("\n========= QUẢN LÝ PHÒNG KHÁM =========");
            System.out.println("1. Thêm bệnh nhân");
            System.out.println("2. Cập nhật bệnh nhân");
            System.out.println("3. Xóa bệnh nhân");
            System.out.println("4. Hiển thị danh sách bệnh nhân");
            System.out.println("------------------------------------");
            System.out.println("5. Thêm hồ sơ khám bệnh");
            System.out.println("6. Xem hồ sơ theo bệnh nhân");
            System.out.println("7. Xóa hồ sơ khám");
            System.out.println("------------------------------------");
            System.out.println("8. Tìm bệnh nhân");
            System.out.println("9. Sắp xếp bệnh nhân");
            System.out.println("------------------------------------");
            System.out.println("0. Thoát chương trình");
            System.out.println("====================================");
            System.out.print("Chọn: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("ID: ");
                    String id = sc.nextLine();
                    System.out.print("Tên: ");
                    String name = sc.nextLine();
                    System.out.print("Tuổi: ");
                    int age = Integer.parseInt(sc.nextLine());
                    System.out.print("SĐT: ");
                    String phone = sc.nextLine();
                    service.add(new Patient(id, name, age, phone));
                    break;
                case 2:
                    System.out.print("Nhập ID cần sửa: ");
                    service.update(sc.nextLine());
                    break;
                case 3:
                    System.out.print("Nhập ID cần xóa: ");
                    service.delete(sc.nextLine());
                    break;
                case 4:
                    service.displayAll();
                    break;
                case 5:
                    service.addRecord();
                    break;
                case 6:
                    service.viewRecord();
                    break;
                case 7:
                    service.deleteRecord();
                    break;
                case 8:
                    service.searchPatient();
                    break;
                case 9:
                    service.sortMenu();
                    break;
                case 0:
                    System.exit(0);
                default:
                    System.out.println("Sai lựa chọn!");
            }
        }
    }
}