/*
Author: Jameela Ahmed

Class: HashTable.java

Description:
Hash Table used to store car objects by hashing the "key"
Then putting into buckets with number of times car brands have shown.
You can use Insert,Hash, and Get functions
to add or adjust the data inserted.

From Zybooks and previous projects that we worked on
*/

package carproject;

public class HashTable<K, V> {
	
	//Starts the hash table by starting with HashTableItem
	private HashTableItem<K, V>[] table;
	
	// constructor to set the amount of  buckets
	public HashTable(int initialCapacity) {
	    table = new HashTableItem[initialCapacity];
	}
	
	//default constructor will have 30 buckets
	public HashTable() {
		this(30);
	}
	
	// Returns a non-negative hash code for the specified key.
	private int hash(K key) {
	   long keyHash = key.hashCode();
	   
	   // Java's hashCode() method may return a negative number
	   if (keyHash < 0) {
	      keyHash += 2147483648L;
	   }
	   
	   return (int)keyHash;
	}
	
	// Inserts the specified key/value pair. If the key already exists, the 
	// corresponding value is updated.	
	public boolean insert(K key, V value) {
		
	   // Hash the key to get the bucket index
	   int bucketIndex = hash(key) % table.length;
	   
	   // Traverse the linked list, searching for the key. If the key exists in 
	   // an item, the value is replaced. Otherwise a new item is appended.
	   HashTableItem<K, V> currentItem = table[bucketIndex];
	   HashTableItem<K, V> previousItem = null;
	   while (currentItem != null) {
	      if (key.equals(currentItem.key)) {
	         currentItem.value = value;
	         return true;
	      }
	      
	      previousItem = currentItem;
	      currentItem = currentItem.next;
	   }
	   
	   // Append to the linked list
	   if (table[bucketIndex] == null) {
	      table[bucketIndex] = new HashTableItem<K, V>(key, value);
	   }
	   else {
	      previousItem.next = new HashTableItem<K, V>(key, value);
	   }

	   return true;
	}
	
	// Searches for the key, returning the corresponding value if found,  
	// null if not found.
	public V get(K key) {
		
	   // Hash the key to get the bucket index
	   int bucketIndex = hash(key) % table.length;
	   
	   // Search the bucket's linked list for the key
	   HashTableItem<K, V> item = table[bucketIndex];
	   while (item != null) {
	      if (key.equals(item.key)) {
	         return item.value;
	      }
	      item = item.next;
	   }
	   
	   return null; // Key not found
	}

	public boolean contains(K key) {
      return get(key) != null;
   }

}
