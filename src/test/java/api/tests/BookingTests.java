package api.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.github.javafaker.Faker;

import api.endpoints.UserEndPoints;
import api.payloads.BookingDates;
import api.payloads.BookingModuleBodies;
import io.restassured.response.Response;

public class BookingTests {

	Faker faker;
	BookingModuleBodies payload;
	BookingDates bookingdates;

	@BeforeClass
	public void setup() {
		faker = new Faker();
		payload = new BookingModuleBodies();
		bookingdates = new BookingDates();

		// pass booking dates
		bookingdates.setCheckin("2026-01-01");
		bookingdates.setCheckout("2026-01-10");

		// pass other booking details
		payload.setFirstname("Rahul");
		payload.setLastname("Sharma");
		payload.setTotalprice(100);
		payload.setDepositpaid(false);
		payload.setBookingdates(bookingdates);
		payload.setAdditionalneeds("Breakfast");
	}

	@Test(priority = 1)
	public void testCreateBooking() {
		Response response = UserEndPoints.CreateBookings(payload);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);

	}

	@Test(priority = 2)
	public void testViewNewBooking() {
		Response response = UserEndPoints.getBookingByFullName(this.payload.getFirstname(), this.payload.getLastname());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);

	}

	@Test(priority = 3)
	public void testUpdateBooking() {
		String id = UserEndPoints.CreateBookings(payload).then().extract().path("bookingid").toString();
		payload.setFirstname("Rohit");
		payload.setLastname("Raj");
		Response response = UserEndPoints.updateBookingById(id, this.payload);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 403);
	}

}
