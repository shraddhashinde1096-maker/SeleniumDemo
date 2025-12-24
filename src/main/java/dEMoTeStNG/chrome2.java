package dEMoTeStNG;

public class chrome2 implements WebDriv3{

	

	public void incdenc() {
		PS1 p= new PS1(3);
		System.out.println(p.increment());
		System.out.println(p.decrement());
		System.out.println("Doing code changes in line 1");

		//p.decrement();
	}

	@Override
	public void getDataOne() {
		System.out.print("bffbnf");
		System.out.println("Doing code changes in line 2");
		System.out.println("Doing code changes in line 3");
		System.out.println("Doing code changes in line 4");
		System.out.println("Doing code changes in line 5");
	}
	
	public void getDataTwo() {
		System.out.print("bffbnf");
		System.out.println("Doing code changes in line 6");
		System.out.println("Doing code changes in line 7");
	
	}
	public void getDataThree() {
		System.out.print("bffbnf");
		System.out.println("Doing code changes in line 8");
		System.out.println("Doing code changes in line 9");
	
	}
}
