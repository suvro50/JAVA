interface a{
    void sound();
}
interface b{
    void read();
}
interface c{
    void write();
}
interface d extends a,b,c{

}
class F implements d{
    @Override
    public void sound() {

    }

    @Override
    public void read() {

    }

    @Override
    public void write() {

    }
}
public class Multiple_interface_in_class {
    public static void main(String[] args) {

    }
}
