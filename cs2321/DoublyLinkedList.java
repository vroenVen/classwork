package cs2321;
import java.util.Iterator;

import net.datastructures.Position;
import net.datastructures.PositionalList;


public class DoublyLinkedList<E> implements PositionalList<E> {
	

	/* 
	 * Node class which should contain element and pointers to previous and next nodes
	 */
	private int size;
	private Node head = null;
	private Node tail = null;
	
	private static class Node<E> implements Position<E> {
		//TODO: implement Node class with more fields, methods, etc. 
		Node previous = null;
		Node next = null;
		E data = null;
		
		@Override
		public E getElement() {
			// TODO Auto-generated method stub
			
			return data;
		}
		
		Node(){
			previous = null;
			next = null;
			data = null;
		}
		Node(E data){
			this.previous = null;
			this.next = null;
			this.data = data;
		}
		Node(E data, Node<E> next){
			this.previous = null;
			this.next = next;
			this.data = data;
		}
		Node(E data, Node<E> previous, Node<E> next){
			this.previous = previous;
			this.next = next;
			this.data = data;
		}
		
	}
	
	
	public DoublyLinkedList() {
		// TODO Auto-generated constructor stub
		size = 0;
		head = new Node();
		tail = new Node();
		head.next = tail;
		head.data = "head";
		tail.previous = head;
		tail.data="tail";
		
	}

	@Override
	public int size() {
		// TODO Auto-generated method stub
		return size;
	}

	@Override
	public boolean isEmpty() {
		return size==0;
	}

	@Override
	public Position<E> first() {
		//  Auto-generated method stub
		if(head.next == tail) return null;
		return head.next;
	}

	@Override
	public Position<E> last() {
		//  Auto-generated method stub
		if(tail.previous == head) return null;
		return tail.previous;
	}

	@Override
	public Position<E> before(Position<E> p) throws IllegalArgumentException {
		//  Auto-generated method stub
		if(!(p instanceof Node)) throw new IllegalArgumentException();
		
		Node<E> node = (Node<E>) p;
		if (node.previous == head) return null; 
		return node.previous;
	}

	@Override
	public Position<E> after(Position<E> p) throws IllegalArgumentException {
		//  Auto-generated method stub
		if(!(p instanceof Node)) throw new IllegalArgumentException();
		
		Node<E> node = (Node<E>) p;
		if (node.next == tail) return null;
		return node.next;
		
	}

	@Override
	public Position<E> addFirst(E e) {
		Node n = new Node(e);
		
		head.next.previous = n;
		n.next = head.next;
		n.previous = head;
		head.next = n;
		
		size++;
		
		return n;
	}

	@Override
	public Position<E> addLast(E e) {
		Node n = new Node(e);
		
		
		tail.previous.next = n;
		n.next = tail;
		n.previous = tail.previous;
		tail.previous = n;
		
		
		size++;
		return n;
	}

	@Override
	public Position<E> addBefore(Position<E> p, E e)
			throws IllegalArgumentException {
		if(!(p instanceof Node)) throw new IllegalArgumentException();
		Node<E> node = (Node<E>) p;
		
		Node<E> newNode 	= new Node<E>(e);
		newNode.previous 	= node.previous;
		newNode.next 		= node;
		node.previous.next 	= newNode;
		node.previous 		= newNode;
		size++;
			
		return newNode;
	}

	@Override
	public Position<E> addAfter(Position<E> p, E e)
			throws IllegalArgumentException {
		//  Auto-generated method stub
		if(!(p instanceof Node)) throw new IllegalArgumentException();
		
		Node<E> node = (Node<E>) p;
		
		Node<E> newNode = new Node<E>(e);
		
		newNode.next= node.next;
		newNode.previous = node;
		node.next.previous = newNode;
		node.next = newNode;
		
		
		size++;
		return newNode;
	}

	@Override
	public E set(Position<E> p, E e) throws IllegalArgumentException {
		if(!(p instanceof Node)) throw new IllegalArgumentException();
		Node<E> nodePosition = (Node<E>) p;
		E removedData = nodePosition.data;
		nodePosition.data = e;
		
		
		return removedData;
	}

	@Override
	public E remove(Position<E> p) throws IllegalArgumentException {
		//  Auto-generated method stub
		
		if(!(p instanceof Node)) throw new IllegalArgumentException();
		Node<E> removed = (Node<E>) p;
		if(removed.next == null || removed.previous == null) throw new IllegalArgumentException();
		removed.previous.next = removed.next;
		removed.next.previous = removed.previous;		
		
		
		size --;
		return removed.data;
	}


	public E removeFirst() throws IllegalArgumentException {
		// TODO Auto-generated method stub
		Node removed = head.next;
		
		removed.previous.next = removed.next;
		removed.next.previous = removed.previous;
		
		size--;
		
		return (E)removed.data;
	}
	
	public E removeLast() throws IllegalArgumentException {
		// TODO Auto-generated method stub
		Node removed = tail.previous;
		
		removed.previous.next = removed.next;
		removed.next.previous = removed.previous;	
		
		return (E)removed.data;
		
	}
	


	/*
	 * Returns an array containing all of the elements in this list 
	 * in proper sequence (from first to last element).
	 * The returned array will be "safe" in that no references to it are maintained by this list. 
	 * (In other words, this method must allocate a new array). 
	 * The caller is thus free to modify the returned array.
	*/

	public Object [] toArray() {
		// TODO Auto-generated method stub
		Object[] outArr = new Object[size];
		int i = 0;
		Iterator<E> iterator =  iterator();
		while(iterator.hasNext()) {
			outArr[i]=iterator.next();
			//System.out.println(outArr[i]);
			i++;
			
		}
		return outArr;
	}
	

	@Override
	public Iterator<E> iterator() {
		return new ElementIterator();
	}
	
	/*
	 *Element iterator will return one element at a time  
	 */
	private class ElementIterator implements Iterator<E> {

		Node currentNode = head.next;
		@Override
		public boolean hasNext() {
			return currentNode != tail;
		}

		@Override
		public E next() {
			// TODO Auto-generated method stub
			E output = (E) currentNode.data;
			currentNode = currentNode.next;
			return output;
		}

	}
	


	
	/************************************************************************
	 * 
	 * The method positions(), PositionInterable class and PositionIterator class
	 * have been fully implemented.  
	 * It depends the methods first(), after() that you are implementing. 
	 *
	 ************************************************************************/

	@Override
	public Iterable<Position<E>> positions() {
		return new PositionIterable();
	}
	
	/*
	 * Position iterator will return one Position at a time  
	 */
	private class PositionIterable implements Iterable<Position<E>> {

		@Override
		public Iterator<Position<E>> iterator() {
			return new PositionIterator();
		}
		
	}
	
	private class PositionIterator implements Iterator<Position<E>> {
		Position<E> p=first();
		
		@Override
		public boolean hasNext() {
			return p!=null;
		}

		@Override
		public Position<E> next() {
			Position<E> cur = p;
			p = after(p);
			return cur;
		}
		
	}

}
