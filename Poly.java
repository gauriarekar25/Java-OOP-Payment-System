class Payment
{
	int transactionID;
	double amount;
	Payment(int id,double amount)
	{
		transactionID=id;
		this.amount=amount;
	}
	void display()
	{
		System.out.println(transactionID + " | " + getPaymentType() + " | " + amount + " | " + calculateFee() + " | " + calculateCashback() + " | " + getFinalAmount() );
	}
	double calculateFee()
	{
		return 0;
	}
	double calculateCashback()
		{
			return 0;
		}
	double getFinalAmount()
	{
		return amount + calculateFee() - calculateCashback();
	}
	String getPaymentType()
	{
		return "General Payment";
	}
}
class CreditCard extends Payment
{
	CreditCard(int id,double amount)
	{
		super(id,amount);
	}
	@Override
	double calculateFee()
	{
	 double fee=amount * 0.03;
	 
	 if(amount > 50000)
	 {
		 fee=fee-500;
	 }
	 return Math.max(fee,  0);
	}
	@Override
	String getPaymentType() {
		return "Credit Card";
	}
}
class UPI extends Payment
{
	UPI(int id,double amount)
	{
		super(id,amount);
	}
	@Override
	double calculateFee()
	{
	 double fee=amount * 0.03;
	 
	 if(amount < 1000)
	 {
		 return 10;
	 }
	 return amount * 0.01;
	}
	@Override
	String getPaymentType() {
		return "UPI";
}
}
class Wallet extends Payment
{
	Wallet(int id,double amount)
	{
		super(id,amount);
	}
	@Override
	double calculateFee()
	{
	 return amount * 0.02;
	}
	double calculateCashback()
	{
		if(amount > 5000)
		{
			return 100;
		}
		return 0;
	}
	@Override
	String getPaymentType() {
		return "Wallet";
}
}
public class Poly {

	public static void main(String[] args) {
		Payment[]payments= {
		  new CreditCard(101,60000),
          new UPI(102,500),
          new Wallet(103,10000),
          new CreditCard(104,20000),
          new UPI(105,5000),
          new Wallet(106,3000)};
		
		double totalRevenue=0;
		double highestFee=-1;
		Payment highestPayment=null;
		
		System.out.println("ID | Type | Amount | Fee | CASHBACK | FINAL");
		
		for(Payment p:payments)
		{
			p.display();
			
			double fee=p.calculateFee();
			totalRevenue=totalRevenue+fee;
			
			if(fee > highestFee)
			{
				highestFee=fee;
				highestPayment=p;
			}
		}
		System.out.println("\nTotal Fee Revenue :" + totalRevenue);
		System.out.println("Highest Fee Payment :" + highestPayment.getPaymentType());
		System.out.println("Highest Processing Fee :" + highestFee);
	}
}

