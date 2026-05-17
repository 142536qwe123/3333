public abstract class Person {
    private Name name;
    private int age;
    private Gender gender;
    private Role role;
    private Address address;   // 新增

    // 无参构造函数（使用默认地址）
    public Person() {
        this.name = new Name();
        this.age = 0;
        this.gender = null;
        this.role = new Role();
        this.address = new Address();   // 在构造函数中创建
    }

    // 有参构造函数（增加 address 所需参数 city, street）
    public Person(int age, Gender gender, Name name, Role role, String city, String street) {
        this.age = age;
        this.gender = gender;
        this.name = name;
        this.role = role;
        this.address = new Address(city, street);   // 在构造函数中创建
    }

    // 注意：不提供 setAddress(Address) 方法来整体替换
    // 但允许通过 getter 访问后修改内部字段
    public Address getAddress() {
        return address;
    }

    // 其余 getter/setter 省略...
}