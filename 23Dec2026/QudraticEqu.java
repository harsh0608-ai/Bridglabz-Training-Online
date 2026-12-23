public class QudraticEqu {
    public static void main(String[] args) {
        double a = 0, b = -5, c = 6;

        if (a == 0) {
            System.out.println("Not a Quadratic Equation");
            return;
        }

        double d = b * b - 4 * a * c;

        if (d > 0) {
            double root1 = (-b + Math.sqrt(d)) / (2 * a);
            double root2 = (-b - Math.sqrt(d)) / (2 * a);

            System.out.println("Discriminant: " + d );
            System.out.println("Nature: Two Real Roots");
            System.out.println("Root 1: " + root1 + "  Root 2: " + root2);

        } else if (d == 0) {
            double root = -b / (2 * a);

            System.out.println("Discriminant: " + d );
            System.out.println("Nature: Repeated Real Root");
            System.out.println("Root: " + root);

        } else {
            System.out.println("Discriminant: " + d );
            System.out.println("Nature: Complex No Real Roots");
        }
    }
}