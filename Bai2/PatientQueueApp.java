package Bai2;

import java.util.LinkedList;
import java.util.Queue;

public class PatientQueueApp {
    static class Patient {
        private String id;
        private String name;
        private int age;

        public Patient(String id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }

        @Override
        public String toString() {
            return "Patient{" +
                    "id='" + id + '\'' +
                    ", name='" + name + '\'' +
                    ", age=" + age +
                    '}';
        }
    }
    static class PatientQueue {
        private Queue<Patient> queue = new LinkedList<>();
        public void addPatient(Patient p) {
            queue.offer(p);
            System.out.println("Đã thêm bệnh nhân: " + p);
        }
        public Patient callNextPatient() {
            if (!queue.isEmpty()) {
                Patient p = queue.poll();
                System.out.println("Đang gọi khám: " + p);
                return p;
            } else {
                System.out.println("Không còn bệnh nhân trong hàng đợi!");
                return null;
            }
        }
        public Patient peekNextPatient() {
            if (!queue.isEmpty()) {
                return queue.peek();
            }
            return null;
        }
        public boolean isEmpty() {
            return queue.isEmpty();
        }
        public void displayQueue() {
            if (queue.isEmpty()) {
                System.out.println("Không có bệnh nhân đang chờ.");
            } else {
                System.out.println("Danh sách bệnh nhân đang chờ:");
                for (Patient p : queue) {
                    System.out.println(p);
                }
            }
        }
    }
    public static void main(String[] args) {
        PatientQueue patientQueue = new PatientQueue();
        patientQueue.addPatient(new Patient("P01", "Nguyễn Văn A", 30));
        patientQueue.addPatient(new Patient("P02", "Trần Thị B", 25));
        patientQueue.addPatient(new Patient("P03", "Lê Văn C", 40));

        System.out.println("\nBệnh nhân tiếp theo sẽ được khám:");
        System.out.println(patientQueue.peekNextPatient());

        System.out.println("\nGọi bệnh nhân vào khám:");
        patientQueue.callNextPatient();

        System.out.println("\nDanh sách bệnh nhân còn chờ:");
        patientQueue.displayQueue();
    }
}