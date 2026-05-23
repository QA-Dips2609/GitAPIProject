package RestAPITestingPracticals.RestAPITestingPracticals;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;
import java.util.Arrays;

import org.testng.Assert;

import com.sun.tools.javac.util.List;
import com.sun.tools.javac.util.DefinedBy.Api;

import POJO.GetCourse;
import POJO.WebAutomation;

public class OAuthdemo {

	public static String[] courseList = { "Selenium Webdriver Java", "Cypress", "Protractor" };

	public static void main(String[] args) {
		String response = given()
				.formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
				.formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W").formParam("grant_type", "client_credentials")
				.when().log().all().post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token")
				.asString();

		System.out.println(response);
		JsonPath js = new JsonPath(response);
		String accesstoken = js.getString("access_token");

		GetCourse gc = given().queryParam("access_token", accesstoken).when().log().all()
				.get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").as(GetCourse.class);
		System.out.println(gc);

		System.out.println("linked details:" + gc.getLinkedIn());
		System.out.println("Expertise details:" + gc.getExpertise());
		
//get the title of course SoapUI Webservices testing from api course with it's price

		System.out.println("course title of Soap:" + gc.getCourses().getApi().get(1).getCourseTitle());

		java.util.List<POJO.Api> apiCourses = gc.getCourses().getApi();
		for (int i = 0; i < apiCourses.size(); i++) {
			if (apiCourses.get(i).getCourseTitle().equalsIgnoreCase("SoapUI Webservices testing")) {
				System.out.println("Price of course is:" + apiCourses.get(i).getPrice());
			}
		}

		// get the course title from webautomation

		java.util.List<POJO.WebAutomation> webAutoCourses = gc.getCourses().getWebAutomation();
		System.out.println("list of courses in webAUtomation are:");
		for (int i = 0; i < webAutoCourses.size(); i++) {
			System.out.println(webAutoCourses.get(i).getCourseTitle());
		}

		// need to check actual n expected are same or not
		ArrayList<String> a = new ArrayList<String>();
		for (int i = 0; i < webAutoCourses.size(); i++) {
			a.add(webAutoCourses.get(i).getCourseTitle());
		}
		java.util.List<String> expectedList = Arrays.asList(courseList);
		Assert.assertTrue(a.equals(expectedList));

	}

}
