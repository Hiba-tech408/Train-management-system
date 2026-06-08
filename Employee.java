/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project04;

/**
 *
 * @author Hp
 */
    // ================= EMPLOYEE =================
    class Employee {
        int id;
        String name;
        String role;

        Employee(int id, String name, String role) {
            this.id = id;
            this.name = name;
            this.role = role;
        }

        public String toString() {
            return "ID: " + id + " | Name: " + name + " | Role: " + role;
        }
    }

