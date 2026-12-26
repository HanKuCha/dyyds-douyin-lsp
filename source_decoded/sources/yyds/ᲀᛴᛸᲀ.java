package yyds;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᲀᛴᛸᲀ implements ᛲᲈᛳᛵ {
    public final SQLiteProgram ᛴᛱᛲᛵ;

    public ᲀᛴᛸᲀ(SQLiteProgram sQLiteProgram) {
        this.ᛴᛱᛲᛵ = sQLiteProgram;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.ᛴᛱᛲᛵ.close();
    }

    @Override // yyds.ᛲᲈᛳᛵ
    public final void ᛲᛲᛸᲈ(int i, String str) {
        this.ᛴᛱᛲᛵ.bindString(i, str);
    }

    @Override // yyds.ᛲᲈᛳᛵ
    public final void ᛵᲇᛴᲇ(int i, byte[] bArr) {
        this.ᛴᛱᛲᛵ.bindBlob(i, bArr);
    }

    @Override // yyds.ᛲᲈᛳᛵ
    public final void ᛸᛳᛱᛷ(int i) {
        this.ᛴᛱᛲᛵ.bindNull(i);
    }

    @Override // yyds.ᛲᲈᛳᛵ
    public final void ᲁᛵᲀᛵ(int i, long j) {
        this.ᛴᛱᛲᛵ.bindLong(i, j);
    }

    @Override // yyds.ᛲᲈᛳᛵ
    public final void ᲁᲈᛳᛸ(int i, double d) {
        this.ᛴᛱᛲᛵ.bindDouble(i, d);
    }
}
