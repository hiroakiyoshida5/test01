import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws Exception {
        Employee p1 = new Employee(123, "hoge","社長", 50000, 3000, LocalDate.of(2023, 4, 1));
        Employee p2 = new Employee(124, "hogetarou", "営業", 50000, 2000, LocalDate.of(2023, 5, 19));
        Employee p3 = new Employee(500, "hirotin","エンジニア", 50000, 2000, LocalDate.of(2023, 5, 19));
        Employee p4 = new Employee(600, "hogetin","エンジニア", 500009, 20001, LocalDate.of(2023, 5, 19));
        Employee p5 = new Employee(700, "hageyarou","エンジニア", 50051, 2017, LocalDate.of(2023, 5, 19));
        
        EmployeeManager Manager = new EmployeeManager(new ArrayList<>(List.of(p1, p2, p3, p4, p5)));
        System.out.println("一覧表示します。");
        Manager.showAllEmployees();
        System.out.println();
        System.out.println("名前順に並べ替えます。");
        Manager.showSortedByName();
        System.out.println();
        System.out.println("年収が高い順に並べ替えます。");
        Manager.showSortedByAnnualSalaryDesc();
        System.out.println();
        System.out.println("社員番号で検索します。");
        if (Manager.findById(123) == null) {
            System.out.println("社員が見つかりませんでした。");
        } else {
            System.out.println("社員が見つかりました。");
            Employee e = Manager.findById(123);
            System.out.println(e.name+"です。");
        }
        System.out.println();
        System.out.println("部署ごとの人数を表示します。");
        Manager.showDepartmentCounts();
        System.out.println();
        Manager.showEmployeesHiredAfter(LocalDate.of(2023, 5, 10));
        System.out.println();
        Manager.showAverageAnnualSalary();

    }
}


class Employee {
    int id;
    String name;
    String department;
    int basesalary;
    int allowance;
    LocalDate hireDate;
    

    Employee(int id, String name, String department, int basesalary, int allowance, LocalDate hireDate){
        this.id = id;
        this.name = name;
        this.department = department;
        this.basesalary = basesalary;
        this.allowance = allowance;
        this.hireDate = hireDate;
    }

    int getMonthlySalary(){
        return basesalary + allowance;
    }
    int getAnnualSalary(){
        return (basesalary + allowance) * 12;
    }
    void showInfo(){
        System.out.println("id: "+id);
        System.out.println("name: "+name);
    }
}


class EmployeeManager{
    List<Employee> employees = new ArrayList<>();
    EmployeeManager(List<Employee> employees){
        this.employees = employees;
    }

    void addEmployee(Employee e){
        employees.add(e);
    }

    void showAllEmployees(){
        for (Employee i: employees){
            System.out.println("id:"+i.id);
            System.out.println("name:"+i.name);
        }
    }
 
    void showSortedByName(){
        employees.sort(Comparator.comparing(e -> e.name));
        for (Employee e : employees){
            System.out.println(e.id);
            System.out.println(e.name);
        }
    }

    void showSortedByAnnualSalaryDesc(){
        employees.sort(
            Comparator.comparing((Employee e) -> e.getAnnualSalary()).reversed()
        );
        for (Employee e : employees){
            System.out.println(e.name);
            System.out.println(e.getAnnualSalary());
        }
    }

    Employee findById(int id) {
        for (Employee e: employees){
            if (e.id == id){
                return e;
            } 
        }
        return null;
    }

    void showDepartmentCounts(){
        Map<String, Integer> map = new HashMap<>();

        for (Employee e : employees) {
            String dept = e.department;

            if (map.containsKey(dept)) {
                map.put(dept, map.get(dept) + 1);
            } else {
                map.put(dept, 1);
            }
        }
        System.out.println(map);
    }
    void showEmployeesHiredAfter(LocalDate date) {
        System.out.println(date + "以降に入社した社員を表示します");

        for (Employee e : employees) {
            if (e.hireDate.isAfter(date)) {
                System.out.println("名前："+ e.name);
                System.out.println("入社日:"+ e.hireDate);
            }
        }

    }

    void showAverageAnnualSalary() {
        double sum = 0;
        for (Employee e : employees) {
            sum += e.getAnnualSalary();
        }
        System.out.println("平均年収を表示します。");
        System.out.println(sum);
        System.out.println(sum / employees.size());
    }


}