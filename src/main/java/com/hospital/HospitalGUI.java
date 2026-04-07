package com.hospital;

import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class HospitalGUI extends JFrame {
    private JTabbedPane tabbedPane;

    public HospitalGUI() {
        DatabaseSetup.createTables();

        setTitle("Hospital Management System");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        tabbedPane = new JTabbedPane();

        // Patients Tab
        tabbedPane.addTab("Patients", createPatientsPanel());

        // Doctors Tab
        tabbedPane.addTab("Doctors", createDoctorsPanel());

        // Departments Tab
        tabbedPane.addTab("Departments", createDepartmentsPanel());

        // Wards Tab
        tabbedPane.addTab("Wards", createWardsPanel());

        // Rooms Tab
        tabbedPane.addTab("Rooms", createRoomsPanel());

        add(tabbedPane, BorderLayout.CENTER);
    }

    private JPanel createPatientsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        PatientDAO patientDAO = new PatientDAO();

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Age");
        model.addColumn("Gender");
        model.addColumn("Doctor ID");
        model.addColumn("Ward ID");
        model.addColumn("Room ID");
        model.addColumn("Department ID");
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add Patient");
        JButton updateButton = new JButton("Update Patient");
        JButton searchButton = new JButton("Search Patient");
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(searchButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        loadPatients(model, patientDAO);

        addButton.addActionListener(e -> addPatient(model, patientDAO));
        updateButton.addActionListener(e -> updatePatient(table, model, patientDAO));
        searchButton.addActionListener(e -> searchPatient(patientDAO));

        return panel;
    }

    private void loadPatients(DefaultTableModel model, PatientDAO patientDAO) {
        model.setRowCount(0);
        List<Patient> patients = patientDAO.getAllPatients();
        for (Patient p : patients) {
            model.addRow(new Object[]{p.getId(), p.getName(), p.getAge(), p.getGender(), p.getDoctorId(), p.getWardId(), p.getRoomId(), p.getDepartmentId()});
        }
    }

    private void addPatient(DefaultTableModel model, PatientDAO patientDAO) {
        JTextField nameField = new JTextField();
        JTextField ageField = new JTextField();
        JTextField genderField = new JTextField();
        JTextField doctorIdField = new JTextField();
        JTextField wardIdField = new JTextField();
        JTextField roomIdField = new JTextField();
        JTextField departmentIdField = new JTextField();

        Object[] message = {
            "Name:", nameField,
            "Age:", ageField,
            "Gender:", genderField,
            "Doctor ID:", doctorIdField,
            "Ward ID:", wardIdField,
            "Room ID:", roomIdField,
            "Department ID:", departmentIdField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Add Patient", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                Patient p = new Patient();
                p.setName(nameField.getText());
                p.setAge(Integer.parseInt(ageField.getText()));
                p.setGender(genderField.getText());
                p.setDoctorId(Integer.parseInt(doctorIdField.getText()));
                p.setWardId(Integer.parseInt(wardIdField.getText()));
                p.setRoomId(Integer.parseInt(roomIdField.getText()));
                p.setDepartmentId(Integer.parseInt(departmentIdField.getText()));
                patientDAO.insertPatient(p);
                loadPatients(model, patientDAO);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid input");
            }
        }
    }

    private void updatePatient(JTable table, DefaultTableModel model, PatientDAO patientDAO) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a patient to update");
            return;
        }
        int id = (int) model.getValueAt(selectedRow, 0);
        Patient p = patientDAO.searchPatient(id);
        if (p == null) return;

        JTextField nameField = new JTextField(p.getName());
        JTextField ageField = new JTextField(String.valueOf(p.getAge()));
        JTextField genderField = new JTextField(p.getGender());
        JTextField doctorIdField = new JTextField(String.valueOf(p.getDoctorId()));
        JTextField wardIdField = new JTextField(String.valueOf(p.getWardId()));
        JTextField roomIdField = new JTextField(String.valueOf(p.getRoomId()));
        JTextField departmentIdField = new JTextField(String.valueOf(p.getDepartmentId()));

        Object[] message = {
            "Name:", nameField,
            "Age:", ageField,
            "Gender:", genderField,
            "Doctor ID:", doctorIdField,
            "Ward ID:", wardIdField,
            "Room ID:", roomIdField,
            "Department ID:", departmentIdField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Update Patient", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                p.setName(nameField.getText());
                p.setAge(Integer.parseInt(ageField.getText()));
                p.setGender(genderField.getText());
                p.setDoctorId(Integer.parseInt(doctorIdField.getText()));
                p.setWardId(Integer.parseInt(wardIdField.getText()));
                p.setRoomId(Integer.parseInt(roomIdField.getText()));
                p.setDepartmentId(Integer.parseInt(departmentIdField.getText()));
                patientDAO.updatePatient(p);
                loadPatients(model, patientDAO);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid input");
            }
        }
    }

    private void searchPatient(PatientDAO patientDAO) {
        String idStr = JOptionPane.showInputDialog(this, "Enter Patient ID:");
        if (idStr != null) {
            try {
                int id = Integer.parseInt(idStr);
                Patient p = patientDAO.searchPatient(id);
                if (p != null) {
                    JOptionPane.showMessageDialog(this, "Patient: " + p.getName() + ", Age: " + p.getAge());
                } else {
                    JOptionPane.showMessageDialog(this, "Patient not found");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid ID");
            }
        }
    }

    // Similar methods for Doctors
    private JPanel createDoctorsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        DoctorDAO doctorDAO = new DoctorDAO();

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Specialization");
        model.addColumn("Department ID");
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add Doctor");
        JButton updateButton = new JButton("Update Doctor");
        JButton searchButton = new JButton("Search Doctor");
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(searchButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        loadDoctors(model, doctorDAO);

        addButton.addActionListener(e -> addDoctor(model, doctorDAO));
        updateButton.addActionListener(e -> updateDoctor(table, model, doctorDAO));
        searchButton.addActionListener(e -> searchDoctor(doctorDAO));

        return panel;
    }

    private void loadDoctors(DefaultTableModel model, DoctorDAO doctorDAO) {
        model.setRowCount(0);
        List<Doctor> doctors = doctorDAO.getAllDoctors();
        for (Doctor d : doctors) {
            model.addRow(new Object[]{d.getId(), d.getName(), d.getSpecialization(), d.getDepartmentId()});
        }
    }

    private void addDoctor(DefaultTableModel model, DoctorDAO doctorDAO) {
        JTextField nameField = new JTextField();
        JTextField specializationField = new JTextField();
        JTextField departmentIdField = new JTextField();

        Object[] message = {
            "Name:", nameField,
            "Specialization:", specializationField,
            "Department ID:", departmentIdField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Add Doctor", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                Doctor d = new Doctor();
                d.setName(nameField.getText());
                d.setSpecialization(specializationField.getText());
                d.setDepartmentId(Integer.parseInt(departmentIdField.getText()));
                doctorDAO.insertDoctor(d);
                loadDoctors(model, doctorDAO);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid input");
            }
        }
    }

    private void updateDoctor(JTable table, DefaultTableModel model, DoctorDAO doctorDAO) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a doctor to update");
            return;
        }
        int id = (int) model.getValueAt(selectedRow, 0);
        Doctor d = doctorDAO.searchDoctor(id);
        if (d == null) return;

        JTextField nameField = new JTextField(d.getName());
        JTextField specializationField = new JTextField(d.getSpecialization());
        JTextField departmentIdField = new JTextField(String.valueOf(d.getDepartmentId()));

        Object[] message = {
            "Name:", nameField,
            "Specialization:", specializationField,
            "Department ID:", departmentIdField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Update Doctor", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                d.setName(nameField.getText());
                d.setSpecialization(specializationField.getText());
                d.setDepartmentId(Integer.parseInt(departmentIdField.getText()));
                doctorDAO.updateDoctor(d);
                loadDoctors(model, doctorDAO);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid input");
            }
        }
    }

    private void searchDoctor(DoctorDAO doctorDAO) {
        String idStr = JOptionPane.showInputDialog(this, "Enter Doctor ID:");
        if (idStr != null) {
            try {
                int id = Integer.parseInt(idStr);
                Doctor d = doctorDAO.searchDoctor(id);
                if (d != null) {
                    JOptionPane.showMessageDialog(this, "Doctor: " + d.getName() + ", Specialization: " + d.getSpecialization());
                } else {
                    JOptionPane.showMessageDialog(this, "Doctor not found");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid ID");
            }
        }
    }

    // Similar for Departments
    private JPanel createDepartmentsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        DepartmentDAO departmentDAO = new DepartmentDAO();

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Head");
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add Department");
        JButton updateButton = new JButton("Update Department");
        JButton searchButton = new JButton("Search Department");
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(searchButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        loadDepartments(model, departmentDAO);

        addButton.addActionListener(e -> addDepartment(model, departmentDAO));
        updateButton.addActionListener(e -> updateDepartment(table, model, departmentDAO));
        searchButton.addActionListener(e -> searchDepartment(departmentDAO));

        return panel;
    }

    private void loadDepartments(DefaultTableModel model, DepartmentDAO departmentDAO) {
        model.setRowCount(0);
        List<Department> departments = departmentDAO.getAllDepartments();
        for (Department dep : departments) {
            model.addRow(new Object[]{dep.getId(), dep.getName(), dep.getHead()});
        }
    }

    private void addDepartment(DefaultTableModel model, DepartmentDAO departmentDAO) {
        JTextField nameField = new JTextField();
        JTextField headField = new JTextField();

        Object[] message = {
            "Name:", nameField,
            "Head:", headField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Add Department", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            Department dep = new Department();
            dep.setName(nameField.getText());
            dep.setHead(headField.getText());
            departmentDAO.insertDepartment(dep);
            loadDepartments(model, departmentDAO);
        }
    }

    private void updateDepartment(JTable table, DefaultTableModel model, DepartmentDAO departmentDAO) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a department to update");
            return;
        }
        int id = (int) model.getValueAt(selectedRow, 0);
        Department dep = departmentDAO.searchDepartment(id);
        if (dep == null) return;

        JTextField nameField = new JTextField(dep.getName());
        JTextField headField = new JTextField(dep.getHead());

        Object[] message = {
            "Name:", nameField,
            "Head:", headField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Update Department", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            dep.setName(nameField.getText());
            dep.setHead(headField.getText());
            departmentDAO.updateDepartment(dep);
            loadDepartments(model, departmentDAO);
        }
    }

    private void searchDepartment(DepartmentDAO departmentDAO) {
        String idStr = JOptionPane.showInputDialog(this, "Enter Department ID:");
        if (idStr != null) {
            try {
                int id = Integer.parseInt(idStr);
                Department dep = departmentDAO.searchDepartment(id);
                if (dep != null) {
                    JOptionPane.showMessageDialog(this, "Department: " + dep.getName() + ", Head: " + dep.getHead());
                } else {
                    JOptionPane.showMessageDialog(this, "Department not found");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid ID");
            }
        }
    }

    // Similar for Wards
    private JPanel createWardsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        WardDAO wardDAO = new WardDAO();

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Capacity");
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add Ward");
        JButton updateButton = new JButton("Update Ward");
        JButton searchButton = new JButton("Search Ward");
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(searchButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        loadWards(model, wardDAO);

        addButton.addActionListener(e -> addWard(model, wardDAO));
        updateButton.addActionListener(e -> updateWard(table, model, wardDAO));
        searchButton.addActionListener(e -> searchWard(wardDAO));

        return panel;
    }

    private void loadWards(DefaultTableModel model, WardDAO wardDAO) {
        model.setRowCount(0);
        List<Ward> wards = wardDAO.getAllWards();
        for (Ward w : wards) {
            model.addRow(new Object[]{w.getId(), w.getName(), w.getCapacity()});
        }
    }

    private void addWard(DefaultTableModel model, WardDAO wardDAO) {
        JTextField nameField = new JTextField();
        JTextField capacityField = new JTextField();

        Object[] message = {
            "Name:", nameField,
            "Capacity:", capacityField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Add Ward", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                Ward w = new Ward();
                w.setName(nameField.getText());
                w.setCapacity(Integer.parseInt(capacityField.getText()));
                wardDAO.insertWard(w);
                loadWards(model, wardDAO);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid input");
            }
        }
    }

    private void updateWard(JTable table, DefaultTableModel model, WardDAO wardDAO) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a ward to update");
            return;
        }
        int id = (int) model.getValueAt(selectedRow, 0);
        Ward w = wardDAO.searchWard(id);
        if (w == null) return;

        JTextField nameField = new JTextField(w.getName());
        JTextField capacityField = new JTextField(String.valueOf(w.getCapacity()));

        Object[] message = {
            "Name:", nameField,
            "Capacity:", capacityField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Update Ward", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                w.setName(nameField.getText());
                w.setCapacity(Integer.parseInt(capacityField.getText()));
                wardDAO.updateWard(w);
                loadWards(model, wardDAO);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid input");
            }
        }
    }

    private void searchWard(WardDAO wardDAO) {
        String idStr = JOptionPane.showInputDialog(this, "Enter Ward ID:");
        if (idStr != null) {
            try {
                int id = Integer.parseInt(idStr);
                Ward w = wardDAO.searchWard(id);
                if (w != null) {
                    JOptionPane.showMessageDialog(this, "Ward: " + w.getName() + ", Capacity: " + w.getCapacity());
                } else {
                    JOptionPane.showMessageDialog(this, "Ward not found");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid ID");
            }
        }
    }

    // Similar for Rooms
    private JPanel createRoomsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        RoomDAO roomDAO = new RoomDAO();

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Room Number");
        model.addColumn("Ward ID");
        model.addColumn("Occupied");
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add Room");
        JButton updateButton = new JButton("Update Room");
        JButton searchButton = new JButton("Search Room");
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(searchButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        loadRooms(model, roomDAO);

        addButton.addActionListener(e -> addRoom(model, roomDAO));
        updateButton.addActionListener(e -> updateRoom(table, model, roomDAO));
        searchButton.addActionListener(e -> searchRoom(roomDAO));

        return panel;
    }

    private void loadRooms(DefaultTableModel model, RoomDAO roomDAO) {
        model.setRowCount(0);
        List<Room> rooms = roomDAO.getAllRooms();
        for (Room r : rooms) {
            model.addRow(new Object[]{r.getId(), r.getRoomNumber(), r.getWardId(), r.isOccupied()});
        }
    }

    private void addRoom(DefaultTableModel model, RoomDAO roomDAO) {
        JTextField roomNumberField = new JTextField();
        JTextField wardIdField = new JTextField();
        JCheckBox occupiedCheck = new JCheckBox("Occupied");

        Object[] message = {
            "Room Number:", roomNumberField,
            "Ward ID:", wardIdField,
            occupiedCheck
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Add Room", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                Room r = new Room();
                r.setRoomNumber(roomNumberField.getText());
                r.setWardId(Integer.parseInt(wardIdField.getText()));
                r.setOccupied(occupiedCheck.isSelected());
                roomDAO.insertRoom(r);
                loadRooms(model, roomDAO);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid input");
            }
        }
    }

    private void updateRoom(JTable table, DefaultTableModel model, RoomDAO roomDAO) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a room to update");
            return;
        }
        int id = (int) model.getValueAt(selectedRow, 0);
        Room r = roomDAO.searchRoom(id);
        if (r == null) return;

        JTextField roomNumberField = new JTextField(r.getRoomNumber());
        JTextField wardIdField = new JTextField(String.valueOf(r.getWardId()));
        JCheckBox occupiedCheck = new JCheckBox("Occupied", r.isOccupied());

        Object[] message = {
            "Room Number:", roomNumberField,
            "Ward ID:", wardIdField,
            occupiedCheck
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Update Room", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                r.setRoomNumber(roomNumberField.getText());
                r.setWardId(Integer.parseInt(wardIdField.getText()));
                r.setOccupied(occupiedCheck.isSelected());
                roomDAO.updateRoom(r);
                loadRooms(model, roomDAO);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid input");
            }
        }
    }

    private void searchRoom(RoomDAO roomDAO) {
        String idStr = JOptionPane.showInputDialog(this, "Enter Room ID:");
        if (idStr != null) {
            try {
                int id = Integer.parseInt(idStr);
                Room r = roomDAO.searchRoom(id);
                if (r != null) {
                    JOptionPane.showMessageDialog(this, "Room: " + r.getRoomNumber() + ", Occupied: " + r.isOccupied());
                } else {
                    JOptionPane.showMessageDialog(this, "Room not found");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid ID");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new HospitalGUI().setVisible(true);
        });
    }
}