package com.figuras.geometricas.Services;

import com.figuras.geometricas.Model.*;
import groovy.lang.GroovyClassLoader;
import groovy.lang.GroovyObject;
import org.springframework.stereotype.Service;

@Service
public class FiguraScriptService {

    public Object ejecutarScript(String nombreClase, String scriptCodigo, double... parametros) {
        try {
            Figura figura;

            switch (nombreClase.toLowerCase()) {
                case "cuadrado":
                    figura = new Cuadrado(parametros[0]);
                    break;
                case "circulo":
                    figura = new Circulo(parametros[0]);
                    break;
                case "rectangulo":
                    figura = new Rectangulo(parametros[0], parametros[1]);
                    break;
                case "triangulo":
                    figura = new Triangulo(parametros[0]);
                    break;
                default:
                    GroovyClassLoader classLoader = new GroovyClassLoader();
                    Class<?> scriptClass = classLoader.parseClass(scriptCodigo);
                    GroovyObject obj = (GroovyObject) scriptClass.getDeclaredConstructor().newInstance();

                    double area = (double) obj.invokeMethod("calcularArea", parametros[0]);
                    double perimetro = (double) obj.invokeMethod("calcularPerimetro", parametros[0]);

                    return String.format("Figura (Groovy): %s\nÁrea: %.2f\nPerímetro: %.2f",
                            nombreClase, area, perimetro);
            }

            return String.format("Figura: %s\nÁrea: %.2f\nPerímetro: %.2f",
                    nombreClase, figura.calcularArea(), figura.calcularPerimetro());

        } catch (Exception e) {
            return "Error ejecutando figura: " + e.getMessage();
        }
    }
}
