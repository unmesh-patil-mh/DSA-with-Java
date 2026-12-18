package hashesInJava;

import java.util.ArrayList;
import java.util.LinkedList;

public class HashMapLL<k,v> {
	ArrayList<LinkedList<Entity>> list;
	
	private int size = 0;
	// Amortized value(If half size if full then double the complete size) 
	private float lf = 0.5f;
	
	public HashMapLL() {
		list = new ArrayList<>();
		
		// Adding 10 Linked List for Sorting
		for(int i = 0 ; i < 10 ; i++) {
			list.add(new LinkedList<>());
		}
	}
	
	public void put(k key,v value) {
		int hash = Math.abs(key.hashCode() % list.size());
		LinkedList<Entity> entities = list.get(hash);
		
		for(Entity entity : entities) {
			if(entity.key.equals(key)) {
				entity.value = value;
				return;
			}
		}
		
		if((float)((size)/list.size()) > lf) {
			reHash();
		}
		
		entities.add(new Entity(key,value));
		size++;
	}
	
	private void reHash() {
		System.out.println("We are rehashing");
		ArrayList<LinkedList<Entity>> old = list; // Add our old list into same variable
		list = new ArrayList<>();
		size = 0;
		
		for(int i = 0 ; i < old.size()*2 ; i++) {
			list.add(new LinkedList<>());
		}
		
		// Add all Old List Element into our new List
		for(LinkedList<Entity> entities : old) {
			for(Entity entry : entities) {
				put(entry.key,entry.value);
			}
		}
	}
	
	public v get(k key) {
		int hash = Math.abs(key.hashCode() % list.size());
		LinkedList<Entity> entities = list.get(hash);
		for(Entity entity : entities) {
			if(entity.key.equals(key)) {
				return entity.value;
			}
		}
		return null;
	}
	
	public void remove(k key) {
		int hash = Math.abs(key.hashCode() % list.size());
		LinkedList<Entity> entities = list.get(hash);
		Entity target = null;
		for(Entity entity : entities) {
			if(entity.key.equals(key)) {
				target = entity;
				break;
			}
		}
		entities.remove(target);
		size--;
	}
	
	private class Entity{
		k key;
		v value;
		
		// Constructor of Entity
		public Entity(k key,v value) {
			this.key = key;
			this.value = value;
		}
	}
}
