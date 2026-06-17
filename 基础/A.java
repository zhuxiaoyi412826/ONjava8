package 基础;

public class A {
    public static void main(String[] args) {
     Tank t1 = new Tank();
     Tank t2 = new Tank();
    t1.level = 10;
    t2.level = 20;
    System.out.println("1: t1.level = " + t1.level + ", t2.level = " + t2.level);
    t1.level=t2.level;
    System.out.println("2: t1.level = " + t1.level + ", t2.level = " + t2.level);
    t1.level = 30;
    System.out.println("3: t1.level = " + t1.level + ", t2.level = " + t2.level);
}
}

class Tank {
    int level;
}