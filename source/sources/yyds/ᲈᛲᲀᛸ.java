package yyds;

import android.content.Context;
import com.android.NativeUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class ᲈᛲᲀᛸ extends ᛳᛲᛴᲀ {
    public static final ᲈᛲᲀᛸ ᛲᛲᛸᲈ;
    public static final ConcurrentHashMap ᛲᛴᲁᛷ;
    public static final ConcurrentHashMap ᛵᛷᛶ;
    public static final List ᛵᲇᛴᲇ;
    public static final AtomicBoolean ᛶᛲᲁᲀ;
    public static final AtomicBoolean ᛷᲈᛸᲀ;
    public static final ConcurrentHashMap.KeySetView ᛸᛳᛱᛷ;
    public static final ConcurrentHashMap ᛸᛳᛶᲁ;
    public static final ConcurrentHashMap.KeySetView ᲀᛵᛵᲁ;
    public static final AtomicBoolean ᲁᛱᲇᛳ;
    public static final ConcurrentHashMap ᲁᛵᲀᛵ;
    public static final AtomicInteger ᲁᲈᛳᛸ;
    public static final ConcurrentHashMap.KeySetView ᲁᲈᲁᛶ;
    public static final ConcurrentHashMap ᲇᲈᛱᛵ;
    public static volatile Context ᲈᛶᛱᛳ;

    static {
        NativeUtil.classesInit0(17);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1114767896350720L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1114823730925568L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1114918220206080L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1115012709486592L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1115111493734400L);
        ᛲᛲᛸᲈ = new ᲈᛲᲀᛸ();
        ᲁᲈᲁᛶ = ConcurrentHashMap.newKeySet();
        ᛸᛳᛱᛷ = ConcurrentHashMap.newKeySet();
        ᲀᛵᛵᲁ = ConcurrentHashMap.newKeySet();
        ᛷᲈᛸᲀ = new AtomicBoolean(false);
        ᲁᲈᛳᛸ = new AtomicInteger(-1);
        ᛶᛲᲁᲀ = new AtomicBoolean(false);
        ᲁᛱᲇᛳ = new AtomicBoolean(false);
        ᛲᛴᲁᛷ = new ConcurrentHashMap();
        ᲇᲈᛱᛵ = new ConcurrentHashMap();
        ᛵᛷᛶ = new ConcurrentHashMap();
        ᛸᛳᛶᲁ = new ConcurrentHashMap();
        ᲁᛵᲀᛵ = new ConcurrentHashMap();
        ᛵᲇᛴᲇ = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1115154443407360L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1115201688047616L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1115287587393536L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1115373486739456L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1115407846477824L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1115463681052672L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1115523810594816L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1115579645169664L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1115674134450176L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1115729969025024L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1115768623730688L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1115828753272832L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1115863113011200L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1115875997913088L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1115897472749568L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1115957602291712L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1116047796604928L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1116064976474112L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1116095041245184L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1116129400983552L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1116155170787328L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1116193825492992L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1116223890264064L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1116284019806208L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1116326969479168L));
    }

    public static native void ᛲᲁᛷᛶ(Aweme aweme, boolean z);

    public static native int ᛳᛱᲈᛳ(Object obj);

    public static native void ᛳᲁᲇ(Object obj, String str);

    public static native void ᛴᛸᲁᛷ(String str);

    public static native boolean ᛵᛸᛵᛴ();

    public static native void ᛶᛱᛸᛲ(Object obj, String str, String str2);

    public static native boolean ᛶᛲᲈᲈ(Object obj, String str, String str2);

    public static native void ᛶᛵ(int i);

    public static native ArrayList ᛶᛷᛷᛶ(Object obj);

    public static native Integer ᛷᲀᛴᛱ();

    public static native ᲇᲀᛶᛲ ᛷᲀᛸᛶ(Object obj, ᛳᲀᛴᛱ r1, ᛲᛷᛳᲀ r2);

    public static native void ᛷᲇᛲᛷ(Object obj, String str, String str2, long j);

    public static native ᛳᛳᲀᛲ ᛸᛲᲁᲀ(Aweme aweme);

    public static native String ᲀᛱᛶ(Object obj, String str, ᛶᛲᛲᛸ r2);

    public static native boolean ᲀᛷᛲᲈ(Object obj, Object obj2, ᛲᛷᛳᲀ r2);

    public static native boolean ᲁᛱᲀᲈ();

    public static native boolean ᲇᛱᲈᛵ(String str);

    public static native String ᲇᛳᛸᛱ(Object obj);

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();

    public final native void ᛵᛱᛲᛴ();

    public final native long ᛶᲈᛸ(String str);

    public final native String ᲀᲈᛳᲁ(String str);

    public final native void ᲁᛳᛵᲀ(String str, Boolean bool, ConcurrentHashMap concurrentHashMap, String str2);
}
