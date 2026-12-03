package Game;

public class Fog extends Item {
	private static final long serialVersionUID = 1L;

	public Fog() {
		super("fog");
	}

	@Override
	public void eat() {
		Game.print(
				"You take a bite at the fog! You are very weird for trying that...  but the fog tastes like cotton candy!");
	}
}
