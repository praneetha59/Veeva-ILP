package revision;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataproviderREV {
    @DataProvider(name ="Logi")
    public Object [][] getData(){
        return new Object[][]{
                {"standard_user","secret_sauce"},
                {"locked_out_user","secret_sauce"},
                {"invalid_user","wrong_password"}
        };
    }
    @Test(dataProvider = "Logi")
    public void login(String user,String pass){
        System.out.println(user+" "+pass);
    }
}
