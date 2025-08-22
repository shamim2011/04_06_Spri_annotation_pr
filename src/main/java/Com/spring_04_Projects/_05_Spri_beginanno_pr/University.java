package Com.spring_04_Projects._05_Spri_beginanno_pr;

public class University {
	Professor profesr;

	public University() {
		super();
		// TODO Auto-generated constructor stub
	}

	public University(Professor profesr) {
		super();
		System.out.println("Constructor got execute");  // Only for constructor
		this.profesr = profesr;
	}

	public Professor getProfesr() {
		return profesr;
	}

	public void setProfesr(Professor profesr) {
		System.out.println("Setter got execute");   // Only for setter in (byName/byType)
		this.profesr = profesr;
	}

	@Override
	public String toString() {
		return "University [profesr=" + profesr + "]";
	}


}
