package prg2;

public class evnodd {
	public static String display(int m)
	{
		if(m%2 == 0) return "Even";
		else return "odd";
		
	}
	
	public static void main(String[] args)
	{
		System.out.println(display(55));
	}

}
