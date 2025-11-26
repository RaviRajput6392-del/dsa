// public class ReverseAnum {
//     public static void main(String[] args) {
//         int n = 639218;
//         while(n>0){
//             int lastdigit = n%10;
//             System.out.print(lastdigit);
//             n= n/10;
//         }
//         System.out.println();
//     }
    
// }

//Reverse the given number----
public class RevGivNum{
    public static void main(String[] args) {
        int n = 945470;
        int rev = 0;
        while(n>0){
            int lastdigit = n%10;
            rev = (rev/10) +lastdigit;
            n=n/10;
        }
        System.out.println(rev);
    }
}
