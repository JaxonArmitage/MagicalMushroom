package Game;

public class Birdsnest extends Item {
	private static final long serialVersionUID = 1L;
	private boolean usedBirdsnest;

	public Birdsnest() {
		super("birdsnest");
		usedBirdsnest = false;
	}

	@Override
	public void use() {
		if (usedBirdsnest == true) {
			Game.print("You already pressed the button on the birdnest and found the key!");
		} else {
			Item item = Game.findItem("birdsnest");
			if (item != null) {
				usedBirdsnest = true;
				Game.inventory.add(new Item("magicalKey"));
				Game.inventory.remove(item);
				Game.print(
						"You press the button on the birdnest and it exploded and left a floating magicalkey! You catch the key and put it in your pocket! This will definitely be useful!");
			}
		}
	}
}