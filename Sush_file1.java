interface A{
    public void display();
}
class B implements A{
    public void display(){
        System.out.println("java program");
    }

public static void main(String[] args){
    B obj =new B();
    obj.display();
}
}
