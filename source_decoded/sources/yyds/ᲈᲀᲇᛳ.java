package yyds;

import com.ss.android.ugc.awemes.WardDatabase;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲀᲇᛳ {
    public final WardDatabase ᛶᛴᛵᲁ;
    public final ᲀᛷᲇᛵ ᲈᛵᲇᛶ = new ᲀᛷᲇᛵ((byte) 20);
    public final ᛲᛸᛲᲈ ᲇᛲᛲᛳ = new ᛲᛸᛲᲈ((byte) 20);

    public ᲈᲀᲇᛳ(WardDatabase wardDatabase) {
        this.ᛶᛴᛵᲁ = wardDatabase;
    }

    public final void ᛶᛴᛵᲁ() {
        ((Number) ᛸᛴᛷᛷ.ᛸᛳᛶᲁ(this.ᛶᛴᛵᲁ, new ᛱᲈᛳᛸ("DELETE FROM ward_items", (byte) 15))).intValue();
    }
}
