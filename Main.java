public class Main {

    public static void main(String[] args) {

        MyArrayList list = null;

        try {
            list = new MyArrayList(3);
            System.out.println("List created");
        } catch (InvalidCapacityException e) {
            System.out.println("Capacity error " + e.getMessage());
        }

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        System.out.println("Add");
        print(list);

        list.addFirst(5);

        System.out.println("Add first");
        print(list);

        list.add(2, 99);

        System.out.println("Add middle");
        print(list);

        System.out.println("Get");

        try {
            System.out.println(list.get(0));
            System.out.println(list.get(2));
            System.out.println(list.get(10));
        } catch (IndexOutOfBoundsExceptionCustom e) {
            System.out.println("Index error " + e.getMessage());
        } catch (EmptyListException e) {
            System.out.println("Empty " + e.getMessage());
        }

        System.out.println("Size");
        System.out.println(list.size());

        System.out.println("Capacity");
        System.out.println(list.capacity());

        System.out.println("Remove");

        list.remove(2);
        print(list);

        System.out.println("Clear");

        list.clear();
        print(list);

        try {
            System.out.println(list.get(0));
        } catch (IndexOutOfBoundsExceptionCustom e) {
            System.out.println("Index error " + e.getMessage());
        } catch (EmptyListException e) {
            System.out.println("Empty " + e.getMessage());
        }

        System.out.println("Bad capacity");

        try {
            MyArrayList bad = new MyArrayList(0);
        } catch (InvalidCapacityException e) {
            System.out.println("Capacity error " + e.getMessage());
        }

        System.out.println("Invalid operation");

        try {
            list.add(-1, 777);
        } catch (InvalidOperationException e) {
            System.out.println("Operation error " + e.getMessage());
        }
    }

    private static void print(MyArrayList list) {

        try {
            for (int i = 0; i < list.size(); i++) {
                System.out.print(list.get(i) + " ");
            }
            System.out.println();
        } catch (IndexOutOfBoundsExceptionCustom e) {
            System.out.println("Index error " + e.getMessage());
        } catch (EmptyListException e) {
            System.out.println("Empty " + e.getMessage());
        }
    }
}