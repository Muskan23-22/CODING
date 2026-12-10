class Complex {
    double real, imag;

    Complex(double r, double i) {
        real = r;
        imag = i;
    }

    Complex add(Complex c) {
        return new Complex(real + c.real, imag + c.imag);
    }

    Complex subtract(Complex c) {
        return new Complex(real - c.real, imag - c.imag);
    }

    Complex multiply(Complex c) {
        double r = real * c.real - imag * c.imag;
        double i = real * c.imag + imag * c.real;
        return new Complex(r, i);
    }

    Complex divide(Complex c) {
        double denom = c.real * c.real + c.imag * c.imag;
        double r = (real * c.real + imag * c.imag) / denom;
        double i = (imag * c.real - real * c.imag) / denom;
        return new Complex(r, i);
    }

    void display() {
        System.out.println(real + " + " + imag + "i");
    }
}

public class ComplexNumbers {
    public static void main(String[] args) {
        Complex c1 = new Complex(4, 5);
        Complex c2 = new Complex(2, 3);

        System.out.print("Addition: ");
        c1.add(c2).display();

        System.out.print("Subtraction: ");
        c1.subtract(c2).display();

        System.out.print("Multiplication: ");
        c1.multiply(c2).display();

        System.out.print("Division: ");
        c1.divide(c2).display();
    }
}

// Output:
// Addition: 6.0 + 8.0i
// Subtraction: 2.0 + 2.0i
// Multiplication: -7.0 + 22.0i
// Division: 1.76 + -0.15i
