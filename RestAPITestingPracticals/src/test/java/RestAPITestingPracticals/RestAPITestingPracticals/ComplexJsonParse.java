package RestAPITestingPracticals.RestAPITestingPracticals;

import Files.Payload;
import io.restassured.path.json.JsonPath;

public class ComplexJsonParse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JsonPath js = new JsonPath(Payload.CoursePrice());

		// Print No of courses returned by API

		int countofCourses = js.getInt("courses.size()");
		System.out.println(countofCourses);

		// Print Purchase Amount

		int purchaseAmnt = js.getInt("dashboard.purchaseAmount");
		System.out.println(purchaseAmnt);

		// Print Title of the first course
		String titleOfFirstCOurse = js.getString("courses[0].title");
		System.out.println(titleOfFirstCOurse);

		// Print All course titles and their respective Prices
		System.out.println("The title of courses with their prices");
		for (int i = 0; i < countofCourses; i++) {
			String courseTitles = js.getString("courses[" + i + "].title");
			int coursePrizes = js.getInt("courses[" + i + "].price".toString());

			System.out.println(courseTitles);
			System.out.println(coursePrizes);
		}

		// Print no of copies sold by RPA Course
		for (int i = 0; i < countofCourses; i++) {
			String courseTitles = js.getString("courses[" + i + "].title");
			if (courseTitles.equalsIgnoreCase("RPA")) {

				int copies = js.getInt("courses[" + i + "].copies");
				System.out.println("no of copies sold by RPA Course:" + copies);
				break;
			}
		}
	}

}
