package homeworks.employee;

public class EmployeeStatus {
    public static final EmployeeStatus ACTIVE = EmployeeStatus.ACTIVE;

    public static EmployeeStatus[] values() {
        return new EmployeeStatus[]{ACTIVE};
    }

    public static EmployeeStatus valueOf(String upperCase) {
        if("ACTIVE".equals(upperCase)){
            return ACTIVE;
        }
        throw new IllegalArgumentException("Unknown status: " + upperCase);
    }

    public Object name() {
        return name();
    }
}
