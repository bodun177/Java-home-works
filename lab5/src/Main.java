import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Integer[] arr1 = {1, 2, 3, 4};
        Integer[] arr2 = {3, 4, 5, 6};

        Set<Integer> set1 = new Set<>(arr1);
        Set<Integer> set2 = new Set<>(arr2);

        Operation<Integer> op = new Operation<>();

        System.out.println("Об'єднання: " + Arrays.toString(op.unionSets(set1, set2)));
        System.out.println("Перетин: " + Arrays.toString(op.intersectionSets(set1, set2)));
        System.out.println("Різниця (A-B): " + Arrays.toString(op.differenceSets(set1, set2)));
        System.out.println("Симетрична різниця: " + Arrays.toString(op.symmetricDiffSets(set1, set2)));
    }
}