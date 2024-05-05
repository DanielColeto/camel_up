package es.ucm.camelup.logic.snapshot;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import static es.ucm.camelup.properties.GameProperties.SAVE_DIR;

/**
 * Se encarga de gestionar las partidas guardadas (cargar/guardar/recuperar lista)
 */
public class SaveLoadManager {
    public static void saveGame(GameSnapshot snapshot, String filename) throws IOException {
        Gson gson = new Gson();
        String json = gson.toJson(snapshot);

        try {
            File outFile = new File(SAVE_DIR);
            if (!outFile.exists()){
                outFile.mkdirs();
            }
            BufferedWriter writer = new BufferedWriter(new FileWriter(SAVE_DIR + filename));
            writer.write(json);

            writer.close();
        } catch (IOException e) {
            throw new IOException("Error en la escritura del archivo " + SAVE_DIR + filename);
        }
    }

    public static GameSnapshot loadGame(String nombrePartida) throws IOException {
        Gson gson = new Gson();
        GameSnapshot snapshot = gson.fromJson(new JsonReader(new FileReader(SAVE_DIR + nombrePartida)), GameSnapshot.class);
        return snapshot;
    }

    public static List<GameSnapshot> getSavedFiles() {
        File dir = new File(SAVE_DIR);
        File[] directoryListing = dir.listFiles();
        List<GameSnapshot> games = new ArrayList<>();
        if (directoryListing != null) {
            for (File child : directoryListing) {
                try {
                    GameSnapshot gs = loadGame(child.getName());
                    games.add(gs);
                } catch (IOException ignored) {}
            }
        }

        Collections.sort(games, Comparator.comparing(o -> o.timestamp));
        return games;
    }
}
