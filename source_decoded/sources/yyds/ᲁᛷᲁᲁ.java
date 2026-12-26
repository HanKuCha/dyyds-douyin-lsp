package yyds;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛷᲁᲁ {
    public final ᛲᛴᲈᛸ ᛶᛴᛵᲁ;
    public final Executor ᲈᛵᲇᛶ;

    public ᲁᛷᲁᲁ(ᛲᛴᲈᛸ r1, Executor executor) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = executor;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ᲁᛷᲁᲁ) && this.ᛶᛴᛵᲁ == ((ᲁᛷᲁᲁ) obj).ᛶᛴᛵᲁ;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }
}
