package Inheritance;

public class Administrator extends Staff {
    public String managementLevel;
    public String officeNumber;
    public boolean isSchoolMember;

    public Administrator() {
        this.managementLevel = "idk";
        this.officeNumber = "007";
        this.isSchoolMember = false;
    }

    @Override
    public String toString() {
        return    "Firstname       :  "+ firstName+
                "\nDepartment      :  "+department+
                "\nManagementLevel :  "+managementLevel+
                "\nOfficeNumber    :  "+officeNumber+
                "\nIsSchoolMember  :  "+isSchoolMember;
    }
}
