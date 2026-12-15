package service;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import model.Staff;

public class StaffService {
    private static final String FILE_NAME = "staff_records.dat";
    private List<Staff> staffList;

    public StaffService() {
        staffList = loadFromFile();
    }

    public boolean addStaff(Staff staff) {
        for (Staff s : staffList) {
            if (s.getId() == staff.getId()) {
                return false;
            }
        }
        staffList.add(staff);
        saveToFile();
        return true;
    }

    public List<Staff> getAllStaff() {
        return new ArrayList<>(staffList);
    }

    public Staff searchStaffById(int id) {
        for (Staff s : staffList) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public boolean updateStaff(int id, String newDepartment, String newDesignation, double newSalary) {
        for (Staff s : staffList) {
            if (s.getId() == id) {
                s.setDepartment(newDepartment);
                s.setDesignation(newDesignation);
                s.setSalary(newSalary);
                saveToFile();
                return true;
            }
        }
        return false;
    }

    public boolean deleteStaff(int id) {
        boolean removed = staffList.removeIf(s -> s.getId() == id);
        if (removed) {
            saveToFile();
        }
        return removed;
    }

    @SuppressWarnings("unchecked")
    private List<Staff> loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Staff>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }
    }

    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(staffList);
        } catch (IOException e) {
            System.err.println("Error saving staff records: " + e.getMessage());
        }
    }
}
