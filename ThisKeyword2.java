class ThisKeyword2{
    public void show(){
        System.out.println(this);
    }
    public static void main(String args[]){
        ThisKeyword2 tk = new ThisKeyword2();
        System.out.println(tk);
        //tk.show();
    }
}