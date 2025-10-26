package es.upm.datastructures;

public class Pruebas {
	
	public static void main(String[] args) {
		Node primero = new Node(7);
		Node segundo = new Node(3);
		primero.setNext(segundo);
		Node tercero = new Node(10);
		segundo.setNext(tercero);
		
		LinkedList lista = new LinkedList(primero);
		lista.getPrimero().getNext();
		
		//Solo puedo usar el principi
		Node principio = primero;
		
		principio.getNext().getNext();
	}
}
