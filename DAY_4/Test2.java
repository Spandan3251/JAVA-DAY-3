class outer2 {
    int outer_x = 100;

    void test() {
        for (int i = 0; i < 10; i++) {
            class Inner1 {
                void display() {
                    System.out.println("display:outer.x=" + outer_x);
                }
            }
            Inner1 inner = new Inner1();
            inner.display();
        }
    }
}

class Test2 {
    public static void main(String[] args) {
        outer2 obj = new outer2();
        obj.test();
    }
}
