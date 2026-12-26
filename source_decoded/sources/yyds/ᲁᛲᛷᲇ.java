package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛲᛷᲇ {
    public static final ᛸᲈᛴᛸ ᛲᛲᛸᲈ;
    public static final ᲁᛲᛷᲇ ᛴᛱᛲᛵ;
    public static final ᲁᛲᛷᲇ ᛸᛲᛵᲁ;
    public static final boolean ᲁᲈᲁᛶ;
    public static final ᲁᛲᛷᲇ ᲇᛸᛵᛶ;
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public static final ᲁᛲᛷᲇ ᲈᛵᲇᛶ = new ᲁᛲᛷᲇ(2);
    public static final ᲁᛲᛷᲇ ᲇᛲᛲᛳ = new ᲁᛲᛷᲇ(0);

    static {
        ᲁᛲᛷᲇ r0 = new ᲁᛲᛷᲇ((byte) 1);
        ᛸᛲᛵᲁ = r0;
        ᲇᛸᛵᛶ = new ᲁᛲᛷᲇ((byte) 3);
        ᛴᛱᛲᛵ = r0;
        ᛲᛲᛸᲈ = ᛸᲈᛴᛸ.ᛶᛴᛵᲁ(r0, "com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy");
        ᲁᲈᲁᛶ = true;
    }

    public /* synthetic */ ᲁᛲᛷᲇ(byte b) {
        this.ᛶᛴᛵᲁ = b;
    }

    public final int ᛶᛴᛵᲁ(int i, int i2, int i3, int i4) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (ᲈᛵᲇᛶ(i, i2, i3, i4) != 1.0f) {
                    return ᲈᛵᲇᛶ.ᛶᛴᛵᲁ(i, i2, i3, i4);
                }
                return 2;
            case 1:
                return 2;
            case 2:
                return !ᲁᲈᲁᛶ ? 1 : 2;
            default:
                return 2;
        }
    }

    public final float ᲈᛵᲇᛶ(int i, int i2, int i3, int i4) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return Math.min(1.0f, ᲈᛵᲇᛶ.ᲈᛵᲇᛶ(i, i2, i3, i4));
            case 1:
                return Math.max(i3 / i, i4 / i2);
            case 2:
                if (ᲁᲈᲁᛶ) {
                    return Math.min(i3 / i, i4 / i2);
                }
                int iMax = Math.max(i2 / i4, i / i3);
                if (iMax != 0) {
                    return 1.0f / Integer.highestOneBit(iMax);
                }
                return 1.0f;
            default:
                return 1.0f;
        }
    }
}
