
package in.java.app.dto;

public class ApiResponse {

    private String message;
    private String username;

    public ApiResponse(String message, String username) {
        this.message = message;
        this.username = username;
    }

    public String getMessage() {
        return message;
    }

    public String getUsername() {
        return username;
    }
}
