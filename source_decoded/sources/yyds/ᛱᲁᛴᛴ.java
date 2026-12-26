package yyds;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲁᛴᛴ {
    public final /* synthetic */ ᲇᛸᲀᛶ ᛲᛲᛸᲈ;
    public ᲀᲇᲈ ᛴᛱᛲᛵ;
    public final String ᛶᛴᛵᲁ;
    public final File[] ᛸᛲᛵᲁ;
    public final File[] ᲇᛲᛲᛳ;
    public boolean ᲇᛸᛵᛶ;
    public final long[] ᲈᛵᲇᛶ;

    public ᛱᲁᛴᛴ(ᲇᛸᲀᛶ r7, String str) {
        this.ᛲᛲᛸᲈ = r7;
        this.ᛶᛴᛵᲁ = str;
        int i = r7.ᲁᲈᛳᛸ;
        File file = r7.ᛴᛱᛲᛵ;
        this.ᲈᛵᲇᛶ = new long[i];
        if (r7.ᛶᛲᲁᲀ) {
            this.ᲇᛲᛲᛳ = new File[i];
            this.ᛸᛲᛵᲁ = new File[i];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i2 = 0; i2 < i; i2++) {
                sb.append(i2);
                this.ᲇᛲᛲᛳ[i2] = new File(file, sb.toString());
                sb.append(".tmp");
                this.ᛸᛲᛵᲁ[i2] = new File(file, sb.toString());
                sb.setLength(length);
            }
        }
    }

    public final File ᛶᛴᛵᲁ(int i) {
        File[] fileArr = this.ᲇᛲᛲᛳ;
        if (fileArr != null) {
            return fileArr[i];
        }
        return new File(this.ᛲᛲᛸᲈ.ᛴᛱᛲᛵ, this.ᛶᛴᛵᲁ + "." + i);
    }

    public final String ᲇᛲᛲᛳ() {
        StringBuilder sb = new StringBuilder();
        for (long j : this.ᲈᛵᲇᛶ) {
            sb.append(' ');
            sb.append(j);
        }
        return sb.toString();
    }

    public final File ᲈᛵᲇᛶ(int i) {
        File[] fileArr = this.ᛸᛲᛵᲁ;
        if (fileArr != null) {
            return fileArr[i];
        }
        return new File(this.ᛲᛲᛸᲈ.ᛴᛱᛲᛵ, this.ᛶᛴᛵᲁ + "." + i + ".tmp");
    }
}
