package basics;

import org.testng.annotations.AfterGroups;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.Test;

public class GroupAnnotations {
    @BeforeGroups("regression")
    void setup(){
        System.out.println("beforeGroup");
    }

    @Test(groups="regression", priority=1)
    void login(){
        System.out.println("loggigin in");
    }

    @Test(groups = "regression",priority = 2)
    void Search(){
        System.out.println("searching");
    }

    @AfterGroups("regression")
    void cleanup(){
        System.out.println("aftergroup");
    }
}
