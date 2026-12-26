package yyds;

import com.thegrizzlylabs.sardineandroid.model.Response;
import java.io.IOException;
import java.net.URI;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛸᲀᲀ {
    public static final Logger ᲇᛲᛲᛳ = Logger.getLogger(ᛵᛸᲀᲀ.class.getName());
    public final URI ᛶᛴᛵᲁ;
    public final ᛸᛴᲇ ᲈᛵᲇᛶ;

    public ᛵᛸᲀᲀ(Response response) {
        this.ᛶᛴᛵᲁ = new URI(response.getHref());
        String status = response.getStatus();
        if (status != null && !status.isEmpty()) {
            try {
                ᛱᲈᛳᛲ.ᛵᲇᛴᲇ(response.getStatus());
            } catch (IOException unused) {
                ᲇᛲᛲᛳ.warning("Failed to parse status line: ".concat(status));
            }
        }
        this.ᲈᛵᲇᛶ = new ᛸᛴᲇ(this, response);
    }

    public final String toString() {
        return this.ᛶᛴᛵᲁ.getPath();
    }
}
