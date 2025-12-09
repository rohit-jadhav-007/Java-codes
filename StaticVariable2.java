class StaticVariable2{
    
    static String BankName = "SBI";
    static int interest = 7;
    long acc_no;
    int BankBalance;
    String acc_holdername;
    
    public static void main(String args[]){
        StaticVariable2 sb = new StaticVariable2();
        sb.acc_no = 123456789;
        sb.BankBalance = 7777;
        sb.acc_holdername = "Rohit";
        System.out.println(BankName);
        System.out.println(interest);
        System.out.println(sb.acc_no);
        System.out.println(sb.BankBalance);
        System.out.println(sb.acc_holdername);
    }
}