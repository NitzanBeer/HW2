package il.ac.tau.cs.software1.inventory;

import java.util.Arrays;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	private Collectible[] items = new Collectible[INITIAL_CAPACITY];//  an array of Collectibles (it may be larger than the number of items actually stored)
	private int counter = 0; // an int that counts how many items are actually stored
	
	public NaiveInventory() {
	}

	@Override
	public void collect(Collectible collectible) {
		if (counter == items.length){
			items = Arrays.copyOf(items, 2 * counter);
		}
		items [counter] = collectible;
		counter ++;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0;
		for (int i = 0; i < counter; i++){
			totalWeight += items[i].getWeight();
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return counter;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return items;
	}
}
