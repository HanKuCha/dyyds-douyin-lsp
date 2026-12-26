package yyds;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛳᛶ {
    public final int ᛴᛱᛲᛵ;
    public final Uri ᛶᛴᛵᲁ;
    public final boolean ᛸᛲᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final String ᲇᛸᛵᛶ;
    public final int ᲈᛵᲇᛶ;

    public ᛳᛳᛶ(String str, String str2) {
        this.ᛶᛴᛵᲁ = new Uri.Builder().scheme("systemfont").authority(str).build();
        this.ᲈᛵᲇᛶ = 0;
        this.ᲇᛲᛲᛳ = 400;
        this.ᛸᛲᛵᲁ = false;
        this.ᲇᛸᛵᛶ = str2;
        this.ᛴᛱᛲᛵ = 0;
    }

    public ᛳᛳᛶ(Uri uri, int i, int i2, boolean z, String str, int i3) {
        uri.getClass();
        this.ᛶᛴᛵᲁ = uri;
        this.ᲈᛵᲇᛶ = i;
        this.ᲇᛲᛲᛳ = i2;
        this.ᛸᛲᛵᲁ = z;
        this.ᲇᛸᛵᛶ = str;
        this.ᛴᛱᛲᛵ = i3;
    }
}
