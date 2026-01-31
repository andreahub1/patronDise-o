package repaso;

import processing.core.PApplet;
import models.Borde;
import models.Cajas;
import models.Dimension;
import models.Posicion;

public class Repaso extends PApplet {
    
    Borde borde;
    Cajas caja1, caja2;
    
    public static void main(String[] args) {
        PApplet.main("repaso.Repaso");
    }
    
    @Override
    public void settings() {
        size(Config.ANCHO, Config.ALTO);
    }
    
    @Override
    public void setup() {
        background(Config.COLOR_FONDO);
        borde = new Borde();
        
        // Crear cajas usando las nuevas clases
        caja1 = new Cajas(50, 50, 100, 100, color(255, 0, 0)); // Rojo
        caja2 = new Cajas(200, 200, 80, 120, color(0, 0, 255)); // Azul
    }
    
    @Override
    public void draw() {
        background(Config.COLOR_FONDO);
        
        // Configurar borde
        borde.setAncho(3);
        borde.setColor(color(0));
        
        stroke(borde.getColor());
        strokeWeight(borde.getAncho());
        
        // Dibujar caja1
        fill(caja1.getColor());
        rect(caja1.getPosicion().getX(), 
             caja1.getPosicion().getY(), 
             caja1.getDimension().getAncho(), 
             caja1.getDimension().getAlto());
        
        // Dibujar caja2
        fill(caja2.getColor());
        rect(caja2.getPosicion().getX(), 
             caja2.getPosicion().getY(), 
             caja2.getDimension().getAncho(), 
             caja2.getDimension().getAlto());
        
        // Mover caja1 con teclas
        if (keyPressed) {
            if (key == 'a') caja1.mover(-2, 0);
            if (key == 'd') caja1.mover(2, 0);
            if (key == 'w') caja1.mover(0, -2);
            if (key == 's') caja1.mover(0, 2);
        }
        
        // Verificar colisión
        if (caja1.colisionaCon(caja2)) {
            println("¡Colisión detectada!");
        }
    }
}