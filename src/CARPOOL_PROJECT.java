// THE CARPOOL PROJECT

class DRIVERS{

    private String d_name;
    private String d_id;
    private String d_area;
    private String d_car;
    private int seats;
    // private String pickup;
    //private String drop;
    private int d_timing;



    public DRIVERS(String d_name , String d_id , String d_area , String d_car, int d_timing, int seats){
        this.d_name = d_name;
        this.d_id = d_id;
        this.d_car = d_car;
        this.d_area = d_area;
        this.d_timing = d_timing;
        this.seats = seats;

    }

    public String getD_name(){
        return d_name;
    }
    public String getD_id(){
        return d_id;
    }
    public String getD_car(){
        return d_car;
    }
    public String getD_area(){
        return d_area;
    }
    public int getSeats(){
        return seats;
    }










}

class PASSENGER{
    private String p_name;
    private int p_id;
    // private Boolean request;
    private int p_timing;
    private String p_area;



    public PASSENGER (String p_name , int p_id , int p_timing , String p_area){
        this.p_name = p_name;
        this.p_id = p_id;
        this.p_timing = p_timing;
        this.p_area = p_area;
    }





}

class BOOKING{
    private Boolean booking;

}






















public class CARPOOL_PROJECT {
    public static void main(String[] args) {

    }

}
