//import for user input
import java.util.Scanner;
public class TheStoryOfATurnip{
    public static void main(String[] args){
        //turn0 for combat 0 = player 1 = ai, hero class to be able to return both the coin and health in the same return
        int turn0 = 0;
        hero Player = new hero(100, 10, 0);
        intro();
        Player = start(Player, turn0);
    }//end of main
    public static void intro(){
        System.out.println("=== The Story of a Turnip ===");
        System.out.println("\n\nHello and welcome to The Story of a Turnip!");
        System.out.println("\nIt's up to you to decide how their story ends, whether good or bad.");
        System.out.println("\nSo enjoy, because before you know it, the story of the turnip may end!");
    }//end of intro
    public static hero start(hero Player, int turn0){
        System.out.println("\n\nMoisture is the first thing you notice. Then the feeling of something on your skin and as you open your eyes, you see that are half buried");
        System.out.println("\nWhile the top half of you sticks out, the rest of you is still in the ground.\n\nDo you try to dig yourself out (1) or stay in the ground? (2)");        
        Scanner start1 = new Scanner(System.in);
        int Num1 = start1.nextInt();
        //switch for choice
        switch (Num1) {
            case 1:
                System.out.println("\n\nAs you start to wiggle, you notice that the dirt around you is losely packed, allowing you, after some time, to dig yourself out.");
                System.out.println("\nAfter you dig yourself out, you decide to take a look around you. The world around you is quite vibrant, with trees as far as you can see.");
                System.out.println("There are also several colorful flowers with insects and small creatures spread out around the area.");
                System.out.println("\n\nBut as you go to take your first step, you notice a small path that runs from east to west.");
                System.out.println("And having no better plan you decide to see where the path goes but can't decide on a direction, East(1) or West(2)");
                int Num2 = start1.nextInt();
                switch (Num2) {
                    case 1:
                        System.out.println("\n\nAs you start heading east, you see that the path goes over a hill. When you reach the crest of the hill and the take in the site");
                        System.out.println("Directly below the hill, a small town made of stone and wood is settle. The town is also surround by a forest with a river running on the western edge. ");
                        System.out.println("Past the river, the land begins to flatten out and evenually become a area of rolling hills.");
                        System.out.println("\nTo the west and north of the town, the forest continues on while in runs into the base of some mountains.");
                        System.out.println("\n\nBut while you where looking around, a kid from the town noticed you and started to walk up the hill.");
                        System.out.println("\nAnd before you could react the child started speaking 'Howdy stranger, my name is Timon but you can call me Tim.\nWelcome to Woodlum!' and, without you realizing, he grabs one of your hands and leads you into Woodlum.");
                        Player = Woodlum(Player, turn0);
                        break;
                    case 2:
                        System.out.println("\n\nHeading west, the first thing you notice is that the path is getting rougher with each step. The path is no longer laid out like it was but instead narrows down until it evenually disappers.");                
                        System.out.println("\nThat's when you start to notice that the forest that was once around has started to become sparse and dried up. That's when you notice the heat and realize that you have come across a desert.");
                        System.out.println("\nBut in the distance you think you can make out a couple of old, worn buildings. And deciding that the buildings are probably your best bet on survival, head towards them.");
                        Player = DesertTown(Player, turn0);
                        break;
                    default:
                        System.out.println("Sorry, didn't catch that try again");
                        Player = start(Player, turn0);
                        break;
                }//end of the second switch
                break;
            case 2:
                supriseEnding();
                break;
            default:
                System.out.println("Sorry, didn't catch that try again");
                Player = start(Player, turn0);
                break;
        }
        start1.close();
        return Player;
    }
    public static void supriseEnding(){
        System.out.println("As you settle back into the dirt, you close your eyes and begin to dream. A peaceful and restful dream that you never wake up from.");
        System.out.println("Thank you for playing...");
    }
    public static hero Woodlum(hero Player, int turn0){
        System.out.println("\nAs the child leads you to the center, you are able to get a closer look at the buildings in town. Each one is marked with the same symbol of a rose blooming, but before you are able question it Tim let's go of your hand.");
        System.out.println("And that's when Tim announces, 'Hey everyone look what I found! They were standing on top of the hill south of town!' And before you know it, all the towns folk start to open their doors and step outside");
        System.out.println("\n'Well I'll be darned, if it isn't a walking Turnip.' An older man said, 'I thought yall were just a myth.'\n'I know right, but this one was just standing on top of the hill, staring!' said Tim.");
        System.out.println("\n'Good job Tim, stop by later and I will give a cookie' said the old man 'Excuse the behavior of everyone, your kind was orginally thought to be myth around these parts. Here, let's get you inside the town hall and I will explain.'");
        System.out.println("\nThe motions for you to follow him and with a nod, follow him into the town hall. Inside the hall, the walls are lined with murals of ancient battles, and at the center of the murals, lies being resembling a turnip with their arms crossed.");
        System.out.println("\nThe old man continues to lead you into a room towards the back of the building. Upon entering the room, the old man closes the door and motions for you to sit before taking his own seat.");
        System.out.println("\nAfter you both sit down, the old man begins to speak, 'Hello, sorry for not introducing myself sooner, my name is Al and I am the mayor of this town. And around here, the turnip people were orginally said to be the original settlers here.'");
        System.out.println("'And during their time here, they were said to have a grand war against the forces of evil, scraficing themselves to protect the area they called home and to save everyone who lives in Woodlum.'");
        System.out.println("'But several generations have past since then and with it, proof of the grand war and the turnip people as a whole seemed to be forgetten and wiped from history.'");
        System.out.println("'\nBut the timing of your arrival can not be a coincidence, for the forces of evil have also begin to reemerge with them already taking over control some areas with Woodlum itself being apart of that take over. But thankful, my prayers have been answered and you have a arisened to fight them!'");
        System.out.println("\nThat's when Al looks at you to gauge your reaction, but since you are a turnip with no facial features except for eyes, you can only manage a look of confusion. Al looks at you for a moment and then realizes that you have no recollition of the events or of anything.");
        System.out.println("'I see that you have no idea about what I am talking, so let me ask you this. Are you willing to fight the Forces of Evil and help save Woodlum from their evilness?'");
        System.out.println("\n\nYes for 1, No for 2...");
        Scanner start1 = new Scanner(System.in);
        int Wood1 = start1.nextInt();
        switch (Wood1) {
            case 1:
                System.out.println("Nodding your head yes, Al looks at you with pure joy. 'Thank you hero, now let's get you some gear and we'll get you started on your adventure!'");
                Player = setupForBoss(Player, turn0);
                break;
            case 2:
                System.out.println("Shaking your head no, Al looks at you with a look of both understanding and sorrow. Al then says 'I understand, you have no clue about any of this and we don't want to force you to stay.'");
                System.out.println("And before you can react, Al reaches into his pocket and straight out stabs you, first through the face, then through the heart.");
                System.out.println("Thank you for playing...");
                break;
            default:
                System.out.println("Sorry, didn't catch that try again");
                Player = Woodlum(Player, turn0);
                break;
        }
        start1.close();
        return Player;
    }
    public static hero DesertTown(hero Player, int turn0){
        System.out.println("\nAs you approach the town, you notice an object sicking out of the ground. As you begin to approach the object, it starts to take the form of a sword and deciding that having a weapon would be better than not, pick it up and take it with you.");
        System.out.println("After picking up the sword, you feel like you some gotten stronger. And so with both the sword and this new feeling of strenght, finally enter the desert town");
        Player.playerAttack = Player.playerAttack + 50;
        System.out.println("+ 50 attack points, you now have " + Player.playerAttack + " attack points!" );
        //town time
        System.out.println("As you enter town, you notice that almost all of the buildings have been destroyed as well as blooming roses being painted on all of of them. The only building bearly standing is the one near the middle of the town and as you approach, you see that it reads 'The Home of the great Turnip'.");
        System.out.println("And just after reading it, you hear a growl come up behind you and as you turn around, you see a coyote has arrived to try and eat you.");
        System.out.println("\n\n== Time for a Fight ==");
        monster coyote = new monster("coyote", 75, 15);
        while (Player.playerLife>0 && coyote.mHealth>0) {
            if (turn0 == 0 & Player.playerLife>0) {
                coyote.mHealth = coyote.mHealth - Player.playerAttack;
                System.out.println("You take a swing at the " + coyote.mName + " and deal " + Player.playerAttack + " points of damage!");
                System.out.println("");
                turn0 = 1;
            } else if (turn0==1 && coyote.mHealth>0){
            System.out.println("Failing to kill the " +coyote.mName+ " it decides to bite back!");
            Player.playerLife = Player.playerLife - coyote.mAttack;
            turn0 = 0;
            System.out.println("After taking the attack, your health is " +Player.playerLife);
            }
        }
        if (Player.playerLife <= 0){
            System.out.println("What a formitable foe...");
            System.out.println("Thank you for playing...");
            killed();
            }
            else if (coyote.mHealth <= 0){
            System.out.println("The " +coyote.mName+ " bites the dust!");
            Player = desertFinal(Player, turn0);
        }
        return Player;
    }
    public static hero setupForBoss(hero Player, int turn0){
        System.out.println("\nAl leads you outside and you see that town has come to life! Kids are running around and playing, the adults are mingling and laughing and the local shops are having a blast do to the amount of customers flowing through their shops");
        System.out.println("That's when Al taps you on the sholder and hands you coins, stating 'The people here have work hard on their shops and the items inside. It would be a shame if those items just hung their.' and with a wink, Al walks off to talk with the towns folk.'");
        Player.playerCoin = Player.playerCoin + 100;
        System.out.println("\nThanks to Al, you gain 100 coins! You now have " + Player.playerCoin+"! You also notice that there a 3 main shops that would prepare you for the adventure ahead. One sells a varity of weapons, another sells a varity of clothes and the last one seems to sell what appears to be junk.");
        System.out.println("But be warned, you may only visit a single shop before you must go and defeat the forces of evil. Enter 1 for the Weapon store, 2 for the clothes and 3 for the salvage shop.");
        Scanner start1 = new Scanner(System.in);
        int shop1 = start1.nextInt();
        switch (shop1) {
            case 1:
                System.out.println("\nThe weapons shop has a variety of weapons on display ranging from swords to bows. The blacksmith sees you standing there and says \n'Howdy and welcome to my shop, I can craft you any sort of weapon you can imagine, but right now my stock is very limited.'");
                System.out.println("\nI can only craft a dagger for 25 coins(1), a standard sword for 50 (2) and a long sword for 75 (3). So little Turnip, what will it be?");
                int shop2 = start1.nextInt();
                if(shop2 == 1 && Player.playerCoin >25){
                    System.out.println("\nSwift and nimble as the night air this dagger will be a great choice!");
                    Player.playerAttack += 35;
                    Player.playerCoin -= 25;
                    System.out.println("Handing you the dagger, you feel some strength flow in to you, increase your attack power to " +Player.playerAttack+ " and reducing your coin to " +Player.playerCoin);
                }
                if(shop2 == 2 && Player.playerCoin>50){
                    System.out.println("A standard for anyone wanting to seek adventure, this sword will be both a symbol of honor and a warning to those you may face.");
                    Player.playerAttack += 60;
                    Player.playerCoin -= 50;
                    System.out.println("Handing you the sword, you feel strength flow in to you, increasing your attack power to " +Player.playerAttack+ " and reducing your coin to " +Player.playerCoin);
                }
                if (shop2 == 3 && Player.playerCoin>75) {
                    System.out.println("The long sword is a weapon that will put fear into any if you can use it right, and you seem like the type that can.");
                    Player.playerAttack += 75;
                    Player.playerCoin -= 75;
                    System.out.println("Handing you the Longsword, you feel the weight of the blade and feel the flames of strength flow in to you, increase your attack power to " +Player.playerAttack+ " and reducing your coin to " +Player.playerCoin);
                }
                break;
            case 2:
                System.out.println("The color of the clothes catch your eye and as you approach, the tailor says 'Hi welcome to my shop, I don't think much of my normal wares will fit you so I'll offer you some of the enchanted items.'");
                System.out.println("'The enchants are said to increase your strenght and fighting spirit but I have no evidence for it.\nSo what will it be, a light enchant for 25 coins(1), a medium enchant for 50 coins(2) or a heavy enchant for 75(3)?'");
                int shop3 = start1.nextInt();
                if(shop3 == 1 && Player.playerCoin >25){
                    System.out.println("'The light enchant should hopefully help you along your adventures.'");
                    Player.playerAttack += 15;
                    Player.playerLife += 15;
                    Player.playerCoin -= 25;
                    System.out.println("The tailor hands you a leather poncho and after putting it on, you feel a little healther and and slightly stronger. Increasing your health to " +Player.playerLife+ " and your strength to " +Player.playerAttack);
                }
                if(shop3 == 2 && Player.playerCoin >50){
                    System.out.println("'The medium enchant should hopefully help you along your adventures.'");
                    Player.playerAttack += 20;
                    Player.playerLife += 20;
                    Player.playerCoin -= 50;
                    System.out.println("The tailor hands you a chainmeal shirt and after putting it on, you feel healther and and somewhat stronger. Increasing your health to " +Player.playerLife+ " and your strength to " +Player.playerAttack);
                }
                if(shop3 == 1 && Player.playerCoin >25){
                    System.out.println("'The heavy enchant should work wonder along your adventures.'");
                    Player.playerAttack += 30;
                    Player.playerLife += 30;
                    Player.playerCoin -= 75;
                    System.out.println("The tailor hands you some aviators and after putting it on, you feel way healther and and significantly stronger. Increasing your health to " +Player.playerLife+ " and your strength to " +Player.playerAttack);
                }
                break;
            case 3:
                System.out.println("The sound of metal clanking together rings through the air has you approach the salvage shop. And while you are looking at some of the items, the salvager looks at you and then hands a metal pipe.");
                System.out.println("After which, he does some hand signs before he disappers. Leaving you confused and that's when you notice the metal pipe transform into a curved blade, with some words inscribe on the blade, saying 'To push one must pull'");
                Player.playerAttack += 50;
                Player.playerLife += 50;
                System.out.println("After reading those words, you feel your body and soul improve in unexplainable ways, increasing your health to " +Player.playerLife+ " and your attack to " +Player.playerAttack);
                break;
            default:
                Player = setupForBoss(Player, turn0);
                break;
        }
        start1.close();
        Player = woodlumBoss(Player, turn0);
        return Player;
    }
    public static void killed(){
        System.out.println("And just like that, the story of a turnip comes to end.\nThank you for playing...");
        System.out.println("Want to play again? 1 for yes, 2 for no");
        Scanner start2 = new Scanner(System.in);
        int kil1 = start2.nextInt();
        switch (kil1) {
            case 1:
                System.out.println("That's the spirit, have fun!");
                intro();
            case 2:
                System.out.println("You gave it a shot and that's all that matters, thank you for playing");
                break;
            default:
                break;
        }
        start2.close();
    }
    public static hero desertFinal(hero Player, int turn0){
        System.out.println("After the defeating the coyote, you decide to head in to the house before any other monsters can sneak attack you.");
        System.out.println("Upon enter, you see that everything inside from the remaining paintings to the dilapidated staircase has a fine layer of dust on it.");
        System.out.println("\nBut before you could a clean look around, a noise begins to echo throughout the home. At first it's low and quiet, like when you hum a tune to yourself, but then volume starts to increase and before you know it's as loud a raid siren.");
        System.out.println("And right when the sounds seems to be at it's peak, it all goes quiet leaving you stunned. Making you a perfect target to get grabbed through the floor, and dragged into the home's basement.");
        System.out.println("Once you land, you see the reddest of eyes stareing at you in the dark room. And as you go to stand back up, the creature takes a swing at, you are able to dodge but you won't be so lucky next time.");

        System.out.println("== Time for a Boss Fight ==");
        bossMonster guardCat = new bossMonster("Guard Cat", 150, 19, 38);
        while (Player.playerLife>0 && guardCat.mHealth>0) {
            if (turn0 == 0 & Player.playerLife>0) {
                guardCat.mHealth = guardCat.mHealth - Player.playerAttack;
                System.out.println("You take a swing at the " + guardCat.mName + " and deal " + Player.playerAttack + " points of damage!");
                System.out.println("");
                turn0 = 1;
            } 
            else if (turn0==1 && guardCat.mHealth<60){
                System.out.println("After taking to much damage, the " +guardCat.mName+" uses a special attack!!!");
                Player.playerLife -= guardCat.specialAttack;
                turn0 = 0;
                System.out.println("After taking the attack, your health is " +Player.playerLife);
            }
            else if (turn0==1 && guardCat.mHealth>0){
            System.out.println("Failing to kill the " +guardCat.mName+ " it decides to bite back!");
            Player.playerLife = Player.playerLife - guardCat.mAttack;
            turn0 = 0;
            System.out.println("After taking the attack, your health is " +Player.playerLife);
            }
        }
        if (Player.playerLife <= 0){
            System.out.println("What a formitable foe...");
            System.out.println("Thank you for playing...");
            killed();
            }
            else if (guardCat.mHealth <= 0){
            System.out.println("The " +guardCat.mName+ " has fallen");
            desertEnding(Player);
        }
        return Player;
    }
    public static hero woodlumBoss(hero Player, int turn0){
        System.out.println("Health = " +Player.playerLife+" and attack = "+Player.playerAttack);
        System.out.println("After gearing up, Al takes you back to the mayor and begins to describe the plan to take down the Forces of Evil. \n'To the north of Woolum, high in the mountains, the Forces of Evil and their leader, King Tyrant, have a base set up.");
        System.out.println("'The plan is simple, tomorrow we have to send tribute to King Tyrant to ensure he doesn't kill us. But instead of sending the normal shipment of food, drink and coin, you will instead be put into of those barrels. So, when King Tyrant does his physical inspections,'");
        System.out.println("'you will jump and try to kill King Tyrant. And if you are successful, the entirety of Woodlum would be eternally grateful.'");
        System.out.println("And with the plan in motion, you wait till morning.\n\nMorning comes and you are loaded in to the wagon with the rest of the tribute meant for King Tyrant. The ride is smooth and everything is going according to plan and evenutally, after hours of waiting, King Tyrant begins to inspect the tribute");
        System.out.println("Just as he starts to inspect the goods in when jump out of the barrels and a fight King Tyrant follows!!!");

        System.out.println("== Time for a boss battle ==");
        bossMonster kingTyrant = new bossMonster("King Tyrant", 200, 35, 65);
                while (Player.playerLife>0 && kingTyrant.mHealth>0) {
            if (turn0 == 0 & Player.playerLife>0) {
                kingTyrant.mHealth = kingTyrant.mHealth - Player.playerAttack;
                System.out.println("You take a swing at the " + kingTyrant.mName + " and deal " + Player.playerAttack + " points of damage!");
                turn0 = 1;
            } 
            else if (turn0==1 && kingTyrant.mHealth<60){
                System.out.println("After taking to much damage, the " +kingTyrant.mName+" uses a special attack!!!");
                Player.playerLife -= kingTyrant.specialAttack;
                turn0 = 0;
                System.out.println("After taking the attack head on, your health is " +Player.playerLife);
            }
            else if (turn0==1 && kingTyrant.mHealth>0){
            System.out.println("Failing to kill the " +kingTyrant.mName+ " it decides to bite back!");
            Player.playerLife = Player.playerLife - kingTyrant.mAttack;
            turn0 = 0;
            System.out.println("After taking the attack, your health is " +Player.playerLife);
            }
        }
        if (Player.playerLife <= 0){
            System.out.println("What a formitable foe...");
            System.out.println("Thank you for playing...");
            killed();
            }
            else if (kingTyrant.mHealth <= 0){
            System.out.println("The " +kingTyrant.mName+ " has fallen");
            woodlumEnding(Player);
        }
        return Player;
    }
    public static hero desertEnding(hero Player){
        System.out.println("After a long hard fought battle againist the Guard Cat, you are finally able to rest for a bit before heading on your next big adventure");
        System.out.println("Thank you for playing, this was a lot of fun to make and I hope you had fun playing. Till next time dear user, Taren M, signing off...");
        System.out.println("Also, here are you end games starts incase you were wondering...");
        System.out.println("Your health ended with a value of " +Player.playerLife+ " and with an attack power of " +Player.playerAttack);
        return Player;
    }
    public static hero woodlumEnding(hero Player){
        System.out.println("With the defeat of the horrible King Tyrant, Woodlum is now free of todo as it pleases. Leaving you to decide where to explore next...");
        System.out.println("Thank you for playing, this was a lot of fun to make and I hope you had fun playing. Till next time dear user, Taren M, signing off...");
        System.out.println("Also, here are you end games starts incase you were wondering...");
        System.out.println("Your health ended with a value of " +Player.playerLife+ " and with an attack power of " +Player.playerAttack);
        return Player;
    }
}//end of class