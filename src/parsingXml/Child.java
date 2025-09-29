package parsingXml;

public class Child {
	
		   String name;
		   int age;
		   
		   
		   public Child(String name,int age) {
			   this.name=name;
			   this.age=age;
		   }


		   @Override
		   public String toString() {
			return "Person [name=" + name + ", age=" + age + "]";
		   }
}
