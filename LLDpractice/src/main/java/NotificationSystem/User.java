package NotificationSystem;

public class User {
    private String email;
    private String phone;
    private String deviceID;

    public User(String email, String phone, String deviceID) {
        this.email = email;
        this.phone = phone;
        this.deviceID = deviceID;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getDeviceID() {
        return deviceID;
    }
}
