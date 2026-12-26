package yyds;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲇᛱᲇ implements ᲇᛲᛷᛱ, ᲁᛴᲁᛱ {
    public final ᛷᛴᛴᛷ ᛲᛲᛸᲈ;
    public final List ᛴᛱᛲᛵ;
    public volatile ᲀᛱᛸᛷ ᛶᛲᲁᲀ;
    public List ᛷᲈᛸᲀ;
    public int ᛸᛳᛱᛷ = -1;
    public ᲀᛱᲀᲀ ᲀᛵᛵᲁ;
    public File ᲁᛱᲇᛳ;
    public int ᲁᲈᛳᛸ;
    public final ᲈᲈᛱᛳ ᲁᲈᲁᛶ;

    public ᛳᲇᛱᲇ(List list, ᛷᛴᛴᛷ r3, ᲈᲈᛱᛳ r4) {
        this.ᛴᛱᛲᛵ = list;
        this.ᛲᛲᛸᲈ = r3;
        this.ᲁᲈᲁᛶ = r4;
    }

    @Override // yyds.ᲇᛲᛷᛱ
    public final void cancel() {
        ᲀᛱᛸᛷ r0 = this.ᛶᛲᲁᲀ;
        if (r0 != null) {
            r0.ᲈᛵᲇᛶ.cancel();
        }
    }

    @Override // yyds.ᲁᛴᲁᛱ
    public final void ᛴᛱᛲᛵ(Object obj) {
        this.ᲁᲈᲁᛶ.ᲈᛵᲇᛶ(this.ᲀᛵᛵᲁ, obj, this.ᛶᛲᲁᲀ.ᲈᛵᲇᛶ, 3, this.ᲀᛵᛵᲁ);
    }

    @Override // yyds.ᲇᛲᛷᛱ
    public final boolean ᛸᛲᛵᲁ() {
        while (true) {
            List list = this.ᛷᲈᛸᲀ;
            boolean z = false;
            if (list != null && this.ᲁᲈᛳᛸ < list.size()) {
                this.ᛶᛲᲁᲀ = null;
                while (!z && this.ᲁᲈᛳᛸ < this.ᛷᲈᛸᲀ.size()) {
                    List list2 = this.ᛷᲈᛸᲀ;
                    int i = this.ᲁᲈᛳᛸ;
                    this.ᲁᲈᛳᛸ = i + 1;
                    ᛲᲇᛶᛲ r0 = (ᛲᲇᛶᛲ) list2.get(i);
                    File file = this.ᲁᛱᲇᛳ;
                    ᛷᛴᛴᛷ r4 = this.ᛲᛲᛸᲈ;
                    this.ᛶᛲᲁᲀ = r0.ᛶᛴᛵᲁ(file, r4.ᲇᛸᛵᛶ, r4.ᛴᛱᛲᛵ, r4.ᛸᛳᛱᛷ);
                    if (this.ᛶᛲᲁᲀ != null && this.ᛲᛲᛸᲈ.ᲇᛲᛲᛳ(this.ᛶᛲᲁᲀ.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ()) != null) {
                        this.ᛶᛲᲁᲀ.ᲈᛵᲇᛶ.ᛸᛲᛵᲁ(this.ᛲᛲᛸᲈ.ᛲᛴᲁᛷ, this);
                        z = true;
                    }
                }
                return z;
            }
            int i2 = this.ᛸᛳᛱᛷ + 1;
            this.ᛸᛳᛱᛷ = i2;
            if (i2 >= this.ᛴᛱᛲᛵ.size()) {
                return false;
            }
            ᲀᛱᲀᲀ r1 = (ᲀᛱᲀᲀ) this.ᛴᛱᛲᛵ.get(this.ᛸᛳᛱᛷ);
            ᛷᛴᛴᛷ r3 = this.ᛲᛲᛸᲈ;
            File file2 = r3.ᲁᲈᲁᛶ.ᛶᛴᛵᲁ().ᲇᛲᛲᛳ(new ᛵᲇᛸᲁ(r1, r3.ᲁᛱᲇᛳ));
            this.ᲁᛱᲇᛳ = file2;
            if (file2 != null) {
                this.ᲀᛵᛵᲁ = r1;
                this.ᛷᲈᛸᲀ = this.ᛲᛲᛸᲈ.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ().ᛴᛱᛲᛵ(file2);
                this.ᲁᲈᛳᛸ = 0;
            }
        }
    }

    @Override // yyds.ᲁᛴᲁᛱ
    public final void ᲇᛲᛲᛳ(Exception exc) {
        this.ᲁᲈᲁᛶ.ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ, exc, this.ᛶᛲᲁᲀ.ᲈᛵᲇᛶ, 3);
    }
}
