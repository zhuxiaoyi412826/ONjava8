package 基础.Operator4;

public class PassObject04 {
    static void f(letter y) {
        y.c = 'z';
    }
    public static void main(String[] args) {
        letter x =new letter();
        x.c = 'a';
        System.out.println("1: x.c = " + x.c);
        f(x);
        System.out.println("2: x.c = " + x.c);
    
}
}
class letter{
    char c;
}