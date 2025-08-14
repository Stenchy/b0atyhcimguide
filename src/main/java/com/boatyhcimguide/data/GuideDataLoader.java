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
        
        episodes.add(episode1);
        
        // Episode 2 - Banks 24 through 75
        Episode episode2 = new Episode("Episode 2", "Banks 24 through 75");
        
        // Sample banks for Episode 2 (abbreviated for space)
        Bank bank25 = new Bank("Bank 25");
        bank25.addTask("Withdraw: Coins, Mind Runes, Air Staff, Water Runes, Ghostspeak Amulet", "general");
        bank25.addTask("Head East and take Grand Exchange Shortcut", "general");
        bank25.addTask("Take Spirit Tree to Gnome Stronghold (2) [Varrock Medium Diary]", "diary");
        bank25.addTask("Continue Grand Tree", "quest");
        bank25.addTask("During Grand Tree, Kill Foreman and take bones [Demon Slayer]", "combat");
        bank25.addTask("Buy 15 Pineapples at the Shipyard", "item");
        bank25.addTask("Charter to Brimhaven [Karamja Medium Diary]", "diary");
        episode2.addBank(bank25);
        
        episodes.add(episode2);
        
        // Episode 3 - Banks 76 through 104B
        Episode episode3 = new Episode("Episode 3", "Banks 76 through 104B");
        
        Bank bank75 = new Bank("Bank 75");
        bank75.addTask("Withdraw: Soft Clay, Bear Fur, Coins, Teleport Runes", "general");
        bank75.addTask("Head South of the Farming Guild", "general");
        bank75.addTask("Start Getting Ahead", "quest");
        bank75.addTask("During the quest, safespot the Headless Beast", "combat");
        bank75.addTask("Complete Getting Ahead", "quest");
        episode3.addBank(bank75);
        
        episodes.add(episode3);
        
        // Episode 4 - Banks 105 through 150
        Episode episode4 = new Episode("Episode 4", "Banks 105 through 150");
        
        Bank bank105 = new Bank("Bank 105A");
        bank105.addTask("Withdraw: Teleport Runes, Dramen Staff, Ardougne Cloak", "general");
        bank105.addTask("Continue & Complete Icthlarin's Little Helper", "quest");
        bank105.addTask("Complete Shades of Morton", "quest");
        episode4.addBank(bank105);
        
        episodes.add(episode4);
        
        // Episode 5 - Banks 151 through 175
        Episode episode5 = new Episode("Episode 5", "Banks 151 through 175");
        
        Bank bank151 = new Bank("Bank 151");
        bank151.addTask("Withdraw: Ardy Cloak, Rune Sword, Teleport Runes", "general");
        bank151.addTask("Teleport to Grand Exchange via spellbook > Spirit tree (2)", "general");
        bank151.addTask("Start Eyes of Glouphrie", "quest");
        bank151.addTask("Complete Eyes of Glouphrie", "quest");
        episode5.addBank(bank151);
        
        episodes.add(episode5);
        
        // Episode 6 - Bank 176 through Combat Achievements
        Episode episode6 = new Episode("Episode 6", "Bank 176 through Combat Achievements");
        
        Bank bank176 = new Bank("Bank 176");
        bank176.addTask("Withdraw: Teleport Runes, Axe, Kourend Blessing 1", "general");
        bank176.addTask("Head North & cut a Mahogany Log [Kourend Medium Diary]", "diary");
        bank176.addTask("Complete Kourend Medium Diary", "diary");
        episode6.addBank(bank176);
        
        episodes.add(episode6);
        
        // Episode 7 - Further Combat Training/Questing through Barrows
        Episode episode7 = new Episode("Episode 7", "Further Combat Training/Questing through Barrows");
        
        Bank bank177 = new Bank("Bank 177");
        bank177.addTask("Complete Kings Ransom", "quest");
        bank177.addTask("Complete What Lies Below", "quest");
        bank177.addTask("Start Defender of Varrock until you unlock Armoured Zombies", "quest");
        episode7.addBank(bank177);
        
        episodes.add(episode7);
        
        // Episode 8 - Herblore through Perilous Moons
        Episode episode8 = new Episode("Episode 8", "Herblore through Perilous Moons");
        
        Bank bank178 = new Bank("Bank 178");
        bank178.addTask("Complete Song of the Elves", "quest");
        bank178.addTask("Camp Perilous Moons until Eclipse & Blood", "combat");
        episode8.addBank(bank178);
        
        episodes.add(episode8);
        
        // Episode 9 - Bank 177 through TBD
        Episode episode9 = new Episode("Episode 9", "Bank 177 through TBD");
        
        Bank bank179 = new Bank("Bank 179");
        bank179.addTask("Complete Kingdom Divided", "quest");
        bank179.addTask("Head to Priffdinas", "general");
        bank179.addTask("Catch around 5,000 Red Chinchompas", "skill");
        episode9.addBank(bank179);
        
        episodes.add(episode9);
        
        return episodes;
    }
}
