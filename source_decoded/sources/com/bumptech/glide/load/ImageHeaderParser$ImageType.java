package com.bumptech.glide.load;

import yyds.ᛱᲇᲁ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public enum ImageHeaderParser$ImageType {
    GIF(true),
    JPEG(false),
    RAW(false),
    PNG_A(true),
    PNG(false),
    WEBP_A(true),
    WEBP(false),
    ANIMATED_WEBP(true),
    AVIF(true),
    ANIMATED_AVIF(true),
    HEIF(true),
    ANIMATED_HEIF(true),
    UNKNOWN(false);

    public final boolean ᛴᛱᛲᛵ;

    ImageHeaderParser$ImageType(boolean z) {
        this.ᛴᛱᛲᛵ = z;
    }

    public boolean hasAlpha() {
        return this.ᛴᛱᛲᛵ;
    }

    public boolean isWebp() {
        int i = ᛱᲇᲁ.ᛶᛴᛵᲁ[ordinal()];
        return i == 1 || i == 2 || i == 3;
    }
}
