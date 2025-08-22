package Com.spring_04_Projects._05_Spri_beginanno_pr;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class UniversityApp 
{
    public static void main( String[] args )
    {
    	// Instructing spring framwork to start its activity
    	ClassPathXmlApplicationContext ctx=new ClassPathXmlApplicationContext("beginanno.xml");
    	
    	
    	// ByNameSetter method) wiring
//    	Professor objpro1=(Professor)ctx.getBean("prof1");
//    	System.out.println(objpro1);
//    	
//    	Professor objpro2=(Professor)ctx.getBean("profesr");
//    	System.out.println(objpro2);
//    	
//    	Professor objpro3=(Professor)ctx.getBean("prof3");
//    	System.out.println(objpro3);
//    	
//    	University unobj=(University)ctx.getBean("univ");
//    	System.out.println(unobj);
    	
    	
    	// ByType(Setter method) wiring       
//    	Professor objpro1=(Professor)ctx.getBean("prof1");
//    	System.out.println(objpro1);
//    	
//    	University unobj=(University)ctx.getBean("univ");
//    	System.out.println(unobj);

    	
    	//  Constructor injection
    	Professor objpro1=(Professor)ctx.getBean("prof1");
    	System.out.println(objpro1);
    	
    	University unobj=(University)ctx.getBean("univ");
    	System.out.println(unobj);
    	
    	
    }
}
