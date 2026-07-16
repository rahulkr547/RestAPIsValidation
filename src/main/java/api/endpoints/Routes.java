package api.endpoints;


//using this class for only keeping URLs
public class Routes {
	
	public static String base_url= "https://restful-booker.herokuapp.com";
	
	
	public static String getAllBookings_url= base_url+"/booking";
	public static String postBooking_url= base_url+"/booking";

	public static String putBookingById_url= base_url+"/booking/{id}";
	public static String patchBookingById_url= base_url+"/booking/{id}";
	public static String deleteBookingbyId_url= base_url+"/booking/{id}";
	public static String getBookingByName_url= base_url+"/booking";
	
}
