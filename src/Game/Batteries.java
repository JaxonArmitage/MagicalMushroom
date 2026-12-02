package Game;

public class Batteries extends Item {

	private static final long serialVersionUID = 1L;

	public Batteries() {
		super("batteries");
	}

	@Override
	public void use() {
			Item item1 = Game.findItem("batteries");
			Item item2 = Game.findItem("deadfan");
			if (item1 != null && item2 != null) {
				Game.inventory.add(new Fan());
				Game.inventory.remove(item1);
				Game.inventory.remove(item2);
				Game.print("You put the batteries in the fan and press the button on the side. It isn't dead anymore so now it is just a fan!");
			} else {
				Game.print("You don't have the items in your inventory to use the batteries!");
		}
	}
}