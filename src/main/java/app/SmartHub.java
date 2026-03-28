/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import components.Device;
import components.Mediator;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author MyM
 */
public class SmartHub implements Mediator {
    private final List<Device> devices = new ArrayList<>();

    @Override
    public void registerDevice(Device device) {
        if (!devices.contains(device)) {
            devices.add(device);
        }
    }

    @Override
    public void send(String message, Device sender) {
        // Lógica de enrutamiento centralizada
        // Ejemplo: si viene de un sensor, enviar comandos a actuadores
        System.out.println("[SmartHub] Mensaje recibido de " + sender.getId() + " -> " + message);

        if (message.startsWith("SENSOR:")) {
            // Formato esperado SENSOR:<id>:<data>

            String[] parts = message.split(":");
            String data = parts[2];
            
            // Caso: temperatura
            if (data.startsWith("temperature=")) {
                int temp = Integer.parseInt(data.split("=")[1]);

                if (temp > 30) {
                    System.out.println("[SmartHub] Hace calor -> Encender AC");

                    for (Device d : devices) {
                        if (d.getId().equalsIgnoreCase("Cooler1")) {
                            d.receive("CMD:turn_on");
                        }
                    }
                }
            }

            // Caso: noche
            else if (data.equalsIgnoreCase("night")) {
                System.out.println("[SmartHub] Es de noche -> Cerrar cortinas");

                for (Device d : devices) {
                    if (d.getId().equalsIgnoreCase("Curtain1")) {
                        d.receive("CMD:close");
                    }
                }
            }

            // Caso: lluvia
            else if (data.equalsIgnoreCase("rain")) {
                System.out.println("[SmartHub] Está lloviendo -> Abrir toldo");

                for (Device d : devices) {
                    if (d.getId().equalsIgnoreCase("Awning1")) {
                        d.receive("CMD:open");
                    }
                }
            }

            for (Device d : devices) {
                if (d != sender) {
                    d.receive("From " + sender.getId() + " -> " + message);
                }
            }

        } else if (message.startsWith("CMD:") || message.startsWith("STATUS_REQUEST:")) {
            // Reenviar a todos menos al remitente
            for (Device d : devices) {
                if (d != sender) {
                    d.receive(message);
                }
            }
        } else {
            // Mensajes genéricos: broadcast a todos menos remitente
            for (Device d : devices) {
                if (d != sender) {
                    d.receive(message);
                }
            }
        }
    }
}
