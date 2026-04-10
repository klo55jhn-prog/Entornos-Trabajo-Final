package paquete;

public class Prueba {
	@startuml

	' 
	Configuración de
	colores skinparam class
	{
	    BackgroundColor Yellow
	    ArrowColor Red
	    BorderColor Red
	}

	class Empresa {
		-CIF:string-razonSocial:string-direccion:string-tlf:long int--+
		asignar(cif : string, rs : string, dir : string, tlf : long int)
	    + obtener() : Empresa
	}

		class Cliente {
			-codCliente:int-nombre:string-fechaNacimiento:string-tlf:long int--+
			asignar(codCliente : int, nombre : string, fechaNacimiento : string, tlf : long int)
	    + obtener() : Cliente
	}

			Empresa"1"<---"1..*"Cliente:Vende

			@enduml
}
