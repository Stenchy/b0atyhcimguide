package com.boatyhcimguide.data;

import com.boatyhcimguide.model.Episode;
import com.boatyhcimguide.model.Bank;
import com.boatyhcimguide.model.Task;
import java.util.ArrayList;
import java.util.List;

public class GuideDataLoader
{
    public static List<Episode> loadGuideData()
    {
        List<Episode> episodes = new ArrayList<>();
        
        // Episode 1 - Banks 1 through 24
        Episode episode1 = new Episode("Episode 1", "Banks 1 through 24: Starting out");
        
        // Bank 1
        Bank bank1 = new Bank("Bank 1", "Starting out");
        bank1.addTask("All Settings -> Disable level-up", "setting");
        bank1.addTask("Talk to Father Aereck (3,1) [Restless Ghost]", "quest");
        bank1.addTask("Pickpocket a man/woman [Lumbridge Easy Diary]", "diary");
        bank1.addTask("Head North-West to Magic combat tutor & drop Air & Mind Runes and claim more", "general");
        bank1.addTask("Sell Bronze Dagger, Sword, Wooden Shield & Shortbow to General Store", "general");
        bank1.addTask("Buy a Spade Chisel & hammer", "item");
        bank1.addTask("Head East & Start X Marks the Spot on Veos (2,1)", "quest");
        bank1.addTask("Check playtime on Hans [Lumbridge Easy Diary]", "diary");
        bank1.addTask("Go upstairs and Talk to Duke Horacio (1,1) [Rune Mysteries]", "quest");
        bank1.addTask("Go upstairs again and Collect 4x logs on the top floor [Tree Gnome Village]", "item");
        bank1.addTask("Bank at Lumbridge castle top floor and deposit all", "general");
        bank1.addTask("Keep the Shrimps in your bank for later [Family Crest Quest]", "item");
        bank1.addTask("Move Coins into first bank slot & Runes to the top slots", "general");
        bank1.addTask("Click the lock to Always set Placeholders", "setting");
        bank1.addTask("Set Bank pin for Count Check randoms or delete the pin from Tutorial Island", "setting");
        episode1.addBank(bank1);
        
        // Bank 2
        Bank bank2 = new Bank("Bank 2");
        bank2.addTask("Withdraw: Coins, Air Runes, Mind Runes, Bread, Spade, Tinderbox, Air Talisman, Treasure Scroll", "general");
        bank2.addTask("Go down south staircase twice", "general");
        bank2.addTask("Collect the Empty Jug, Bowl & Knife in Lumbridge kitchen", "item");
        bank2.addTask("Fill the jug & bowl on the sink in the kitchen [Monk's Friend]", "quest");
        bank2.addTask("Complete 2nd Step of X Marks The Spot", "quest");
        bank2.addTask("Kill a giant rat with Wind Strike and collect the Bones + Raw Rat Meat [Druidic Ritual]", "combat");
        bank2.addTask("Head West towards Draynor hugging the fence to avoid the Jail Guards", "general");
        bank2.addTask("Talk to Father Urhney in the lumbridge swamp for Ghost Speak Amulet. (2,1) Wield this", "quest");
        bank2.addTask("Take Leather Gloves on the table inside his house & wield", "item");
        bank2.addTask("Head to the Wizards Tower", "general");
        bank2.addTask("Take Leather Boots off the table & wield", "item");
        bank2.addTask("Collect 3x Logs next to the stairs [Tree Gnome Village]", "item");
        bank2.addTask("Head to the basement & Talk to Sedridor to continue Rune Mysteries (1,2,1)", "quest");
        bank2.addTask("Kill a Chicken. Take Everything (Make sure you get a feather)", "combat");
        bank2.addTask("Collect 3x Logs [Tree Gnome Village]", "item");
        bank2.addTask("Return to Draynor & talk to Friendly Forester and obtain Forestry kit", "item");
        bank2.addTask("Bank at Draynor and Deposit all", "general");
        episode1.addBank(bank2);
        
        // Bank 3
        Bank bank3 = new Bank("Bank 3");
        bank3.addTask("Withdraw: Coins, Spade, Feather & Mysterious Orb", "general");
        bank3.addTask("Collect Cheese from Aggie [Witch's House]", "item");
        bank3.addTask("Complete 3rd Step of X Marks the Spot", "quest");
        bank3.addTask("Talk to Morgan and start Vampyre Slayer (1)", "quest");
        bank3.addTask("Go up the stairs and collect 4x Garlic from the cupboard", "item");
        bank3.addTask("Train Draynor Agility to 5 Agility [Lumbridge Easy Diary]", "skill");
        bank3.addTask("Bank at Draynor and deposit the Garlic & cheese", "general");
        bank3.addTask("Talk to Fortunato & buy 5 wines. Hop worlds and buy 10 in total", "item");
        bank3.addTask("Start A Porcine of Interest", "quest");
        bank3.addTask("Complete 4th Step of X Marks the Spot", "quest");
        bank3.addTask("Head West to Port Sarim and talk to Veos to complete X Marks The Spot", "quest");
        bank3.addTask("Destroy the lamp. You can collect this later as you can't bank it", "general");
        bank3.addTask("Travel to Port Piscarilius", "general");
        bank3.addTask("Talk to Veos (4,1) [Client of Kourend]", "quest");
        bank3.addTask("Take Minecart to Shayzien East", "general");
        bank3.addTask("Open Minimap & follow the path South-West to Shayzien", "general");
        bank3.addTask("Take the Beer", "item");
        bank3.addTask("Use your feather on the enchanted scroll in your inventory", "general");
        bank3.addTask("Talk to Jennifer (Shayzien) for Client of Kourend (3,2)", "quest");
        bank3.addTask("Take Tinderbox", "item");
        bank3.addTask("Take Wizard Hat & Orange Dye [Shadow of the Storm, Goblin Diplomacy]", "item");
        bank3.addTask("Buy Chefs Hat [Cooking Guild]", "item");
        bank3.addTask("Home teleport to Lumbridge", "general");
        bank3.addTask("Talk to Bob and buy a Steel Axe", "item");
        bank3.addTask("Talk to Restless Ghost (1)", "quest");
        bank3.addTask("Talk to Count Check and be teleported to Stronghold of Security (3,1)", "general");
        bank3.addTask("Complete 3 Floors of Stronghold of Security", "general");
        bank3.addTask("Once you have 10,000GP from Floor 3, leave via the ropes", "general");
        bank3.addTask("Collect 3x Beer inside the Longhall", "item");
        bank3.addTask("Collect a Cooked Meat [Mournings End Pt 2]", "item");
        bank3.addTask("Head east and Talk to Gertude (1) [Gertrudes Cat]", "quest");
        bank3.addTask("Collect a Doogle Leaf south of Gertrude", "item");
        bank3.addTask("Bank at Varrock West Bank and deposit all", "general");
        episode1.addBank(bank3);
        
        // Bank 4
        Bank bank4 = new Bank("Bank 4");
        bank4.addTask("Withdraw: Coins, Bones, Beer (3 Inventory Spaces)", "general");
        bank4.addTask("Use the bones on the Stray Dog whenever you find him", "general");
        bank4.addTask("Head East and buy an Air Staff from Zaff. Equip it.", "item");
        bank4.addTask("Head South & Talk to Aris and start Demon Slayer (1,2,3,4).", "quest");
        bank4.addTask("Head South & Trade Thessalia [Varrock Easy Diary]", "diary");
        bank4.addTask("Buy Pink Skirt, Brown Apron & Silk. Wear Brown Apron & Pink Skirt", "item");
        bank4.addTask("Head South to the Sword Shop and go up the ladder. Loot the lit candle.", "item");
        bank4.addTask("Head East and talk to Dr Harlow (2, talk again)[Vampyre Slayer]", "quest");
        bank4.addTask("Head North", "general");
        bank4.addTask("Talk to Romeo (3,1) [Romeo & Juliet]", "quest");
        bank4.addTask("Buy a Newspaper from Benny(1,1)", "item");
        bank4.addTask("Talk to Shilop to continue Gertrudes Cat (2,2)", "quest");
        bank4.addTask("Talk to Noah (1,3) [Children of the Sun]", "quest");
        bank4.addTask("Complete Children of the Sun", "quest");
        bank4.addTask("Talk to Sir Prysin (3,1,2,2,1,1) [Demon Slayer]", "quest");
        bank4.addTask("Head North and go up 2x Stairs and talk to Captain Rovin (3,1,2,2,3,1) [Demon Slayer]", "quest");
        bank4.addTask("Return down the stairs and talk to Reldo and start Shield of Arrav (1,1).", "quest");
        bank4.addTask("Search for book and talk to Reldo again (1)", "quest");
        bank4.addTask("Head East and up the stairs in the Kitchen.", "general");
        bank4.addTask("Collect both buckets and fill one up downstairs. Use Bucket of Water on drain outside then refill it.", "item");
        bank4.addTask("Take the Pie Dish [Knight's Sword]", "item");
        bank4.addTask("Head to King Roald and start Priest in Peril (1,1,3)", "quest");
        bank4.addTask("Talk to Marlo and start Daddy's Home (in a house the east of the castle) (2,3,3)", "quest");
        bank4.addTask("Pick up the Saw", "item");
        bank4.addTask("Enter Varrock Sewer and take the North-West path to collect the Demon Slayer Key", "item");
        bank4.addTask("Enter Varrock Museum and head downstairs and talk to Orlando Smith (1) and complete the Natural History Quiz for 9 slayer and hunter and 28 kudos.", "quest");
        bank4.addTask("Bank at Varrock East bank and Deposit all", "general");
        episode1.addBank(bank4);
        
        // Bank 5
        Bank bank5 = new Bank("Bank 5");
        bank5.addTask("Withdraw: Coins, Saw, Hammer, Knife, Bronze Axe, Research Package, Tinderbox (7 Inventory Slots)", "general");
        bank5.addTask("Talk to Aubury to continue Rune Mysteries (2)", "quest");
        bank5.addTask("Light both logs in the house right next to the rune shop.", "general");
        bank5.addTask("Destroy all the furniture in the house", "general");
        bank5.addTask("Talk to Old Man Yarlo to continue Daddy's Home (2)", "quest");
        bank5.addTask("Take 2x Logs & 2x ashes after cutscene", "item");
        bank5.addTask("Search crates for 3x Waxwood log", "item");
        bank5.addTask("Bank the ashes", "general");
        bank5.addTask("Head North-East to the Lumberyard", "general");
        bank5.addTask("Cut the Dying tree [Varrock Easy Diary]", "diary");
        bank5.addTask("Collect the Logs & fletch 2,100 Arrowshafts (hop between 2 worlds)", "skill");
        bank5.addTask("Collect 11 Logs & make 10 into Planks. Make the 3 Waxwood Planks.", "item");
        bank5.addTask("Buy 5x Bolts of Cloth & 100 Steel Nails", "item");
        bank5.addTask("Return to Old Man Yarlo & continue Daddy's Home", "quest");
        bank5.addTask("Light 1 log & take the 1x log", "general");
        bank5.addTask("Collect Ashes", "item");
        bank5.addTask("Trade Aubury and buy 1x Fire/Air/Earth Pack, 2x Water Pack, 3x Mind Pack", "item");
        bank5.addTask("Complete Daddy's home at Marlo (1)", "quest");
        bank5.addTask("Open the crate", "general");
        bank5.addTask("Bank at Varrock East bank", "general");
        episode1.addBank(bank5);
        
        // Bank 6
        Bank bank6 = new Bank("Bank 6");
        bank6.addTask("Withdraw: Leather Gloves (to pick nettles)", "general");
        bank6.addTask("Travel east to Regulus Cento & travel to Varlamore", "general");
        bank6.addTask("Open the Minimap and Head South out of the City", "general");
        bank6.addTask("Take the 3x Logs, Rope, Pestle & Mortar & Vial of Water", "item");
        bank6.addTask("Pick 2 Nettles [Ghost's Ahoy][Skippy & The Mogres]", "item");
        bank6.addTask("Collect 1 Sweetcorn [Recipe for Disaster]", "item");
        bank6.addTask("Head West to the Hunter's Guild", "general");
        bank6.addTask("Collect the needle", "item");
        bank6.addTask("Collect a Bucket of Water by the bank chest", "item");
        bank6.addTask("Deposit all in the bank chest", "general");
        bank6.addTask("Enter Guildmaster Apatura's building and go up both ladders", "general");
        bank6.addTask("Loot 28 Eclipse Reds (hop worlds)", "item");
        bank6.addTask("Deposit all.", "general");
        episode1.addBank(bank6);
        
        // Bank 7
        Bank bank7 = new Bank("Bank 7");
        bank7.addTask("Withdraw: Coins.", "general");
        bank7.addTask("Collect a Bucket of Water by the bank chest", "item");
        bank7.addTask("Head South-West to Sunset Coast. Be careful of the aggressive NPC's along the way", "general");
        bank7.addTask("Loot Fly Fishing Rod, Lobster Pot, 3x Iron Bar (hop worlds), Big Fishing Net & Feather", "item");
        bank7.addTask("Travel with Antonia to Aldarin", "general");
        bank7.addTask("Take Pot of Flour", "item");
        bank7.addTask("Buy 6 Onions [Yellow Dyes]", "item");
        bank7.addTask("Pick a Cabbage [Black Knight's Fortress]", "item");
        bank7.addTask("Bank South and Deposit all", "general");
        episode1.addBank(bank7);
        
        // Bank 8
        Bank bank8 = new Bank("Bank 8");
        bank8.addTask("Withdraw: 28x Red Eclipse", "general");
        bank8.addTask("Head West and trade Antonius and sell all 28 at once.", "general");
        bank8.addTask("Head East after selling Eclipse reds and buy 3 Sunbeam ales from the Bartender in the pub", "item");
        bank8.addTask("Head north-east to the Gem Store & buy 9x Uncut Sapphire, 10x Uncut Emerald, and as many Uncut Rubies as possible", "item");
        bank8.addTask("Head South to Mistrock & deposit all there", "general");
        bank8.addTask("Buy Steel Pickaxe, 150 Wines, 20 mindbombs & 20 Stews", "item");
        bank8.addTask("Bank at Mistrock and deposit all.", "general");
        episode1.addBank(bank8);
        
        // Bank 9
        Bank bank9 = new Bank("Bank 9");
        bank9.addTask("Withdraw: Coins, Research Notes, Bronze Pickaxe (3 inventory Slots)", "general");
        bank9.addTask("Home Teleport to Lumbridge", "general");
        bank9.addTask("Head to the Wizards Tower", "general");
        bank9.addTask("Take 3x Logs", "item");
        bank9.addTask("Search the altar to collect the Ghost's skull. Run from the level 13 skeleton.", "item");
        bank9.addTask("Complete Rune Mysteries", "quest");
        bank9.addTask("Teleport to Rune Essence Mine [Lumbridge Easy Diary]", "diary");
        bank9.addTask("Take 3x Logs", "item");
        bank9.addTask("Head North to Draynor and Deposit all", "general");
        episode1.addBank(bank9);
        
        // Bank 10
        Bank bank10 = new Bank("Bank 10");
        bank10.addTask("Withdraw: Coins, Mind Runes, Small Fishing Net, Onion, Pickaxe, 454 Arrowshafts, 2x Wines (8 Inventory Slots)", "general");
        bank10.addTask("Buy Chronicle & 10 Teleport cards from Diango", "item");
        bank10.addTask("Use Pages on Chronicle and wield", "item");
        bank10.addTask("Head West and talk to Redbeard Frank to start Pirate's Treasure (1,1)", "quest");
        bank10.addTask("Head South-West and buy a Harpoon, 50 Bait & 10 Feather packs. Take Apron from the wall & wear.", "item");
        bank10.addTask("Make 454 Headless Arrows", "skill");
        bank10.addTask("Take Ship to Karamja (Seamen dressed in blue)", "general");
        bank10.addTask("Talk to Luthas and ask for employment (1)", "quest");
        bank10.addTask("Fish Raw Shrimps [Karamja Easy Diary] Drop Shrimps", "diary");
        bank10.addTask("Pick 10 bananas", "item");
        bank10.addTask("Buy Karamja Rum", "item");
        bank10.addTask("Fill Crate with bananas and use Karamja rum on the crate", "quest");
        bank10.addTask("Make sure to speak to Luthas again before heading to the boat", "quest");
        bank10.addTask("Take boat back to Port Sarim [Karamja Easy Diary]", "diary");
        bank10.addTask("Trade Wydin and buy Raw Chicken, 2x Raw Beef, 3x Flour & 2x redberries", "item");
        bank10.addTask("Continue Pirate's Treasure by talking to Wydin to get employed, and collect the rum from the crate.", "quest");
        bank10.addTask("Buy 8x Raw Sardines", "item");
        bank10.addTask("Use the Deposit box by Entrana and deposit everything except: Mind Runes, Coins, 1x Raw Beef, Karamja Rum, Onion, Pickaxe & 2x wines", "general");
        bank10.addTask("Return to Redbeard Frank", "quest");
        bank10.addTask("Head West to Betty and buy 2x Eye of Newt & 200 mind runes", "item");
        bank10.addTask("Head South-West and complete Witches Potion (Beef twice on range to burn)", "quest");
        bank10.addTask("Take 2x Logs when getting the rat tail", "item");
        bank10.addTask("Buy moulds: Ring, Amulet, 2x Necklace, Bracelet, Sickle, Tiara, 3x Needle & 50 Thread", "item");
        bank10.addTask("Buy 3x Buckets & Shears", "item");
        bank10.addTask("Head North-West and collect a Snape Grass", "item");
        bank10.addTask("Milk the cow 3x by Crafting guild", "item");
        bank10.addTask("Kill a cow & take everything", "combat");
        bank10.addTask("Shear a sheep by the Makeover Mage", "item");
        bank10.addTask("Take Falador Crumbling wall Shortcut [Falador Easy Diary]", "diary");
        bank10.addTask("Bank at Falador West Bank and deposit all", "general");
        episode1.addBank(bank10);
        
        // Bank 11
        Bank bank11 = new Bank("Bank 11");
        bank11.addTask("Withdraw: Coins, Mind Runes, Raw Rat/Chicken/Beef, 10x Wines, Empty Bucket, Chest Key, Cheese (18 Inventory Slots)", "general");
        bank11.addTask("Get a haircut North [Falador Easy Diary]", "diary");
        bank11.addTask("Fill Bucket on Pump [Falador Easy Diary]", "diary");
        bank11.addTask("Head South and talk to the Squire and start Knight's Sword (1,2,1,1)", "quest");
        bank11.addTask("Get a Mahogany Home Beginner Contract from Amy", "general");
        bank11.addTask("Kill a duck in Falador Park [Falador Easy Diary]", "diary");
        bank11.addTask("Buy 6x Woad Leaves from Wyson the Gardener (1,4)", "item");
        bank11.addTask("Head North of Falador and kill a Black Bear (safespot on trees as it is a 2x2). Collect the Raw Bear Meat, Bones & fur.", "combat");
        bank11.addTask("Head to Taverly and talk to the boy to start Witches House (1,1)", "quest");
        bank11.addTask("Head North and talk to Kaqemeex to start Druidic Ritual (2,1)", "quest");
        episode1.addBank(bank11);
        
        // Bank 12
        Bank bank12 = new Bank("Bank 12");
        bank12.addTask("Complete Witches House quest", "quest");
        bank12.addTask("Keep the Door Key [Mournings End Pt 2]", "item");
        bank12.addTask("Head South and buy 1x Vial of Water Pack", "item");
        bank12.addTask("Complete Druidic Ritual", "quest");
        bank12.addTask("Chronicle to Varrock", "general");
        bank12.addTask("Go upstairs in Blue Moon inn and continue Pirates Treasure", "quest");
        bank12.addTask("Talk to Baraek (3,1) [Shield of Arrav]", "quest");
        bank12.addTask("Talk to Reldo (2) [Knights Sword]", "quest");
        bank12.addTask("Bank at East Bank", "general");
        episode1.addBank(bank12);
        
        // Bank 13
        Bank bank13 = new Bank("Bank 13");
        bank13.addTask("Withdraw: Mind Runes, Coins, Raw Sardine, Doogle Leaves, Bucket of Milk, Snape Grass, Rope (7 Inventory Slots)", "general");
        bank13.addTask("Head North East & continue Gertrudes Cat", "quest");
        bank13.addTask("Chronicle and complete Gertrudes Cat", "quest");
        bank13.addTask("Raise Kittens as much as you want. They will be worth 200 Death Runes later", "general");
        bank13.addTask("Buy 2x Bronze Med Helm in Barbarian Village [Black Knights Fortress][Mournings End Pt 2][Kings Ransom]", "item");
        bank13.addTask("Head to Edgeville", "general");
        bank13.addTask("Talk to Zamorak Mage in Wilderness [Enter the Abyss]", "quest");
        bank13.addTask("Take the lever from Edgeville to Ardougne, then back to the Wilderness, and return to Ardougne for the Wilderness & Ardougne Diary.", "diary");
        bank13.addTask("Head to the Grand Tree", "general");
        bank13.addTask("Complete Gnome Agility Course [Western Province Easy Diary]", "diary");
        bank13.addTask("Buy Dwellberries, 2x Bucket of Milk, 2x Chocolate Dust [Plague City]", "item");
        bank13.addTask("Return to Ardougne & complete Plague City", "quest");
        bank13.addTask("Read the Ardougne Teleport Scroll in your inventory", "general");
        bank13.addTask("Start Biohazard until you get the samples", "quest");
        bank13.addTask("Take 2 Rotten Apples [Mournings End Pt 1]", "item");
        bank13.addTask("Take 6 Pigeon Cages [One Small Favour]", "item");
        bank13.addTask("Fill your inventory with Balls of wool when passing the general store", "item");
        bank13.addTask("Check Probita for Pets [Ardougne Easy Diary]", "diary");
        bank13.addTask("Bank at Ardougne South Bank", "general");
        episode1.addBank(bank13);
        
        // Bank 14
        Bank bank14 = new Bank("Bank 14");
        bank14.addTask("Withdraw: Coins, Pie Dish, Pickaxe, 2x Iron Bars, 5x House Teleport Tablet, 1x Falador Teleport Tablet, 15 Wines, Bucket of Water, Biohazard Items (27 Inventory Slots)", "general");
        bank14.addTask("Take the boat to Rimmington", "general");
        bank14.addTask("Talk to the Chemist continue Biohazard (2)", "quest");
        bank14.addTask("Give Chancy the Honey, Da Vinci Ethenea & Hops Sulhpuric Broline", "quest");
        bank14.addTask("Head to Port Sarim", "general");
        bank14.addTask("Buy Flour and Redberries from the Port Sarim food shop and make an Uncooked redberry pie", "item");
        bank14.addTask("Cook the pie North (If you burn this, just repeat the steps until you succeed)", "skill");
        bank14.addTask("WALK South to Thurgo and continue Knights Sword (2,1)", "quest");
        bank14.addTask("Head into Asgarnia dungeon", "general");
        bank14.addTask("Mine 2x Blurite Ore (Make sure to safe spot the Ice Warriors first)", "item");
        bank14.addTask("Teleport to Falador with Teletab", "general");
        bank14.addTask("Continue Knights Sword", "quest");
        bank14.addTask("Use House teleport to return to Thurgo", "general");
        bank14.addTask("Walk back to Falador after you get the sword.", "general");
        bank14.addTask("Complete Knights Sword", "quest");
        bank14.addTask("Home teleport to Lumbridge", "general");
        bank14.addTask("Head to Al Kharid", "general");
        bank14.addTask("Start Prince Ali Rescue talking to Chancellor Hassan (1)", "quest");
        bank14.addTask("Take Jug of Water", "item");
        bank14.addTask("Talk to Osman", "quest");
        bank14.addTask("Head to Shantay Pass", "general");
        bank14.addTask("Deposit all", "general");
        episode1.addBank(bank14);
        
        // Bank 15
        Bank bank15 = new Bank("Bank 15");
        bank15.addTask("Withdraw: Coins, Mind Runes, 50 Feathers, Hammer, Knife (5 Inventory Slots)", "general");
        bank15.addTask("Buy Desert Robes & wear them", "item");
        bank15.addTask("Buy 10x Bronze Bars & 10x Ropes", "item");
        bank15.addTask("Bank 7 Bronze Bars [keep 3 for Tourist Trap] & 10 Ropes", "general");
        bank15.addTask("Buy 3x Buckets of Water & deposit", "item");
        bank15.addTask("Withdraw 12 Wines", "general");
        bank15.addTask("Buy 1x Waterskin (4)", "item");
        bank15.addTask("Start Tourist Trap", "quest");
        bank15.addTask("You need to safespot the Mercenary Captain on his soldiers", "combat");
        bank15.addTask("Take his bones [Demon Slayer]", "item");
        bank15.addTask("Complete Tourist Trap", "quest");
        bank15.addTask("Use Rewards on Agility", "skill");
        bank15.addTask("Buy atleast 1x Bronze Bars [Mournings End Pt 2]", "item");
        bank15.addTask("Bank at Shantay pass and deposit all", "general");
        episode1.addBank(bank15);
        
        // Bank 16
        Bank bank16 = new Bank("Bank 16");
        bank16.addTask("Withdraw: Coins", "general");
        bank16.addTask("Minigame teleport to Last Man Standing/Clan Wars. Recharge Run Energy in the Free to Play portal", "general");
        bank16.addTask("Return to Minigame teleport location and take the portal east to Castle Wars", "general");
        bank16.addTask("Head East to Yanille taking the south route to avoid Oggers", "general");
        bank16.addTask("Buy a Greenmans Ale from the Bartender in Dragon Inn [Recipe for Disaster]", "item");
        bank16.addTask("Trade Aleck [Ardougne Easy Diary] and buy Butterfly Net, 10x Buttefly Jar, 3x Bird Snare, 1x Teasing Stick, 8x Box Traps", "item");
        bank16.addTask("Take Jug of Water [Monk's Friend]", "item");
        bank16.addTask("Buy 2x Rotten Tomato [Recipe for Disaster][Mournings End pt 2]", "item");
        bank16.addTask("Bank at Yanille and Deposit all", "general");
        episode1.addBank(bank16);
        
        // Bank 17
        Bank bank17 = new Bank("Bank 17");
        bank17.addTask("Withdraw: Coins, Pickaxe (2 Inventory Spots)", "general");
        bank17.addTask("Head to Port Khazard", "general");
        bank17.addTask("Mine 10x Clay on the way", "item");
        bank17.addTask("Buy 5x Flour, 2x Swamp Paste", "item");
        bank17.addTask("Collect 2 Planks", "item");
        bank17.addTask("Deposit all at Bank Chest", "general");
        episode1.addBank(bank17);
        
        // Bank 18
        Bank bank18 = new Bank("Bank 18");
        bank18.addTask("Withdraw: Coins (1 Inventory Spot)", "general");
        bank18.addTask("Buy 100 Soda ash + Sand, 1x Glassblowing pipe, 20 Pineapples", "item");
        bank18.addTask("Deposit Inventory", "general");
        episode1.addBank(bank18);
        
        // Bank 19
        Bank bank19 = new Bank("Bank 19");
        bank19.addTask("Withdraw: Mind Runes, Coins, 1x Logs, Jug of Water, 5x Wines, (9 Inventory spots)", "general");
        bank19.addTask("Collect 2 planks", "item");
        bank19.addTask("Complete Fight Arena", "quest");
        bank19.addTask("Complete Monks Friend", "quest");
        bank19.addTask("Collect Rat Poison beneath Clock Tower [Rat Catchers]", "item");
        bank19.addTask("Activate Thick Skin prayer & Head North through the Ardy Zoo", "general");
        bank19.addTask("Head North to the church then start Sheep Herder (1,1) Wear Plague outfit", "quest");
        bank19.addTask("Pray at Altar [Ardougne Easy Diary]", "diary");
        bank19.addTask("Buy Full Inventory of Balls of wool from the general store", "item");
        bank19.addTask("Bank at Ardougne North bank. Deposit all.", "general");
        episode1.addBank(bank19);
        
        // Bank 20
        Bank bank20 = new Bank("Bank 20");
        bank20.addTask("Withdraw: 4x Wines, Poisoned Sheep feed (5 Inventory Slots)", "general");
        bank20.addTask("Continue Sheep Herder until all 4 Sheep bones are burnt", "quest");
        bank20.addTask("Drop Poisoned Sheep feed, Plague robes & cattleprod once done.", "general");
        bank20.addTask("Head North hugging the Fishing Guild to avoid Moss Giants", "general");
        bank20.addTask("Start Dwarf Cannon up to needing to go to Falador", "quest");
        bank20.addTask("Head North to Barbarian Assault", "general");
        bank20.addTask("Deposit all", "general");
        bank20.addTask("Talk to Captain Cain & unlock Barbarian Assault teleport (Skip tutorial)", "general");
        bank20.addTask("Start the Barcrawl by talking to the Barbarian guard (1,2)", "quest");
        bank20.addTask("Loot & Bank 139 Planks (1x 27 Inventory & 4x 28)", "item");
        episode1.addBank(bank20);
        
        // Bank 21
        Bank bank21 = new Bank("Bank 21");
        bank21.addTask("Withdraw: Mind Runes, Air Staff, Leather Gloves+Boots, Coins, 6x Logs, Rope, Barcrawl Card, 10x Wines (23 Inventory Spots)", "general");
        bank21.addTask("Wield Air Staff, Gloves & Boots", "item");
        bank21.addTask("Head south and start the Waterfall Quest by talking to Almera", "quest");
        bank21.addTask("Continue until you receive the Book on Baxtorian", "quest");
        bank21.addTask("Head South to East Ardougne", "general");
        bank21.addTask("Head into the pub for the Barcrawl (Bartender (Flying Horse Inn))", "quest");
        bank21.addTask("Start Temple of Ikov by talking to Lucien (2,1)", "quest");
        bank21.addTask("Start Hazeel Cult [Side with Hazeel]", "quest");
        bank21.addTask("Collect 2x Purple Dye when passing [Goblin RFD][Song of the Elves]", "item");
        bank21.addTask("Complete Hazeel Cult", "quest");
        bank21.addTask("Head to Tree Gnome Village", "general");
        bank21.addTask("Collect Glarials Pebble [Waterfall Quest]", "item");
        bank21.addTask("Complete Tree Gnome Village", "quest");
        bank21.addTask("Take the bones [Demon Slayer]", "item");
        bank21.addTask("Take Spirit Tree to Gnome Stronghold (2) [Western Province Medium Diary]", "diary");
        bank21.addTask("Talk to King Narnode (1,1) [The Grand Tree]", "quest");
        bank21.addTask("Bank up the ladder", "general");
        episode1.addBank(bank21);
        
        // Bank 22
        Bank bank22 = new Bank("Bank 22");
        bank22.addTask("Withdraw: Barcrawl Card, Coins, Knife (3 Inventory Spots)", "general");
        bank22.addTask("Trade Hudo North", "general");
        bank22.addTask("Buy 1x Gnome Spice [Recipe for Disaster Goblin]", "item");
        bank22.addTask("Trade Gnome Waiter", "general");
        bank22.addTask("Buy Toad crunchies (Premade t'd crunch) [Mournings End Pt 1]", "item");
        bank22.addTask("Head East", "general");
        bank22.addTask("Talk to Blurberry and continue the Barcrawl", "quest");
        bank22.addTask("Trade Heckel Funch East of Blurberry", "general");
        bank22.addTask("Buy 10x Pineapple, 2x orange, 3x Lemon, 1 Cocktail Shaker, Cocktail Glass", "item");
        bank22.addTask("Cut the orange and lemon into slices [Recipe for Disaster]", "item");
        bank22.addTask("Make a Fruit Blast by clicking cocktail shaker [Recipe for Disaster]", "item");
        bank22.addTask("Buy 5 Buckets of Milk & 3 Vodka from Heckel Funch", "item");
        bank22.addTask("Bank west and deposit all", "general");
        episode1.addBank(bank22);
        
        // Bank 23
        Bank bank23 = new Bank("Bank 23");
        bank23.addTask("Withdraw: House Teleport, Coins, Mind Runes, Rope, Bark sample, Barcrawl Card, Translation book, 10 Wine (17 Inventory Spaces)", "general");
        bank23.addTask("Minigame teleport to Castle Wars", "general");
        bank23.addTask("Head East to Yanille", "general");
        bank23.addTask("Do the Barcrawl by talking to the Bartender in Dragon Inn Barcrawl step (4)", "quest");
        bank23.addTask("Talk to Hazelmere to continue Grand Tree", "quest");
        bank23.addTask("Right click your house tab and teleport to Outside House", "general");
        bank23.addTask("Head west and take the boat to Brimhaven", "general");
        bank23.addTask("Head to the Bar and complete the Bartender (Dead Man's Chest) Barcrawl (4)", "quest");
        bank23.addTask("Talk to Kangai Mau(2,1) in the Brimhaven food store [Tribal Totem]", "quest");
        bank23.addTask("Return to Ardougne via Captain Barnaby [Karamja Easy Diary]", "diary");
        bank23.addTask("Continue Tribal Totem up until and including talking to the GPDT employee", "quest");
        bank23.addTask("Bank at Ardougne South Bank", "general");
        episode1.addBank(bank23);
        
        // Bank 24
        Bank bank24 = new Bank("Bank 24");
        bank24.addTask("Withdraw: Coins, Silk", "general");
        bank24.addTask("Sell Silk to the Silk merchant for 60 coins (3,2) [Ardougne Easy Diary]", "diary");
        bank24.addTask("Steal cakes until 6,099 Thieving Experience (Keep 20 Bread)", "skill");
        bank24.addTask("Teleport to Essence Mine via right click Wizard Cromperty [Ardougne Easy Diary]", "diary");
        bank24.addTask("Talk to Wizard Cromperty (2,2,1) [Tribal Totem]", "quest");
        bank24.addTask("Continue Tribal Totem", "quest");
        bank24.addTask("Bank all Bread at South Bank", "general");
        bank24.addTask("Complete Tribal Totem", "quest");
        bank24.addTask("Keep 1 Swordfish [Family Crest Quest]", "item");
        bank24.addTask("Buy 15 Pineapples from Charter Ships", "item");
        bank24.addTask("Take Boat to Ardougne & bank at the South Bank", "general");
        bank24.addTask("Withdraw: 13x Soda Ash & 13x Bucket of sand", "general");
        bank24.addTask("Complete Sheep Herder", "quest");
        bank24.addTask("Make 13 Molten Glass on Furnace West of Chapel [Observatory Quest]", "item");
        bank24.addTask("Bank at Ardougne North Bank. Deposit everything", "general");
        bank24.addTask("Withdraw: 10x Wines, Air Staff, Mind/6xAir/6xEarth/All Water Runes, Glarials Pebble, Rope (17 Inventory Slots)", "general");
        bank24.addTask("Continue Waterfall Quest by obtaining Glarials Amulet and Urn from the Tomb", "quest");
        bank24.addTask("Continue Waterfall Quest", "quest");
        bank24.addTask("Kill a Fire Giant inside Baxtorian Falls (use water spells)", "combat");
        bank24.addTask("Complete Waterfall Quest", "quest");
        bank24.addTask("Minigame Teleport to Soul Wars", "general");
        bank24.addTask("Leave portal to Edgeville", "general");
        episode1.addBank(bank24);
        
        episodes.add(episode1);
        
        // Episode 2 - Banks 25 through 75
        Episode episode2 = new Episode("Episode 2", "Banks 25 through 75");
        
        // Bank 25
        Bank bank25 = new Bank("Bank 25");
        bank25.addTask("Withdraw: Coins, Mind Runes, Air Staff, Water Runes, Ghostspeak Amulet, Chronicle, Leather Gloves+Boots, Wizard Hat, Pink Skirt, 5x Wines (15 Inventory Slots)", "general");
        bank25.addTask("Head East and take Grand Exchange Shortcut", "general");
        bank25.addTask("Take Spirit Tree to Gnome Stronghold (2) [Varrock Medium Diary]", "diary");
        bank25.addTask("Continue Grand Tree", "quest");
        bank25.addTask("During Grand Tree, Kill Foreman and take bones [Demon Slayer]", "combat");
        bank25.addTask("Buy 15 Pineapples at the Shipyard", "item");
        bank25.addTask("Charter to Brimhaven [Karamja Medium Diary]", "diary");
        bank25.addTask("Return to Ardougne & deposit the Pineapples & bones in the South Bank", "general");
        bank25.addTask("Head West", "general");
        bank25.addTask("Buy 8x Papyrus from General Store", "item");
        bank25.addTask("Take Spirit Tree from Khazard Battlefield to Gnome Stronghold (2)", "general");
        bank25.addTask("Continue The Grand Tree", "quest");
        bank25.addTask("When you go talk to Anita, take 2 Swamp toads [Tai Bwo Wannai Trio]", "item");
        bank25.addTask("Drop Glough's Key after getting the Invasion Plans", "general");
        bank25.addTask("Complete Grand Tree", "quest");
        bank25.addTask("Bank and deposit inventory", "general");
        episode2.addBank(bank25);
        
        // Continue with more banks for Episode 2...
        // Adding a few more key banks to demonstrate the structure
        
        // Bank 30
        Bank bank30 = new Bank("Bank 30");
        bank30.addTask("Withdraw: Coins, Chronicle, Barcrawl Card, all Wines", "general");
        bank30.addTask("Leave the Tzhaar cave", "general");
        bank30.addTask("Quickly climb the Rope", "general");
        bank30.addTask("Complete the Barcrawl at Musa Point", "quest");
        bank30.addTask("Head West to Brimhaven Agility Arena", "general");
        bank30.addTask("Pay to enter the Agility Arena", "general");
        bank30.addTask("Cross the rope swing and Pillars South", "general");
        bank30.addTask("Jump over the Floor Spikes indefinitely. Tag close by Pillars that are within 3 1-39 Obstacles", "skill");
        bank30.addTask("Stay until level 60", "skill");
        bank30.addTask("Buy 2x Toadflax from the agility arena shop [Tai Bwo Wannai Trio]", "item");
        bank30.addTask("Charter to Catherby", "general");
        bank30.addTask("Trade Candle maker & buy candle [Kandarin Easy Diary]", "item");
        bank30.addTask("Buy a pack of empty buckets from Arhein", "item");
        bank30.addTask("Bank all At Catherby bank", "general");
        episode2.addBank(bank30);
        
        episodes.add(episode2);
        
        // Episode 3 - Banks 76 through 104B
        Episode episode3 = new Episode("Episode 3", "Banks 76 through 104B");
        
        // Bank 75
        Bank bank75 = new Bank("Bank 75");
        bank75.addTask("Withdraw: Soft Clay, Bear Fur, Coins, Teleport Runes, Empty Sack, Death Runes, 5x Wines (14 Inventory Slots)", "general");
        bank75.addTask("Head South of the Farming Guild", "general");
        bank75.addTask("Start Getting Ahead", "quest");
        bank75.addTask("During the quest, safespot the Headless Beast", "combat");
        bank75.addTask("During the quest, collect a cowhide in the Headless Beast's cave", "item");
        bank75.addTask("During the quest, take 2x Yellow dye & 3x Red Dye", "item");
        bank75.addTask("Complete Getting Ahead", "quest");
        bank75.addTask("Fill sack with straw [Enlightened Journey]", "item");
        bank75.addTask("Talk to Mary (Getting Ahead) after the quest to tan the Hide into Soft Leather", "item");
        episode3.addBank(bank75);
        
        episodes.add(episode3);
        
        // Episode 4 - Banks 105 through 150
        Episode episode4 = new Episode("Episode 4", "Banks 105 through 150");
        
        // Bank 105A
        Bank bank105A = new Bank("Bank 105A");
        bank105A.addTask("Withdraw: Teleport Runes, Dramen Staff, Ardougne Cloak, Combat Runes, Coins, Kitten or Cat, Tinderbox, Willow Log, Bag of Salt, Bucket of Sap, 2x Tarromin Potion (unf), Axe (16 Inventory Slots) + Food", "general");
        bank105A.addTask("Ardy Cloak -> DLQ", "general");
        bank105A.addTask("Continue & Complete Icthlarin's Little Helper", "quest");
        bank105A.addTask("Ardy Cloak -> BIP", "general");
        bank105A.addTask("Complete Shades of Morton", "quest");
        bank105A.addTask("Bank anywhere", "general");
        episode4.addBank(bank105A);
        
        episodes.add(episode4);
        
        // Episode 5 - Banks 151 through 175
        Episode episode5 = new Episode("Episode 5", "Banks 151 through 175");
        
        // Bank 151
        Bank bank151 = new Bank("Bank 151");
        bank151.addTask("Withdraw: Ardy Cloak, Rune Sword, Teleport Runes, Dramen Staff, Maple Log, Bucket of Sap, Mud Runes, Oak Logs, Hammer, Saw, Pestle & Mortar, Bowstring, Axe, Knife (18 Inventory Slots)", "general");
        bank151.addTask("Teleport to Grand Exchange via spellbook > Spirit tree (2)", "general");
        bank151.addTask("Cut Oak Tree & fletch Oak Shortbow. String it [Western Province Easy Diary]", "diary");
        bank151.addTask("Start Eyes of Glouphrie", "quest");
        bank151.addTask("Kill a terrorbird in the enclosure to the west [Western Province Easy Diary]", "diary");
        bank151.addTask("Ardy Cloak -> CLS Fairy Ring to get to Hazelmere", "general");
        bank151.addTask("Collect a Swamp Toad [Western Province Easy Diary]", "item");
        bank151.addTask("Score a goal during Gnome Ball [Western Province Easy Diary]", "diary");
        bank151.addTask("Complete Eyes of Glouphrie", "quest");
        bank151.addTask("Turn the Crystal Seed into a Saw [Western Province Medium Diary]", "item");
        bank151.addTask("Teleport to Essence mine via Brimstail [Western Province Easy Diary]", "diary");
        episode5.addBank(bank151);
        
        episodes.add(episode5);
        
        // Episode 6 - Bank 176 through Combat Achievements
        Episode episode6 = new Episode("Episode 6", "Bank 176 through Combat Achievements");
        
        // Bank 176
        Bank bank176 = new Bank("Bank 176");
        bank176.addTask("Withdraw: Teleport Runes, Axe, Kourend Blessing 1, 50+ Earth Runes, Earth Talisman, 10+ Pure Essence, Bucket of Water, Eye Amulet, Darklight", "general");
        bank176.addTask("Blessing -> Minecart (North-East) -> Farming Guild (2)", "general");
        bank176.addTask("Head North & cut a Mahogany Log [Kourend Medium Diary]", "diary");
        bank176.addTask("Teleport to Kourend Castle", "general");
        bank176.addTask("Talk to Elise & complete Kourend Medium Diary", "diary");
        bank176.addTask("Lamp on Herblore", "skill");
        bank176.addTask("Enter the Catacombs", "general");
        bank176.addTask("Kill a greater demon with Darklight (2 CA points)", "combat");
        bank176.addTask("Kill a hellhound (1 Point)", "combat");
        bank176.addTask("Take shortcut to Giants den and kill each of the 3 giants (Fire, Hill, Moss). (1 Point)", "combat");
        bank176.addTask("Complete Temple of the Eye", "quest");
        bank176.addTask("Complete 1-2 Guardians of the Rift minigame until 35 RuneCrafting", "skill");
        bank176.addTask("Continue & Complete Wanted!", "quest");
        episode6.addBank(bank176);
        
        episodes.add(episode6);
        
        // Episode 7 - Further Combat Training/Questing through Barrows
        Episode episode7 = new Episode("Episode 7", "Further Combat Training/Questing through Barrows");
        
        // Bank 177
        Bank bank177 = new Bank("Bank 177");
        bank177.addTask("Complete Kings Ransom", "quest");
        bank177.addTask("Complete What Lies Below", "quest");
        bank177.addTask("Start Defender of Varrock until you unlock Armoured Zombies", "quest");
        bank177.addTask("Train Slayer to 48 with an ancient staff as your weapon on Attack Mode", "skill");
        bank177.addTask("Kill Cave Horrors until Black Mask drop", "combat");
        bank177.addTask("Train Strength to 70 after 680,000 Defence Experience", "skill");
        bank177.addTask("Complete barrows until you have Tank helm, Plate, Legs", "combat");
        episode7.addBank(bank177);
        
        episodes.add(episode7);
        
        // Episode 8 - Herblore through Perilous Moons
        Episode episode8 = new Episode("Episode 8", "Herblore through Perilous Moons");
        
        // Bank 178
        Bank bank178 = new Bank("Bank 178");
        bank178.addTask("Complete Song of the Elves", "quest");
        bank178.addTask("Make 10+ Phoenix Necklaces", "item");
        bank178.addTask("Camp Perilous Moons until Eclipse & Blood", "combat");
        bank178.addTask("Zombie Axe Eclipse on Slash (Step under every hit)", "combat");
        bank178.addTask("Zombie Axe Blue Moon on Crush (Step under every hit)", "combat");
        bank178.addTask("Zombie Axe Blood Moon on Slash (Use DDS specials)", "combat");
        bank178.addTask("WHEN 60 PRAYER BANKED GET CHIVALRY WITH VARLAMORE PRAYER METHOD", "skill");
        bank178.addTask("IF 70 PRAYER BANKED GET PIETY WITH VARLAMORE PRAYER METHOD", "skill");
        episode8.addBank(bank178);
        
        episodes.add(episode8);
        
        // Episode 9 - Bank 177 through TBD
        Episode episode9 = new Episode("Episode 9", "Bank 177 through TBD");
        
        // Bank 179
        Bank bank179 = new Bank("Bank 179");
        bank179.addTask("Complete Kingdom Divided", "quest");
        bank179.addTask("Head to Priffdinas", "general");
        bank179.addTask("Head East & Mine an Adamantite Ore [Western Province Hard Diary]", "diary");
        bank179.addTask("Head north and catch around 5,000 Red Chinchompas", "skill");
        bank179.addTask("Catch 3x Sunlight Antelopes (Keep the fur)", "item");
        bank179.addTask("Talk to Pellem and make Mixed Hide Top, Bottom & Boots", "item");
        bank179.addTask("Buy 27 Butterfly Jars from Imia North-East", "item");
        bank179.addTask("Talk to Guildmaster Apatura (2,1) [At First Light]", "quest");
        bank179.addTask("Continue At First Light until needing to go to Guild Hunter Fox", "quest");
        bank179.addTask("Catch Moonlight Moths to the South", "item");
        bank179.addTask("Throw the Chinchompas to get 75+ Range", "skill");
        bank179.addTask("Kill Royal Titans until both Prayer Scrolls", "combat");
        bank179.addTask("Use all 3 Perilous Moons Sets", "item");
        episode9.addBank(bank179);
        
        episodes.add(episode9);
        
        return episodes;
    }
}
