package dEMoTeStNG;

public class PS1 {

	int a;
	
	public PS1(int a) {
		this.a=a;
	}
	
	public int increment() {
		a= this.a+1;
		
		return a;
	}
	public int decrement() {
		a= this.a-1;
		
		return a;
	}
}
