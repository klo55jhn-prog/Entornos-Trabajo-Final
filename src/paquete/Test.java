package paquete;

public class Test {
	public static void main(String[] args) {
		// 1. Crear una empresa con datos inventados
		Empresa miEmpresa = new Empresa("A12345678", "Tech Solutions S.A.", "Calle Falsa 123", 912344556L);

		// 2. Crear un cliente con tu nombre
		// Nota: El teléfono lleva una 'L' al final por ser tipo long
		Cliente miCliente = new Cliente(101, "Carlos John ", "21/12/2007", 601288613L);

		// 3. Asignarle la empresa al cliente
		miCliente.setEmpresa(miEmpresa);

		// 4. Mostrar ambos objetos por consola
		System.out.println("--- Información del Sistema ---");
		System.out.println(miCliente.toString());
		Empresa mi1Empresa = new Empresa("B1234567", "Microsoft", "c/El pez s/n", 987654321L);

		// Si solo quieres imprimir la empresa como en la imagen:
		System.out.println(mi1Empresa.toString());
	}
}
