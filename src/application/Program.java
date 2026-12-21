package application;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Program {
    static void main(String[] args) throws FileNotFoundException {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        List<Employee> list = new ArrayList<>();

        String path = "C:\\Users\\ViniciusSantana\\Desktop\\in.txt";

        try(BufferedReader br = new BufferedReader(new FileReader(path))) {

            String line = br.readLine();

            while (line!=null){
                String[]fields = line.split(",");
                String name = fields[0];
                String email = fields[1];
                Double salary = Double.parseDouble(fields[2]);
                list.add(new Employee(name,email,salary));
                line = br.readLine();
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }

        System.out.println("Enter salary:");
        Double salaryThreshold  = sc.nextDouble();

        System.out.println("Email of people whose salary is more than "+String.format("%.2f",salaryThreshold )+" :");

        list.stream().filter(p -> p.getSalary()>salaryThreshold ).sorted(Comparator.comparing(Employee::getName)).forEach(System.out::println);

        System.out.println("Sum of salary of people whose name starts with 'M':");
        Double sum = list.stream().filter(p -> p.getName().startsWith("M")).mapToDouble(Employee::getSalary).sum();
        System.out.println(sum);

    }
}

