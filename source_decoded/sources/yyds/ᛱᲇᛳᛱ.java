package yyds;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲇᛳᛱ implements ᛴᛴᲁᛲ {
    public static final String[] ᛸᛳᛱᛷ = {"_data"};
    public final Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᛱᲇᛳᛱ(Object obj, Object obj2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
    }

    private final void ᛲᛲᛸᲈ() {
    }

    private final void ᛴᛱᛲᛵ() {
    }

    private final void ᛸᛳᛱᛷ() {
    }

    private final void ᲁᲈᲁᛶ() {
    }

    private final void ᲇᛲᛲᛳ() {
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void cancel() {
        byte b = this.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final Class ᛶᛴᛵᲁ() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return File.class;
            case 1:
                return ((ᛳᛱᛲᲇ) this.ᲁᲈᲁᛶ).ᛶᛴᛵᲁ();
            default:
                return InputStream.class;
        }
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void ᛸᛲᛵᲁ(ᲁᛱᲀᛳ r8, ᲁᛴᲁᛱ r9) {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ContentResolver contentResolver = ((Context) obj).getContentResolver();
                Uri uri = (Uri) this.ᲁᲈᲁᛶ;
                Cursor cursorQuery = contentResolver.query(uri, ᛸᛳᛱᛷ, null, null, null);
                String string = null;
                if (cursorQuery != null) {
                    try {
                        string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                        cursorQuery.close();
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                    break;
                }
                if (!TextUtils.isEmpty(string)) {
                    r9.ᛴᛱᛲᛵ(new File(string));
                    return;
                }
                r9.ᲇᛲᛲᛳ(new FileNotFoundException("Failed to find file path for: " + uri));
                return;
            case 1:
                r9.ᛴᛱᛲᛵ(((ᛳᛱᛲᲇ) this.ᲁᲈᲁᛶ).ᛲᛲᛸᲈ((byte[]) obj));
                return;
            default:
                try {
                    ByteArrayInputStream byteArrayInputStream = ᛱᲇᛵ.ᛸᛳᛱᛷ((String) obj);
                    this.ᲁᲈᲁᛶ = byteArrayInputStream;
                    r9.ᛴᛱᛲᛵ(byteArrayInputStream);
                    return;
                } catch (IllegalArgumentException e) {
                    r9.ᲇᛲᛲᛳ(e);
                    return;
                }
        }
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final int ᲇᛸᛵᛶ() {
        byte b = this.ᛴᛱᛲᛵ;
        return 1;
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void ᲈᛵᲇᛶ() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
            case 1:
                break;
            default:
                try {
                    ((ByteArrayInputStream) this.ᲁᲈᲁᛶ).close();
                } catch (IOException unused) {
                    return;
                }
                break;
        }
    }

    public ᛱᲇᛳᛱ(String str, ᛱᲇᛵ r2) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        this.ᛲᛲᛸᲈ = str;
    }
}
