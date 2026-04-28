//Greatest among 3
// public class Ternary {
//     public static void main(String[] args) {
//         int a = 10;
//         int b = 13;
//         int c = 45;
//         System.out.println(a>b && a>c ? "A is greater "+a: b>c ? "B is greater "+b:"C is greater "+c);
//     }
// }


//Greatest among 4 
// public class Ternary {
//     public static void main(String[] args) {
//         int a = 110;
//         int b = 213;
//         int c = 345;
//         int d = 421;
//         System.out.println(a>b && a>c && a>d ? "A is greater "+a: b>c && b>d ? "B is greater "+b:c>d ? "C is greater"+c:"D is greater"+d);
//     }
// }


public class Ternary {
    public static void main(String[] args) {
        int a = 110;
        int b = 213;
        int c = 345;
        int d = 421;
        int e = 521;
        System.out.println(a>b && a>c && a>d && a>e ? "A is greater "+a: b>c && b>d && b>e ? "B is greater "+b:c>d &&c>e ? "C is greater"+c: d>e ? "D is greater"+d:"E is Greater"+e);
    }
}
