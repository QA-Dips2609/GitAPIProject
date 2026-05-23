package RestAPITestingPracticals.RestAPITestingPracticals;

import org.testng.Assert;
import org.testng.annotations.Test;

import Files.Payload;
import io.restassured.path.json.JsonPath;

public class SumValidations {

//Verify if Sum of all Course prices matches with Purchase Amount
	@Test
	public void SumOfCourses() {
		JsonPath js = new JsonPath(Payload.CoursePrice());
		int countOfCourses = js.getInt("courses.size()");
		int sum = 0;
		for (int i = 0; i < countOfCourses; i++) {
			int coursePrice = js.getInt("courses[" + i + "].price");
			int courseCopies = js.getInt("courses[" + i + "].copies");
			int coursewiseprice = coursePrice * courseCopies;
			System.out.println(coursewiseprice);
			sum = sum + coursewiseprice;
		}
		System.out.println("Total Amount of course copies:" + sum);
		int purchaseAmnt = js.getInt("dashboard.purchaseAmount");
		System.out.println("Purchase Amount is:" + purchaseAmnt);
		Assert.assertEquals(sum, purchaseAmnt);
	}
}
