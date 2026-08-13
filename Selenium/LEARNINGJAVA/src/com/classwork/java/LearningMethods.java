package com.classwork.java;

public class LearningMethods {

	public static void main(String[] args) {
		
	 LearningMethods  learningmethods = new LearningMethods();
	 learningmethods.arrumentMethod(30, 20, 'a');
	 System.out.println(learningmethods.getName());
	 learningmethods.noarrumentMethod();
	 LearningMethods.staticMethod();
	 staticMethod();
	 learningmethods.nonstaticMethod();
	 
		
	}
	//argument method : 
	public void arrumentMethod (int a , int b , char c ) {
	
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
	}
	
	//No argument method 
	
	public void noarrumentMethod ()
	{
		System.out.println("This is not Argument Method");
	}
	
	//Learning Method no argument method 
	
	public String getName() {
		
		return "viraj";
	}
	
	//No return type function
	
	public void noretuenType() {
		
		System.out.println("No Retuen Type Funcation");
	}
	
	//static method
	//classname.method name ( how to static method Call ) or direct method name 
	
	public static void staticMethod() {
		System.out.println("This is a static Method");
	}
	
	public void nonstaticMethod()
	{
		System.out.println("Non Static Method");
	}
	
	

}
