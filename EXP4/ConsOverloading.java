public class ConsOverloading{
    int a,b,c,d,e;
    ConsOverloading(int a){
        this.a=a;
        System.out.println("constructor overloading");
        System.out.println("value of A:" + a);
    }
    ConsOverloading(int a,int b){
        this.a=a;
        this.b=b;
        d=this.a+this.b;
        System.out.println("adding of two numbers:"+d);
    }
    ConsOverloading(int a,int b,int c){
        this.a=a;
        this.b=b;
        this.c=c;
        e=this.a+this.b+this.c;
        System.out.println("adding of three numbers:"+e);
    }
    public static void main(String[]args){
        new ConsOverloading(10);
        new ConsOverloading(3,6);
        new ConsOverloading(2,3,5);
        
    }
}