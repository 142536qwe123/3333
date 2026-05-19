// Main.java (测试)
public class Main {
    public static void main(String[] args) {
        // 构建测试用例：(S, (P, (S, 10, 5), 20), (S, 8, 10))
        
        // 原子任务
        AtomicTask a10 = new AtomicTask(10);
        AtomicTask a5  = new AtomicTask(5);
        AtomicTask a20 = new AtomicTask(20);
        AtomicTask a8  = new AtomicTask(8);
        AtomicTask a10_2 = new AtomicTask(10); // 第二个10
        
        // 组合任务
        SerialTask innerSerial = new SerialTask(a10, a5);      // (S, 10, 5)
        ParallelTask parallel = new ParallelTask(innerSerial, a20); // (P, (S,10,5), 20)
        SerialTask rightSerial = new SerialTask(a8, a10_2);    // (S, 8, 10)
        SerialTask root = new SerialTask(parallel, rightSerial); // (S, ... , ...)
        
        System.out.println("任务树表达式: " + root);
        System.out.println("总耗时: " + root.getDuration());
        System.out.println("\n各原子任务开始时间（根开始时间=0）:");
        
        // 原子任务列表
        AtomicTask[] atoms = {a10, a5, a20, a8, a10_2};
        String[] names = {"10 (左内)", "5 (左内)", "20 (右内)", "8 (右外)", "10 (右外)"};
        
        for (int i = 0; i < atoms.length; i++) {
            int start = root.getStartTime(0, atoms[i]);
            System.out.println(names[i] + " : " + start);
        }
    }
}