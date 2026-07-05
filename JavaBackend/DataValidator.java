package JavaBackend;

public class DataValidator{

    public boolean isValidRow(String[] raw){
        if(raw==null|| raw.length<4){
            return false;
        }

        for(String column: raw){
            if(column==null||column.trim().isEmpty()){
                return false;
            }
        }
        return true;
    }

    public Double CleanSalary(String rawSalary) {
        boolean isUnpaid = true;
        if (rawSalary == null || rawSalary.equals("-1"))
            return  null ;

        rawSalary = rawSalary.replaceAll("[^0-9-]", "");

        try {
            if (rawSalary.contains("-")) {
                String[] salary = rawSalary.split("-");
                return (Double.parseDouble(salary[0]) + Double.parseDouble(salary[1])) / 2 * 1000;
            }
            return Double.parseDouble(rawSalary);
        } catch (Exception e) {
            return null;
        }
    }
    public String CleanText(String Text){
        if(Text==null) return "";
        return Text.trim();
    }
}