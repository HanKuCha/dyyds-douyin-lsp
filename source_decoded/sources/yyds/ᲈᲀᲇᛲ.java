package yyds;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲀᲇᛲ extends ᛵᲇᛷᲀ {
    @Override // yyds.ᛵᲇᛷᲀ
    public final void ᛴᛱᛲᛵ() {
        this.ᲇᛲᛲᛳ = null;
        this.ᲁᲈᲁᛶ.ᲇᛲᛲᛳ();
    }

    public final void ᛶᛲᲁᲀ(ᲈᲇᛱᛵ r2) {
        ᲈᲇᛱᛵ r1 = this.ᲁᲈᲁᛶ;
        r1.ᛷᲈᛸᲀ.add(r2);
        r2.ᲁᲈᛳᛸ.add(r1);
    }

    @Override // yyds.ᛸᲈᛵᛷ
    public final void ᛶᛴᛵᲁ(ᛸᲈᛵᛷ r7) {
        ᲈᛴᛷᛵ r8 = (ᲈᛴᛷᛵ) this.ᲈᛵᲇᛶ;
        int i = r8.ᛲᛶᲀᲀ;
        ᲈᲇᛱᛵ r6 = this.ᲁᲈᲁᛶ;
        Iterator it = r6.ᲁᲈᛳᛸ.iterator();
        int i2 = 0;
        int i3 = -1;
        while (it.hasNext()) {
            int i4 = ((ᲈᲇᛱᛵ) it.next()).ᛲᛲᛸᲈ;
            if (i3 == -1 || i4 < i3) {
                i3 = i4;
            }
            if (i2 < i4) {
                i2 = i4;
            }
        }
        if (i == 0 || i == 2) {
            r6.ᛸᛲᛵᲁ(i3 + r8.ᛷᛵᲈᛱ);
        } else {
            r6.ᛸᛲᛵᲁ(i2 + r8.ᛷᛵᲈᛱ);
        }
    }

    @Override // yyds.ᛵᲇᛷᲀ
    public final boolean ᛷᲈᛸᲀ() {
        return false;
    }

    @Override // yyds.ᛵᲇᛷᲀ
    public final void ᛸᛲᛵᲁ() {
        ᛷᛶᲈᛲ r0 = this.ᲈᛵᲇᛶ;
        if (r0 instanceof ᲈᛴᛷᛵ) {
            ᲈᲇᛱᛵ r1 = this.ᲁᲈᲁᛶ;
            r1.ᲈᛵᲇᛶ = true;
            ArrayList arrayList = r1.ᲁᲈᛳᛸ;
            ᲈᛴᛷᛵ r2 = (ᲈᛴᛷᛵ) r0;
            int i = r2.ᛲᛶᲀᲀ;
            boolean z = r2.ᲇᲀᛵᛴ;
            int i2 = 0;
            if (i == 0) {
                r1.ᲇᛸᛵᛶ = 4;
                while (i2 < r2.ᛲᛸᛱᛷ) {
                    ᛷᛶᲈᛲ r3 = r2.ᛸᛸᛶᲈ[i2];
                    if (z || r3.ᲇᛴᲈᲈ != 8) {
                        ᲈᲇᛱᛵ r4 = r3.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ;
                        r4.ᛷᲈᛸᲀ.add(r1);
                        arrayList.add(r4);
                    }
                    i2++;
                }
                ᛶᛲᲁᲀ(this.ᲈᛵᲇᛶ.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ);
                ᛶᛲᲁᲀ(this.ᲈᛵᲇᛶ.ᛸᛲᛵᲁ.ᛸᛳᛱᛷ);
                return;
            }
            if (i == 1) {
                r1.ᲇᛸᛵᛶ = 5;
                while (i2 < r2.ᛲᛸᛱᛷ) {
                    ᛷᛶᲈᛲ r5 = r2.ᛸᛸᛶᲈ[i2];
                    if (z || r5.ᲇᛴᲈᲈ != 8) {
                        ᲈᲇᛱᛵ r6 = r5.ᛸᛲᛵᲁ.ᛸᛳᛱᛷ;
                        r6.ᛷᲈᛸᲀ.add(r1);
                        arrayList.add(r6);
                    }
                    i2++;
                }
                ᛶᛲᲁᲀ(this.ᲈᛵᲇᛶ.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ);
                ᛶᛲᲁᲀ(this.ᲈᛵᲇᛶ.ᛸᛲᛵᲁ.ᛸᛳᛱᛷ);
                return;
            }
            if (i == 2) {
                r1.ᲇᛸᛵᛶ = 6;
                while (i2 < r2.ᛲᛸᛱᛷ) {
                    ᛷᛶᲈᛲ r7 = r2.ᛸᛸᛶᲈ[i2];
                    if (z || r7.ᲇᛴᲈᲈ != 8) {
                        ᲈᲇᛱᛵ r8 = r7.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ;
                        r8.ᛷᲈᛸᲀ.add(r1);
                        arrayList.add(r8);
                    }
                    i2++;
                }
                ᛶᛲᲁᲀ(this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ);
                ᛶᛲᲁᲀ(this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᛸᛳᛱᛷ);
                return;
            }
            if (i == 3) {
                r1.ᲇᛸᛵᛶ = 7;
                while (i2 < r2.ᛲᛸᛱᛷ) {
                    ᛷᛶᲈᛲ r9 = r2.ᛸᛸᛶᲈ[i2];
                    if (z || r9.ᲇᛴᲈᲈ != 8) {
                        ᲈᲇᛱᛵ r10 = r9.ᲇᛸᛵᛶ.ᛸᛳᛱᛷ;
                        r10.ᛷᲈᛸᲀ.add(r1);
                        arrayList.add(r10);
                    }
                    i2++;
                }
                ᛶᛲᲁᲀ(this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ);
                ᛶᛲᲁᲀ(this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᛸᛳᛱᛷ);
            }
        }
    }

    @Override // yyds.ᛵᲇᛷᲀ
    public final void ᲇᛸᛵᛶ() {
        ᛷᛶᲈᛲ r0 = this.ᲈᛵᲇᛶ;
        if (r0 instanceof ᲈᛴᛷᛵ) {
            int i = ((ᲈᛴᛷᛵ) r0).ᛲᛶᲀᲀ;
            ᲈᲇᛱᛵ r3 = this.ᲁᲈᲁᛶ;
            if (i == 0 || i == 1) {
                r0.ᲇᛳᛸᛱ = r3.ᛲᛲᛸᲈ;
            } else {
                r0.ᛷᲇᛲᛷ = r3.ᛲᛲᛸᲈ;
            }
        }
    }
}
