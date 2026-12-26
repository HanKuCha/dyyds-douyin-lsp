package yyds;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛸᛲᛸ implements ᛴᛴᲁᛲ {
    public final Comparable ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public Object ᛸᛳᛱᛷ;
    public final Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᲁᛸᛲᛸ(Comparable comparable, Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = comparable;
        this.ᲁᲈᲁᛶ = obj;
    }

    private final void ᛲᛲᛸᲈ() {
    }

    private final void ᛴᛱᛲᛵ() {
    }

    public static ᲁᛸᛲᛸ ᲇᛲᛲᛳ(Context context, Uri uri, ᲇᛴᛳᛶ r5) {
        return new ᲁᛸᛲᛸ(uri, new ᛶᛴᛲᲀ(com.bumptech.glide.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(context).ᲁᲈᲁᛶ.ᛶᛴᛵᲁ().ᲇᛸᛵᛶ(), r5, com.bumptech.glide.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(context).ᛸᛳᛱᛷ, context.getContentResolver()), (byte) 1);
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void cancel() {
        byte b = this.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final Class ᛶᛴᛵᲁ() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᛵᛳᛷᛷ) this.ᲁᲈᲁᛶ).ᛶᛴᛵᲁ();
            default:
                return InputStream.class;
        }
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void ᛸᛲᛵᲁ(ᲁᛱᲀᛳ r3, ᲁᛴᲁᛱ r4) throws Throwable {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                try {
                    Object obj = ((ᛵᛳᛷᛷ) this.ᲁᲈᲁᛶ).ᲇᲈᛱᛵ((File) this.ᛲᛲᛸᲈ);
                    this.ᛸᛳᛱᛷ = obj;
                    r4.ᛴᛱᛲᛵ(obj);
                } catch (FileNotFoundException e) {
                    if (Log.isLoggable("FileLoader", 3)) {
                        Log.d("FileLoader", "Failed to open file", e);
                    }
                    r4.ᲇᛲᛲᛳ(e);
                    return;
                }
                break;
            default:
                try {
                    InputStream inputStream = ᲁᲈᲁᛶ();
                    this.ᛸᛳᛱᛷ = inputStream;
                    r4.ᛴᛱᛲᛵ(inputStream);
                } catch (FileNotFoundException e2) {
                    if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                        Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e2);
                    }
                    r4.ᲇᛲᛲᛳ(e2);
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b A[PHI: r6
  0x002b: PHI (r6v4 android.database.Cursor) = (r6v3 android.database.Cursor), (r6v10 android.database.Cursor) binds: [B:23:0x0050, B:7:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0041 A[Catch: all -> 0x00e3, TRY_LEAVE, TryCatch #6 {all -> 0x00e3, blocks: (B:6:0x001c, B:8:0x0022, B:20:0x003b, B:22:0x0041), top: B:79:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x009a  */
    /* JADX WARN: Code duplicated, block: B:40:0x009e  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:22:0x0041, please report this as an issue */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00e4: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:229), block:B:61:0x00e4 */
    public final InputStream ᲁᲈᲁᛶ() throws Throwable {
        SecurityException e;
        Cursor cursor;
        Cursor cursor2;
        String string;
        InputStream inputStreamOpenInputStream;
        int i;
        File file;
        ᛶᛴᛲᲀ r0 = (ᛶᛴᛲᲀ) this.ᲁᲈᲁᛶ;
        ContentResolver contentResolver = (ContentResolver) r0.ᛸᛳᛱᛷ;
        Uri uri = (Uri) this.ᛲᛲᛸᲈ;
        Cursor cursor3 = null;
        inputStreamOpenInputStream = null;
        InputStream inputStreamOpenInputStream2 = null;
        try {
            try {
                try {
                    try {
                        cursor2 = ((ᲇᛴᛳᛶ) r0.ᛲᛲᛸᲈ).ᛷᲈᛸᲀ(uri);
                        if (cursor2 != null) {
                            try {
                                if (cursor2.moveToFirst()) {
                                    string = cursor2.getString(0);
                                    cursor2.close();
                                } else {
                                    cursor2.close();
                                    string = null;
                                }
                            } catch (SecurityException e2) {
                                e = e2;
                                if (Log.isLoggable("ThumbStreamOpener", 3)) {
                                    Log.d("ThumbStreamOpener", "Failed to query for thumbnail for Uri: " + uri, e);
                                }
                                if (cursor2 != null) {
                                }
                                string = null;
                                if (TextUtils.isEmpty(string)) {
                                    inputStreamOpenInputStream = null;
                                } else {
                                    file = new File(string);
                                    if (file.exists()) {
                                        inputStreamOpenInputStream = null;
                                    } else {
                                        inputStreamOpenInputStream = null;
                                    }
                                }
                                if (inputStreamOpenInputStream != null) {
                                    try {
                                        try {
                                            inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                                            i = ᲁᛲᲇᛳ.ᛷᲈᛸᲀ((ArrayList) r0.ᲀᛵᛵᲁ, inputStreamOpenInputStream2, (ᛶᛸᲀᲀ) r0.ᲁᲈᲁᛶ);
                                            if (inputStreamOpenInputStream2 != null) {
                                                try {
                                                    inputStreamOpenInputStream2.close();
                                                } catch (IOException unused) {
                                                }
                                            }
                                        } catch (IOException | NullPointerException e3) {
                                            if (Log.isLoggable("ThumbStreamOpener", 3)) {
                                                Log.d("ThumbStreamOpener", "Failed to open uri: " + uri, e3);
                                            }
                                            if (inputStreamOpenInputStream2 != null) {
                                                try {
                                                    inputStreamOpenInputStream2.close();
                                                } catch (IOException unused2) {
                                                }
                                            }
                                            i = -1;
                                            if (i != -1) {
                                                return new ᛶᛱᲀᛸ(inputStreamOpenInputStream, i);
                                            }
                                            return inputStreamOpenInputStream;
                                        }
                                    } catch (Throwable th) {
                                        if (inputStreamOpenInputStream2 != null) {
                                            try {
                                                inputStreamOpenInputStream2.close();
                                            } catch (IOException unused3) {
                                            }
                                        }
                                        throw th;
                                    }
                                } else {
                                    i = -1;
                                }
                                if (i != -1) {
                                    return new ᛶᛱᲀᛸ(inputStreamOpenInputStream, i);
                                }
                                return inputStreamOpenInputStream;
                            }
                        } else {
                            string = null;
                        }
                    } catch (SecurityException e4) {
                        e = e4;
                        cursor2 = null;
                        if (Log.isLoggable("ThumbStreamOpener", 3)) {
                            Log.d("ThumbStreamOpener", "Failed to query for thumbnail for Uri: " + uri, e);
                        }
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        string = null;
                        if (TextUtils.isEmpty(string)) {
                            file = new File(string);
                            if (file.exists()) {
                                inputStreamOpenInputStream = null;
                            } else {
                                inputStreamOpenInputStream = null;
                            }
                        } else {
                            inputStreamOpenInputStream = null;
                        }
                        if (inputStreamOpenInputStream != null) {
                            inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                            i = ᲁᛲᲇᛳ.ᛷᲈᛸᲀ((ArrayList) r0.ᲀᛵᛵᲁ, inputStreamOpenInputStream2, (ᛶᛸᲀᲀ) r0.ᲁᲈᲁᛶ);
                            if (inputStreamOpenInputStream2 != null) {
                                inputStreamOpenInputStream2.close();
                            }
                        } else {
                            i = -1;
                        }
                        if (i != -1) {
                            return new ᛶᛱᲀᛸ(inputStreamOpenInputStream, i);
                        }
                        return inputStreamOpenInputStream;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor3 = cursor;
                    if (cursor3 != null) {
                        cursor3.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                if (cursor3 != null) {
                    cursor3.close();
                }
                throw th;
            }
        } catch (SecurityException e5) {
            e = e5;
        }
        if (TextUtils.isEmpty(string)) {
            file = new File(string);
            if (file.exists() || 0 >= file.length()) {
                inputStreamOpenInputStream = null;
            } else {
                Uri uriFromFile = Uri.fromFile(file);
                try {
                    inputStreamOpenInputStream = contentResolver.openInputStream(uriFromFile);
                } catch (NullPointerException e6) {
                    throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + uriFromFile).initCause(e6));
                }
            }
        } else {
            inputStreamOpenInputStream = null;
        }
        if (inputStreamOpenInputStream != null) {
            inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
            i = ᲁᛲᲇᛳ.ᛷᲈᛸᲀ((ArrayList) r0.ᲀᛵᛵᲁ, inputStreamOpenInputStream2, (ᛶᛸᲀᲀ) r0.ᲁᲈᲁᛶ);
            if (inputStreamOpenInputStream2 != null) {
                inputStreamOpenInputStream2.close();
            }
        } else {
            i = -1;
        }
        if (i != -1) {
            return new ᛶᛱᲀᛸ(inputStreamOpenInputStream, i);
        }
        return inputStreamOpenInputStream;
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
                Object obj = this.ᛸᛳᛱᛷ;
                if (obj != null) {
                    try {
                        ((ᛵᛳᛷᛷ) this.ᲁᲈᲁᛶ).ᲇᛲᛲᛳ(obj);
                    } catch (IOException unused) {
                        return;
                    }
                }
                break;
            default:
                InputStream inputStream = (InputStream) this.ᛸᛳᛱᛷ;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused2) {
                        return;
                    }
                }
                break;
        }
    }
}
