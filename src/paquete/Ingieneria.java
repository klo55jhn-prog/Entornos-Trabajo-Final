package paquete;

public class Ingieneria {
	@startuml
	'https://plantuml.com/class-diagram

	' Definición de la clase Persona
	class Persona {
	  - nombre : String
	  - dni : int
	}

	' Definición de la clase Alumno, que hereda de Persona
	class Alumno {
	  - numMatricula : long
	  - matriculado : Curso
	}

	' Definición de la clase Empleado, que hereda de Persona
	class Empleado {
	  - numEmpleado : int
	  - profesor : Curso
	}

	' Definición de la clase Curso
	class Curso {
	  - denominacion : String
	  - ubicacion : String
	}

	' --- RELACIONES ---

	' Herencia: Alumno y Empleado extienden de Persona
	' El símbolo <|-- indica herencia (flecha con punta triangular hueca)
	Persona <|-- Alumno
	Persona <|-- Empleado

	' Asociaciones: Alumno tiene un Curso matriculado y Empleado es profesor de un Curso
	' El símbolo -- indica una asociación simple.
	' Se añaden etiquetas a las relaciones basadas en los nombres de los atributos de tipo Curso.
	Alumno "1" -- "1" Curso : matriculado
	Empleado "1" -- "1" Curso : profesor

	@enduml
}
