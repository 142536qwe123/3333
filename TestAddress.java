public class TestAddress {
    public static void main(String[] args) {
        // 单独创建 Address 对象，不依赖 Person
        Address addr = new Address("Beijing", "Chang'an Street");
        System.out.println(addr);   // 输出：Chang'an Street, Beijing

        // 说明 Address 可以独立存在
    }
}