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
