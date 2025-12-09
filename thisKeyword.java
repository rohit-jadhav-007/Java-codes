
class thisKeyword{
    public static void main(String args[]){
        outside os = new outside(7);
        System.out.println(os.num());
    }
}

class outside{
    int x;
    public int num(){
        return x;
    }

    outside(int x){
        this.x=x;
    }
}
