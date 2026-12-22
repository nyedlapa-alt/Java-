class reverseofnumber {
     public static void main (String[]args){
        int num=1234,rev=0;
        while(num!=0){
            rev=rev*10+num%10;
            num=num/10;
        }
        System.out.println("The reverse of the given number is: "+rev);
     }

}
   