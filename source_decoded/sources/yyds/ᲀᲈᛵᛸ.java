package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲈᛵᛸ extends ᲇᛴᛸᛲ {
    public final Runnable ᲁᲈᲁᛶ;

    public ᲀᲈᛵᛸ(long j, Runnable runnable) {
        super(j);
        this.ᲁᲈᲁᛶ = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.ᲁᲈᲁᛶ.run();
    }

    @Override // yyds.ᲇᛴᛸᛲ
    public final String toString() {
        return super.toString() + this.ᲁᲈᲁᛶ;
    }
}
