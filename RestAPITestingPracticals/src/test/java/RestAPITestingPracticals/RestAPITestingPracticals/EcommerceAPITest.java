package RestAPITestingPracticals.RestAPITestingPracticals;

import POJO.LoginRequest;
import POJO.LoginResponse;
import POJO.OrderDetails;
import POJO.Orders;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import junit.framework.Assert;

import static io.restassured.RestAssured.*;

import java.awt.List;
import java.io.File;
import java.util.ArrayList;

public class EcommerceAPITest {

	public static void main(String[] args) {
		RequestSpecification req = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.setContentType(ContentType.JSON).build();

		LoginRequest loginRequest = new LoginRequest();
		loginRequest.setUserEmail("tambedipika26@gmail.com");
		loginRequest.setUserPassword("Aadhya040924");

		RequestSpecification reqLogin = given().relaxedHTTPSValidation().log().all().spec(req).body(loginRequest);
		LoginResponse loginResponse = reqLogin.when().post("/api/ecom/auth/login").then().log().all().extract()
				.response().as(LoginResponse.class);

		System.out.println(loginResponse.getToken());
		String token = loginResponse.getToken();
		System.out.println(loginResponse.getUserId());
		String userId = loginResponse.getUserId();
		System.out.println(loginResponse.getMessage());

		// add request
		RequestSpecification addproductBasereq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.addHeader("Authorization", token).build();

		RequestSpecification reqAddProduct = given().log().all().spec(addproductBasereq)
				.formParam("productName", "qwerty").formParam("productAddedBy", userId)
				.formParam("productCategory", "fashion").formParam("productSubCategory", "shirts")
				.formParam("productPrice", "11500").formParam("productDescription", "Addias Originals")
				.formParam("productFor", "women")
				.multiPart("productImage", new File("C:\\Users\\Dipika\\Desktop\\nature.jpg"));

		String addProductResponse = reqAddProduct.when().post("/api/ecom/product/add-product").then().log().all()
				.extract().response().asString();

		JsonPath js = new JsonPath(addProductResponse);
		String productId = js.get("productId");
		js.getString("message");

		// create Order

		RequestSpecification createOrderBasereq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.setContentType(ContentType.JSON).addHeader("Authorization", token).build();

		OrderDetails orderDetails = new OrderDetails();
		orderDetails.setCountry("India");
		orderDetails.setProductOrderedId(productId);

		ArrayList<OrderDetails> orderDetailsList = new ArrayList<OrderDetails>();

		orderDetailsList.add(orderDetails);

		Orders orders = new Orders();
		orders.setOrders(orderDetailsList);

		RequestSpecification createOrderreq = given().log().all().spec(createOrderBasereq).body(orders);

		String responseAddOrder = createOrderreq.when().post("/api/ecom/order/create-order").then().log().all()
				.extract().response().asString();

		System.out.println(responseAddOrder);

		// Delete Product

		RequestSpecification deleteOrderBasereq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.setContentType(ContentType.JSON).addHeader("Authorization", token).build();

		RequestSpecification deleteOrderreq = given().log().all().spec(deleteOrderBasereq).pathParam("productId",
				productId);
		String deleteOrderResponse = deleteOrderreq.when().delete("/api/ecom/product/delete-product/{productId}").then()
				.log().all().extract().response().asString();

		JsonPath js1 = new JsonPath(deleteOrderResponse);
		Assert.assertEquals("Product Deleted Successfully", js1.get("message"));

	}

}
