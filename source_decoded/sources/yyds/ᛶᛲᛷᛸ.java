package yyds;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛲᛷᛸ {
    public final Serializable ᛴᛱᛲᛵ;
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final ᛴᛲᛱᛷ ᛸᛲᛵᲁ;
    public final ᛴᛲᛱᛷ ᲇᛲᛲᛳ;
    public final ᛴᛲᛱᛷ ᲇᛸᛵᛶ;
    public final ᛴᛲᛱᛷ ᲈᛵᲇᛶ;

    /* JADX WARN: Multi-variable type inference failed */
    public ᛶᛲᛷᛸ(ᛶᛲᛷᛸ[] r6) {
        byte b = 0;
        this.ᛶᛴᛵᲁ = (byte) 0;
        this.ᛴᛱᛲᛵ = r6;
        int length = r6.length;
        ᛴᛲᛱᛷ[] r1 = new ᛴᛲᛱᛷ[length];
        for (int i = 0; i < length; i++) {
            r1[i] = ((ᛶᛲᛷᛸ[]) this.ᛴᛱᛲᛵ)[i].ᲈᛵᲇᛶ();
        }
        byte b2 = 1;
        this.ᲈᛵᲇᛶ = new ᛴᛲᛱᛷ(new ᲁᛱᲁᛱ(r1, b), (byte) 1);
        int length2 = ((ᛶᛲᛷᛸ[]) this.ᛴᛱᛲᛵ).length;
        ᛴᛲᛱᛷ[] r2 = new ᛴᛲᛱᛷ[length2];
        for (int i2 = 0; i2 < length2; i2++) {
            r2[i2] = ((ᛶᛲᛷᛸ[]) this.ᛴᛱᛲᛵ)[i2].ᛸᛲᛵᲁ();
        }
        this.ᲇᛲᛲᛳ = new ᛴᛲᛱᛷ(new ᛲᲈᛸᛱ(r2, b), (byte) 0);
        int length3 = ((ᛶᛲᛷᛸ[]) this.ᛴᛱᛲᛵ).length;
        ᛴᛲᛱᛷ[] r3 = new ᛴᛲᛱᛷ[length3];
        for (int i3 = 0; i3 < length3; i3++) {
            r3[i3] = ((ᛶᛲᛷᛸ[]) this.ᛴᛱᛲᛵ)[i3].ᲇᛲᛲᛳ();
        }
        this.ᛸᛲᛵᲁ = new ᛴᛲᛱᛷ(new ᲁᛱᲁᛱ(r3, b2), (byte) 1);
        int length4 = ((ᛶᛲᛷᛸ[]) this.ᛴᛱᛲᛵ).length;
        ᛴᛲᛱᛷ[] r4 = new ᛴᛲᛱᛷ[length4];
        for (int i4 = 0; i4 < length4; i4++) {
            r4[i4] = ((ᛶᛲᛷᛸ[]) this.ᛴᛱᛲᛵ)[i4].ᛶᛴᛵᲁ();
        }
        this.ᲇᛸᛵᛶ = new ᛴᛲᛱᛷ(new ᛲᲈᛸᛱ(r4, b2), (byte) 0);
    }

    public final String toString() {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj = this.ᛴᛱᛲᛵ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ᲁᲇᲁᲈ.ᲀᛷᛲᲈ((ᛶᛲᛷᛸ[]) obj, null, 57);
            default:
                return "RectRulers(" + ((String) obj) + ')';
        }
    }

    public final ᛴᛲᛱᛷ ᛶᛴᛵᲁ() {
        byte b = this.ᛶᛴᛵᲁ;
        return this.ᲇᛸᛵᛶ;
    }

    public final ᛴᛲᛱᛷ ᛸᛲᛵᲁ() {
        byte b = this.ᛶᛴᛵᲁ;
        return this.ᲇᛲᛲᛳ;
    }

    public final ᛴᛲᛱᛷ ᲇᛲᛲᛳ() {
        byte b = this.ᛶᛴᛵᲁ;
        return this.ᛸᛲᛵᲁ;
    }

    public final ᛴᛲᛱᛷ ᲈᛵᲇᛶ() {
        byte b = this.ᛶᛴᛵᲁ;
        return this.ᲈᛵᲇᛶ;
    }

    public ᛶᛲᛷᛸ(String str) {
        this.ᛶᛴᛵᲁ = (byte) 1;
        this.ᛴᛱᛲᛵ = str;
        this.ᲈᛵᲇᛶ = new ᛴᛲᛱᛷ(null, (byte) 1);
        this.ᲇᛲᛲᛳ = new ᛴᛲᛱᛷ(null, (byte) 0);
        this.ᛸᛲᛵᲁ = new ᛴᛲᛱᛷ(null, (byte) 1);
        this.ᲇᛸᛵᛶ = new ᛴᛲᛱᛷ(null, (byte) 0);
    }
}
