
class police{
    void mpin(){
        System.out.println("12345678900000");
    }
    final void atmpin(){//--------------------> Final Method cannot be Overriden
        System.out.println("7777");
    }
}

class chor extends police{
    void mpin(){
        System.out.println("123456789");
    }
}

class finalMethod{
    public static void main(String args[]){
        chor c = new chor();
        police p = new police();
        c.mpin();
        c.atmpin();
        p.mpin();
    }
}