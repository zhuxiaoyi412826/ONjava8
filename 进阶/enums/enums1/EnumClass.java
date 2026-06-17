package enums1;
// enums/EnumClass.java
// Enum类的能力
enum Shrubbery { GROUND, CRAWLING, HANGING }

public class EnumClass {
    public static void main(String[] args) {
        for(Shrubbery s : Shrubbery.values()) {
            System.out.println(
                s + " ordinal: " + s.ordinal());
            System.out.print(          
            //   调用String对象的compareTo方法，将字符串s与Shrubbery枚举类型的CRAWLING常量进行比较
                s.compareTo(Shrubbery.CRAWLING) + " ");
            System.out.print(
                s.equals(Shrubbery.CRAWLING) + " ");
            System.out.println(s == Shrubbery.CRAWLING); //  使用println方法输出比较结果，比较字符串变量s与Shrubbery枚举中的CRAWLING常量是否相等         
            //     使用==运算符进行引用比较（注意：对于枚举类型，==是比较安全的） 
            System.out.println(s.getDeclaringClass()); //  打印出枚举常量的声明类型
            System.out.println(s.name());
            System.out.println("********************");
        }
        // 根据字符串名生成一个枚举值：
        for(String s : "HANGING CRAWLING GROUND".split(" ")) {
            Shrubbery shrub = Enum.valueOf(Shrubbery.class, s);
             //  使用Enum类的valueOf方法将字符串转换为枚举类型 Shrubbery.class - 指定要转换的目标枚举类 s - 字符串值，表示要转换的枚举常量的名称
            System.out.println(shrub);
        }
    }
}
