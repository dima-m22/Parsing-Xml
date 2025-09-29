package parsingXml;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import java.util.List;        
import java.util.ArrayList;


import org.w3c.dom.Element;
import org.w3c.dom.Node;

import java.io.File;
import java.util.ArrayList;

                                                                          //using DOM
public class XmlParserEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       try {
    	   File file=new File("C:\\Users\\HP\\Downloads\\notpad++\\people.xml");
    	   
      //create document builder
           DocumentBuilderFactory factory=DocumentBuilderFactory.newInstance();
           DocumentBuilder builder=factory.newDocumentBuilder();
           
       //parse xml file into document
           Document document=builder.parse(file);
           document.getDocumentElement().normalize(); 
           
       //root element 
           System.out.println("Root element "+document.getDocumentElement().getNodeName());

           
       //now for reading the <>tags will read <person> tag here
           NodeList nodelist=document.getElementsByTagName("person");
           NodeList nodelist2=document.getElementsByTagName("child");
           
           List <Person> persons=new ArrayList<Person>();
           List <Child> childs=new ArrayList<Child>();
           
           //for person data
           for(int i=0;i<nodelist.getLength();i++) {
        	   Node node=nodelist.item(i);
        	   
        	   if(node.getNodeType()==Node.ELEMENT_NODE) {
        		   Element element=(Element) node;
        		   
        		  String name=element.getElementsByTagName("name").item(0).getTextContent();
        		  String age=element.getElementsByTagName("age").item(0).getTextContent();
        		  
        		  persons.add(new Person(name,Integer.parseInt(age)));
        		  System.out.println(persons.get(persons.size()-1));}
           }
        		
           //for Child data
           for(int i=0;i<nodelist2.getLength();i++) {
        	   Node node2=nodelist2.item(i);
        	   
        	   if(node2.getNodeType()==Node.ELEMENT_NODE) {
        		   Element element2=(Element) node2;
        		   
        		  String name2=element2.getElementsByTagName("name").item(0).getTextContent();
        		  String age2=element2.getElementsByTagName("age").item(0).getTextContent();
        		  
        		  childs.add(new Child(name2,Integer.parseInt(age2)));
        		  System.out.println(childs.get(childs.size()-1));}
           }  
        	   
        	   
        	   
        		  
       	  //if i just want any specific name just change the argument:
        		  
//        		  NodeList names=document.getElementsByTagName("name");
//        		  Node node=names.item(0);
//                String firstName = node.getTextContent();//first way
//        		  String firstname=document.getElementsByTagName("name").item(0).getTextContent();//2nd easily
//        		  System.out.println(firstname);
        		  
        		  
        		  
        		  
          //if i want to call all names i've
        		   
//        		  NodeList names=document.getElementsByTagName("name");
//        		  for(int i=0;i<names.getLength();i++) {
//        			  Node node=names.item(i);
//        			  if(node.getNodeType()==Node.ELEMENT_NODE) {
//        				  String name=node.getTextContent();
//        				  System.out.println(name);}
//           }
//        			  
           
           
           
        		  
        		 
        		 
        		  
        		  
        	   
           
           
           }    catch(Exception e) {
    	   e.printStackTrace();
       }
              

}}
