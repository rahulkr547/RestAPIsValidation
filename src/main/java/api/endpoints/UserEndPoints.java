package api.endpoints;

import static io.restassured.RestAssured.given;

import api.payloads.BookingModuleBodies;
import io.restassured.response.Response;
import io.restassured.http.ContentType;

//using this class for creating all the CRUD operations for user
public class UserEndPoints {

	public static Response CreateBookings(BookingModuleBodies payload) {
		Response response = given().contentType(ContentType.JSON).body(payload).when()
				.post(Routes.postBooking_url);
		return response;
	}
	
	public static Response getBookingByFullName(String firstname, String lastname) {
		Response response = given().contentType(ContentType.JSON)
				.queryParam("firstname", firstname)
				.queryParam("lastname", lastname)
				.when().get(Routes.getBookingByName_url);
		return response;
	}

	public static Response CheckAllBookings() {
		Response response = given().when().get(Routes.getAllBookings_url);

		return response;
	}

	public static Response updateBookingById(String id, BookingModuleBodies payload) {

		Response response = given().contentType(ContentType.JSON).accept(ContentType.JSON)
				.header("Authorization", "Bearer abc123").body(payload).when().put(Routes.putBookingById_url);

		return response;
	}

}
