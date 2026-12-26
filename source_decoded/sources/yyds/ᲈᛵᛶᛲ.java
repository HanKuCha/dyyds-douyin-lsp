package yyds;

import android.database.sqlite.SQLiteDatabase;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛵᛶᛲ extends ᛷᛱᲁᛵ {
    public final int ᛸᛳᛱᛷ;

    public ᲈᛵᛶᛲ(ᛶᲁᲁᲁ r1, String str, int i) {
        super(r1, str);
        this.ᛸᛳᛱᛷ = i;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.ᲁᲈᲁᛶ = true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0052  */
    @Override // yyds.ᛷᛱᲁᛵ
    public final boolean ᛴᛱᛲᛵ() throws IllegalAccessException, InvocationTargetException {
        int i = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(this.ᛸᛳᛱᛷ);
        ᛶᲁᲁᲁ r6 = this.ᛴᛱᛲᛵ;
        if (i == 0) {
            r6.ᲀᛵᛵᲁ();
            r6.ᛸᛲᛵᲁ();
        } else if (i == 1) {
            r6.ᛸᛲᛵᲁ();
        } else if (i == 2) {
            r6.ᲈᛵᲇᛶ();
        } else if (i == 3) {
            r6.ᲇᛲᛲᛳ();
        } else {
            if (i != 4) {
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return false;
            }
            SQLiteDatabase sQLiteDatabase = r6.ᛴᛱᛲᛵ;
            ᲀᛳᲈᲈ r3 = ᛶᲁᲁᲁ.ᛸᛳᛱᛷ;
            if (((Method) r3.getValue()) != null) {
                ᲀᛳᲈᲈ r4 = ᛶᲁᲁᲁ.ᲁᲈᲁᛶ;
                if (((Method) r4.getValue()) != null) {
                    Method method = (Method) r3.getValue();
                    Object objInvoke = ((Method) r4.getValue()).invoke(sQLiteDatabase, null);
                    if (objInvoke != null) {
                        method.invoke(objInvoke, 0, null, 0, null);
                    } else {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Required value was null.");
                    }
                } else {
                    r6.ᲈᛵᲇᛶ();
                }
            } else {
                r6.ᲈᛵᲇᛶ();
            }
        }
        return false;
    }
}
