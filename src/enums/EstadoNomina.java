package enums;

/**
 * Enumeración que representa los estados posibles del proceso de nómina.
 * 
 * @author Michelle Hernandez Mora
 * @version 1.0
 */
public enum EstadoNomina {
    /** Nómina creada pero aún no procesada */
    PENDIENTE,
    /** Nómina calculada y lidta para pago */ 
    PROCESADA,
    /** Nómina pagada a los empleados */
    PAGADA,
    /** Nómina anulada por error o cambio de período */
    CANCELADA
}//fin e la clase
