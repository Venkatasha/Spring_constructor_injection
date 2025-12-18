package com.kodnest.Spring2;

import org.springframework.stereotype.Component;

@Component
public class Employee {
int id=1;
String name="Venkatesha";
int salary=555555;
Department dep;
public Employee(Department dep) {
	// TODO Auto-generated constructor stub
	this.dep=dep;
}
@Override
public String toString() {
	return "Employee id=" + id + ", name=" + name + ", salary=" + salary + ", dep=" + dep ;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public int getSalary() {
	return salary;
}
public void setSalary(int salary) {
	this.salary = salary;
}
public Department getDep() {
	return dep;
}
public void setDep(Department dep) {
	this.dep = dep;
}
}