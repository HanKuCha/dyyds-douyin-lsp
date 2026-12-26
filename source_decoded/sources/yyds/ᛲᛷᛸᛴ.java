package yyds;

import java.net.UnknownHostException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛷᛸᛴ extends ᲁᛱᛷᛸ {
    public final AtomicReference ᛲᛲᛸᲈ;
    public final ᛱᛲᲈᛲ ᛴᛱᛲᛵ;
    public final ᲈᲈᛴᲈ ᲇᛸᛵᛶ;

    public ᛲᛷᛸᛴ(ᛲᲇᲀᛲ r2, ᲈᲈᛴᲈ r3, ᛱᛲᲈᛲ r4) {
        super(r4.ᛶᛴᛵᲁ.concat(" dns"), false);
        this.ᲇᛸᛵᛶ = r3;
        this.ᛴᛱᛲᛵ = r4;
        this.ᛲᛲᛸᲈ = new AtomicReference(ᛱᛴᛳᛳ.ᲈᛵᲇᛶ);
    }

    @Override // yyds.ᲁᛱᛷᛸ
    public final long ᛶᛴᛵᲁ() {
        Object obj;
        ᛱᛴᛳᛳ r0 = ᛱᛴᛳᛳ.ᛶᛴᛵᲁ;
        AtomicReference atomicReference = this.ᛲᛲᛸᲈ;
        try {
            this.ᲇᛸᛵᛶ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ);
            loop0: while (true) {
                obj = atomicReference.get();
                if (!(((ᲁᛲᲀᛷ) obj) instanceof ᛱᲈᛱᛱ)) {
                    break;
                }
                do {
                    if (atomicReference.compareAndSet(obj, r0)) {
                        break loop0;
                    }
                } while (atomicReference.get() == obj);
            }
            return -1L;
        } catch (UnknownHostException unused) {
            while (true) {
                Object obj2 = atomicReference.get();
                if (!(((ᲁᛲᲀᛷ) obj2) instanceof ᛱᲈᛱᛱ)) {
                    return -1L;
                }
                while (!atomicReference.compareAndSet(obj2, r0)) {
                    if (atomicReference.get() != obj2) {
                    }
                }
                return -1L;
            }
        }
    }
}
