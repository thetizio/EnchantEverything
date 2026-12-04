## Enchant Everything

Curseforge https://www.curseforge.com/minecraft/data-packs/enchanteverything

Modrinth https://modrinth.com/datapack/enchanteverything

Create a new issue for any bug or problem

## Compatibility with other datapacks/mods

video tutorial following the steps https://www.youtube.com/watch?v=17AYr7caNNg&t

following the instructions you can add compatibility between this datapack and other datapacks/mod enchantments

<h3> <u>this only works for 1.21 or above</u> </h3>

### Requirements

- Java Development Kit (JDK): version 25 or higher (developed with OpenJDK 26)
- IDE: (Recommended) Intellij IDEA (or any other Java-compatible IDE)
- 7-zip

### Steps

- run the code in the repository once, a folder named "puthere" should be created
- put all your .jar mods and .zip datapacks that you want to make compatible in the "puthere" folder,
if you are playing a modpack, you can just put there every mod from the modpack's mod folder,
no need to worry about which mod do and don't add new enchantments 
- run the code again, 5 folders and 2 .txt should be created
- to modify the datapack easily, unzip it, right-click and click 7-zip > extract to "enchantEverything-version",
you can delete the .zip version of the datapack
- if you want enchantments to be craftable, open the generated recipe folder (the one that matches the minecraft version you are using),
copy all json files and paste them into the datapack folder:
data > minecraft > recipe,
by default enchantments are crafted using 1 diamond in the stonecutter and the enchantment will be level 3,
you can change the required item and the level individually in each enchantment file
- if you want enchantments to be compatible with the anvil enchanting system,
copy everything inside the generated output_version.txt file and paste it at the end of the datapack file:
data > enchant > function > apply.mcfunction,
the apply.mcfunction file already contains some commands, these commands must stay there, paste everything at the end of the file.
Now part 2 of this step:
copy all .mcfunction files from the generated ench_version folder and paste everything inside the datapack folder:
data > do-not-use > function
- if the datapack/mod adds curses and you want to add them to the grindstone system, open the datapack file:
data > enchant > function > remove.mcfunction,
copy 1 of the first 2 lines and paste if at the end of the file, replacing minecraft:vanishing_curse with mod_name:enchantment_name.
As you did for apply.mcfunction, all lines that are already there should stay there

## Modifying the datapack

- if you want to remove 1 of the 4 main features, open the datapack file:
data > command > function > loop.mcfunction,
lines 1 to 4 are what make features 1 to 4 work, just delete the line of the feature you want to remove
- if you want to remove recipes for enchantments, open the datapack folder:
data > minecraft > recipe,
if you want to remove all enchantments recipes, you can delete the whole folder,
if you want to remove individual recipes, just delete files individually
- if you want to remove the modifications the datapack does to vanilla enchantments, open the datapack folder:
data > minecraft > enchantment,
delete the whole folder to remove all modifications, delete files individually to remove individual changes.
