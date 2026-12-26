package yyds;

import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛸᛷᛷᛳ extends IOException {
    public ᛸᛷᛷᛳ(File file, File file2, String str) {
        StringBuilder sb = new StringBuilder(file.toString());
        if (file2 != null) {
            sb.append(" -> " + file2);
        }
        sb.append(": ".concat(str));
        super(sb.toString());
    }

    public ᛸᛷᛷᛳ(String str, int i, IOException iOException) {
        super(str + ", status code: " + i, iOException);
    }
}
