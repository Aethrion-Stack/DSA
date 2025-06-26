
public class printName {
    void print(int i,int n){
        if(i>n) return;
        else{
            System.out.println("Sambhav");
        }
        print(i+1, n);
    }
    public static void main(String[] args) {
        printName pn = new printName();
        pn.print(1,5);
    }
}

