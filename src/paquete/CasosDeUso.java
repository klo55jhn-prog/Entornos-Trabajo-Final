package paquete;

public class CasosDeUso {
	@startuml
	left to right direction

	' 1. Definición de Actores
	actor Usuario
	actor Profesor
	actor "Alumno - Carlos" as Alumno

	' Herencia de actores
	Usuario <|-- Profesor
	Usuario <|-- Alumno

	package "LMS - Plataforma e-learning" {
	    ' 2. Definición de Casos de Uso
	    usecase "Login" as UC1
	    usecase "Corregir Tarea" as UC2
	    usecase "Consultar Tareas Alumnos" as UC3
	    usecase "Subir Tarea" as UC4
	    usecase "Consultar Tareas Propias" as UC5
	}

	' 3. Relaciones
	Usuario -- UC1
	Profesor -- UC2
	Profesor -- UC3
	Alumno -- UC4
	Alumno -- UC5

	@enduml
}
