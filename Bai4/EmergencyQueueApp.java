package Bai4;

import java.util.PriorityQueue;
import java.util.Comparator;

public class EmergencyQueueApp {
    static class EmergencyPatient {
        private String id;
        private String name;
        private int priority;
        private int order;
        public EmergencyPatient(String id, String name, int priority, int order) {
            this.id = id;
            this.name = name;
            this.priority = priority;
            this.order = order;
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public int getPriority() {
            return priority;
        }

        public int getOrder() {
            return order;
        }

        @Override
        public String toString() {
            String level = (priority == 1) ? "Cấp cứu" : "Thông thường";
            return "Patient{id='" + id + "', name='" + name +
                    "', priority=" + level + ", order=" + order + "}";
        }
    }
    static class EmergencyQueue {
        private int counter = 0;
        private PriorityQueue<EmergencyPatient> queue = new PriorityQueue<>(
                new Comparator<EmergencyPatient>() {
                    @Override
                    public int compare(EmergencyPatient p1, EmergencyPatient p2) {
                        if (p1.getPriority() != p2.getPriority()) {
                            return Integer.compare(p1.getPriority(), p2.getPriority());
                        }
                        return Integer.compare(p1.getOrder(), p2.getOrder());
                    }
                }
        );
        public void addPatient(String id, String name, int priority) {
            counter++;
            EmergencyPatient p = new EmergencyPatient(id, name, priority, counter);
            queue.offer(p);
            System.out.println("Đã thêm: " + p);
        }
        public EmergencyPatient callNextPatient() {
            if (queue.isEmpty()) {
                System.out.println("Không còn bệnh nhân trong hàng đợi!");
                return null;
            }
            EmergencyPatient p = queue.poll();
            System.out.println("➡️ Gọi khám: " + p);
            return p;
        }
        public void displayQueue() {
            if (queue.isEmpty()) {
                System.out.println("Hàng đợi trống.");
                return;
            }

            System.out.println("Danh sách bệnh nhân đang chờ:");
            for (EmergencyPatient p : queue) {
                System.out.println(p);
            }
        }
    }
    public static void main(String[] args) {
        EmergencyQueue emergencyQueue = new EmergencyQueue();
        emergencyQueue.addPatient("E01", "Nguyễn Văn A", 2);
        emergencyQueue.addPatient("E02", "Trần Thị B", 1);
        emergencyQueue.addPatient("E03", "Lê Văn C", 1);
        emergencyQueue.addPatient("E04", "Phạm Văn D", 2);
        System.out.println("\n--- Danh sách đang chờ ---");
        emergencyQueue.displayQueue();
        System.out.println("\n--- Thứ tự gọi khám ---");
        emergencyQueue.callNextPatient();
        emergencyQueue.callNextPatient();
        emergencyQueue.callNextPatient();
        emergencyQueue.callNextPatient();
    }
}