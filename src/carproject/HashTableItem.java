/*
Author: Jameela Ahmed
Class: HashTableItem.java

Description:
This class shows a single item stored within the hash table
Each will have a key which is the brand 
And a value that will be the counter of the amount of brands
next will be a referenced to the next node creating a chain.
*/

package carproject;

public class HashTableItem<K, V> {
	
	public K key;
	public V value;
	public HashTableItem<K, V> next;

	HashTableItem(K itemKey, V itemValue) {
		key = itemKey;
		value = itemValue;
		next = null;
	}
}
