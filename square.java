
class method{
    int side ;

    public int area(){
        return side*side;
    }

    public int perimeter(){
        return 4*side;
    }
}

class square{
    public static void main(String args[]){
        method m = new method();
        m.side = 5;
        System.out.println(m.area());
        System.out.println(m.perimeter());
    }
}