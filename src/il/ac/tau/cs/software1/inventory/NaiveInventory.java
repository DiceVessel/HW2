package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;
	private Collectible[] collectibles;
	private int currentCollectionSize;


	public NaiveInventory() {
		this.collectibles = new Collectible[INITIAL_CAPACITY];
		this.currentCollectionSize = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (currentCollectionSize == this.collectibles.length) {
			Collectible[] newCollectibles = new Collectible[this.collectibles.length * 2];

			for (int i = 0; i<this.collectibles.length;i++) {newCollectibles[i] = this.collectibles[i];}
			this.collectibles = newCollectibles;
		}
		this.collectibles[this.currentCollectionSize] = collectible;
		currentCollectionSize++;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0;
		for (int i = 0; i<this.currentCollectionSize;i++) {
			totalWeight+=collectibles[i].getWeight();
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return this.currentCollectionSize;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return this.collectibles;
	}
}
