package OOPs.Abstraction;

abstract class Bank{
    abstract void GetInterestRate();
}

class SBI extends Bank{
    @Override
    void GetInterestRate(){
        System.out.println(" high interest rate.");
    }
}

class HDFC extends Bank{
    @Override
    void GetInterestRate(){
        System.out.println("Low interest rate.");
    }
}

public class Practice_3 {
    public static void main(String args[]){
  Bank sbi = new SBI();
  Bank hdfc = new HDFC();

  sbi.GetInterestRate();
  hdfc.GetInterestRate();
  }
}
