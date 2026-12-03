class A{
    int i, j;
    A(){
        this.i = this.j = 10;
    }
    A(int i, int j){
        this.i = i;
        this.j = j;
    }
    void show(){
        System.out.println(this.i);
    }
}

class B extends A{
    int i, j, k;
    B(){
        this.i = this.j = this.k = 10;
    }
    B(int i, int j, int k){
        super(i, j);
        this.k = k;
    }
    void show(){
        System.out.println(super.i);
    }
}
class C extends B{
    int i, l;
    C(int i, int j, int k, int l){
        super();
        this.i = i;
        // this.j = j;
        this.k = k;
        this.l = l;
    }
    void show(){
        System.out.println(this.i + super.i + this.j);
    }
}
public class MyClass {
    public static void main(String[] args) {
        C c = new C(1, 2, 3, 4);
        c.show();
    }
}