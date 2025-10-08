package automationTesting.data;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

public class dataReader {

    public List<HashMap<String, String>> readjsondata() throws IOException {

        //Read Json to string
      String Jsoncontent = FileUtils.readFileToString(new File("src/test/java/automationTesting/data/testdata.json"), StandardCharsets.UTF_8);

      //string to HasMap

        ObjectMapper mapper = new ObjectMapper();

        List<HashMap<String, String>> data = mapper.readValue(Jsoncontent, new TypeReference<List<HashMap<String, String>>>() {
        });

        return data;




    }
}
