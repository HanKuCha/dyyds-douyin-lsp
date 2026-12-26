package yyds;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲇᛳᛲ implements Callable {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public /* synthetic */ ᛳᲇᛳᛲ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                synchronized (((ᲇᛸᲀᛶ) this.ᲈᛵᲇᛶ)) {
                    ᲇᛸᲀᛶ r1 = (ᲇᛸᲀᛶ) this.ᲈᛵᲇᛶ;
                    if (r1.ᛲᛴᲁᛷ == null) {
                        return null;
                    }
                    r1.ᛳᲈᲁᛲ();
                    if (((ᲇᛸᲀᛶ) this.ᲈᛵᲇᛶ).ᛲᛴᲁᛷ()) {
                        ((ᲇᛸᲀᛶ) this.ᲈᛵᲇᛶ).ᛸᛴᲈᛳ();
                        ((ᲇᛸᲀᛶ) this.ᲈᛵᲇᛶ).ᛵᛷᛶ = 0;
                    }
                    return null;
                }
            default:
                return (ᛸᲀᲈᛷ) this.ᲈᛵᲇᛶ;
        }
    }
}
