public class Patient { //ปรกาศตามหลักencapsulation
    private int id;
    private String name;
    private int birthYear;
    private double height;
    private double weight;
    private String bloodGroup;
    private int phoneNumber;



    public Patient(int id,String name,int birthYear,double height,double weight){
        this.id = id;
        this.name = name;

        /// ตรวจสอบค่าติดลบหรือศูนย์(Add your own logic to handle such cases.)
        if(birthYear > 0){
            this.birthYear = birthYear;
        }else {
            this.birthYear = 0;
        }

        if(weight > 0){
            this.weight = weight;
        }else {
            this.weight = 0;
        }

        if(height > 0){
            this.height = height;
        }else {
            this.height = 0;
        }

    }


    /// สร้างgetter methods แบบpublicเพื่อเข้าถึงข้อมูลprivate field(Implement public getter methods for each private field)
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public int getBirthYear(){
        return birthYear;
    }
    public double getHeight(){
        return height;
    }
    public double getWeight(){
        return weight;
    }
    public String getBloodGroup(){
        return bloodGroup;
    }
    public int getPhoneNumber(){
        return phoneNumber;
    }


    /// สร้างmethodคำนวณอายุ(Add a method to calculate and return the patient's age based on the current year. Use the following method format)
    public int getAge(int currentYear){
        if(currentYear <= 0 || currentYear < birthYear){
            return 0;
        }
        return currentYear - birthYear;

    }

    /// สร้างmethod BMI
    public double getBMI(){
        if(height <=0 || weight <=0){
            return 0.0;
        }else{
            double Height_meter = height/100;
            return weight/Math.pow(Height_meter,2);
        }
    }

    /// สร้างdisplayDetails (Add a method to display patient's details)
    public void displayDetails(int currentYear) {
        System.out.println("Patient Name: " + name);
        System.out.println("Patient Age: " + getAge(currentYear));
        System.out.println("Patient Height (cm): " + height);
        System.out.println("Patient Weight (kg): " + weight);
        System.out.println("Patient BloodGroup : " + bloodGroup);
        System.out.println("Patient PhoneNumber: " + phoneNumber);
        System.out.println("Patient BMI : " + getBMI());
    }

    public static void main(String[] args) {
        int currentYear = 2024;
        Patient patient = new Patient(1001, "John Doe", 1978, 175.5, 78.0);
        patient.displayDetails(currentYear);
        Patient invalidPatient = new Patient(1002, "Joe Dohn", 1990, -160.0, -65.0);
        invalidPatient.displayDetails(currentYear);
    }


}
