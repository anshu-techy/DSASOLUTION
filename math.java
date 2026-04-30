class math{
    public static void main(String[] args){
        int a = 32;
                int b = 44;
// using temp variable 
                // int temp = a;
                // a=b;
                // b= temp;
                // without temp variable 
//                 a = a+b;
                
//                 b= a-b;
//    a= a-b;
// using  xor operator
a=a^b;
b=a^b;
a= a^b;



                 System.out.println("after swapping:"+a);
                  System.out.println("after swapping:"+b);

    }
}