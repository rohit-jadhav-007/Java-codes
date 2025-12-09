class StaticBlock{
      
    public static void main(String args[]){
        StaticBlock SB = new StaticBlock();
    }
    StaticBlock(){
        System.out.println("I am Constructor");
    }

    {
        System.out.println("I am Instance");
    }

    static{
        System.out.println("I am Static Block");
    }
  
}