package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public enum ᛴᛳᲁᛱ {
    ᲁᲈᛳᛸ("完整备份", "backup", "zip", "application/zip", true, true),
    ᛶᛲᲁᲀ("配置备份", "config", "json", "application/json", true, false),
    ᲁᛱᲇᛳ("插眼备份", "ward", "json", "application/json", false, true);

    public final String ᛲᛲᛸᲈ;
    public final String ᛴᛱᛲᛵ;
    public final boolean ᛷᲈᛸᲀ;
    public final String ᛸᛳᛱᛷ;
    public final boolean ᲀᛵᛵᲁ;
    public final String ᲁᲈᲁᛶ;

    ᛴᛳᲁᛱ(String str, String str2, String str3, String str4, boolean z, boolean z2) {
        this.ᛴᛱᛲᛵ = str;
        this.ᛲᛲᛸᲈ = str2;
        this.ᲁᲈᲁᛶ = str3;
        this.ᛸᛳᛱᛷ = str4;
        this.ᲀᛵᛵᲁ = z;
        this.ᛷᲈᛸᲀ = z2;
    }
}
