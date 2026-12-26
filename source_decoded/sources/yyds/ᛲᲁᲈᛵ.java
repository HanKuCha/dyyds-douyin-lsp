package yyds;

import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;
import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛲᲁᲈᛵ implements ᛴᲇᛷᲁ {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛲᲁᲈᛵ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    @Override // yyds.ᛴᲇᛷᲁ
    public final Object ᲀᛵᛵᲁ(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj5 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛴᛶᛳᲈ r5 = (ᛴᛶᛳᲈ) obj5;
                ᛱᛲᛳ r6 = ((ᛷᲇᲀᲈ) r5.ᲇᛸᛵᛶ).ᲈᛵᲇᛶ((ᛸᛵᛶᛳ) obj, (ᛷᛲᲀᛸ) obj2, ((ᲇᛶᛶᛳ) obj3).ᛶᛴᛵᲁ, ((ᛸᛷᛱᛲ) obj4).ᛶᛴᛵᲁ);
                if (r6 instanceof ᛱᛲᛳ) {
                    return (Typeface) r6.ᛴᛱᛲᛵ;
                }
                ᲁᛴᛱᛵ r7 = new ᲁᛴᛱᛵ(r6, r5.ᲀᛵᛵᲁ);
                r5.ᲀᛵᛵᲁ = r7;
                return (Typeface) r7.ᲁᲈᲁᛶ;
            default:
                SQLiteCursorDriver sQLiteCursorDriver = (SQLiteCursorDriver) obj2;
                String str = (String) obj3;
                SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
                ᲀᛴᛸᲀ r8 = new ᲀᛴᛸᲀ(sQLiteQuery);
                ᲈᲀᛸᛴ r9 = (ᲈᲀᛸᛴ) ((ᲁᲀᛵᲀ) obj5).ᛴᛱᛲᛵ;
                int length = r9.ᛸᛳᛱᛷ.length;
                for (int i = 1; i < length; i++) {
                    int i2 = r9.ᛸᛳᛱᛷ[i];
                    if (i2 == 1) {
                        r8.ᲁᛵᲀᛵ(i, r9.ᲀᛵᛵᲁ[i]);
                    } else if (i2 == 2) {
                        r8.ᲁᲈᛳᛸ(i, r9.ᛷᲈᛸᲀ[i]);
                    } else if (i2 == 3) {
                        r8.ᛲᛲᛸᲈ(i, r9.ᲁᲈᛳᛸ[i]);
                    } else if (i2 == 4) {
                        r8.ᛵᲇᛴᲇ(i, r9.ᛶᛲᲁᲀ[i]);
                    } else if (i2 == 5) {
                        r8.ᛸᛳᛱᛷ(i);
                    }
                }
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }
}
