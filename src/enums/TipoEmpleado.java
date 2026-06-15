package enums;

/**
 * Enumeracion que define los tipos de empleados disponibles en el sistema.
 * Cada tipo determina la forma de cálculo de sueldo y bonificaciones.
 * 
 * @author Michelle Hernandez Mora
 * @version 1.0
 */
public enum TipoEmpleado {
    /**Empleado con sueldo fijo mensual */
    ASALARIADO,
    /** Empleado que obra por horas trabajadas*/
    POR_HORA,
    /** Empleado que cobra comisión por ventas*/
    COMISION,
    /** empleado con sueldo base más comisión por ventas*/
    COMISION_MAS_BASE
}//fin de la clase
