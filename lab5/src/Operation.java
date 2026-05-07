    public class Operation<T> {

    public T[] unionSets(Set<T> a, Set<T> b) {
        T[] arrA = a.getSet();
        T[] arrB = b.getSet();
        T[] temp = (T[]) new Object[arrA.length + arrB.length];
        int size = 0;

        for (T item : arrA) {
            if (!contains(temp, size, item)) {
                temp[size++] = item;
            }
        }

        for (T item : arrB) {
            if (!contains(temp, size, item)) {
                temp[size++] = item;
            }
        }

        return trimArray(temp, size);
    }

    public T[] intersectionSets(Set<T> a, Set<T> b) {
        T[] arrA = a.getSet();
        T[] arrB = b.getSet();
        T[] temp = (T[]) new Object[arrA.length];
        int size = 0;

        for (T itemA : arrA) {
            if (contains(arrB, arrB.length, itemA) && !contains(temp, size, itemA)) {
                temp[size++] = itemA;
            }
        }
        return trimArray(temp, size);
    }

    public T[] differenceSets(Set<T> a, Set<T> b) {
        T[] arrA = a.getSet();
        T[] arrB = b.getSet();
        T[] temp = (T[]) new Object[arrA.length];
        int size = 0;

        for (T itemA : arrA) {
            if (!contains(arrB, arrB.length, itemA)) {
                temp[size++] = itemA;
            }
        }
        return trimArray(temp, size);
    }

    public T[] symmetricDiffSets(Set<T> a, Set<T> b) {
        T[] diff1 = differenceSets(a, b);
        T[] diff2 = differenceSets(b, a);
        Set<T> s1 = new Set<>(diff1);
        Set<T> s2 = new Set<>(diff2);
        return unionSets(s1, s2);
    }

    private boolean contains(T[] arr, int size, T value) {
        for (int i = 0; i < size; i++) {
            if (arr[i].equals(value)) return true;
        }
        return false;
    }

    private T[] trimArray(T[] arr, int size) {
        T[] result = (T[]) new Object[size];
        for (int i = 0; i < size; i++) {
            result[i] = arr[i];
        }
        return result;
    }
}
