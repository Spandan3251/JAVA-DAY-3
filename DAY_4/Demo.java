class outer {
    int outer_x = 100;

    void test() {
        InnerClass inner = new InnerClass();
        inner.display();
    }

    class InnerClass {
        void display() {
            System.out.println("display:outer.x" + outer_x);
        }
    }
}

class Demo {
    public static void main(String[] args) {
        outer obj = new outer();
        obj.test();
    }
}
