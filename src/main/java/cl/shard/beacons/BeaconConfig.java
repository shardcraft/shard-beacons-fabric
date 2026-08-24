package cl.shard.beacons;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class BeaconConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File CONFIG_FILE = FabricLoader.getInstance().getConfigDir().resolve("shard-beacons.json").toFile();

    public static BeaconConfig INSTANCE = new BeaconConfig();

    // Default values
    public int[] range = {0, 16, 32, 64, 128};

    public static void load() {
        if (CONFIG_FILE.exists()) {
            try (FileReader r = new FileReader(CONFIG_FILE)) {
                INSTANCE = GSON.fromJson(r, BeaconConfig.class);
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }
        // Create the file
        else {
            save();
        }
    }

    public static void save() {
        try (FileWriter w = new FileWriter(CONFIG_FILE)) {
            GSON.toJson(INSTANCE, w);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
