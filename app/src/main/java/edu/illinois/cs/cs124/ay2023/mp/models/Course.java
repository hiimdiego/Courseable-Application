package edu.illinois.cs.cs124.ay2023.mp.models;
// Finish Course Class
public class Course extends Summary {
  private String description;
  public Course() {
  }
  public Course(String setSubject, String setNumber, String setLabel, String setDescription) {
    super(setSubject, setNumber, setLabel);
    description = setDescription;
  }
  public String getDescription() {
    return description;
  }
}
