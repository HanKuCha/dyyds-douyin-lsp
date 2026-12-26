package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛳᛴ implements ᲇᲇᛲᛸ {
    public final /* synthetic */ ᛵᛸᛶᲁ ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛲᲁᲇᛱ ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛴᛸᛸᛱ ᲁᲈᲁᛶ;

    public ᛶᛳᛴ(ᛲᲁᲇᛱ r1, ᛵᛸᛶᲁ r2, ᛴᛸᛸᛱ r3, ᛶᲀᛳᛲ r4) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = r4;
    }

    @Override // yyds.ᲇᲇᛲᛸ
    public final void ᲇᛸᛵᛶ(ᛴᛶᛲᛲ r10, ᛶᛴᛳᛲ r11) {
        boolean z;
        ᲀᲀᲈᛶ r0 = null;
        switch (ᛴᲈᛸᛸ.ᛶᛴᛵᲁ[r11.ordinal()]) {
            case 1:
                ᛸᲁᲇᛱ.ᛵᛷᛶ(1, null, this.ᛴᛱᛲᛵ, new ᛱᲀᛸᲈ(this.ᛸᛳᛱᛷ, this.ᲁᲈᲁᛶ, r10, this, null, (byte) 11));
                return;
            case 2:
                ᛵᛸᛶᲁ r12 = this.ᛲᛲᛸᲈ;
                if (r12 != null) {
                    ᲀᲇᲈ r13 = (ᲀᲇᲈ) r12.ᲁᲈᲁᛶ;
                    synchronized (r13.ᲇᛲᛲᛳ) {
                        synchronized (r13.ᲇᛲᛲᛳ) {
                            z = r13.ᛶᛴᛵᲁ;
                        }
                        if (!z) {
                            ArrayList arrayList = (ArrayList) r13.ᲈᛵᲇᛶ;
                            r13.ᲈᛵᲇᛶ = (ArrayList) r13.ᛸᛲᛵᲁ;
                            r13.ᛸᛲᛵᲁ = arrayList;
                            r13.ᛶᛴᛵᲁ = true;
                            int size = arrayList.size();
                            for (int i = 0; i < size; i++) {
                                ((ᛲᛲᛷ) arrayList.get(i)).ᛷᲈᛸᲀ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
                            }
                            arrayList.clear();
                        }
                    }
                }
                ᛴᛸᛸᛱ r9 = this.ᲁᲈᲁᛶ;
                synchronized (r9.ᲇᛲᛲᛳ) {
                    if (r9.ᲈᛶᛱᛳ) {
                        r9.ᲈᛶᛱᛳ = false;
                        r0 = r9.ᛸᛴᲈᛳ();
                    }
                    break;
                }
                if (r0 != null) {
                    ((ᛶᛴᛲᛵ) r0).ᛷᲈᛸᲀ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
                    return;
                }
                return;
            case 3:
                ᛴᛸᛸᛱ r14 = this.ᲁᲈᲁᛶ;
                synchronized (r14.ᲇᛲᛲᛳ) {
                    r14.ᲈᛶᛱᛳ = true;
                }
                return;
            case 4:
                this.ᲁᲈᲁᛶ.ᛵᲇᛴᲇ();
                return;
            case 5:
            case 6:
            case 7:
                return;
            default:
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return;
        }
    }
}
