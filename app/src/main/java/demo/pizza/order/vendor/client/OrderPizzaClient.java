package demo.pizza.order.vendor.client;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.Scanner;

public class OrderPizzaClient {

    private String baseUrl = "http://appserverw:5000";
    private int defaultTimeout = 30000;

    public String fetchOrdersFromVendor() throws Exception {
        var url = URI.create(baseUrl + "/api/orders").toURL();
        var connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setConnectTimeout(defaultTimeout);
        connection.setReadTimeout(defaultTimeout);

        int status = connection.getResponseCode();
        if (status == 200) {
            try (Scanner scanner = new Scanner(connection.getInputStream()).useDelimiter("\\A")) {
                return scanner.hasNext() ? scanner.next() : "";
            }
        } else {
            throw new RuntimeException("Failed to fetch orders from vendor. Status code: " + status);
        }
    }

    public String auth(byte[] authBody) throws Exception {
        var url = URI.create(baseUrl + "/api/auth").toURL();
        var connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("POST");
        connection.setDoOutput(true);
        connection.setConnectTimeout(defaultTimeout);
        connection.setReadTimeout(defaultTimeout);
        connection.setRequestProperty("Content-Type", "application/json");
        connection.getOutputStream().write(authBody);

        int status = connection.getResponseCode();
        if (status == 200) {
            try (Scanner scanner = new Scanner(connection.getInputStream()).useDelimiter("\\A")) {
                return scanner.hasNext() ? scanner.next() : "";
            }
        } else {
            throw new RuntimeException("Auth failed. Status code: " + status);
        }
    }

    public String createOrder(byte[] jsonBody, String token) throws Exception {
        var url = URI.create(baseUrl + "/api/orders").toURL();
        var connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("POST");
        connection.setDoOutput(true);
        connection.setConnectTimeout(defaultTimeout);
        connection.setReadTimeout(defaultTimeout);
        connection.setRequestProperty("Content-Type", "application/json");
        if (token != null) {
            connection.setRequestProperty("Authorization", token);
        }

        connection.getOutputStream().write(jsonBody);

        int status = connection.getResponseCode();
        if (status == 200 || status == 201) {
            try (Scanner scanner = new Scanner(connection.getInputStream()).useDelimiter("\\A")) {
                return scanner.hasNext() ? scanner.next() : "";
            }
        } else {
            throw new RuntimeException("Order creation failed. Status code: " + status);
        }
    }

    public String deleteOrder(String orderId) throws Exception {
        var url = URI.create(baseUrl + "/api/orders/" + orderId).toURL();
        var connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("DELETE");
        connection.setConnectTimeout(defaultTimeout);
        connection.setReadTimeout(defaultTimeout);

        int status = connection.getResponseCode();
        if (status == 200 || status == 204) {
            try (Scanner scanner = new Scanner(connection.getInputStream()).useDelimiter("\\A")) {
                return scanner.hasNext() ? scanner.next() : "";
            }
        } else {
            throw new RuntimeException("Order deletion failed. Status code: " + status);
        }
    }
}
