package org.example.dao;

import java.sql.ResultSet;
import org.example.dominio.Estudiante;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static org.example.Coneccion.Coneccion.getConeccion;


public class EstudianteDAO {

    public List<Estudiante> listar() throws SQLException, ClassNotFoundException {
        List<Estudiante> estudiantes = new ArrayList<>();
        PreparedStatement ps;
        ResultSet rs;
        Connection con = getConeccion();
        String sql = "SELECT * FROM estudiante ORDER BY idestudiante";

        ps=con.prepareStatement(sql);
        rs=ps.executeQuery();

        while(rs.next()){
            var estudiante = new Estudiante();
            estudiante.setIdestudiante(rs.getInt("idestudiante"));
            estudiante.setNombre(rs.getString("nombre"));
estudiante.setApellido(rs.getString("apellido"));
estudiante.setTelefono(rs.getString("telefono"));
estudiante.setEmail(rs.getString("email"));

            estudiantes.add(estudiante);

        }
        con.close();
        return estudiantes;
    }


    public boolean buscarEstudianteId(Estudiante estudiante) throws SQLException, ClassNotFoundException {
        PreparedStatement ps;
        ResultSet rs;
        Connection con =getConeccion();
        String sql ="SELECT * FROM  estudiante WHERE idestudiante=?";


        ps= con.prepareStatement(sql);
        ps.setInt(1, estudiante.getIdestudiante());
        rs= ps.executeQuery();

        if(rs.next()){
           estudiante.setNombre(rs.getString("nombre"));
           estudiante.setApellido(rs.getString("apellido"));
           estudiante.setTelefono(rs.getString("telefono"));
           estudiante.setEmail(rs.getString("email"));

           con.close();
           return true;

        }
con.close();
        return false;
    }



    public boolean agregarEstudiante(Estudiante estudiante) throws SQLException, ClassNotFoundException {
        PreparedStatement ps;
        ResultSet rs;
        Connection con =getConeccion();
        String sql ="INSERT  INTO  estudiante(nombre , apellido, telefono, email) VALUES  (?,?,?,?)";

        try{
ps=con.prepareStatement(sql);
ps.setString(1,estudiante.nombre());
            ps.setString(2,estudiante.getApellido());
            ps.setString(3,estudiante.getTelefono());
            ps.setString(4,estudiante.getEmail());
ps.execute();
return true;



        }catch (Exception e){
            System.out.println("Error:"+ e.getMessage());
        }finally{
            con.close();
        }
        return false;
    }



    public boolean modificar(Estudiante estudiante) throws SQLException, ClassNotFoundException {
        PreparedStatement ps;
        ResultSet rs;
        Connection con =getConeccion();
        String sql ="UPDATE estudiante SET  nombre=?, apellido=?, telefono=?, email=? WHERE idestudiante=?";


   try{
       ps=con.prepareStatement(sql);
       ps.setString(1,estudiante.nombre());
       ps.setString(2,estudiante.getApellido());
       ps.setString(3,estudiante.getTelefono());
       ps.setString(4,estudiante.getEmail());
       ps.setInt(5,estudiante.getIdestudiante());

       ps.execute();
       return true;
   }catch (Exception e){
       System.out.println("Error:"+ e.getMessage());

   }finally{
       con.close();
   }
return false;

    }


    public boolean eliminar(Estudiante estudiante) throws SQLException, ClassNotFoundException {

        PreparedStatement ps;
        ResultSet rs;
        Connection con =getConeccion();
        String sql ="DELETE FROM estudiante WHERE idestudiante=?";
try{


    ps=con.prepareStatement(sql);
    ps.setInt(1,estudiante.getIdestudiante());
    ps.execute();
    return true;
}catch (Exception e){

    System.out.println("Error:"+ e.getMessage());
}finally {
    con.close();
}
return false;



    }


}
