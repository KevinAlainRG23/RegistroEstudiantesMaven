package org.example;

import org.example.dao.EstudianteDAO;
import org.example.dominio.Estudiante;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);


        var salir= false;
        var estudianteDAO= new EstudianteDAO();


        while(!salir){
            mostrarMenu();


                try{
    salir=operacion(sc, estudianteDAO);
                }catch (Exception e){
                    System.out.println("Error"+ e.getMessage());
                }
            }
        }




    public static void mostrarMenu(){
        System.out.println("""
                *****LISTADO DE ESTUDIANTE*****
                1.- Listar estudiante
                2.-Buscar estudiante
                3.- Agregar estudiante
                4.-Modificar estudiante
                5.- Eliminar estudiante
                6.- salir
                              """);
    }


    private static boolean operacion(Scanner sc, EstudianteDAO estudianteDAO){
var opcion= Integer.parseInt(sc.nextLine());
var salir= false;



switch (opcion) {
    case 1 -> {
        try {
            List<Estudiante> estudiante = estudianteDAO.listar();
            estudiante.forEach(System.out::println);
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("Ocurrio un error" + e.getMessage());
        }
    }


    case 2 -> {
        System.out.println("INGRESE EL ID A BUSCAR");
        var idBuscar = Integer.parseInt(sc.nextLine());
        var estu = new Estudiante(idBuscar);

        try {
            var encontrado = estudianteDAO.buscarEstudianteId(estu);
            if (encontrado) {
                System.out.println(estu);
            } else {
                System.out.println("No se encontro estudiante");
            }

        } catch (Exception e) {
            System.out.println("error" + e.getMessage());
        }
    }
    case 3->{
        System.out.println("Nombre");
        var nombre=sc.nextLine();
        System.out.println("Apellido");
        var apellido=sc.nextLine();
        System.out.println("Telefono");
        var telefono=sc.nextLine();
        System.out.println("Email");
        var email=sc.nextLine();

var nuevoEtudiante= new  Estudiante(nombre, apellido,telefono, email);

try{
    var agregada=estudianteDAO.agregarEstudiante(nuevoEtudiante);
    if(agregada){
        System.out.println("estudiante agregado");
    }else{
        System.out.println("no se agrego estudiante");
    }
}catch (SQLException | ClassNotFoundException e ){
    System.out.println(e.getMessage());
}
    }

case 4->{

    System.out.println("que estudiante quieres modificar");
var idmodificar=Integer .parseInt(sc.nextLine());
    System.out.println("Nombre");
    var nombre=sc.nextLine();
    System.out.println("Apellido");
    var apellido=sc.nextLine();
    System.out.println("Telefono");
    var telefono=sc.nextLine();
    System.out.println("Email");
    var email=sc.nextLine();
    var estudiantemodificado= new  Estudiante(idmodificar,nombre, apellido,telefono, email);

    try{
        var modificado=estudianteDAO.modificar(estudiantemodificado);
        if(modificado){
            System.out.println("estudiante modificado");
        }else{
            System.out.println("no se modifico");
        }
    }catch (SQLException |ClassNotFoundException e){
        System.out.println(e.getMessage());
    }

}

case 5->{
    System.out.println("Que id quieres eliminar");
var  ideliminar =Integer.parseInt(sc.nextLine());
var estudianteeliminado= new Estudiante(ideliminar);

try{
    var eliminado= estudianteDAO.eliminar(estudianteeliminado);
    if (eliminado){
        System.out.println("estudiante eliminado");
    }else{
        System.out.println("no se elimino");
    }
}catch (SQLException | ClassNotFoundException e){
    System.out.println("Error"+ e.getMessage() );
}

}


case 6->{
    System.out.println("saliendo");
    salir= true;

}
    default -> {
        System.out.println("opcion invalida");
    }

}
return  salir;
    }


}