package com.kodnest.Spring2;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Department {
int id;
String name;
public Department(@Value("${dept.id}")int id,@Value("${dept.name}")String name) {
	// TODO Auto-generated constructor stub
	this.id=id;
	this.name=name;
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
@Override
public String toString() {
	return "id=" + id + ", name=" + name ;
}

}
