package yyds;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲁᲁᛵ extends ᛷᛸᛷᲈ {
    public final Socket ᲁᛱᲇᛳ;

    public ᛸᲁᲁᛵ(Socket socket) {
        this.ᲁᛱᲇᛳ = socket;
    }

    public final IOException ᛷᲈᛸᲀ(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // yyds.ᛷᛸᛷᲈ
    public final void ᲀᛵᛵᲁ() {
        Socket socket = this.ᲁᛱᲇᛳ;
        try {
            socket.close();
        } catch (AssertionError e) {
            if (!ᛷᲇᛵᛴ.ᛶᛴᛵᲁ(e)) {
                throw e;
            }
            ᛷᲇᛵᛴ.ᛶᛴᛵᲁ.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e);
        } catch (Exception e2) {
            ᛷᲇᛵᛴ.ᛶᛴᛵᲁ.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e2);
        }
    }
}
