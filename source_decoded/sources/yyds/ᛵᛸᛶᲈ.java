package yyds;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛸᛶᲈ implements ᛴᛴᲁᛲ {
    public static final String[] ᲇᲈᛱᛵ = {"_data"};
    public final ᛲᲇᛶᛲ ᛲᛲᛸᲈ;
    public volatile ᛴᛴᲁᛲ ᛲᛴᲁᛷ;
    public final Context ᛴᛱᛲᛵ;
    public final Class ᛶᛲᲁᲀ;
    public final int ᛷᲈᛸᲀ;
    public final Uri ᛸᛳᛱᛷ;
    public final int ᲀᛵᛵᲁ;
    public volatile boolean ᲁᛱᲇᛳ;
    public final ᛲᛷᛴᛶ ᲁᲈᛳᛸ;
    public final ᛲᲇᛶᛲ ᲁᲈᲁᛶ;

    public ᛵᛸᛶᲈ(Context context, ᛲᲇᛶᛲ r2, ᛲᲇᛶᛲ r3, Uri uri, int i, int i2, ᛲᛷᛴᛶ r7, Class cls) {
        this.ᛴᛱᛲᛵ = context.getApplicationContext();
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = uri;
        this.ᲀᛵᛵᲁ = i;
        this.ᛷᲈᛸᲀ = i2;
        this.ᲁᲈᛳᛸ = r7;
        this.ᛶᛲᲁᲀ = cls;
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void cancel() {
        this.ᲁᛱᲇᛳ = true;
        ᛴᛴᲁᛲ r1 = this.ᛲᛴᲁᛷ;
        if (r1 != null) {
            r1.cancel();
        }
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final Class ᛶᛴᛵᲁ() {
        return this.ᛶᛲᲁᲀ;
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void ᛸᛲᛵᲁ(ᲁᛱᲀᛳ r3, ᲁᛴᲁᛱ r4) throws Throwable {
        try {
            ᛴᛴᲁᛲ r1 = ᲇᛲᛲᛳ();
            if (r1 == null) {
                r4.ᲇᛲᛲᛳ(new IllegalArgumentException("Failed to build fetcher for: " + this.ᛸᛳᛱᛷ));
            } else {
                this.ᛲᛴᲁᛷ = r1;
                if (this.ᲁᛱᲇᛳ) {
                    cancel();
                } else {
                    r1.ᛸᛲᛵᲁ(r3, r4);
                }
            }
        } catch (FileNotFoundException e) {
            r4.ᲇᛲᛲᛳ(e);
        }
    }

    public final ᛴᛴᲁᛲ ᲇᛲᛲᛳ() throws Throwable {
        ᲀᛱᛸᛷ r12;
        Throwable th;
        boolean zIsExternalStorageLegacy = Environment.isExternalStorageLegacy();
        Uri uri = this.ᛸᛳᛱᛷ;
        Cursor cursor = null;
        ᛲᛷᛴᛶ r8 = this.ᲁᲈᛳᛸ;
        int i = this.ᛷᲈᛸᲀ;
        int i2 = this.ᲀᛵᛵᲁ;
        if (zIsExternalStorageLegacy) {
            try {
                Cursor cursorQuery = this.ᛴᛱᛲᛵ.getContentResolver().query(uri, ᲇᲈᛱᛵ, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                            if (TextUtils.isEmpty(string)) {
                                throw new FileNotFoundException("File path was empty in media store for: " + uri);
                            }
                            File file = new File(string);
                            cursorQuery.close();
                            r12 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(file, i2, i, r8);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorQuery;
                        if (cursor == null) {
                            throw th;
                        }
                        cursor.close();
                        throw th;
                    }
                }
                throw new FileNotFoundException("Failed to media store entry for: " + uri);
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            r12 = this.ᲁᲈᲁᛶ.ᛶᛴᛵᲁ(uri, i2, i, r8);
        }
        if (r12 != null) {
            return r12.ᲈᛵᲇᛶ;
        }
        return null;
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final int ᲇᛸᛵᛶ() {
        return 1;
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void ᲈᛵᲇᛶ() {
        ᛴᛴᲁᛲ r0 = this.ᛲᛴᲁᛷ;
        if (r0 != null) {
            r0.ᲈᛵᲇᛶ();
        }
    }
}
