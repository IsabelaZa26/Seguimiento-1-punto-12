/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio_resuelto_12;

import java.util.Scanner;  // Importar Scanner

/**
 *
 * @author Usuario
 */
public class Ejercicio_resuelto_12 {

    public static void main(String[] args) {
        double horas_trabajadas, valor_hora, retencion, salario_bruto, salario_neto;

        Scanner scanner = new Scanner(System.in); // lectura de la entrada del teclado

        System.out.println("Ingresa un número para las horas trabajadas:");
        horas_trabajadas = scanner.nextDouble();

        System.out.println("Ingresa un número para el valor hora:");
        valor_hora = scanner.nextDouble();

        System.out.println("Ingresa un número para la retención:");
        retencion = scanner.nextDouble();

        salario_bruto = NewClass.calcular_salario_bruto(horas_trabajadas, valor_hora);
        retencion = NewClass.calcular_porcentaje_retencion(retencion);

        double valor_retencion_fuente = NewClass.calcular_valor_retencion_fuente(retencion, salario_bruto);

        salario_neto = NewClass.calcular_salario_neto(salario_bruto, valor_retencion_fuente);

        // Mostrar resultados
        System.out.println("Salario Bruto: " + salario_bruto);
        System.out.println("Retención en la fuente: " + valor_retencion_fuente);
        System.out.println("Salario Neto: " + salario_neto);
    }
}
