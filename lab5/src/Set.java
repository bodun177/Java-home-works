public class Set<T> {
    private T[] elements;

    public Set(T[] elements) {
        this.elements = elements;
    }

    public void setSet(T[] elements) {
        this.elements = elements;
    }

    public T[] getSet() {
        return elements;
    }
    public void someMetod(T[] arr){

        for(T item : arr){
            System.out.println(item);

        }
    }
}