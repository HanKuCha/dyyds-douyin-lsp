package yyds;

import android.database.sqlite.SQLiteDatabase;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲁᲁᲁ implements Closeable {
    public final SQLiteDatabase ᛴᛱᛲᛵ;
    public static final String[] ᛲᛲᛸᲈ = new String[0];
    public static final ᲀᛳᲈᲈ ᲁᲈᲁᛶ = ᲈᲀᛳᛷ.ᲈᛶᛱᛳ(2, new ᛸᛴᛴᲁ(8));
    public static final ᲀᛳᲈᲈ ᛸᛳᛱᛷ = ᲈᲀᛳᛷ.ᲈᛶᛱᛳ(2, new ᛸᛴᛴᲁ(9));

    public ᛶᲁᲁᲁ(SQLiteDatabase sQLiteDatabase) {
        this.ᛴᛱᛲᛵ = sQLiteDatabase;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.ᛴᛱᛲᛵ.close();
    }

    public final boolean isOpen() {
        return this.ᛴᛱᛲᛵ.isOpen();
    }

    public final boolean ᛴᛱᛲᛵ() {
        return this.ᛴᛱᛲᛵ.inTransaction();
    }

    public final void ᛸᛲᛵᲁ() {
        this.ᛴᛱᛲᛵ.endTransaction();
    }

    public final void ᲀᛵᛵᲁ() {
        this.ᛴᛱᛲᛵ.setTransactionSuccessful();
    }

    public final void ᲇᛲᛲᛳ() {
        this.ᛴᛱᛲᛵ.beginTransactionNonExclusive();
    }

    public final void ᲇᛸᛵᛶ(String str) {
        this.ᛴᛱᛲᛵ.execSQL(str);
    }

    public final void ᲈᛵᲇᛶ() {
        this.ᛴᛱᛲᛵ.beginTransaction();
    }
}
