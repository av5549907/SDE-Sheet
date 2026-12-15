package idfc;

public class MinimumCakesCuts {
    public static void main(String[] args) {
        System.out.println(minimumCakeCuts(2,6));
        System.out.println(minimumCakeCuts(3,2));

    }

    public static int minimumCakeCuts(int cakes, int people){
        return people-gcd(cakes,people);
    }

    public static int gcd(int a,int b){
        while (b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
}
