package Game;

public class Wood extends Item {
	private static final long serialVersionUID = 1L;
	private boolean usedWood;

	public Wood() {
		super("wood");
		usedWood = false;
	}

	@Override
	public void use() {
		if (Game.getCurrentRoom().getName().equals("AbandonedVillage")) {
			if (usedWood) {
				Game.print("You already rebuilt the ladder with the wood!");
			} else {
				Game.getCurrentRoom().getExit(4).setLock(false);
				usedWood = true;
				Game.print(
						"You use the hammer and the wood to fix the broken ladder! You can now head up to the treehouse... if you dare!");
			}
		} else
			Game.print("You don't see any way to use the wood here.");
	}
}
