class RBI{

	public void ROI()
	{
		System.out.println("RBI's rate of interest is 8.7%");
	}
 }
class SBI extends RBI{

	public void ROI()
	{
		System.out.println("SBI's rate of interest is 7.7%");
	}
 }
class ICICI extends RBI{

	public void ROI()
	{
		System.out.println("ICICI's rate of interest is 6.7%");
	}
 }
public class HDFCbank extends RBI{

	public void ROI()
	{
		System.out.println("HDFC's rate of interest is 5.7%");
	}

	public static void main(String args[])
	{
		RBI r=new RBI();
		r.ROI();
		SBI s=new SBI();
		s.ROI();
		ICICI i=new ICICI();
		i.ROI();
		HDFCbank h=new HDFCbank ();
		h.ROI();
		
		
	}
}
