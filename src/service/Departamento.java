package service;

import enums.DepartamentoEnum;
import java.util.ArrayList;
import java.util.List;
import model.Empleado;


/**
 * Clase que representa un departamento de la empresa (sección).
 * Gestiona los empleados asignados al departamento
 * 
 * @author Michelle Hernandez Mora
 * @version 1.0
 * @since 2026-00-00
 */
public class Departamento {
    
    //------------------------------ATRIBUTOS DE LA CLASE------------------------
    
    /** Nombre del departamento */
    private String nombre;
    
    /** Código identificador del departamento*/
    private String codigo;
    
    /** Tipo de departamento (desde el enum)*/
    private DepartamentoEnum tipo;
    
    /** Teléfono de contacto del departamento */
    private String ubicacionOficina;
    
    /** Capacidad máxima de empleados */
    private String telefonoOficina;
    
    /** Lista de empleados asignados al departamento*/
    private int capacidadMaxima;
    
    private List<Empleado> empleados;
    
    //---------------------------CONSTRUCTOR C/PARAMETROS------------------
    
    /**
     * Constructor de Departamento.
     * 
     * @param nombre Nombre del departamento
     * @param codigo Código identificador
     * @param tipo Tipo de departamento (enum)
     * @param ubicacionOficina Ubicación física
     * @param telefonoOficina Teléfono de contacto
     * @param capacidadMaxima Capacidad máxima de empleados
     */
    public Departamento(String nombre, String codigo, DepartamentoEnum tipo, String ubicacionOficina, String telefonoOficina, int capacidadMaxima){
        this.nombre = nombre;
        this.codigo = codigo;
        this.tipo = tipo;
        this.ubicacionOficina = ubicacionOficina;
        this.telefonoOficina = telefonoOficina;
        this.capacidadMaxima = capacidadMaxima;
        this.empleados = new ArrayList<>();
    }
    
    //------------------------------------MÉTODOS---------------------
    
    /**
     * Agrega un empleado al departamento.
     * Verifica que no se exceda la capacidad máxima.
     * 
     * @param e Empleado a agregar
     */
    public void agregarEmpleado(Empleado e){
        if (empleados.size() < capacidadMaxima){
            empleados.add(e);
        }else{
            System.out.println("No hay capacidad en el departamento " + nombre);
        }
    }
    
    /**
     * Calcular el total de nómina del departamento.
     * Suma la paga de todos los empleados asignados.
     * 
     * @return Suma total de las pagas del departamento.
     */
    public double calcularTotalNomina(){
        double total = 0;
        for (Empleado e : empleados){
            total += e.calcularPaga();
        }
        return total;
    }
    
    /**
     * Calcular el sueldo promedio del departamento.
     * 
     * @return Promedio de pagas de los empleados.
     */
    public double calcularPromedioSueldo(){
        if(empleados.isEmpty()) return 0;
        return calcularTotalNomina() / empleados.size();
    }
    
    /**
     * Obtiene la cantidad de empleados en el departamento.
     * 
     * @return Número de empleados.
     */
    public int getCantidadEmpleados(){
        return empleados.size();
    }
    
    //------------------------------GETTERS Y SETTERS--------------------

    public String getNombre() {return nombre;}

    public void setNombre(String nombre) {this.nombre = nombre;}

    public String getCodigo() {return codigo;}

    public void setCodigo(String codigo) {this.codigo = codigo;}

    public DepartamentoEnum getTipo() {return tipo;}

    public void setTipo(DepartamentoEnum tipo) {this.tipo = tipo;}

    public String getUbicacionOficina() {return ubicacionOficina;}

    public void setUbicacionOficina(String ubicacionOficina) {this.ubicacionOficina = ubicacionOficina;}

    public String getTelefonoOficina() {return telefonoOficina;}

    public void setTelefonoOficina(String telefonoOficina) {this.telefonoOficina = telefonoOficina;}

    public int getCapacidadMaxima() {return capacidadMaxima;}

    public void setCapacidadMaxima(int capacidadMaxima) {this.capacidadMaxima = capacidadMaxima;}

    public List<Empleado> getEmpleados() {return empleados;}

    public void setEmpleados(List<Empleado> empleados) {this.empleados = empleados;}  
}
