package Game;

public class Fan extends Item{
	private static final long serialVersionUID = 1L;
	private boolean usedFan;
	
	public Fan() {
		super("fan");
		usedFan = false;
	}

	@Override
	public void use() {
		if (Game.getCurrentRoom().getName().equals("Fog")) {
			if (usedFan) {
				Game.print("You already know that using the fan shows a magical mushroom forest to your West!");
			} else {
				Game.getCurrentRoom().getExit(1).setLock(false);
				usedFan = true;
				Game.print("You use the fan and blow away the fog for a couple seconds! To your West you see a magical mushroom forest with a large mushroomgod in the middle of it!");
			}
		} else
			Game.print("You don't see any way to use the fan here.");
	}
}
