package omnicart.api;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.*;
import java.util.*;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
public class CartApiTest {
 @BeforeClass public void setup(){ RestAssured.baseURI="https://dummyjson.com"; }
 @DataProvider(name="cartPayloads") public Object[][] payloads(){ return new Object[][]{{1,1,2},{2,2,1}}; }
 @Test public void getProducts(){ given().when().get("/products").then().statusCode(200).body("products",not(empty())); }
 @Test(dataProvider="cartPayloads") public void cartLifecycle(int userId,int productId,int qty){
  Response created=given().contentType("application/json").body(Map.of("userId",userId,"products",List.of(Map.of("id",productId,"quantity",qty)))).when().post("/carts/add").then().statusCode(anyOf(is(200),is(201))).extract().response();
  int id=created.jsonPath().getInt("id"); Assert.assertTrue(id>0);
  given().contentType("application/json").body(Map.of("merge",true,"products",List.of(Map.of("id",productId,"quantity",qty+1)))).when().put("/carts/"+id).then().statusCode(200).body("id",equalTo(id));
  given().when().delete("/carts/"+id).then().statusCode(200);
 }
 @Test public void missingCartReturnsNotFound(){ given().when().get("/carts/99999999").then().statusCode(404); }
}
