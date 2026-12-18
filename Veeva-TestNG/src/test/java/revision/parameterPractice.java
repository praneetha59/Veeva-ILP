package revision;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class parameterPractice {
    @Parameters({"username","password"})
    @Test
    public void login(String user , String pass){
        System.out.println(user);
        System.out.println(pass);
    }
}
