package second;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class PracticeTest {

	 @BeforeSuite
	    public void bs() {
	        System.out.println("Before Suite");
	    }

	    @BeforeClass
	    public void bc() {
	        System.out.println("Before Class");
	    }

	    @BeforeMethod
	    public void bm() {
	        System.out.println("Before Method");
	    }

	    @Test(priority=2)
	    public void test1() {
	        System.out.println("Login");
	    }

	    @Test(priority=1,enabled =false)
	    public void test2() {
	        System.out.println("Search products");
	    }
	    @Test(priority=3,invocationCount=3)
	    public void test3() {
	        System.out.println("Add to cart");
	    }
	    @Test(priority=4)
	    public void test4() {
	        System.out.println("Payment");
	    }
	    @AfterMethod
	    public void am() {
	        System.out.println("After Method");
	    }

	    @AfterClass
	    public void ac() {
	        System.out.println("After Class");
	    }

	    @AfterSuite
	    public void as() {
	        System.out.println("After Suite");
	    }
	        
}
