package info.cho.passwordsApi;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import java.util.*;

public interface DataManager {
    void savePlayerConfig(UUID playerUUID, FileConfiguration config);

    void setPlayerValue(Player player, String path, Object value);

    Object getPlayerValue(Player player, String path);

    void addValue(Player player, String variableName, Object defaultValue);

    void addListValue(Player player, String variableName, Object value);

    void setListValue(Player player, String variableName, List<Object> list);

    List<Object> getListValue(Player player, String variableName);

    boolean contains(Player player, String path);

    List<UUID> getAllPlayerUUIDs();
}
