enum Department
   CSE,ISE,ECE,MECH
}
public class DepartmentDemo{
  public static void main(String[]args)
    Scanner sc=new Scanner(System.in);
  System.out.print("Enter Department (CSE/ISE/ECE/MECH):");
    String dept=sc.next();
  Depatrtment d=Department.valuOf(dept);
  System.out.println("Selected Department:+d);
                     sc.close();
                     }
                     }
