package yyds;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛷᛳᲈᛲ {
    public final String toString() {
        try {
            StringBuilder sb = new StringBuilder();
            ᛴᛴᛶᛲ r1 = new ᛴᛴᛶᛲ(new ᛲᲁᛶᲈ(sb));
            r1.ᛶᛲᲁᲀ = 1;
            ᲁᛵᛴᲇ.ᛶᛴᛵᲁ.getClass();
            ᲁᛵᛴᲇ.ᛴᛱᛲᛵ(r1, this);
            return sb.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public int ᛶᛴᛵᲁ() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String ᲇᛲᛲᛳ() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public final ᛱᛷᲇᛲ ᲈᛵᲇᛶ() {
        if (this instanceof ᛱᛷᲇᛲ) {
            return (ᛱᛷᲇᛲ) this;
        }
        ᛶᲀᲁᛲ.ᛵᲇᛴᲇ(this, "Not a JSON Object: ");
        return null;
    }
}
