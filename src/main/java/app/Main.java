/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package app;

import components.*;

/**
 *
 * @author MyM
 */
public class Main {
    public static void main(String[] args) {
        SmartHub hub = new SmartHub();

        // Sensores
        Sensor tempSensor = new Sensor(hub, "TempSensor1");
        Sensor lightSensor = new Sensor(hub, "LightSensor1");
        Sensor rainSensor = new Sensor(hub, "RainSensor1");

        // Actuadores
        Actuator ac = new Actuator(hub, "Cooler1");
        Actuator curtains = new Actuator(hub, "Curtain1");
        Actuator awning = new Actuator(hub, "Awning1");

        // -------- PRUEBAS --------

        // Caso 1: calor (>30)
        tempSensor.detect("temperature=35");

        // Caso 2: noche
        lightSensor.detect("night");

        // Caso 3: lluvia
        rainSensor.detect("rain");
    }
}
