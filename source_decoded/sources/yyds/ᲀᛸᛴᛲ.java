package yyds;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛸᛴᛲ extends ᲈᛸᛷᛶ {
    public static final /* synthetic */ long ᲇᛲᛲᛳ = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.objectFieldOffset(ᲀᛸᛴᛲ.class.getDeclaredField("_resumed$volatile"));
    private volatile /* synthetic */ int _resumed$volatile;

    public ᲀᛸᛴᛲ(ᛶᛴᛲᛵ r3, Throwable th, boolean z) {
        if (th == null) {
            th = new CancellationException("Continuation " + r3 + " was cancelled normally");
        }
        super(th, z);
        this._resumed$volatile = 0;
    }
}
