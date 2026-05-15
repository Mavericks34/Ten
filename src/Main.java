//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        System.out.println("Task 1");

        String firstName = "Семён";
        String middleName = "Семёнович";
        String lastName = "Иванов";
        String fullName = lastName + " " + firstName + " " + middleName;
        System.out.println("Ф.И.О. сотрудника - " + fullName);

        System.out.println("Task 2");

        System.out.println("Ф.И.О. сотрудника для заполнения отчёта - " + fullName.toUpperCase());


        System.out.println("Task 3");
        String fullName2 = fullName.replace('ё', 'е');
        System.out.println("Данные Ф.И.О. сотрудника - " + fullName2);

    }
}