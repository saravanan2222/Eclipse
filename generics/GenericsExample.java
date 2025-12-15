package generics;

public class GenericsExample {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		Printer<Integer> integerPrinter = new Printer<>(34);
		integerPrinter.print();
		
		Printer<Double> doublePrinter = new Printer<>(34.6);
		doublePrinter.print();
		
		Printer<String> stringPrinter = new Printer<>("String Printer");
		stringPrinter.print();
	}

}
