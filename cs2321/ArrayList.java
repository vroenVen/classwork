package cs2321;

import java.util.Iterator;

import net.datastructures.List;

public class ArrayList<E> implements List<E> {
	
	//TODO: add class members
	E[] data;
	private int size		= 0;
	private int capacity 	= 0;
	
			
	private class ArrayListIterator implements Iterator<E> {
		//TODO: add class members
		private int index = 0;
		@Override
		public boolean hasNext() {
			// TODO Auto-generated method stub
			// No array
			
			return index < size;
			
//			if(capacity == 0) {
//				return false;
//			}
//			
//			if(index<size) return true;
//			
//			return false;
			
		}

		@Override
		public E next() {
			// TODO Auto-generated method stub
			E output = data[index];
			index++;
			return output;
		}	
	}

	public ArrayList() {
		// Default capacity: 16
		// TODO Auto-generated constructor stub
		data = (E[])new Object[16];
		capacity = 16;
	}

	public ArrayList(int capacity) {
		// create an array with the specified capacity
		// TODO Auto-generated constructor stub
		data = (E[])new Object[capacity];
		this.capacity = capacity;
	}
	
	@Override
	public int size() {
		// TODO Auto-generated method stub
		return size;
	}

	// Return the current capacity of array, not the number of elements.
	// Notes: The initial capacity is 16. When the array is full, the array should be doubled. 
	public int capacity() {
		// TODO return the current capacity 
		return this.capacity;
	}
	
	
	@Override
	public boolean isEmpty() {
		// TODO Auto-generated method stub
		
		return capacity == 0 || size == 0;
	}

	@Override
	public E get(int i) throws IndexOutOfBoundsException {
		// TODO Auto-generated method stub
		
		//ArrayListIterator iterator = new ArrayListIterator();
		if(i>size||i<0) {
			throw new IndexOutOfBoundsException("i is out of bounds: Input:"+i+" > size:"+size);
		}
		return data[i];
	}

	@Override
	public E set(int i, E e) throws IndexOutOfBoundsException {
		// TODO Auto-generated method stub
		if(i>size||i<0) {
			throw new IndexOutOfBoundsException("i is out of bounds: Input:"+i+" > size:"+size);
		}
		E output 	=	data[i];
		data[i]		=	e;
		return output;
	}

	@Override
	public void add(int i, E e) throws IndexOutOfBoundsException {
		if(i>size || i<0) throw new IndexOutOfBoundsException("Out of Bounds: input:"+i+" Size: "+size);
		
		if(size>=capacity) doubleArrayCapacity();
		
		if(i==0) {
			addFirst(e);
			return;
		}
		Iterator<E> iterator = iterator();
		//System.out.println(i+" "+size);
		for(int j = i;j>0;j--) {
			iterator.next();
		}
		int index = i;
		E carry = e;
		while(iterator.hasNext()) {
			E current = iterator.next();
			data[index]= carry;
			carry = current;
			index++;
			//System.out.println(Arrays.toString(data));
		}
		data[index] = carry;
		
		size ++;
		
	}
	
	@Override
	public E remove(int i) throws IndexOutOfBoundsException {
		// TODO Auto-generated method stub
		if(i>=size || i<0) throw new IndexOutOfBoundsException();
		Iterator<E> iterator = iterator();
		
		E output = data[i];
		//System.out.println(i+" "+size);
		for(int j = i;j>0;j--) {
			iterator.next();
		}
		
		int index = i+1;
		iterator.next();
		while(iterator.hasNext()) {
			data[index-1]= iterator.next();
			index++;
		}
		data[index]=null;
		size--;
		
		
		
		return output;
	}


	public void addFirst(E e)  {
		// TODO Auto-generated method stub
		if(size>=capacity) doubleArrayCapacity();
		Iterator<E> iterator = iterator();
		int i = 0;
		if (size==0) {
			data[0]=e;
			size++;
			return;
		}
		// x -->  a, b , c,
		// x , b , c
		// x , a , b , c
		int index = 0;
		E carry = e;
		while(iterator.hasNext()) {
			E current = iterator.next();
			data[index]= carry;
			carry = current;
			index++;
		}
		data[index]= carry;
		size++;
	
		
	}
	
	public void addLast(E e)  {
		// TODO Auto-generated method stub
		if(size==capacity) doubleArrayCapacity();
		data[size] = e;
		size++;
		
	}
	
	public E removeFirst() throws IndexOutOfBoundsException {
		// TODO Auto-generated method stub
		if(capacity == 0 || size == 0) {
			throw new IndexOutOfBoundsException("Out of bounds: No Data in list");
		}
		
		E output = data[0];
		Iterator<E> iterator = iterator();
		int i = 1;
		while(iterator.hasNext()) {
			data[i-1]= iterator.next();
			i++;
		}
		data[i]=null;
		size--;
		return output;
	}
	
	public E removeLast() throws IndexOutOfBoundsException {
		// TODO Auto-generated method stub
		if(size == 0) {
			throw new IndexOutOfBoundsException("Out of bounds: No Data in list");
		}
		E output 		= data[size-1];
		data[size-1]	= null;
		return output;
	}
	
	
	@Override
	public Iterator<E> iterator() {
		return new ArrayListIterator();
	}
	
	private void doubleArrayCapacity() {
		E[] tempData = (E[])new Object[capacity*2];
		for(int i = 0 ; i<capacity;i++) {
			tempData[i]=data[i];
		}
		data = tempData;
		capacity = capacity*2;
		
	}



}
