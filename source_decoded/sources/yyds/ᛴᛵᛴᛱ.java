package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛵᛴᛱ extends ᛷᲁᛷᛳ {
    @Override // yyds.ᛷᲁᛷᛳ, yyds.ᛷᛳᲇᛲ
    public final ᛷᛳᲇᛲ ᛵᲇᛴᲇ(ᲀᛸᲁᛱ r2) {
        return (ᛷᛱᛷᛸ) ((ᛷᛳᲇᛲ) ᛲᲁᲈᲇ.ᲈᛵᲇᛶ(new ᲇᲁᲁᲀ(new ᲈᛲᛸᲇ(r2, (byte) 1), (byte) 4)));
    }

    @Override // yyds.ᛷᲁᛷᛳ, yyds.ᛷᛳᲇᛲ
    public final void ᛶᛲᲁᲀ() {
        ᛲᲁᲈᲇ.ᲇᛲᛲᛳ();
    }

    @Override // yyds.ᛷᲁᛷᛳ, yyds.ᛷᛳᲇᛲ
    public final void ᛷᲈᛸᲀ() {
        ᛲᲈᛴᛵ.ᛳᲈᲁᛲ();
        throw null;
    }

    @Override // yyds.ᛷᲁᛷᛳ, yyds.ᛷᛳᲇᛲ
    public final void ᲁᲈᛳᛸ() {
        ᛲᲈᛴᛵ.ᛳᲈᲁᛲ();
        throw null;
    }

    @Override // yyds.ᛷᲁᛷᛳ, yyds.ᛷᛳᲇᛲ
    public final void ᲇᛲᛲᛳ() {
        synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
            ᛲᛴᲁᛷ();
        }
    }

    @Override // yyds.ᛷᲁᛷᛳ
    public final ᛷᲁᛷᛳ ᲇᲀᛴᛸ(ᲀᛸᲁᛱ r2, ᲀᛸᲁᛱ r3) {
        return (ᛷᲁᛷᛳ) ((ᛷᛳᲇᛲ) ᛲᲁᲈᲇ.ᲈᛵᲇᛶ(new ᲇᲁᲁᲀ(new ᛶᲀᲁᛴ(r2, r3, (byte) 0), (byte) 4)));
    }

    @Override // yyds.ᛷᲁᛷᛳ
    public final ᛷᛴᛱᲀ ᲈᛴᛱᲇ() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }
}
