public class methodOverloading {
    public static void main(String[] args) {
        Functions f1 = new Functions();
        System.out.println("Sum of Integer : " + f1.sum(10,20));
        System.out.println("Sum of Float : "+ f1.sum((float)12.4, (float)14.5));
    }
}

class Functions {
    int sum (int a, int b) {
        return a+b;
    }

    float sum (float a, float b){
        return a+b;
    }

}
