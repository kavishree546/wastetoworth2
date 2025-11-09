public class PickupRequest implements Comparable<PickupRequest> {

    private int id;
    private String username;
    private String category;
    private String location;
    private double estimatedValue;
    private String status;
    private String phone;

    // ✅ Constructor used while INSERTING into DB (id auto-generated)
    public PickupRequest(String username, String category, String location,
                         double estimatedValue, String phone) {
        this.username = username;
        this.category = category;
        this.location = location;
        this.estimatedValue = estimatedValue;
        this.phone = phone;
        this.status = "Pending"; // default status when pushing request
    }

    // ✅ Constructor used while FETCHING FROM DB
    public PickupRequest(int id, String username, String category, String location,
                         double estimatedValue, String phone, String status) {
        this.id = id;
        this.username = username;
        this.category = category;
        this.location = location;
        this.estimatedValue = estimatedValue;
        this.phone = phone;
        this.status = status;
    }

    // ✅ Getters (used in ViewRequestFrame)
    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getCategory() {
        return category;
    }

    public String getLocation() {
        return location;
    }

    public double getEstimatedValue() {
        return estimatedValue;
    }

    public String getPhone() {
        return phone;
    }

    public String getStatus() {
        return status;
    }

    // ✅ Update status when collector accepts request
    public void setStatus(String status) {
        this.status = status;
    }

    // ✅ Sorting logic for PriorityQueue (Higher estimated value = higher priority)
    @Override
    public int compareTo(PickupRequest other) {
        return Double.compare(other.estimatedValue, this.estimatedValue);
    }
}
