/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Servicio {

    private int id;
    private String nombreServicio;

    public Servicio() {
    }

    public Servicio(int id, String nombreServicio) {
        this.id = id;
        this.nombreServicio = nombreServicio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreServicio() {
        return nombreServicio;
    }

    public void setNombreServicio(String nombreServicio) {
        this.nombreServicio = nombreServicio;
    }

    @Override
    public String toString() {
        return nombreServicio;
    }
@Override
public boolean equals(Object obj) {

    if (this == obj) {
        return true;
    }

    if (obj == null || getClass() != obj.getClass()) {
        return false;
    }

    Servicio otro = (Servicio) obj;

    return id == otro.id;
}

@Override
public int hashCode() {
    return Integer.hashCode(id);
}

}
