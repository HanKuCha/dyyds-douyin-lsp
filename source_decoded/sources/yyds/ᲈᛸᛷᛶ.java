package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᲈᛸᛷᛶ {
    public static final /* synthetic */ long ᲈᛵᲇᛶ = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.objectFieldOffset(ᲈᛸᛷᛶ.class.getDeclaredField("_handled$volatile"));
    private volatile /* synthetic */ int _handled$volatile;
    public final Throwable ᛶᛴᛵᲁ;

    public ᲈᛸᛷᛶ(Throwable th, boolean z) {
        this.ᛶᛴᛵᲁ = th;
        this._handled$volatile = z ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.ᛶᛴᛵᲁ + ']';
    }
}
