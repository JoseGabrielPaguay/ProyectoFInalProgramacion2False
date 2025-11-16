module co.edu.uniquindio.proyectofinalp2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.apache.poi.ooxml;
    requires org.apache.pdfbox;

    opens co.edu.uniquindio.proyectofinalp2 to javafx.fxml;
    opens co.edu.uniquindio.proyectofinalp2.controller to javafx.fxml;
    opens co.edu.uniquindio.proyectofinalp2.viewController to javafx.fxml;
    opens co.edu.uniquindio.proyectofinalp2.model to javafx.base;
    
    exports co.edu.uniquindio.proyectofinalp2;
    exports co.edu.uniquindio.proyectofinalp2.model;
    exports co.edu.uniquindio.proyectofinalp2.controller;
    exports co.edu.uniquindio.proyectofinalp2.viewController;
    exports co.edu.uniquindio.proyectofinalp2.dto;
    exports co.edu.uniquindio.proyectofinalp2.exceptions;
    exports co.edu.uniquindio.proyectofinalp2.patterns.builder;
    exports co.edu.uniquindio.proyectofinalp2.patterns.command;
    exports co.edu.uniquindio.proyectofinalp2.patterns.decorator;
    exports co.edu.uniquindio.proyectofinalp2.patterns.facade;
    exports co.edu.uniquindio.proyectofinalp2.patterns.factory;
    exports co.edu.uniquindio.proyectofinalp2.patterns.observer;
    exports co.edu.uniquindio.proyectofinalp2.patterns.proxy;
    exports co.edu.uniquindio.proyectofinalp2.patterns.singleton;
    exports co.edu.uniquindio.proyectofinalp2.patterns.strategy;
    exports co.edu.uniquindio.proyectofinalp2.util;
}