import java.util.Scanner;

class complex {
    double real, imaginary;

    public complex(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    static complex add(complex n1, complex n2) {
        double x = n1.real + n2.real;
        double y = n1.imaginary + n2.imaginary;

        return new complex(x, y);
    }

    static complex sub(complex n1, complex n2) {
        double x = n1.real - n2.real;
        double y = n1.imaginary - n2.imaginary;

        return new complex(x, y);
    }

    static complex mul(complex n1, complex n2) {
        double x1 = n1.real * n2.real;
        double y1 = n1.real * n2.imaginary;
        double x2 = n1.imaginary * n2.real;
        double y2 = n1.imaginary * n2.real;

        return new complex(x1 - x2, y1 + y2);
    }

    static double mod(complex n1) {
        return Math.sqrt(Math.pow(n1.real, 2) + Math.pow(n1.imaginary, 2));
    }

    static complex com(complex n1) {
        return new complex(n1.real, (-1) * (n1.imaginary));
    }

    @Override
    public String toString() {
        return " " + real + " + " + imaginary + "i";
    }

}

public class B3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first real part of the num:");
        Double r1 = sc.nextDouble();

        System.out.println("Enter first imaginary part of the num:");
        Double i1 = sc.nextDouble();

        System.out.println("Enter second real part of the num:");
        Double r2 = sc.nextDouble();

        System.out.println("Enter second real part of the num:");
        Double i2 = sc.nextDouble();

        System.out.println("First complex num is :" + r1 + "+  " + i1 + "i");
        System.out.println("First complex num is :" + r2 + "+  " + i2 + "i");

        complex obj1 = new complex(r1, i1);
        complex obj2 = new complex(r2, i2);

        System.out.println("ADDITTION :" + complex.add(obj1, obj2));
        System.out.println("SUBSTRACTION :" + complex.sub(obj1, obj2));
        System.out.println("MULTIPLICATION :" + complex.mul(obj1, obj2));
        System.out.println("MODULUS OF 1ST COMPLEX NUM :" + complex.mod(obj1));
        System.out.println("MODULUS OF 2ND COMPLEX NUM:" + complex.mod(obj2));
        System.out.println("COMPLIMENT OF 1ST COMPLEX NUM :" + complex.com(obj1));
        System.out.println("COMPLIMENT OF 2ND COMPLEX NUM :" + complex.com(obj2));
        sc.close();
    }
}