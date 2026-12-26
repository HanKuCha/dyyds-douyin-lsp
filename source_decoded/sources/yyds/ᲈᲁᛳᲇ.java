package yyds;

import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲁᛳᲇ extends ᛲᛸᛸᛲ {
    public final /* synthetic */ ᛷᛳᲀᛲ ᲁᲈᲁᛶ;

    public ᲈᲁᛳᲇ(ᛷᛳᲀᛲ r1) {
        this.ᲁᲈᲁᛶ = r1;
    }

    @Override // yyds.ᛲᛸᛸᛲ
    public final void ᛲᛴᲁᛷ(Throwable th) {
        ((ᛵᲁᛲᛱ) this.ᲁᲈᲁᛶ.ᛶᛴᛵᲁ).ᲇᛸᛵᛶ(th);
    }

    @Override // yyds.ᛲᛸᛸᛲ
    public final void ᲇᲈᛱᛵ(ᛶᛴᛲᲀ r6) {
        ᛷᛳᲀᛲ r5 = this.ᲁᲈᲁᛶ;
        r5.ᲇᛲᛲᛳ = r6;
        ᛶᛴᛲᲀ r0 = (ᛶᛴᛲᲀ) r5.ᲇᛲᛲᛳ;
        ᛵᲁᛲᛱ r1 = (ᛵᲁᛲᛱ) r5.ᛶᛴᛵᲁ;
        r5.ᲈᛵᲇᛶ = new ᛸᲀᲈᛷ(r0, r1.ᛲᛲᛸᲈ, r1.ᛸᛳᛱᛷ, Build.VERSION.SDK_INT >= 34 ? ᛶᛲᲀᛵ.ᛶᛴᛵᲁ() : ᛱᲈᛳᛲ.ᛲᛴᲁᛷ());
        ᛵᲁᛲᛱ r7 = (ᛵᲁᛲᛱ) r5.ᛶᛴᛵᲁ;
        ArrayList arrayList = new ArrayList();
        r7.ᛶᛴᛵᲁ.writeLock().lock();
        try {
            r7.ᲇᛲᛲᛳ = (byte) 1;
            arrayList.addAll(r7.ᲈᛵᲇᛶ);
            r7.ᲈᛵᲇᛶ.clear();
            r7.ᛶᛴᛵᲁ.writeLock().unlock();
            r7.ᛸᛲᛵᲁ.post(new ᛸᛱᛷᲇ(arrayList, r7.ᲇᛲᛲᛳ, null));
        } catch (Throwable th) {
            r7.ᛶᛴᛵᲁ.writeLock().unlock();
            throw th;
        }
    }
}
