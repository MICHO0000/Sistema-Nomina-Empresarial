package model;

import enums.TipoEmpleado;
import enums.DepartamentoEnum;
import java.time.LocalDate;

/**
 * Clase que representa a un empleado con un sueldo base más comisión.
 * Hereda de EmpleadoComision y agrega garantias y topes.
 * 
 * @author Michelle Hernandez Mora
 * @version 1.0
 * @since 2026-00-00
 */
public class EmpleadoComisionMasBase extends EmpleadoComision {
    
    //-------------------ATRIBUTOS DE LA CLASE------------------
    
    /** Sueldomínimo garantizado (aunque no venda nada) */
    private double salarioBaseGarantizado;
    
    /** Tope máximo de comisión que puede recibir */
    private double topeComision;
    
    /** Meses de antigüedades en la empresa */
    private int antiguedadMeses;
    
    //------------------------CONSTRUCTOR C/PARAMETROS--------------------------
 
    /** 
     * Constructor de la calse EmpleadoComisionMasBase.
     * 
     * @param nombre nombre del empleado
     * @param apellido Apellido del empleado
     * @param idEmpleado Identificador Unico (Formato: EMP-0000)
     * @param email Correo electrónico
     * @param telefono Número de teléfono
     * @param sueldoBase Sueldo base mensual
     * @param fechaContratacion Fecha de contratación
     * @param departamento Deparatmento asignado
     * @param ventasDelMes Ventas del mes
     * @param porcentajeComision Porcentaje de comisión
     * @param metaVentasMensual Meta de ventas
     * @param bonoPorMeta Bono por alcanzar la meta
     * @param salarioBaseGarantizado Sueldo mínimo garantizado
     * @param topeComision Tope máximo de comisión
     * @param antiguedadMeses Meses de antigüedad
     */
    public EmpleadoComisionMasBase(String nombre, String apellido, String idEmpleado, String email, String telefono, double sueldoBase, 
        LocalDate fechaContratacion, DepartamentoEnum departamento, double ventasDelMes, 
        double porcentajeComision, double metaVentasMensual, double bonoPorMeta,
        double salarioBaseGarantizado, double topeComision, int antiguedadMeses){
        
        super(nombre, apellido, idEmpleado, email, telefono, sueldoBase, fechaContratacion, departamento,
        ventasDelMes, porcentajeComision, metaVentasMensual, bonoPorMeta);
        this.salarioBaseGarantizado = salarioBaseGarantizado;
        this.topeComision = topeComision;
        this.antiguedadMeses = antiguedadMeses;
    }
    
    //---------------------------MÉTODOS SOBREESCRITOS (OVERRIDE)----------------------------
    
    /**
     * Calcula la paga mensual del empleado con garantia y tope.
     * la comisión tiene tope y se garantiza el sueldo mínimo.
     * Ademas, incluye bono por antigüedad.
     * 
     * @return Paga mensual total
     */
    @Override
    public double calcularPaga() {
        double pagaNormal = super.calcularPaga();
        double comisionCalculada = getVentasDelMes() * (getPorcentajeComision() / 100);
        double comisionFinal = Math.min(comisionCalculada, topeComision);
        double extraAntiguedad = (antiguedadMeses / 12.0) * getSueldoBase() * 0.02;
        return Math.max(pagaNormal, salarioBaseGarantizado) + extraAntiguedad;
    }
    
    //-------------------------------------GETTERS Y SETTERS-------------------------------------

    public double getSalarioBaseGarantizado() {
        return salarioBaseGarantizado;
    }

    public void setSalarioBaseGarantizado(double salarioBaseGarantizado) {
        this.salarioBaseGarantizado = salarioBaseGarantizado;
    }

    public double getTopeComision() {
        return topeComision;
    }

    public void setTopeComision(double topeComision) {
        this.topeComision = topeComision;
    }

    public int getAntiguedadMeses() {
        return antiguedadMeses;
    }

    public void setAntiguedadMeses(int antiguedadMeses) {
        this.antiguedadMeses = antiguedadMeses;
    }
}//fin de la clase
