package yyds;

import com.ss.android.ugc.awemes.WardDatabase_Impl;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛲᛲᛵ {
    public final Object ᛲᛲᛸᲈ;
    public final ᛸᛴᛴᲁ ᛴᛱᛲᛵ;
    public final WardDatabase_Impl ᛶᛴᛵᲁ;
    public final ReentrantLock ᛸᛲᛵᲁ;
    public final LinkedHashMap ᲇᛲᛲᛳ;
    public final ᛸᛴᛴᲁ ᲇᛸᛵᛶ;
    public final ᛸᲀᲁᛳ ᲈᛵᲇᛶ;

    public ᛷᛲᛲᛵ(WardDatabase_Impl wardDatabase_Impl, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String... strArr) {
        this.ᛶᛴᛵᲁ = wardDatabase_Impl;
        boolean z = wardDatabase_Impl.ᲀᛵᛵᲁ;
        ᛶᛲᲈᲈ r1 = new ᛶᛲᲈᲈ(1, this, ᛷᛲᛲᛵ.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0, (byte) 27);
        ᛸᲀᲁᛳ r12 = new ᛸᲀᲁᛳ();
        r12.ᲈᛵᲇᛶ = wardDatabase_Impl;
        r12.ᲇᛲᛲᛳ = linkedHashMap;
        r12.ᛶᛴᛵᲁ = z;
        r12.ᲇᛸᛵᛶ = r1;
        r12.ᛸᛳᛱᛷ = new AtomicBoolean(false);
        r12.ᲀᛵᛵᲁ = new ᲁᛲᛷᲁ((byte) 28);
        r12.ᛸᛲᛵᲁ = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.ROOT;
            String lowerCase = str.toLowerCase(locale);
            ((LinkedHashMap) r12.ᛸᛲᛵᲁ).put(lowerCase, Integer.valueOf(i));
            String str2 = (String) ((LinkedHashMap) r12.ᲇᛲᛲᛳ).get(strArr[i]);
            String lowerCase2 = str2 != null ? str2.toLowerCase(locale) : null;
            if (lowerCase2 != null) {
                lowerCase = lowerCase2;
            }
            strArr2[i] = lowerCase;
        }
        r12.ᛴᛱᛲᛵ = strArr2;
        for (Map.Entry entry : ((LinkedHashMap) r12.ᲇᛲᛲᛳ).entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = str3.toLowerCase(locale2);
            if (((LinkedHashMap) r12.ᛸᛲᛵᲁ).containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                LinkedHashMap linkedHashMap3 = (LinkedHashMap) r12.ᛸᛲᛵᲁ;
                linkedHashMap3.put(lowerCase4, ᛲᲈᛴᛵ.ᛲᛲᛸᲈ(linkedHashMap3, lowerCase3));
            }
        }
        r12.ᛲᛲᛸᲈ = new ᛲᛳᲁᲈ(((String[]) r12.ᛴᛱᛲᛵ).length);
        r12.ᲁᲈᲁᛶ = new ᛷᛲᛴᛵ(((String[]) r12.ᛴᛱᛲᛵ).length);
        this.ᲈᛵᲇᛶ = r12;
        this.ᲇᛲᛲᛳ = new LinkedHashMap();
        this.ᛸᛲᛵᲁ = new ReentrantLock();
        new AtomicInteger(0);
        this.ᲇᛸᛵᛶ = new ᛸᛴᛴᲁ(this, (byte) 21);
        this.ᛴᛱᛲᛵ = new ᛸᛴᛴᲁ(this, (byte) 22);
        Collections.newSetFromMap(new IdentityHashMap());
        this.ᛲᛲᛸᲈ = new Object();
        r12.ᲀᛵᛵᲁ = new ᛷᲀᛴᛱ(this, (byte) 13);
    }

    public final Object ᛶᛴᛵᲁ(ᛸᛶᛶᛳ r2) throws Throwable {
        if (((AtomicBoolean) this.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ.ᛸᛳᛱᛷ).get()) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Database is closed");
            return null;
        }
        Object obj = this.ᲈᛵᲇᛶ.ᲁᲈᲁᛶ(r2);
        return obj == ᛱᲇᛶ.ᛴᛱᛲᛵ ? obj : ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }
}
