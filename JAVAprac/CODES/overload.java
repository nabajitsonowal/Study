 class OverLoad{
    static int Multiply (int a ,int b){
        return a*b;

    }
    static double Multiply (double a ,double b)
{    return a*b;
}}
class overload{
    public static void main (String[] args){
        System.out.println(OverLoad.Multiply(2,3));
        System.out.println(OverLoad.Multiply(2.5,3.5));
    }
}