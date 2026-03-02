package Bai5;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class EmergencySystemApp {
    static class Patient {
        private String id;
        private String name;
        public Patient(String id, String name) {
            this.id = id;
            this.name = name;
        }
        @Override
        public String toString() {
            return "Patient{id='" + id + "', name='" + name + "'}";
        }
    }
    static class TreatmentStep {
        private String description;
        private String time;

        public TreatmentStep(String description, String time) {
            this.description = description;
            this.time = time;
        }
        @Override
        public String toString() {
            return "[" + time + "] " + description;
        }
    }
    static class EmergencyCase {
        private Patient patient;
        private Stack<TreatmentStep> steps = new Stack<>();

        public EmergencyCase(Patient patient) {
            this.patient = patient;
        }
        public void addStep(TreatmentStep step) {
            steps.push(step);
            System.out.println("Đã thêm bước: " + step);
        }
        public TreatmentStep undoStep() {
            if (steps.isEmpty()) {
                System.out.println("Không có bước nào để Undo!");
                return null;
            }
            TreatmentStep removed = steps.pop();
            System.out.println("Undo bước: " + removed);
            return removed;
        }
        public void displaySteps() {
            System.out.println("Các bước xử lý của " + patient + ":");
            if (steps.isEmpty()) {
                System.out.println("Chưa có bước xử lý nào.");
            } else {
                for (TreatmentStep step : steps) {
                    System.out.println(step);
                }
            }
        }
        public Patient getPatient() {
            return patient;
        }
    }
    static class EmergencyCaseQueue {
        private Queue<EmergencyCase> cases = new LinkedList<>();
        public void addCase(EmergencyCase c) {
            cases.offer(c);
            System.out.println("Đã tiếp nhận ca bệnh: " + c.getPatient());
        }
        public EmergencyCase getNextCase() {
            if (cases.isEmpty()) {
                System.out.println("Không còn ca bệnh nào trong hàng đợi!");
                return null;
            }
            EmergencyCase c = cases.poll();
            System.out.println("Đang xử lý ca bệnh: " + c.getPatient());
            return c;
        }
    }
    public static void main(String[] args) {

        EmergencyCaseQueue queue = new EmergencyCaseQueue();
        Patient p1 = new Patient("P01", "Nguyễn Văn A");
        Patient p2 = new Patient("P02", "Trần Thị B");
        EmergencyCase case1 = new EmergencyCase(p1);
        EmergencyCase case2 = new EmergencyCase(p2);
        queue.addCase(case1);
        queue.addCase(case2);
        System.out.println("\n--- Lấy ca bệnh tiếp theo ---");
        EmergencyCase currentCase = queue.getNextCase();
        currentCase.addStep(new TreatmentStep("Tiếp nhận bệnh nhân", "08:00"));
        currentCase.addStep(new TreatmentStep("Chẩn đoán", "08:10"));
        currentCase.addStep(new TreatmentStep("Điều trị", "08:20"));
        System.out.println("\n--- Danh sách bước xử lý ---");
        currentCase.displaySteps();
        System.out.println("\n--- Undo bước gần nhất ---");
        currentCase.undoStep();
        System.out.println("\n--- Danh sách bước xử lý sau Undo ---");
        currentCase.displaySteps();
        System.out.println("\n--- Lấy ca bệnh tiếp theo ---");
        EmergencyCase nextCase = queue.getNextCase();
        nextCase.addStep(new TreatmentStep("Tiếp nhận", "08:30"));
        nextCase.displaySteps();
    }
}