// Task.java
public abstract class Task {
    public abstract int getDuration();
    public abstract String toString();
    
    /**
     * 在整个树中查找指定任务，并返回其相对于根开始时间的开始时间
     * @param currentStartTime 当前节点（调用该方法时所在的节点）的开始时间
     * @param target 要查找的任务对象
     * @return 如果找到 target，返回它的开始时间；否则返回 -1
     */
    public abstract int getStartTime(int currentStartTime, Task target);
}

// AtomicTask.java
class AtomicTask extends Task {
    private final int time;

    public AtomicTask(int time) {
        this.time = time;
    }

    @Override
    public int getDuration() {
        return time;
    }

    @Override
    public String toString() {
        return String.valueOf(time);
    }

    @Override
    public int getStartTime(int currentStartTime, Task target) {
        if (this == target) {
            return currentStartTime;
        }
        return -1;
    }
}

// CompositeTask.java (抽象)
abstract class CompositeTask extends Task {
    protected Task left;
    protected Task right;

    public CompositeTask(Task left, Task right) {
        this.left = left;
        this.right = right;
    }
}

// SerialTask.java
class SerialTask extends CompositeTask {
    public SerialTask(Task left, Task right) {
        super(left, right);
    }

    @Override
    public int getDuration() {
        return left.getDuration() + right.getDuration();
    }

    @Override
    public String toString() {
        return "(S, " + left.toString() + ", " + right.toString() + ")";
    }

    @Override
    public int getStartTime(int currentStartTime, Task target) {
        // 先检查左子树
        int leftStart = left.getStartTime(currentStartTime, target);
        if (leftStart != -1) return leftStart;
        // 再检查右子树：右子树的开始时间 = 当前开始时间 + 左子树的耗时
        int rightStart = right.getStartTime(currentStartTime + left.getDuration(), target);
        return rightStart;
    }
}

// ParallelTask.java
class ParallelTask extends CompositeTask {
    public ParallelTask(Task left, Task right) {
        super(left, right);
    }

    @Override
    public int getDuration() {
        return Math.max(left.getDuration(), right.getDuration());
    }

    @Override
    public String toString() {
        return "(P, " + left.toString() + ", " + right.toString() + ")";
    }

    @Override
    public int getStartTime(int currentStartTime, Task target) {
        // 左右子任务都从 currentStartTime 开始
        int leftStart = left.getStartTime(currentStartTime, target);
        if (leftStart != -1) return leftStart;
        int rightStart = right.getStartTime(currentStartTime, target);
        return rightStart;
    }
}

