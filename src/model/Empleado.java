package model;
import enums.TipoEmpleado;
import enums.DepartamentoEnum;
import java.time.LocalDate;
import java.time.Period;

/**
 * Clase abstracta que representa a un trabajador cualquiera(generico) de la empresa.
 * Contiene los atributos y métodos comunes a todos los tipos de empleados.
 * 
 * 
 * @author Michelle Hernandez Mora
 * @version 10
 * @since 2026-00-00
 */
public abstract class Empleado {
    
    //--------------------ATRIBUTOS DE LA CLASE------------------
    
    /** Nombre del empleado*/
    private String nombre;
    
    /** Apellido del empleado */
    private String apellido;
    
    /** Identificador único del empleado (formato: EMP-0000) */
    private String idEmpleado;
    
    /** Correo electrónico del empleado */
    private String email;
    
    /** Número de teléfono del empleado */
    private String telefono;
    
    /** Sueldo base mensual del empleado */
    private double sueldoBase;
    
    /** Fecha de contractación del empleado */
    private LocalDate fechaContratacion;
    
    /** Tipo de empleado (determina el cálculo de sueldo) */
    private TipoEmpleado tipo;
    
    /** Departamento al que pertenece el empleado */
    private DepartamentoEnum departamento;
    
    /** Estado activo/inactivo del empleado */
    private boolean activo;
    
    //-----------------COSTRUCTOR C/PARAMETROS----------------
    /** 
     * Constructor de la clase Empleado.
     * 
     * @param nombre nombre del empleado
     * @param apellido Apellido del empleado
     * @param idEmpleado Identificador Unico (Formato: EMP-0000)
     * @param email Correo electrónico
     * @param telefono Número de teléfono
     * @param sueldoBase Sueldo base mensual
     * @param fechaContratacion Fecha de contratación
     * @param tipo Tipo de empleado 
     * @param departamento Departamento asignado
     */
    public Empleado (String nombre, String apellido, String idEmpleado, String email, String telefono, double sueldoBase, LocalDate fechaContratacion, TipoEmpleado tipo, DepartamentoEnum departamento){
        this.nombre = nombre;
        this.apellido = apellido;
        this.idEmpleado = idEmpleado;
        this.email = email;
        this.telefono = telefono;
        this.sueldoBase = sueldoBase;
        this.fechaContratacion = fechaContratacion;
        this.tipo = tipo;
        this.departamento = departamento;
        this.activo = true;
    }
    
    //-----------------------MÉTODO ABSTRACTO--------------------
    
    /**
     * Calcula la paga mensual del empleado según su tipo.
     * Este metodo debe ser implementado por cada clase hija.
     * 
     * @return Monto total a pagar al empleado en el mes
     */
    public abstract double calcularPaga();
    
    //---------------------MÉTODOS CONCRETOS--------------------
    /**
     * Calcula el bono mensual del empleado.
     * Es decir, 5% del sueldo base del empleado.
     * Las clases pueden sobreescribir el método.
     * 
     * @return Monto del bono mensual
     */
    public double calcularBono(){
        return sueldoBase * 0.05;
    }
    
    /**
     * Calcula la retencion de impuestos sobre la paga del empleado.
     * Es decir, el 10% del total pagado
     * 
     * @return Monto a retener por impuestos
     */
    public double calcularRetencion(){
        return calcularPaga() * 0.1;
    }
    
    /** 
     * Calcula el sueldo neto del empleado (restando retenciones).
     * 
     * @return Sueldo neto después de impuestos
     */
    public double calcularSueldoNeto(){
        return calcularPaga() - calcularRetencion();
        //return calcularPaga() + calcularBono() - calcularRetencion();
    }
    
    /**
     * Calcula la antigüedad del empleado.
     * 
     * @return Cantidad de años desde la fecha de contratación
     */
    public int calcularAntiguedad(){
        return Period.between(fechaContratacion, LocalDate.now()).getYears();
    }
    
    /**
     * Obtiene el nombre y apellidos del empleado.
     * 
     * @return Nombre completo concatenado
     */
    public String getNombreCompleto(){
        return nombre + " " + apellido;
    }
    
    //------------------------ GETTERS Y SETTERS -------------------------

    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {this.nombre = nombre;}

    public String getApellido() {return apellido;}
    public void setApellido(String apellido) {this.apellido = apellido;}

    public String getIdEmpleado() {return idEmpleado;}
    public void setIdEmpleado(String idEmpleado) {this.idEmpleado = idEmpleado;}

    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}

    public String getTelefono() {return telefono;}
    public void setTelefono(String telefono) {this.telefono = telefono;}

    public double getSueldoBase() {return sueldoBase;}
    public void setSueldoBase(double sueldoBase) {this.sueldoBase = sueldoBase;}

    public LocalDate getFechaContratacion() {return fechaContratacion;}
    public void setFechaContratacion(LocalDate fechaContratacion) {this.fechaContratacion = fechaContratacion;}

    public TipoEmpleado getTipo() {return tipo;}
    public void setTipo(TipoEmpleado tipo) {this.tipo = tipo;}

    public DepartamentoEnum getDepartamento() {return departamento;}
    public void setDepartamento(DepartamentoEnum departamento) {this.departamento = departamento;}

    public boolean isActivo() {return activo;}
    public void setActivo(boolean activo) {this.activo = activo;}
}//fin de la clase