package yyds;

import android.app.Dialog;
import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛸᛴᲁ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Serializable ᛶᛲᲁᲀ;
    public final /* synthetic */ int ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ = 0;
    public final /* synthetic */ Serializable ᲁᛱᲇᛳ;
    public final /* synthetic */ Object ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛱᛸᛴᲁ(ᲇᛱᛳᛶ r2, String str, String str2, long j, ᛲᛲᛷ r7) {
        super(2, r7);
        this.ᲁᲈᛳᛸ = r2;
        this.ᛶᛲᲁᲀ = str;
        this.ᲁᛱᲇᛳ = str2;
        this.ᛷᲈᛸᲀ = (int) j;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) throws IOException {
        byte b = this.ᲀᛵᛵᲁ;
        int i = this.ᛷᲈᛸᲀ;
        Serializable serializable = this.ᲁᛱᲇᛳ;
        Serializable serializable2 = this.ᛶᛲᲁᲀ;
        Object obj2 = this.ᲁᲈᛳᛸ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛷᛳᛳᲀ r0 = new ᛷᛳᛳᲀ((Context) obj2, i, new ᲀᛶᛱᲀ((AtomicBoolean) serializable2, (AtomicReference) serializable, (byte) 13));
                Dialog dialog = r0.ᛸᛲᛵᲁ;
                if (!dialog.isShowing()) {
                    dialog.show();
                }
                return r0;
            default:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᲇᛱᛳᛶ r8 = (ᲇᛱᛳᛶ) obj2;
                int i2 = 0;
                String str = ᲇᛱᛳᛶ.ᛶᛱᛳᛸ(((ᲈᛳᲁᲀ) r8.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ + '/' + ((String) serializable2) + '/' + ((String) serializable), false);
                String str2 = ᲁᛸᛵᛴ.ᲇᛸᛵᛶ(-676749951635456L, str, -940667102040064L);
                if (str2.length() != 0) {
                    int length = str2.length();
                    int i3 = 0;
                    while (i3 < length) {
                        int i4 = i3 + 2000;
                        if (i4 > length) {
                            i4 = length;
                        }
                        String strSubstring = str2.substring(i3, i4);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i3 = i4;
                    }
                }
                ᲁᛴᛷᛳ r9 = r8.ᛳᲈᲁᛲ();
                r9.getClass();
                Map map = Collections.EMPTY_MAP;
                String[] strArr = new String[map.size() << 1];
                for (Map.Entry entry : map.entrySet()) {
                    String str3 = (String) entry.getKey();
                    String str4 = (String) entry.getValue();
                    String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str3).toString();
                    String string2 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str4).toString();
                    ᛸᲁᛴᛵ.ᛵᲇᛴᲇ(string);
                    ᛸᲁᛴᛵ.ᛸᛴᲈᛳ(string2, string);
                    strArr[i2] = string;
                    strArr[i2 + 1] = string2;
                    i2 += 2;
                }
                ᛲᛷᛷᲈ r1 = new ᛲᛷᛷᲈ((byte) 8);
                r1.ᲁᛱᲇᛳ(str);
                r1.ᛸᛳᛱᛷ("GET", null);
                ᲇᛳᛵᛶ r10 = new ᲇᛳᛵᛶ((byte) 3);
                ᲁᛱᛶᛶ.ᛶᛱᛸᛲ(r10.ᛶᛴᛵᲁ, strArr);
                r1.ᛸᛳᛱᛷ = r10;
                ᛵᛳᛴᛳ r11 = new ᛵᛳᛴᛳ(r1);
                ᛷᛳᛱᲁ r12 = r9.ᛶᛴᛵᲁ;
                r12.getClass();
                ᛸᲈᛸᛷ r13 = new ᛸᛸᲇᛴ(r12, r11).ᛸᛲᛵᲁ();
                ᲁᛱᛶᛷ.ᛶᲈᛸ(r13);
                InputStream inputStream = r13.ᲁᲈᛳᛸ.ᲈᛵᲇᛶ();
                try {
                    String str5 = ᛸᲁᛴᛵ.ᲀᲈᛳᲁ(new InputStreamReader(new ᲇᲀᛱᛳ(inputStream, i), ᛱᛶᛵᛷ.ᛶᛴᛵᲁ));
                    inputStream.close();
                    return str5;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(inputStream, th);
                        throw th2;
                    }
                }
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛷᲈᛱᲈ r3 = (ᛷᲈᛱᲈ) obj;
        ᛲᛲᛷ r4 = (ᛲᛲᛷ) obj2;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
        }
        return ((ᛱᛸᛴᲁ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r12) {
        byte b = this.ᲀᛵᛵᲁ;
        Serializable serializable = this.ᲁᛱᲇᛳ;
        Serializable serializable2 = this.ᛶᛲᲁᲀ;
        Object obj2 = this.ᲁᲈᛳᛸ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛱᛸᛴᲁ((Context) obj2, this.ᛷᲈᛸᲀ, (AtomicBoolean) serializable2, (AtomicReference) serializable, r12);
            default:
                return new ᛱᛸᛴᲁ((ᲇᛱᛳᛶ) obj2, (String) serializable2, (String) serializable, this.ᛷᲈᛸᲀ, r12);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛱᛸᛴᲁ(Context context, int i, AtomicBoolean atomicBoolean, AtomicReference atomicReference, ᛲᛲᛷ r6) {
        super(2, r6);
        this.ᲁᲈᛳᛸ = context;
        this.ᛷᲈᛸᲀ = i;
        this.ᛶᛲᲁᲀ = atomicBoolean;
        this.ᲁᛱᲇᛳ = atomicReference;
    }
}
