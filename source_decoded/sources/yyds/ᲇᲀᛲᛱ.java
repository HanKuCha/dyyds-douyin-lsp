package yyds;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲀᛲᛱ {
    public boolean ᛲᛲᛸᲈ;
    public Bundle ᛴᛱᛲᛵ;
    public final ᲇᲇᲈᲀ ᛶᛴᛵᲁ;
    public final ᛴᲀᛶᛷ ᛸᛲᛵᲁ;
    public boolean ᲁᲈᲁᛶ;
    public final ᛲᛸᛲᲈ ᲇᛲᛲᛳ = new ᛲᛸᛲᲈ(16);
    public boolean ᲇᛸᛵᛶ;
    public final ᛷᲀᛴᛱ ᲈᛵᲇᛶ;

    public ᲇᲀᛲᛱ(ᲇᲇᲈᲀ r1, ᛷᲀᛴᛱ r2) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
        long[] jArr = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ;
        this.ᛸᛲᛵᲁ = new ᛴᲀᛶᛷ();
        this.ᲁᲈᲁᛶ = true;
    }

    public final void ᛶᛴᛵᲁ() {
        ᲇᲇᲈᲀ r0 = this.ᛶᛴᛵᲁ;
        if (r0.ᲇᛸᛵᛶ().ᛲᛲᛸᲈ != ᲀᲈᛳᛸ.ᛲᛲᛸᲈ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Restarter must be created only during owner's initialization stage");
        } else {
            if (this.ᲇᛸᛵᛶ) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("SavedStateRegistry was already attached.");
                return;
            }
            this.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ();
            r0.ᲇᛸᛵᛶ().ᛶᛴᛵᲁ(new ᲇᲇᛲᛸ() { // from class: yyds.ᛱᲈᛱᛶ
                @Override // yyds.ᲇᲇᛲᛸ
                public final void ᲇᛸᛵᛶ(ᛴᛶᛲᛲ r1, ᛶᛴᛳᛲ r2) {
                    ᛶᛴᛳᛲ r3 = ᛶᛴᛳᛲ.ON_START;
                    ᲇᲀᛲᛱ r4 = this.ᛴᛱᛲᛵ;
                    if (r2 == r3) {
                        r4.ᲁᲈᲁᛶ = true;
                    } else if (r2 == ᛶᛴᛳᛲ.ON_STOP) {
                        r4.ᲁᲈᲁᛶ = false;
                    }
                }
            });
            this.ᲇᛸᛵᛶ = true;
        }
    }
}
