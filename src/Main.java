import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class Main {

    public static void writefile_1_21(String namespace, String enchant) {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("ench_1_21-1_21_4/"+enchant+".mcfunction"))){
            writer.write("execute store result entity @s Item.components.minecraft:enchantments.levels."+namespace+":"+enchant+" int 1 at @s run data get entity @e[type=item,limit=1,sort=nearest,distance=..0.5,nbt={Item:{id:\"minecraft:enchanted_book\"}}] Item.components.minecraft:stored_enchantments.levels."+namespace+":"+enchant+" 1\n\n"
                    +
                    "execute at @s run kill @e[type=item,limit=1,sort=nearest,distance=..0.5,nbt={Item:{id:\"minecraft:enchanted_book\"}}]");
        }catch (Exception e){
            System.out.println("Error: "+e.getMessage());
        }
    }

    public static void writefile_1_21_5(String namespace, String enchant) {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("ench_1_21_5+/"+enchant+".mcfunction"))){
            writer.write("execute store result entity @s Item.components.minecraft:enchantments."+namespace+":"+enchant+" int 1 at @s run data get entity @e[type=item,limit=1,sort=nearest,distance=..0.5,nbt={Item:{id:\"minecraft:enchanted_book\"}}] Item.components.minecraft:stored_enchantments."+namespace+":"+enchant+" 1\n\n"
                    +
                    "execute at @s run kill @e[type=item,limit=1,sort=nearest,distance=..0.5,nbt={Item:{id:\"minecraft:enchanted_book\"}}]");
        }catch (Exception e){
            System.out.println("Error: "+e.getMessage());
        }
    }

    public static void print3_1_21(BufferedWriter b, String namespace, String enchant) {
        try {
            b.write("execute store success score @s TestEnchant run execute as @e[type=item,limit=1,sort=nearest,distance=..4,nbt=!{Item:{id:\"minecraft:enchanted_book\"}}] at @s run data get entity @e[type=item,limit=1,sort=nearest,distance=..0.5,nbt={Item:{id:\"minecraft:enchanted_book\"}}] Item.components.minecraft:stored_enchantments.levels." + namespace + ":" + enchant + " 1\n" +
                    "\n" +
                    "execute if score @s TestEnchant matches 1 run execute as @e[type=item,limit=1,sort=nearest,distance=..4,nbt=!{Item:{id:\"minecraft:enchanted_book\"}}] run function do-not-use:" + enchant + "\n" +
                    "\n" +
                    "scoreboard players set @s TestEnchant 0\n\n\n");
        }catch (Exception e){
            System.out.println("Error: "+e.getMessage());
        }
    }

    public static void print3_1_21_5(BufferedWriter b, String namespace, String enchant) {
        try {
            b.write("execute store success score @s TestEnchant run execute as @e[type=item,limit=1,sort=nearest,distance=..4,nbt=!{Item:{id:\"minecraft:enchanted_book\"}}] at @s run data get entity @e[type=item,limit=1,sort=nearest,distance=..0.5,nbt={Item:{id:\"minecraft:enchanted_book\"}}] Item.components.minecraft:stored_enchantments." + namespace + ":" + enchant + " 1\n" +
                    "\n" +
                    "execute if score @s TestEnchant matches 1 run execute as @e[type=item,limit=1,sort=nearest,distance=..4,nbt=!{Item:{id:\"minecraft:enchanted_book\"}}] run function do-not-use:" + enchant + "\n" +
                    "\n" +
                    "scoreboard players set @s TestEnchant 0\n\n\n");
        }catch (Exception e){
            System.out.println("Error: "+e.getMessage());
        }
    }

    public static void recipe_1_21(String namespace, String enchant){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("recipe_1_21-1_21_1/"+enchant+".json"))){
            writer.write("{\n" +
                    "  \"type\": \"minecraft:stonecutting\",\n" +
                    "  \"ingredient\": {\n" +
                    "    \"item\": \"diamond\"\n" +
                    "  },\n" +
                    "  \"result\": {\n" +
                    "    \"count\": 1,\n" +
                    "    \"id\": \"minecraft:enchanted_book\",\n" +
                    "\t\"components\": {\"minecraft:stored_enchantments\":{\"levels\":{\""+namespace+":"+enchant+"\":3}}}\n" +
                    "  }\n" +
                    "}");
        }catch (Exception e){
            System.out.println("Error: "+e.getMessage());
        }
    }

    public static void recipe_1_21_2(String namespace, String enchant){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("recipe_1_21_2-1_21_4/"+enchant+".json"))){
            writer.write("{\n" +
                    "  \"type\": \"minecraft:stonecutting\",\n" +
                    "  \"ingredient\": \"diamond\",\n" +
                    "  \"result\": {\n" +
                    "    \"count\": 1,\n" +
                    "    \"id\": \"minecraft:enchanted_book\",\n" +
                    "\t\"components\": {\"minecraft:stored_enchantments\":{\"levels\":{\""+namespace+":"+enchant+"\":3}}}\n" +
                    "  }\n" +
                    "}");
        }catch (Exception e){
            System.out.println("Error: "+e.getMessage());
        }
    }

    public static void recipe_1_21_5(String namespace, String enchant){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("recipe_1_21_5+/"+enchant+".json"))){
            writer.write("{\n" +
                    "  \"type\": \"minecraft:stonecutting\",\n" +
                    "  \"ingredient\": \"diamond\",\n" +
                    "  \"result\": {\n" +
                    "    \"count\": 1,\n" +
                    "    \"id\": \"minecraft:enchanted_book\",\n" +
                    "\t\"components\": {\"minecraft:stored_enchantments\":{\""+namespace+":"+enchant+"\":3}}\n" +
                    "  }\n" +
                    "}");
        }catch (Exception e){
            System.out.println("Error: "+e.getMessage());
        }
    }

    public static void createEverything(String enchantmentname, String namespace, BufferedWriter b1_21, BufferedWriter b1_21_5){
        writefile_1_21(namespace, enchantmentname);
        writefile_1_21_5(namespace, enchantmentname);
        recipe_1_21(namespace, enchantmentname);
        recipe_1_21_2(namespace, enchantmentname);
        recipe_1_21_5(namespace, enchantmentname);
        print3_1_21(b1_21, namespace, enchantmentname);
        print3_1_21_5(b1_21_5, namespace, enchantmentname);
    }

    public static void createFolder(String name){
        File test = new File(name);
        if (!test.exists()) {
            try {Files.createDirectory(Path.of(name));
            } catch(Exception e){
                System.out.println("Error: "+e.getMessage());
                System.exit(1);
            }
        }
    }

    public static void main(String[] args){ //<>

        createFolder("puthere");
        File main = new File("puthere");
        if (!main.exists()) {
            System.out.println("folder puthere does not exist");
        }

        File[] namespaces = main.listFiles();
        if (namespaces==null || namespaces.length==0) {
            System.out.println("folder puthere is empty");
            return;
        }

        createFolder("ench_1_21-1_21_4");
        createFolder("ench_1_21_5+");
        createFolder("recipe_1_21-1_21_1");
        createFolder("recipe_1_21_2-1_21_4");
        createFolder("recipe_1_21_5+");

        try( BufferedWriter b1_21 = new BufferedWriter(new FileWriter("output_1_21-1_21_4.txt"));
        BufferedWriter b1_21_5 = new BufferedWriter(new FileWriter("output_1_21_5+.txt"))) {

            for (File f : namespaces) {
                String mod = f.getName().toLowerCase();
                System.out.println(mod);

                if (mod.endsWith(".jar") || mod.endsWith(".zip")) {
                    ZipFile zipMod = new ZipFile(f);

                    var entries = zipMod.entries();
                    while(entries.hasMoreElements()){

                        ZipEntry entry = entries.nextElement();
                        String[] fullname = entry.toString().split("/");
                        if (fullname.length >= 3 && fullname[2].equals("enchantment") && fullname[fullname.length-1].endsWith(".json")){
                            createEverything(fullname[fullname.length-1].replace(".json",""),fullname[1],b1_21,b1_21_5);
                            //System.out.println(entry);
                        }
                    }
                }
            }
        }catch (Exception e){
            System.out.println("Error:" + e.getMessage());
        }
    }
}