/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project04;

/**
 *
 * @author Hp
 */
    class Train {
        int id;
        String name;
        String route;

        Train(int id, String name, String route) {
            this.id = id;
            this.name = name;
            this.route = route;
        }

        public String toString() {
            return "ID: " + id + " | Name: " + name + " | Route: " + route;
        }
    }