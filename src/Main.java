public class Main{
    public static void main() {

    }
        //create a Quadrilateral

        //Attributes'
        private double length;
        private double width;

        //Default constructor (default values)
        public void Quadrilateral () {
            this.length = 5.0; //default value
            this.width = 3.0; // default value
            System.out.println("Quadrilateral create with default constructor");
        }

        // constructor with the parameterized.
        public void Quadrilateral ( double length, double width){
            this.length = length;
            this.width = width;
            System.out.println("Quadrilateral created with parameterized constructor");
        }

        //Methode to calculate area
        public double calculateArea () {
            return this.length * this.width;
        }

        //Methode to calculate perimeter
        public double calculatePerimeter () {
            return 2 * (length + width);
        }

        //Methode to display information
        public void displayInfo () {
            System.out.println("length: " + length + " cm");
            System.out.println("Width: " + width + " cm");
            System.out.println("Area: " + calculateArea() + " cm*2");
            System.out.println("Perimeter: " + calculatePerimeter() + " cm*2");
        }

        //Getter and setter (optional but recommended)

        public double getLength () {
            return length;
        }

        public double getWidth () {
            return width;
        }

        public void setLength ( double length){
            this.length = length;
        }

        public void

        setWidth ( double width){
            this.width = width;
        }

}
