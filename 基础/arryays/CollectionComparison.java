package 基础.arryays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;


class BerylliumSphere {
    private static long counter;
    private final long id = counter++;

    @Override
    public String toString() {
        return "Sphere " + id;
    }
}

public class CollectionComparison {
    // 自己实现 show 方法（替代 onjava.ArrayShow）
    public static void show(Object[] a) {
        System.out.println(Arrays.toString(a));
    }
    public static void show(int[] a) {
        System.out.println(Arrays.toString(a));
    }

    public static void main(String[] args) {
        BerylliumSphere[] spheres = new BerylliumSphere[10];
        for (int i = 0; i < 5; i++)   spheres[i] = new BerylliumSphere(); 
        show(spheres);
        System.out.println(spheres[4]);

        // 用 Stream 替代 Suppliers.create
        List<BerylliumSphere> sphereList = Stream.generate(BerylliumSphere::new)
                .limit(5)
                .collect(Collectors.toCollection(ArrayList::new));
        System.out.println(sphereList);
        System.out.println(sphereList.get(4));

        int[] integers = { 0, 1, 2, 3, 4, 5 };
        show(integers);
        System.out.println(integers[4]);

        List<Integer> intList = new ArrayList<>( Arrays.asList(0, 1, 2, 3, 4, 5));
        intList.add(97);
        System.out.println(intList);
        System.out.println(intList.get(4));

    }
}
