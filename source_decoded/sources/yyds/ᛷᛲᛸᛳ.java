package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛲᛸᛳ {
    public static final /* synthetic */ int ᲁᛱᲇᛳ = 0;
    public final boolean ᛲᛲᛸᲈ;
    public final boolean ᛴᛱᛲᛵ;
    public String ᛶᛲᲁᲀ;
    public final boolean ᛶᛴᛵᲁ;
    public final boolean ᛷᲈᛸᲀ;
    public final int ᛸᛲᛵᲁ;
    public final int ᛸᛳᛱᛷ;
    public final boolean ᲀᛵᛵᲁ;
    public final boolean ᲁᲈᛳᛸ;
    public final int ᲁᲈᲁᛶ;
    public final int ᲇᛲᛲᛳ;
    public final boolean ᲇᛸᛵᛶ;
    public final boolean ᲈᛵᲇᛶ;

    static {
        ᛴᛳᛳᛵ r0 = ᛱᲀᲈᛵ.ᛴᛱᛲᛵ;
        ᛵᲀᲈᲈ r1 = ᛵᲀᲈᲈ.ᛸᛳᛱᛷ;
        long j = ᛱᲀᲈᛵ.ᲈᛵᲇᛶ(ᛴᛸᛳᛶ.ᛶᛱᛳᛸ(Integer.MAX_VALUE, r1), r1);
        if (j >= 0) {
            return;
        }
        ᛱᛶᲁᛸ.ᛴᛱᛲᛵ(j, "maxStale < 0: ");
    }

    public ᛷᛲᛸᛳ(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str) {
        this.ᛶᛴᛵᲁ = z;
        this.ᲈᛵᲇᛶ = z2;
        this.ᲇᛲᛲᛳ = i;
        this.ᛸᛲᛵᲁ = i2;
        this.ᲇᛸᛵᛶ = z3;
        this.ᛴᛱᛲᛵ = z4;
        this.ᛲᛲᛸᲈ = z5;
        this.ᲁᲈᲁᛶ = i3;
        this.ᛸᛳᛱᛷ = i4;
        this.ᲀᛵᛵᲁ = z6;
        this.ᛷᲈᛸᲀ = z7;
        this.ᲁᲈᛳᛸ = z8;
        this.ᛶᛲᲁᲀ = str;
    }

    public final String toString() {
        String str = this.ᛶᛲᲁᲀ;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.ᛶᛴᛵᲁ) {
            sb.append("no-cache, ");
        }
        if (this.ᲈᛵᲇᛶ) {
            sb.append("no-store, ");
        }
        int i = this.ᲇᛲᛲᛳ;
        if (i != -1) {
            sb.append("max-age=");
            sb.append(i);
            sb.append(", ");
        }
        int i2 = this.ᛸᛲᛵᲁ;
        if (i2 != -1) {
            sb.append("s-maxage=");
            sb.append(i2);
            sb.append(", ");
        }
        if (this.ᲇᛸᛵᛶ) {
            sb.append("private, ");
        }
        if (this.ᛴᛱᛲᛵ) {
            sb.append("public, ");
        }
        if (this.ᛲᛲᛸᲈ) {
            sb.append("must-revalidate, ");
        }
        int i3 = this.ᲁᲈᲁᛶ;
        if (i3 != -1) {
            sb.append("max-stale=");
            sb.append(i3);
            sb.append(", ");
        }
        int i4 = this.ᛸᛳᛱᛷ;
        if (i4 != -1) {
            sb.append("min-fresh=");
            sb.append(i4);
            sb.append(", ");
        }
        if (this.ᲀᛵᛵᲁ) {
            sb.append("only-if-cached, ");
        }
        if (this.ᛷᲈᛸᲀ) {
            sb.append("no-transform, ");
        }
        if (this.ᲁᲈᛳᛸ) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        String string = sb.toString();
        this.ᛶᛲᲁᲀ = string;
        return string;
    }
}
