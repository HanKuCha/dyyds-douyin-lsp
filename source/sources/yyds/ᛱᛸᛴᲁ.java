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
/* JADX INFO: loaded from: classes.dex */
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
                ᲀᛶᛱᲀ r9 = new ᲀᛶᛱᲀ(serializable2, serializable, (byte) 13);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-344714619916288L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-344748979654656L);
                ᛷᛳᛳᲀ r0 = new ᛷᛳᛳᲀ((Context) obj2, i, r9);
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
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if (str2.length() != 0) {
                    int length = str2.length();
                    int i3 = 0;
                    while (i3 < length) {
                        int i4 = i3 + 2000;
                        if (i4 > length) {
                            i4 = length;
                        }
                        String strSubstring = str2.substring(i3, i4);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i3 = i4;
                    }
                }
                ᲁᛴᛷᛳ r10 = r8.ᛳᲈᲁᛲ();
                r10.getClass();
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
                ᲇᛳᛵᛶ r11 = new ᲇᛳᛵᛶ((byte) 3);
                ᲁᛱᛶᛶ.ᛶᛱᛸᛲ(r11.ᛶᛴᛵᲁ, strArr);
                r1.ᛸᛳᛱᛷ = r11;
                ᛵᛳᛴᛳ r12 = new ᛵᛳᛴᛳ(r1);
                ᛷᛳᛱᲁ r13 = r10.ᛶᛴᛵᲁ;
                r13.getClass();
                ᛸᲈᛸᛷ r14 = new ᛸᛸᲇᛴ(r13, r12).ᛸᛲᛵᲁ();
                ᲁᛱᛶᛷ.ᛶᲈᛸ(r14);
                InputStream inputStream = r14.ᲁᲈᛳᛸ.ᲈᛵᲇᛶ();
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
