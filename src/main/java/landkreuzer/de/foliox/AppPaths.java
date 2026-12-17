package landkreuzer.de.foliox;

import java.io.IOException;
import java.nio.file.*;

public final class AppPaths {

    private static final Path BASIS = ermittleBasis();
    public static final Path COVERS = BASIS.resolve("covers");

    private AppPaths() {}

    private static Path ermittleBasis() {
        try {
            Path ort = Paths.get(
                    AppPaths.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            if (Files.isRegularFile(ort)) {
                return ort.getParent();
            }
        } catch (Exception ignored) {}
        return Paths.get("").toAbsolutePath();
    }

    public static void init() throws IOException {
        Files.createDirectories(COVERS);
    }
}