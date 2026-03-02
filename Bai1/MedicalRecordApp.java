import java.util.Stack;

public class MedicalRecordApp {
    static class EditAction {
        private String description;
        private String time;

        public EditAction(String description, String time) {
            this.description = description;
            this.time = time;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getTime() {
            return time;
        }

        public void setTime(String time) {
            this.time = time;
        }

        @Override
        public String toString() {
            return time + " - " + description;
        }
    }
    static class MedicalRecordHistory {
        private Stack<EditAction> history = new Stack<>();
        public void addEdit(EditAction action) {
            history.push(action);
            System.out.println("Đã thêm chỉnh sửa: " + action);
        }
        public EditAction undoEdit() {
            if (!history.isEmpty()) {
                EditAction action = history.pop();
                System.out.println("Hoàn tác chỉnh sửa: " + action);
                return action;
            } else {
                System.out.println("Không có chỉnh sửa để undo!");
                return null;
            }
        }
        public EditAction getLatestEdit() {
            if (!history.isEmpty()) {
                return history.peek();
            }
            return null;
        }
        public boolean isEmpty() {
            return history.isEmpty();
        }
        public void displayHistory() {
            if (history.isEmpty()) {
                System.out.println("Lịch sử chỉnh sửa trống.");
            } else {
                System.out.println("Danh sách chỉnh sửa hiện có:");
                for (EditAction action : history) {
                    System.out.println(action);
                }
            }
        }
    }
    public static void main(String[] args) {
        MedicalRecordHistory history = new MedicalRecordHistory();

        history.addEdit(new EditAction("Cập nhật triệu chứng", "08:30"));
        history.addEdit(new EditAction("Thêm kết quả xét nghiệm", "09:00"));
        history.addEdit(new EditAction("Chỉnh sửa đơn thuốc", "09:30"));

        System.out.println("\nChỉnh sửa gần nhất:");
        System.out.println(history.getLatestEdit());

        System.out.println("\nUndo:");
        history.undoEdit();

        System.out.println("\nDanh sách chỉnh sửa sau Undo:");
        history.displayHistory();
    }
}