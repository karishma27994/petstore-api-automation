package api.endpoints;

public class RouteUrl {

    public static String baseUrl = "https://petstore.swagger.io/v2";

    //User module
    public static String get_url = baseUrl + "/user/{username}";
    public static String post_url = baseUrl + "/user";
    public static String put_url = baseUrl + "/user/{username}";
    public static String delete_url = baseUrl + "/user/{username}";

}
