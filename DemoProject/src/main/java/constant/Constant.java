package constant;

public class Constant {

	public static final String TESTDATAFILE = System.getProperty("user.dir")
			+ "\\src\\test\\resources\\TestDataSample.xlsx";
	public static final String CONFIGFILE=System.getProperty("user.dir")+"\\src\\main\\resources\\config.properties";
	public static final String UNABLETOLOGINWITHVALIDUSERNAMEVALIDPASSWORD="Homepage not loaded with with valid credentials";
	public static final String LOGINWITHINVALIDUSERNAME="Homepage is loaded with incorrect username";
	public static final String LOGINWITHINVALIDPASSWORD="Homepage is loaded with incorrect password";	
	public static final String LOGINWITHINVALIDUSERNAMEINVALIDPASSWORD="Homepage is loaded with incorrect username and password";

}
