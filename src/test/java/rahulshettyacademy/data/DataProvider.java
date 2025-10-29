package rahulshettyacademy.data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;


public class DataProvider {
	
	//read json to String
	public List<HashMap<String, String>> getJasonDataToMap() throws IOException {
	String jscontent = FileUtils.readFileToString(new File(System.getProperty("user.dir")+"\\src\\test\\java\\rahulshettyacademy\\data\\PurchaseOrder.json"),
			StandardCharsets.UTF_8);
	
	//Again we have to convert string to hashmap, for this we will use jackson databind dependency
	//it will have Objectmapper class and from this we have to call method named: readValue
	
	ObjectMapper mapper = new ObjectMapper();
	List<HashMap<String, String>> data = mapper.readValue(jscontent,new TypeReference<List<HashMap<String,String>>>(){});
	return data;
	}
}
