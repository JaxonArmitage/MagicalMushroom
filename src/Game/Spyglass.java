package Game;

public class Spyglass extends Item {
	private static final long serialVersionUID = 1L;
	private boolean usedSpyglass;

	public Spyglass() {
		super("spyglass");
		usedSpyglass = false;
	}

	@Override
	public void use() {
		if (Game.getCurrentRoom().getName().equals("AbandonedVillage")) {
			if (usedSpyglass) {
				Game.print(
						"You already used the spyglass and saw back in time to when the mushroomgod was a little baby. You can save him by taking him with you!");
			} else {
				Game.print(
						"You put the spyglass up to your eye and peer into another dimension! You see a babymushroomgod fighting off a wave of stoners that are trying to get their shrooms! You are able to interact with this new world! The Mushroom God probably would like to see himself as a baby! Go find him and lift the baby up so he can see!");
				Game.getCurrentRoom().addItem(new BabyMushroomGod());
				usedSpyglass = true;
			}
		} else
			Game.print("You look into the spyglass but nothing appears to be special about the past here.");
	}
}