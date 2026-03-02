package Bai6;

import java.util.*;
public class HospitalSystemApp {
    static class Patient {
        String id;
        String name;
        int age;
        String gender;
        public Patient(String id, String name, int age, String gender) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.gender = gender;
        }
        public String toString() {
            return id + " - " + name + " (" + age + ", " + gender + ")";
        }
    }
    static class PatientWaitingQueue {
        Queue<Patient> waitingQueue = new LinkedList<>();
        int totalPatients = 0;

        public void addPatient(Patient p) {
            waitingQueue.offer(p);
            totalPatients++;
            System.out.println("Thêm bệnh nhân: " + p);
        }

        public Patient callNextPatient() {
            if (waitingQueue.isEmpty()) return null;
            totalPatients--;
            return waitingQueue.poll();
        }
    }
    static class EditAction {
        String description;
        String editedBy;
        String editTime;

        public EditAction(String description, String editedBy, String editTime) {
            this.description = description;
            this.editedBy = editedBy;
            this.editTime = editTime;
        }

        public String toString() {
            return "[" + editTime + "] " + editedBy + ": " + description;
        }
    }

    static class MedicalRecordHistory {
        Stack<EditAction> editStack = new Stack<>();
        String recordId;

        public MedicalRecordHistory(String recordId) {
            this.recordId = recordId;
        }

        public void addEdit(EditAction action) {
            editStack.push(action);
        }

        public EditAction undoEdit() {
            if (editStack.isEmpty()) return null;
            return editStack.pop();
        }
    }
    static class Ticket {
        int ticketNumber;
        String issuedTime;

        public Ticket(int ticketNumber, String issuedTime) {
            this.ticketNumber = ticketNumber;
            this.issuedTime = issuedTime;
        }

        public String toString() {
            return "Số " + ticketNumber + " (" + issuedTime + ")";
        }
    }

    static class TicketSystem {
        Queue<Ticket> ticketQueue = new LinkedList<>();
        int currentNumber = 0;

        public Ticket issueTicket(String time) {
            currentNumber++;
            Ticket t = new Ticket(currentNumber, time);
            ticketQueue.offer(t);
            return t;
        }

        public Ticket callNextTicket() {
            return ticketQueue.poll();
        }
    }
    static class InputAction {
        String fieldName;
        String oldValue;
        String newValue;
        String actionTime;

        public InputAction(String fieldName, String oldValue, String newValue, String actionTime) {
            this.fieldName = fieldName;
            this.oldValue = oldValue;
            this.newValue = newValue;
            this.actionTime = actionTime;
        }

        public String toString() {
            return fieldName + ": " + oldValue + " -> " + newValue + " (" + actionTime + ")";
        }
    }

    static class UndoManager {
        Stack<InputAction> undoStack = new Stack<>();
        int maxUndoSteps;

        public UndoManager(int maxUndoSteps) {
            this.maxUndoSteps = maxUndoSteps;
        }

        public void addAction(InputAction action) {
            if (undoStack.size() >= maxUndoSteps) {
                undoStack.remove(0);
            }
            undoStack.push(action);
        }

        public InputAction undo() {
            if (undoStack.isEmpty()) return null;
            return undoStack.pop();
        }
    }
    public static void main(String[] args) {
        PatientWaitingQueue pq = new PatientWaitingQueue();
        pq.addPatient(new Patient("P01", "Lan", 30, "Nữ"));
        pq.addPatient(new Patient("P02", "Hùng", 40, "Nam"));
        System.out.println("Gọi khám: " + pq.callNextPatient());
        MedicalRecordHistory history = new MedicalRecordHistory("MR01");
        history.addEdit(new EditAction("Cập nhật chẩn đoán", "BS A", "09:00"));
        history.addEdit(new EditAction("Thêm thuốc", "BS B", "09:10"));
        System.out.println("Undo chỉnh sửa: " + history.undoEdit());
        TicketSystem ts = new TicketSystem();
        ts.issueTicket("08:00");
        ts.issueTicket("08:05");
        System.out.println("Gọi số: " + ts.callNextTicket());
        UndoManager um = new UndoManager(5);
        um.addAction(new InputAction("Tên", "Lan", "Lan Anh", "10:00"));
        um.addAction(new InputAction("Tuổi", "30", "31", "10:05"));
        System.out.println("Undo nhập liệu: " + um.undo());
    }
}