/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project04;

/**
 *
 * @author Hp
 */
   // ================= CUSTOMER =================
    class Customer {
        int id;
        String name;
        String city;

        Customer(int id, String name, String city) {
            this.id = id;
            this.name = name;
            this.city = city;
        }

        public String toString() {
            return "ID: " + id + " | Name: " + name + " | City: " + city;
        }
    }

