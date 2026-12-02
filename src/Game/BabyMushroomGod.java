package Game;

public class BabyMushroomGod extends Item {
	private static final long serialVersionUID = 1L;
	public boolean usedBaby;

	public BabyMushroomGod() {
		super("babymushroomgod");
	}

	@Override
	public void lift() {
		if (Game.getCurrentRoom().getName().equals("MushroomForest")) {
			Game.print(
					"You hold up the baby to the Mushroom God! He sees his baby form and starts to cheer! ''You Saved my childhood!'' He yells with excitement! He lowers his cap as a form of respect. You reach your hand out and lightly graze it. You start to feel funny and before you know it... poof* you awake in your tent. You don't remember anything but something is telling you that you should go looking for a mushroom.");
			Game.print(
					"Congrats! You escaped... to another dimension that you have to escape from again! (enter anything to close window)");
			Game.baby = true;
		} else
			Game.print("You don't see any way to use the Baby Mushroom God here.");
	}
}