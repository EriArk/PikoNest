package art.pikoos.lab.core;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

/** A single private, one-use setup continuation. Only already prepared game bytes enter it. */
public final class PendingFrontendGame {
    public enum Kind { TEXT, PNG, FILE_SET }
    public final Kind kind;
    public final byte[] bytes;

    public PendingFrontendGame(Kind kind, byte[] bytes) throws IOException {
        int limit = kind == Kind.FILE_SET ? RuntimeFileSet.MAX_BYTES + 8192 : CartridgeImport.MAX_BYTES;
        if (bytes.length == 0 || bytes.length > limit) throw new IOException("Invalid launch snapshot");
        this.kind = kind;
        this.bytes = bytes;
    }

    public String save(File directory) throws IOException {
        String ticket = UUID.randomUUID().toString();
        File temp = File.createTempFile("frontend-", ".tmp", directory);
        try {
            try (FileOutputStream stream = new FileOutputStream(temp);
                 DataOutputStream out = new DataOutputStream(stream)) {
                out.writeUTF(ticket);
                out.writeUTF(kind.name());
                out.writeInt(bytes.length);
                out.write(bytes);
                stream.getFD().sync();
            }
            Files.move(temp.toPath(), file(directory).toPath(), StandardCopyOption.ATOMIC_MOVE,
                       StandardCopyOption.REPLACE_EXISTING);
            return ticket;
        } finally {
            temp.delete();
        }
    }

    public static PendingFrontendGame take(File directory, String ticket) throws IOException {
        File source = file(directory);
        PendingFrontendGame game;
        try (DataInputStream in = new DataInputStream(new FileInputStream(source))) {
            if (!in.readUTF().equals(ticket)) throw new IOException("The pending launch changed");
            Kind kind = Kind.valueOf(in.readUTF());
            int size = in.readInt();
            if (size <= 0 || size > RuntimeFileSet.MAX_BYTES + 8192 || size != in.available())
                throw new IOException("Incomplete pending launch");
            byte[] data = new byte[size];
            in.readFully(data);
            game = new PendingFrontendGame(kind, data);
        }
        Files.delete(source.toPath());
        return game;
    }

    public static void discard(File directory) { file(directory).delete(); }
    private static File file(File directory) { return new File(directory, "pending-frontend-game"); }
}
