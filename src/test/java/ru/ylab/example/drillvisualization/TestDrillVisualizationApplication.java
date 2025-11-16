package ru.ylab.example.drillvisualization;

import org.springframework.boot.SpringApplication;

public class TestDrillVisualizationApplication {

    public static void main(String[] args) {
        SpringApplication.from(DrillVisualizationApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}