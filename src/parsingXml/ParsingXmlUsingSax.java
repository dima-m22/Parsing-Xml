package parsingXml;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

public class ParsingXmlUsingSax {
	public static void main(String[] args) {

	 try {
         
         SAXParserFactory factory = SAXParserFactory.newInstance();
         SAXParser saxParser = factory.newSAXParser();

         
         DefaultHandler handler = new DefaultHandler() {
             boolean bName = false;
             boolean bAge = false;

             @Override
             public void startElement(String uri, String localName,String qName, Attributes attributes) throws SAXException {
                 if (qName.equalsIgnoreCase("name")) {
                     bName = true;
                 } else if (qName.equalsIgnoreCase("age")) {
                     bAge = true;
//                     System.out.println(attributes.getValue(qName));
                 }
                 
             }

             @Override
             public void characters(char[] ch, int start, int length) throws SAXException {
                 if (bName) {
                     System.out.println("Name: " + new String(ch, start, length));
                     bName = false;
                 } else if (bAge) {
                     System.out.println("Age: " + new String(ch, start, length));
                     bAge = false;
                 }
             }

             @Override
             public void endElement(String uri, String localName, String qName) throws SAXException {
                 if (qName.equalsIgnoreCase("person")) {
                     System.out.println("---- End of Person ----");
                 }
             }
         };

         // Parse XML file
         saxParser.parse("C:\\Users\\HP\\Downloads\\notpad++\\People.xml", handler);

     } catch (Exception e) {
         e.printStackTrace();
     }}
		 
	}


