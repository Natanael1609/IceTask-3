public abstract class  staff implements istaff {
    int staffNumbers;
    String staffLocation;

    public Staff (int staffNumbers,String staffLocation){
        this.staffLocation =staffLocation;
        this.staffNumbers = staffNumbers;

    }

    public int getStaffNumbers() {
        return staffNumbers;
    }

    public String getStaffLocation() {
        return staffLocation;
    }
}
