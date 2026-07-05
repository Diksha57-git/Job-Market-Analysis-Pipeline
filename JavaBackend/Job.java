package JavaBackend;

public class Job{
    private String Title;
    private String Company;
    private String Location; 
    private Double Salary;

    public Job(String Title, String Company, Double Salary, String Location) {
        this.Title=Title;
        this.Company=Company;
        this.Salary=Salary;
        this.Location=Location;
    }


    public String getTitle(){
        return Title;
    }

    public String getCompany(){
        return Company;
    }

    public String getLocation(){
        return Location;
    }

    public Object getSalary(){
        return Salary;
    }
}
