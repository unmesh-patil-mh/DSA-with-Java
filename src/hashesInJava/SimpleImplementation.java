package hashesInJava;

public class SimpleImplementation {
	private Entity[] entities;
	
	public SimpleImplementation() {
		entities = new Entity[100]; // Entity of Size -> 100
	}
	
	
	public void put(String key,String value) {
		int hash = Math.abs(key.hashCode() % entities.length);
		entities[hash] = new Entity(key,value); // Override method
	}
	
	public String get(String key) {
		int hash = Math.abs(key.hashCode() % entities.length);
		if(entities[hash] != null && entities[hash].key.equals(key)) {
			return entities[hash].value;
		}
		return null;
	}
	
	public void remove(String key) {
		int hash = Math.abs(key.hashCode() % entities.length);
		if(entities[hash] != null && entities[hash].key.equals(key)) {
			entities[hash] = null;
		}
	}
	
	private class Entity{
		String key;
		String value;
		
		// Constructor of Entity
		public Entity(String key,String value) {
			this.key = key;
			this.value = value;
		}
	}
}
