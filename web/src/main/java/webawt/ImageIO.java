package webawt;

import java.io.IOException;

public final class ImageIO {
    private ImageIO() {}

    public static BufferedImage read(File f) throws IOException {
        if (!f.exists()) throw new IOException("Can't read input file: " + f.name);
        return new BufferedImage(Js.file(f.name));
    }
}
