package Game;

public class MushroomGod extends NPC {
	private static final long serialVersionUID = 1L;

	public MushroomGod() {
		super("mushroomgod");
	}

	int convoNumber = 0;

	@Override
	public void talk() {
		if (convoNumber == 0) {
			say("Hello little one. I've been in this forest for eternity... Its a little chilly and my stem hurts from standing for so long... ANYWAYS how may my mushrooms be of service to you?");
			String[] responses = { "Let me touch your cap!", "May I pray to you!", "How do I get out of here!" };
			int option = getResponse(responses);
			switch (option) {
			case 1:
				convoNumber = 1;
				say("NO! A mushroom's cap is very sacred and can not be touched by just any peasant.");
				break;
			case 2:
				convoNumber = 2;
				say("Ummm. You can just talk to me... I'm like right in front of you.");
				break;
			case 3:
				convoNumber = 9;
				say("Why would you ever want to leave?");
				break;
			default:
				say("speak more fluently child!");
			}
		} else if (convoNumber == 1) {
			convoNumber = convo1();
		} else if (convoNumber >= 2 && convoNumber <= 8) {
			convoNumber = convo2(convoNumber);
		} else if (convoNumber >= 9) {
			convoNumber = convo3(convoNumber);
		} else {
			Game.print(convoNumber);
		}
	}

	public int convo1() {
		say("You better not still be thinking about touching me!");
		String[] responses = { "PLEASE!!!!", "Don't worry I would never do something without consent.",
				"I'm sorry! I didn't know that the cap is so sacred!" };
		int option = getResponse(responses);
		switch (option) {
		case 1:
			say("NO! BAD HUMAN!");
			return 0;
		case 2:
			say("WOW! What an amazing person! Doing the bare minimum...");
			return 0;
		case 3:
			say("I like you. Thank you for apologizing!");
			return 0;
		default:
			say("You're so lame...");
			return 0;
		}
	}

	public int convo2(int c) {
		if (c == 2) {
			say("Are you still being weird?");
			String[] responses = { "I'm sorry! I have never talked to a god before.", "I'm not weird! You're weird!",
					"You're just so cool! I'm sorry im being awkward." };
			int option = getResponse(responses);
			switch (option) {
			case 1:
				say("Just imagine you are talking to a friend!");
				return 3;
			case 2:
				say("WOW! That is so rude of you to say!");
				return 4;
			case 3:
				say("Don't apologize child. Thank you for the compliment.");
				return 5;
			default:
				say("I guess you are still being weird...");
				return 0;
			}
		} else if (c == 3) {
			say("Hello my friend! What can I do for you?");
			String[] responses = { "Can you give me a million dollars?", "Can you make my hair glow?",
					"Can you make yourself really tiny?" };
			int option = getResponse(responses);
			switch (option) {
			case 1:
				say("I'm not sure how that is going to help you right now...");
				return 6;
			case 2:
				say("Sure... Now your hair is purple...");
				return 6;
			case 3:
				say("I guess so... Now you can call me tinyMushroomGod");
				this.setName("tinymushroomgod");
				return 6;
			default:
				say("Why do you struggle to speak?");
				return 0;
			}
		} else if (c == 6) {
			say("You just wasted one of your wishes! Just kidding im not a genie! Please give me something of yours so I can help you leave!");
			return 6;
		} else if (c == 4) {
			say("Do you still think im weird?");
			String[] responses = { "No! I was being sarcastic!", "Yes! I don't like you!",
					"Yes but it is okay to be weird!" };
			int option = getResponse(responses);
			switch (option) {
			case 1:
				say("Oh I see... you're very funny! I like you!");
				return 7;
			case 2:
				say("Well thats too bad because I like you!");
				return 7;
			case 3:
				say("I guess you're right! Thank you for boosting my confidence!");
				return 7;
			default:
				say("You are so bad at talking!");
				return 0;
			}
		} else if (c == 7) {
			say("You're my friend now wether you like it or not! Please give me something of yours so I can help you leave!");
			return 7;
		} else if (c == 5) {
			say("You are pretty nice!");
			String[] responses = { "Thank you! I think we should be friends!", "I try to be..." };
			int option = getResponse(responses);
			switch (option) {
			case 1:
				say("I agree!");
				return 8;
			case 2:
				say("Very humble.");
				return 8;
			default:
				say("I think you need to learn to speak again!");
				return 0;
			}
		} else if (c == 8) {
			say("You're a cool guy! I like you! There is a way to escape but you have to give me something specific to do it. Thats the last hint you get!");
			return 8;
		} else {
			return 0;
		}
	}

	public int convo3(int c) {
		if (c == 9) {
			say("Do you still want to leave?");
			String[] responses = { "Yes Please!", "I'm not sure... is there more stuff for me here?",
					"To be honest... I kind of like it here" };
			int option = getResponse(responses);
			switch (option) {
			case 1:
				say("I will consider your leaving request... denied!");
				return 10;
			case 2:
				say("There might be... continue to explore and find out!");
				return 12;
			case 3:
				say("I'm glad! This place is perfect for everyone!");
				return 14;
			default:
				say("Why you no speak good enlish?");
				return 0;
			}
		} else if (c == 10) {
			say("You aren't allow to leave yet! What do you want?");
			String[] responses = { "Can you help me find a way out please?", "Is there even a way out?!",
					"I changed my mind. I'll stay for now!" };
			int option = getResponse(responses);
			switch (option) {
			case 1:
				say("To be honest there isn't a way out right now!");
				return 11;
			case 2:
				say("Nope!");
				return 11;
			case 3:
				say("Good! There isn't even a way out!");
				return 11;
			default:
				say("Please talk better!");
				return 0;
			}
		} else if (c == 11) {
			say("Now you know my secret! There is no way to leave! Or is there...");
			return 11;
		} else if (c == 12) {
			say("I can give you a hint to find something if you solve my riddle! Why did the mushroom cross the road?");
			String[] responses = { "To get to the other side?", "To find a mushroom girlfriend?",
					"To find its true purpose?" };
			int option = getResponse(responses);
			switch (option) {
			case 1:
				say("Wrong! I can't believe you're so dumb!");
				return 13;
			case 2:
				say("Wrong! I can't believe you're so dumb!");
				return 13;
			case 3:
				say("Wrong! I can't believe you're so dumb!");
				return 13;
			default:
				say("That wasn't an option!");
				return 0;
			}
		} else if (c == 13) {
			say("Sorry I tricked you... There was no correct answer... There is a way to leave though. You have to give me something specific of yours!");
			return 13;
		} else if (c == 14) {
			say("I'm so glad you're enjoying it here!");
			String[] responses = { "I want to stay here forever!", "Are you my soulmate?" };
			int option = getResponse(responses);
			switch (option) {
			case 1:
				say("Thats great! I will let you know... there is a way out...");
				return 15;
			case 2:
				say("Well that was unexpected... I kind of want you to leave now...");
				return 15;
			default:
				say("Please learn to speak! You were so close!");
				return 0;
			}
		} else if (c == 15) {
			say("Can you give me your sleepingbag so I can help you get out of here!");
			return 15;
		} else {
			return 0;
		}
	}

	@Override
	public void give(Item i) {
		if (i.getItem().equals("sleepingbag")) {
			if (convoNumber == 6 || convoNumber == 7 || convoNumber == 8 || convoNumber == 11 || convoNumber == 13
					|| convoNumber == 15) {
				say("Wow! that looks nice and cozy! Thank you so much! Here is one of my prized posessions! A magical spyglass that can be used to see and interact with the past! I recommend using it somewhere that seems like something important happened in the past there!");
				Game.inventory.remove(i);
				Game.inventory.add(new Spyglass());
			} else {
				say("I would like to talk to you a little more before I take your stuff!");
			}
		} else {
			say("I don't want that!");
		}
	}

}
