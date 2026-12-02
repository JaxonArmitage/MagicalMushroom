package Game;

public class Mushroom extends Item {
	private static final long serialVersionUID = 1L;

	public Mushroom() {
		super("mushroom");
	}

	@Override
	public void eat() {
		Game.print("You eat the mushroom! It instantly reappears in your pocket...");
	}
}
