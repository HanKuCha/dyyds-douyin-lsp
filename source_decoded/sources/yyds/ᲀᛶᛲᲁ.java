package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛶᛲᲁ extends ᛸᲀᛳᛲ {
    public final Runnable ᲁᲈᲁᛶ;

    public ᲀᛶᛲᲁ(Runnable runnable, long j, boolean z) {
        super(j, z);
        this.ᲁᲈᲁᛶ = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.ᲁᲈᲁᛶ.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.ᲁᲈᲁᛶ;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(ᛳᛲᛵᲁ.ᛷᲈᛸᲀ(runnable));
        sb.append(", ");
        sb.append(this.ᛴᛱᛲᛵ);
        sb.append(", ");
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, this.ᛲᛲᛸᲈ ? "Blocking" : "Non-blocking", ']');
    }
}
