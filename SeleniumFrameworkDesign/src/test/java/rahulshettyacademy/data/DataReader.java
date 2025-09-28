package rahulshettyacademy.data;

import java.io.File;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.List;

public class DataReader {


//Here you can write N number of utillities to scan your json or reyrive values based on your requirement 
/*Many utillities available in marjet we have something called FileUtills readFileTo string in java in java there is one 
	method which reads the file means that means if you pass scnans json file it will scan the entire content of your json and 
	convert that into string variable that is provided by FileUtills package which is comming from commons.io   */

	//now we have json variable in place so we can catch entire json content as string format it got stored in this variable

//there is some jackson api which is external utillities are there which can convert your json content to hashmap 	
	
	
	
	public void getJsonDataToMap()
	{
		//read json To string and we have to send the file as argument 
		String jsonContent = FileUtils.readFileToString(new File(System.getProperty("user.dir")+"\\src\\test\\java\\rahulshettyacademy\\data\\PurchaseOrder.json"));

		//String to Hashmap -jackson Databind
		ObjectMapper mapper=new ObjectMapper();
		List<HashMap<String, String>> data=mapper.readValues(jsonContent, new TypeReference<List<HashMap<String, String>>>(){});
	}


}