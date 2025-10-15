package codes;

public class Grades {
	static int english;
	static int maths;
	static int science;
	static int total;
	static String name;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Grades s1=new Grades("Siddhu",20,10,15);
		s1.marks();
		Grades s2=new Grades("Keerthy",14,32,26);
		s2.marks();

	}
	Grades(String n,int e, int m,int s){
		this.name=n;
		this.english=e;
		this.maths=m;
		this.science=s;
	}
	public void marks(){
		System.out.println("Student name: "+this.name);
		System.out.println("Marks secured on English: "+this.english);
		System.out.println("Marks secured on Maths: "+this.maths);
		System.out.println("Marks secured on Science: "+this.science);
		total=this.english+this.maths+this.science;
		System.out.println("Total Marks: "+total);
		if(total>=90){
			System.out.println("Grade A");
		}
		else if (total>=70){
			System.out.println("Grade B");
		}
		else if (total>=60){
			System.out.println("Grade C");
		}
		else if(total>=50){
			System.out.println("Grade D");
		}
		else{
			System.out.println("Grade F");
		}
		System.out.println("\t");
	}

}
