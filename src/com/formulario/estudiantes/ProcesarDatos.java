package com.formulario.estudiantes;

/**
 *
 * @author Bianca Parra
 */
public class ProcesarDatos {
    //Atributos de la clase
    private String nombre;
    private String apellido;
    private String matricula;
    private String cuatrimestreCursado;
    
    //Constructor vacio
    public ProcesarDatos() {
    }
    
    //Constructor con parametros
    public ProcesarDatos(String nombre, String apellido, String matricula, String cuatrimestreCursado) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.matricula = matricula;
        this.cuatrimestreCursado = cuatrimestreCursado;
    }
    
    //Getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getCuatrimestreCursado() {
        return cuatrimestreCursado;
    }

    public void setCuatrimestreCursado(String cuatrimestreCursado) {
        this.cuatrimestreCursado = cuatrimestreCursado;
    }
    
    @Override
    public String toString() {
        return """
               Datos del Estudiante:  
               Nombre: """ + nombre + "\n Apellido: " + apellido + "\n Matricula: " + matricula + "\n Cuatrimestre Cursado: " + cuatrimestreCursado;
    }
}
