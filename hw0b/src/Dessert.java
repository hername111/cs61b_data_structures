public class Dessert {
    // 1. 实例变量（这两个值每个对象各自独立）
    public int flavor;
    public int price;

    // 2. 静态变量（所有 Dessert 对象共享，用于计数）
    public static int numDesserts = 0;

    // 3. 构造函数
    public Dessert(int flavor, int price) {
        this.flavor = flavor;
        this.price = price;
        // 每创建一个 Dessert 对象，总数加 1
        numDesserts++;
    }

    // 4. 打印甜品信息的方法
    public void printDessert() {
        System.out.println(this.flavor + " " + this.price + " " + numDesserts);
    }

    // 5. main 方法
    public static void main(String[] args) {
        System.out.println("I love dessert!");
    }
}