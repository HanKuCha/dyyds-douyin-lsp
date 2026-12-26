package yyds;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲀᛸᛴ extends ᛷᛱᲁᛵ {
    public byte[][] ᛶᛲᲁᲀ;
    public double[] ᛷᲈᛸᲀ;
    public int[] ᛸᛳᛱᛷ;
    public long[] ᲀᛵᛵᲁ;
    public Cursor ᲁᛱᲇᛳ;
    public String[] ᲁᲈᛳᛸ;

    public ᲈᲀᛸᛴ(ᛶᲁᲁᲁ r1, String str) {
        super(r1, str);
        this.ᛸᛳᛱᛷ = new int[0];
        this.ᲀᛵᛵᲁ = new long[0];
        this.ᛷᲈᛸᲀ = new double[0];
        this.ᲁᲈᛳᛸ = new String[0];
        this.ᛶᛲᲁᲀ = new byte[0][];
    }

    public static void ᲇᲈᛱᛵ(Cursor cursor, int i) {
        if (i < 0 || i >= cursor.getColumnCount()) {
            ᛶᛱᛱᛸ.ᛵᲇᛴᲇ(25, "column index out of range");
            throw null;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (!this.ᲁᲈᲁᛶ) {
            ᲀᛵᛵᲁ();
            this.ᛸᛳᛱᛷ = new int[0];
            this.ᲀᛵᛵᲁ = new long[0];
            this.ᛷᲈᛸᲀ = new double[0];
            this.ᲁᲈᛳᛸ = new String[0];
            this.ᛶᛲᲁᲀ = new byte[0][];
            ᲇᛸᛵᛶ();
        }
        this.ᲁᲈᲁᛶ = true;
    }

    @Override // yyds.ᛷᛱᲁᛵ
    public final int getColumnCount() {
        ᲀᛵᛵᲁ();
        ᛲᛴᲁᛷ();
        Cursor cursor = this.ᲁᛱᲇᛳ;
        if (cursor != null) {
            return cursor.getColumnCount();
        }
        return 0;
    }

    @Override // yyds.ᛷᛱᲁᛵ
    public final String getColumnName(int i) {
        ᲀᛵᛵᲁ();
        ᛲᛴᲁᛷ();
        Cursor cursor = this.ᲁᛱᲇᛳ;
        if (cursor != null) {
            ᲇᲈᛱᛵ(cursor, i);
            return cursor.getColumnName(i);
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Required value was null.");
        return null;
    }

    @Override // yyds.ᛷᛱᲁᛵ
    public final long getLong(int i) {
        ᲀᛵᛵᲁ();
        Cursor cursor = this.ᲁᛱᲇᛳ;
        if (cursor != null) {
            ᲇᲈᛱᛵ(cursor, i);
            return cursor.getLong(i);
        }
        ᛶᛱᛱᛸ.ᛵᲇᛴᲇ(21, "no row");
        throw null;
    }

    @Override // yyds.ᛷᛱᲁᛵ
    public final boolean isNull(int i) {
        ᲀᛵᛵᲁ();
        Cursor cursor = this.ᲁᛱᲇᛳ;
        if (cursor != null) {
            ᲇᲈᛱᛵ(cursor, i);
            return cursor.isNull(i);
        }
        ᛶᛱᛱᛸ.ᛵᲇᛴᲇ(21, "no row");
        throw null;
    }

    public final void ᛲᛴᲁᛷ() {
        if (this.ᲁᛱᲇᛳ == null) {
            ᲁᲀᛵᲀ r0 = new ᲁᲀᛵᲀ(this, false);
            ᛶᲁᲁᲁ r1 = this.ᛴᛱᛲᛵ;
            r1.getClass();
            final ᛲᲁᲈᛵ r2 = new ᛲᲁᲈᛵ(r0, (byte) 1);
            this.ᲁᛱᲇᛳ = r1.ᛴᛱᛲᛵ.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: yyds.ᲁᛶᛵᛶ
                @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
                public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                    return (Cursor) r2.ᲀᛵᛵᲁ(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
                }
            }, ((ᲈᲀᛸᛴ) r0.ᛴᛱᛲᛵ).ᛲᛲᛸᲈ, ᛶᲁᲁᲁ.ᛲᛲᛸᲈ, null);
        }
    }

    @Override // yyds.ᛷᛱᲁᛵ
    public final boolean ᛴᛱᛲᛵ() {
        ᲀᛵᛵᲁ();
        ᛲᛴᲁᛷ();
        Cursor cursor = this.ᲁᛱᲇᛳ;
        if (cursor != null) {
            return cursor.moveToNext();
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Required value was null.");
        return false;
    }

    @Override // yyds.ᛷᛱᲁᛵ
    public final String ᛸᛲᛵᲁ(int i) {
        ᲀᛵᛵᲁ();
        Cursor cursor = this.ᲁᛱᲇᛳ;
        if (cursor != null) {
            ᲇᲈᛱᛵ(cursor, i);
            return cursor.getString(i);
        }
        ᛶᛱᛱᛸ.ᛵᲇᛴᲇ(21, "no row");
        throw null;
    }

    @Override // yyds.ᛷᛱᲁᛵ
    public final void ᛸᛳᛱᛷ(int i) {
        ᲀᛵᛵᲁ();
        ᲁᛱᲇᛳ(5, i);
        this.ᛸᛳᛱᛷ[i] = 5;
    }

    public final void ᲁᛱᲇᛳ(int i, int i2) {
        int i3 = i2 + 1;
        int[] iArr = this.ᛸᛳᛱᛷ;
        if (iArr.length < i3) {
            this.ᛸᛳᛱᛷ = Arrays.copyOf(iArr, i3);
        }
        if (i == 1) {
            long[] jArr = this.ᲀᛵᛵᲁ;
            if (jArr.length < i3) {
                this.ᲀᛵᛵᲁ = Arrays.copyOf(jArr, i3);
                return;
            }
            return;
        }
        if (i == 2) {
            double[] dArr = this.ᛷᲈᛸᲀ;
            if (dArr.length < i3) {
                this.ᛷᲈᛸᲀ = Arrays.copyOf(dArr, i3);
                return;
            }
            return;
        }
        if (i == 3) {
            String[] strArr = this.ᲁᲈᛳᛸ;
            if (strArr.length < i3) {
                this.ᲁᲈᛳᛸ = (String[]) Arrays.copyOf(strArr, i3);
                return;
            }
            return;
        }
        if (i == 4) {
            byte[][] bArr = this.ᛶᛲᲁᲀ;
            if (bArr.length < i3) {
                this.ᛶᛲᲁᲀ = (byte[][]) Arrays.copyOf(bArr, i3);
            }
        }
    }

    @Override // yyds.ᛷᛱᲁᛵ
    public final void ᲁᛵᲀᛵ(int i, long j) {
        ᲀᛵᛵᲁ();
        ᲁᛱᲇᛳ(1, i);
        this.ᛸᛳᛱᛷ[i] = 1;
        this.ᲀᛵᛵᲁ[i] = j;
    }

    @Override // yyds.ᛷᛱᲁᛵ
    public final void ᲇᛸᛵᛶ() {
        ᲀᛵᛵᲁ();
        Cursor cursor = this.ᲁᛱᲇᛳ;
        if (cursor != null) {
            cursor.close();
        }
        this.ᲁᛱᲇᛳ = null;
    }

    @Override // yyds.ᛷᛱᲁᛵ
    public final void ᲈᛵᲇᛶ(int i, String str) {
        ᲀᛵᛵᲁ();
        ᲁᛱᲇᛳ(3, i);
        this.ᛸᛳᛱᛷ[i] = 3;
        this.ᲁᲈᛳᛸ[i] = str;
    }
}
