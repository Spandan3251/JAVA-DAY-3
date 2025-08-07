class outer {
    int outer_x = 100;

    void test() {
        InnerClass inner = new InnerClass();
        inner.display();
    }

    class InnerClass {
        int y = 5;

        void display() {
            System.out.println("display:outer.x" + outer_x);
        }
    }

    void showY() {
        System.out.println(y);
    }
}

class Demo {
    public static void main(String[] args) {
        outer obj = new outer();
        obj.test();
    }
}
