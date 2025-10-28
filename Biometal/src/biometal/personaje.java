/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biometal;

/**
 *
 * @author ESTUDIANTES
 */
public class personaje {
    
    String nombre;
    float HP;
    float DEF;
    float DEC;
    float DMG_fisico;
    float DMG_magico;

    public personaje(String nombre, float HP, float DEF, float DEC, float DMG_fisico, float DMG_magico) {
        this.nombre = nombre;
        this.HP = HP;
        this.DEF = DEF;
        this.DEC = DEC;
        this.DMG_fisico = DMG_fisico;
        this.DMG_magico = DMG_magico;
    }

    //GETTER'S
    public String getNombre() {
        return nombre;
    }
    public float getHP() {
        return HP;
    }
    public float getDEF() {
        return DEF;
    }
    public float getDEC() {
        return DEC;
    }
    public float getDMG_fisico() {
        return DMG_fisico;
    }
    public float getDMG_magico() {
        return DMG_magico;
    }
    
    //SETTER'S
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setHP(float HP) {
        this.HP = HP;
    }
    public void setDEF(float DEF) {
        this.DEF = DEF;
    }
    public void setDEC(float DEC) {
        this.DEC = DEC;
    }
    public void setDMG_fisico(float DMG_fisico) {
        this.DMG_fisico = DMG_fisico;
    }
    public void setDMG_magico(float DMG_magico) {
        this.DMG_magico = DMG_magico;
    }
    
    
}
