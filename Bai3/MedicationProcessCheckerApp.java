package Bai3;

import java.util.Stack;

public class MedicationProcessCheckerApp {
    static class MedicationProcessChecker {
        private Stack<String> stack = new Stack<>();
        public boolean checkProcess(String[] actions) {
            reset();
            for (int i = 0; i < actions.length; i++) {
                String action = actions[i];

                if (action.equalsIgnoreCase("PUSH")) {
                    stack.push(action);
                    System.out.println("Bước " + (i + 1) + ": PUSH (Phát thuốc)");
                } 
                else if (action.equalsIgnoreCase("POP")) {
                    if (stack.isEmpty()) {
                        System.out.println("Lỗi tại bước " + (i + 1) + 
                                ": POP khi Stack đang rỗng!");
                        return false;
                    }
                    stack.pop();
                    System.out.println("Bước " + (i + 1) + ": POP (Hoàn tất phát thuốc)");
                } 
                else {
                    System.out.println("Lệnh không hợp lệ tại bước " + (i + 1) + ": " + action);
                    return false;
                }
            }
            if (!stack.isEmpty()) {
                System.out.println("Lỗi: Kết thúc ca trực nhưng Stack chưa rỗng (còn thao tác chưa hoàn tất).");
                return false;
            }

            System.out.println("Quy trình hợp lệ. Stack rỗng sau khi kết thúc ca trực.");
            return true;
        }
        public void reset() {
            stack.clear();
        }
    }
    public static void main(String[] args) {
        MedicationProcessChecker checker = new MedicationProcessChecker();
        String[] actions1 = {"PUSH", "PUSH", "POP", "PUSH", "POP", "POP"};
        System.out.println("=== Kiểm tra quy trình 1 ===");
        checker.checkProcess(actions1);

        System.out.println();
        String[] actions2 = {"PUSH", "POP", "POP"};
        System.out.println("=== Kiểm tra quy trình 2 ===");
        checker.checkProcess(actions2);

        System.out.println();
        String[] actions3 = {"PUSH", "PUSH", "POP"};
        System.out.println("=== Kiểm tra quy trình 3 ===");
        checker.checkProcess(actions3);
    }
}