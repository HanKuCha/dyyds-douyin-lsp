package yyds;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛵᛱᛵ extends ᛷᲇᛲᛷ implements ᛵᛳᛵᛶ {
    public static final ᲀᛵᛱᛵ ᛲᛲᛸᲈ = new ᲀᛵᛱᛵ(ᛴᛶᛲᲀ.ᛲᛴᲁᛷ);

    @Override // yyds.ᛵᛳᛵᛶ
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // yyds.ᛵᛳᛵᛶ
    public final ᲈᛵᛸᲈ ᛲᛴᲁᛷ(ᛱᲈᲀᲈ r1) {
        return ᛶᛳᛴᲁ.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛵᛳᛵᛶ
    public final CancellationException ᛵᛷᛶ() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // yyds.ᛵᛳᛵᛶ
    public final Object ᛶᛱᛳᛸ(ᛲᛲᛷ r1) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // yyds.ᛵᛳᛵᛶ
    public final ᛳᛸᲈᛴ ᛸᛲᛵᲁ(boolean z, boolean z2, ᛶᛲᲈᲈ r3) {
        return ᛶᛳᛴᲁ.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛵᛳᛵᛶ
    public final void ᲇᛲᛲᛳ(CancellationException cancellationException) {
    }

    @Override // yyds.ᛵᛳᛵᛶ
    public final ᛳᛸᲈᛴ ᲇᲈᛱᛵ(ᲀᛸᲁᛱ r1) {
        return ᛶᛳᛴᲁ.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛵᛳᛵᛶ
    public final boolean ᲈᛵᲇᛶ() {
        return true;
    }
}
