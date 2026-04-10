package paquete;

public class Cliente {
	private int codCliente;
	private String nombre;
	private String fechaNacimiento;
	private long tlf;
	// Atributo que crea la relación "vende"
	private Empresa empresa;

	// Constructor (sustituye al método asignar)
	public Cliente(int codCliente, String nombre, String fechaNacimiento, long tlf) {
		this.codCliente = codCliente;
		this.nombre = nombre;
		this.fechaNacimiento = fechaNacimiento;
		this.tlf = tlf;
	}

	public Cliente obtener() {
		return this;
	}

	// Getter y Setter para la relación con Empresa
	public Empresa getEmpresa() {
		return empresa;
	}

	public void setEmpresa(Empresa empresa) {
		this.empresa = empresa;
	}

	@Override
	public String toString() {
		return "Cliente [codCliente=" + codCliente + ", nombre=" + nombre + ", fechaNacimiento=" + fechaNacimiento
				+ ", tlf=" + tlf + ",\n empresa Asociada=" + empresa + "]";
	}
}
