package principal;

import model.*;
import enums.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import service.Departamento;
import service.Nomina;
import service.ReporteNomina;
import util.ValidacionEmpleado;

/**
 * Clase principal del Sistema de Nómina Empresarial.
 * Demuestra el uso de herencia y polimorfismo con diferentes tipos de empleados.
 * 
 * @author Michelle Hernandez Mora
 * @version 1.0
 * @since 2026-00-00
 */
public class Main {
    
    public static void main(String[] args){
        System.out.println("=".repeat(60));
        System.out.println("SISTEMA DE NÓMINA EMPRESARIAL - DEMOSTRACIÓN");
        System.out.println("=".repeat(60));
        
        //--------------------POLIMORFISMO EN ACCIÓN------------------
        //Crear una lista de tipo Empleado (clase base)
        List<Empleado> empleados = new ArrayList<>();
        
        System.out.println("\n1. CREANDO EMPLEADOS DE DIFERENTES TIPOS...");
        
        //Crear empleados usando polimorfismo (la variable es de tipo Empleado pero el objeto es de una clase hija específica)
        Empleado emp1 = new EmpleadoAsalariado("Ana", "García", "EMP-0001", "ana@empresa.com", "91235678", 1500000, LocalDate.of(2020, 1, 15), DepartamentoEnum.TI, 500000, "Senior", 15);
        
        Empleado emp2 = new EmpleadoPorHora("Luis", "Peréz", "EMP-0002", "luis@empresa.com", "987654321", 1500000, LocalDate.of(2022, 3, 10), DepartamentoEnum.VENTAS, 160, 5000, 7500, 10);
        
        Empleado emp3 = new EmpleadoComision("Carlos", "López", "EMP-0003", "carlos@empresa.com", "976543210", 1000000, LocalDate.of(2021, 6, 20), DepartamentoEnum.VENTAS, 2000000, 15, 1500000, 200000);
        
        Empleado emp4 = new EmpleadoComisionMasBase("Marta", "Rodríguez", "EMP-0004", "marta@empresa.com", "965432109", 1200000, LocalDate.of(2019, 9, 5), DepartamentoEnum.VENTAS, 2500000, 15, 2000000, 300000, 1100000, 500000, 36);
        
        empleados.add(emp1);
        empleados.add(emp2);
        empleados.add(emp3);
        empleados.add(emp4);
        
        //---------------------------DEMOSTRACIÓN DE POLIMORFISMO---------------------
        System.out.println("\n2. DEMOSTRACIÓN DE POLIMORFISMO:");
        System.out.println("    (Recorriendo lista de Empleados y llamando a calcularPaga())");
        System.out.println("-".repeat(60));
        
        //POLIMORFISMO: aumque la lista es de tipo Empleado, al llamar a calcularPaga() se ejecuta la versión específica de cada clase hija
        for (Empleado e : empleados){
            System.out.printf("Empleado: %-15s | Tipo: %-12s | Paga: $%,.0f\n", e.getNombreCompleto(), e.getTipo(), e.calcularPaga());
        }
        
        //----------------------------------DEPARTAMENTOS--------------------------
        
        System.out.println("\n3. CREANDO DEPARTAMENTO...");
        Departamento deptoTI = new Departamento("Tecnologías de Información", "D001", DepartamentoEnum.TI, "Piso 3", "221234567", 10);
        
        Departamento deptoVentas = new Departamento("Ventas", "D002", DepartamentoEnum.VENTAS, "Piso2", "221234568", 15);
        
        deptoTI.agregarEmpleado(emp1);
        deptoVentas.agregarEmpleado(emp2);
        deptoVentas.agregarEmpleado(emp3);
        deptoVentas.agregarEmpleado(emp4);
        
        System.out.println("Departamento TI: " + deptoTI.getCantidadEmpleados() + " empleados");
        System.out.println("Departamento Ventas: " + deptoVentas.getCantidadEmpleados() + " empleados");
        
        //---------------------------------------NÓMINA-------------------------
        
        System.out.println("\n4. PROCESANDO NÓMINA...");
        Nomina nomina = new Nomina("NOM-2024-01", "ENERO 2024", LocalDate.of(2024, 1, 1), LocalDate.of(2024, 1, 31), LocalDate.of(2024, 2, 5));
        
        for (Empleado e : empleados){
            nomina.agregarEmpleado(e);
        }
        
        nomina.procesarNomina();
        
        //---------------------------------------REPORTE------------------------
        
        System.out.println("\n5. GENERANDO REPORTE...");
        ReporteNomina reporte = new ReporteNomina(".", "nomina_enero_2024");
        reporte.generarReporteTexto(empleados, nomina);
        reporte.exportarCSV(empleados, nomina);
        
        //-------------------------------------VALIDACIONES---------------------
        
        System.out.println("\n6. VALIDACIONES...");
        System.out.println("Validar ID EMP-001: " + ValidacionEmpleado.validarId("EMP-0001"));
        System.out.println("Validar ID INV-001: " + ValidacionEmpleado.validarId("INV-001"));
        System.out.println("ID generado: " + ValidacionEmpleado.generarIdUnico());
        
        //-------------------------------------ESTADÍSTICAS---------------------
        
        System.out.println("\n7. ESTADÍSTICAS DE DEPARTAMENTOS:");
        System.out.printf("Total nómina TI: $%,.0f\n", deptoVentas.calcularPromedioSueldo());
        System.out.printf("Promedio sueldo ventas: $%,.0f\n", deptoVentas.calcularPromedioSueldo());
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("DEMOSTRACIÓN DE POLIMORFISMO COMPLETADA");
        System.out.println("=".repeat(60));
    }
}//fin de la clase
