package RestAPITestingPracticals.RestAPITestingPracticals;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;
import java.util.List;

import POJO.AddPlace;
import POJO.Location;

public class SerializeTest {
	public static void main(String[] args) {

		RestAssured.baseURI = "https://rahulshettyacademy.com";

		AddPlace p = new AddPlace();
		p.setAccuracy(50);
		p.setAddress("26, Mumbai, jogeshwari");
		p.setLanguage("English");
		p.setName("Dipika");
		p.setPhone_number("(+91) 9960323776");
		p.setWebsites("https://jsoneditoronline.org/");

		List<String> myList = new ArrayList<String>();
		myList.add("shoe park");
		myList.add("shop");

		p.setTypes(myList);

		Location l = new Location();
		l.setLat(-38.383494);
		l.setLng(33.427362);

		p.setLocation(l);

		Response res = given().queryParams("key", "qaclick123").log().all().body(p).when()
				.post("/maps/api/place/add/json").then().assertThat().statusCode(200).extract().response();

		String responseString = res.asString();
		System.out.println(responseString);

	}

}
