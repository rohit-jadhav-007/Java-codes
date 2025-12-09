class ConstructorOverloading{
    
    String name;
    int id;
    int Salary;

    ConstructorOverloading(){
        System.out.println("I am COnstructor with ZER0 Arguement");
    }
    /*
    ConstructorOverloading(String name){
        this.name=name;
    }

    ConstructorOverloading(String name, int id){
        this(name);
        this.id=id;
    }

    ConstructorOverloading(String name, int id, int Salary){
        this(name,id);
        this.Salary=Salary;
    }
    */
    {
        System.out.println("I am Instance block");
    }
    
    
    ConstructorOverloading(String name, int id, int Salary){
        this.name=name;
        this.id=id;
        this.Salary=Salary;
    }

    public void printdetails(){
        System.out.println("Name - " +name);
        System.out.println("id = " +id);
        System.out.println("Salary = "+Salary);
        System.out.println("--------------------------------------");
    }

    public static void main(String args[]){
        ConstructorOverloading co1 = new ConstructorOverloading("Ronaldo",7,7777);
        co1.printdetails();

        ConstructorOverloading co2 = new ConstructorOverloading("Messi",10,1010);
        co2.printdetails();

        ConstructorOverloading co3 = new ConstructorOverloading("Neymar",10,1000);
        co3.printdetails();
    }
}