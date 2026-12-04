import art.pikoos.lab.core.PendingFrontendGame;
import art.pikoos.lab.core.PendingFrontendGame.Kind;
import java.io.*;
import java.nio.file.*;
import java.util.Arrays;

public final class PendingFrontendGameTest {
    private interface Attempt { void run() throws Exception; }
    private static void refused(Attempt test) throws Exception {
        try { test.run(); } catch (IOException expected) { return; }
        throw new AssertionError("Unexpected replay");
    }
    public static void main(String[] args) throws Exception {
        File dir = Files.createTempDirectory("frontend-setup").toFile();
        try {
            for (Kind kind : Kind.values()) {
                byte[] data = {0, 7, -1};
                PendingFrontendGame cart = new PendingFrontendGame(kind,data);
                String old = cart.save(dir);
                String ticket = cart.save(dir);
                refused(() -> PendingFrontendGame.take(dir,old));
                PendingFrontendGame game = PendingFrontendGame.take(dir,ticket);
                if (game.kind != kind || !Arrays.equals(data,game.bytes)) throw new AssertionError();
                refused(() -> PendingFrontendGame.take(dir,ticket));
                String cancelled = cart.save(dir);
                PendingFrontendGame.discard(dir);
                refused(() -> PendingFrontendGame.take(dir,cancelled));
                String broken = cart.save(dir);
                try (RandomAccessFile f = new RandomAccessFile(new File(dir,"pending-frontend-game"),"rw")) {
                    f.setLength(f.length()-1);
                }
                refused(() -> PendingFrontendGame.take(dir,broken));
            }
            refused(() -> new PendingFrontendGame(Kind.PNG,new byte[0]));
            System.out.println("PendingFrontendGameTest passed");
        } finally { PendingFrontendGame.discard(dir); Files.delete(dir.toPath()); }
    }
}
