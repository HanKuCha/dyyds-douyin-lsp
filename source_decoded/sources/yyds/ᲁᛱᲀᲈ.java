package yyds;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.android.NativeUtil;
import com.ss.android.ugc.awemes.MainActivity;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲁᛱᲀᲈ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᲁᛱᲀᲈ(MainActivity mainActivity, PackageManager packageManager, LinkedHashMap linkedHashMap) {
        this.ᛴᛱᛲᛵ = (byte) 23;
        this.ᛲᛲᛸᲈ = packageManager;
        this.ᲁᲈᲁᛶ = linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00d0: INVOKE (r1 I:int) = (r4v2 ?? I:long), (r0v52 ?? I:java.lang.String), (r6 I:long) STATIC call: yyds.ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(long, java.lang.String, long):int A[MD:(long, java.lang.String, long):int (m)] (LINE:255), block:B:44:0x00ce */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0159: INVOKE (r1 I:int) = (r4v2 ?? I:long), (r0v50 ?? I:java.lang.String), (r6 I:long) STATIC call: yyds.ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(long, java.lang.String, long):int A[MD:(long, java.lang.String, long):int (m)] (LINE:399), block:B:74:0x0157 */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x01ff: INVOKE (r12 I:int) = (r4v2 ?? I:long), (r11v1 ?? I:java.lang.String), (r6 I:long) STATIC call: yyds.ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(long, java.lang.String, long):int A[MD:(long, java.lang.String, long):int (m)] (LINE:572), block:B:115:0x01fd */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x026a: INVOKE (r6 I:long) STATIC call: yyds.ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(long):java.lang.String A[MD:(long):java.lang.String (m)] (LINE:686), block:B:132:0x0248 */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x02fe: INVOKE (r1 I:int) = (r1v13 ?? I:long), (r0v37 ?? I:java.lang.String), (r6 I:long) STATIC call: yyds.ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(long, java.lang.String, long):int A[MD:(long, java.lang.String, long):int (m)] (LINE:856), block:B:162:0x02e6 */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x035b: INVOKE (r2 I:int) = (r2v5 ?? I:long), (r1v9 ?? I:java.lang.String), (r6 I:long) STATIC call: yyds.ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(long, java.lang.String, long):int A[MD:(long, java.lang.String, long):int (m)] (LINE:963), block:B:177:0x0340 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r15v0, types: [yyds.ᛶᛳᛲᲇ] */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r15v10, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r15v11, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2, types: [long] */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r1v13, types: [long] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v2, types: [int, long] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v8 */
    private final Object ᛶᛴᛵᲁ(Object obj) {
        ?? r15;
        long j;
        ?? r16;
        Object next;
        ᛱᲁᛱᛸ r9;
        int i;
        Object obj2;
        Object objInvoke;
        int i2;
        int i3;
        long j2;
        Object next2;
        Object next3;
        int i4;
        int i5;
        Object obj3;
        Class cls = (Class) this.ᛲᛲᛸᲈ;
        Method method = (Method) this.ᲁᲈᲁᛶ;
        Object obj4 = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(((ᲀᛶᲀᛶ) obj).ᲈᛵᲇᛶ);
        if (obj4 != null) {
            ?? sb = new StringBuilder("直播画质初始化已触发: mode=");
            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
            ?? r4 = ᛷᛸᛵᛴ.ᲈᛴᛸᲀ();
            sb.append(r4);
            String string = sb.toString();
            long j3 = -940602677530624L;
            if (string.length() != 0) {
                int length = string.length();
                int i6 = 0;
                while (i6 < length) {
                    int i7 = i6 + 2000;
                    if (i7 > length) {
                        i7 = length;
                    }
                    String strSubstring = string.substring(i6, i7);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                    i6 = i7;
                }
            }
            ᲁᛵᛵᲈ.ᛲᛲᛸᲈ.getClass();
            int i8 = ᛷᛸᛵᛴ.ᲈᛴᛸᲀ();
            if (i8 != 0) {
                ᛵᛱᲇᲇ r12 = new ᛵᛱᲇᲇ(ᲇᛸᛴᲇ.ᲁᛳᛵᲀ(ᲁᲇᲁᲈ.ᲁᛱᲀᲈ(cls.getDeclaredFields()), new ᲁᛴᛶᛳ((byte) 5)));
                while (true) {
                    boolean zHasNext = r12.hasNext();
                    r15 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                    if (!zHasNext) {
                        j = j3;
                        break;
                    }
                    Field field = (Field) r12.next();
                    field.setAccessible(true);
                    try {
                        Object obj5 = field.get(null);
                        j = j3;
                        try {
                            obj3 = obj5 instanceof List ? (List) obj5 : null;
                        } catch (Throwable th) {
                            th = th;
                            obj3 = new ᛴᲇᛴᛶ(th);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = j3;
                    }
                    if (obj3 instanceof ᛴᲇᛴᛶ) {
                        obj3 = null;
                    }
                    List list = (List) obj3;
                    ?? r17 = r15;
                    if (list != null) {
                        r17 = list;
                    }
                    r15 = ᲈᛴᛱᛵ.ᛷᲇᛲᛷ(r17);
                    if (!r15.isEmpty() && ᲁᛵᛵᲈ.ᲀᛷᛲᲈ(ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(r15)) != null) {
                        break;
                    }
                    j3 = j;
                }
                if (!r15.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = r15.iterator();
                    while (it.hasNext()) {
                        ᛱᲁᛱᛸ r10 = ᲁᛵᛵᲈ.ᲀᛷᛲᲈ(it.next());
                        if (r10 != null) {
                            arrayList.add(r10);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj6 : arrayList) {
                        if (((ᛱᲁᛱᛸ) obj6).ᛸᛲᛵᲁ) {
                            arrayList2.add(obj6);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        arrayList2 = new ArrayList();
                        Iterator it2 = r15.iterator();
                        while (it2.hasNext()) {
                            ᛱᲁᛱᛸ r11 = ᲁᛵᛵᲈ.ᲀᛷᛲᲈ(it2.next());
                            if (r11 != null) {
                                arrayList2.add(r11);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        final byte b = 2;
                        if (i8 != 1) {
                            if (i8 == 2) {
                                Iterator it3 = arrayList2.iterator();
                                if (it3.hasNext()) {
                                    next2 = it3.next();
                                    if (it3.hasNext()) {
                                        int i9 = ((ᛱᲁᛱᛸ) next2).ᲇᛲᛲᛳ;
                                        do {
                                            Object next4 = it3.next();
                                            int i10 = ((ᛱᲁᛱᛸ) next4).ᲇᛲᛲᛳ;
                                            if (i9 < i10) {
                                                next2 = next4;
                                                i9 = i10;
                                            }
                                        } while (it3.hasNext());
                                    }
                                } else {
                                    next2 = null;
                                }
                                r9 = (ᛱᲁᛱᛸ) next2;
                            } else if (i8 != 3) {
                                r16 = r4;
                                r9 = null;
                            } else {
                                Iterator it4 = arrayList2.iterator();
                                if (it4.hasNext()) {
                                    next3 = it4.next();
                                    if (it4.hasNext()) {
                                        int i11 = ((ᛱᲁᛱᛸ) next3).ᲇᛲᛲᛳ;
                                        do {
                                            Object next5 = it4.next();
                                            int i12 = ((ᛱᲁᛱᛸ) next5).ᲇᛲᛲᛳ;
                                            if (i11 > i12) {
                                                i11 = i12;
                                                next3 = next5;
                                            }
                                        } while (it4.hasNext());
                                    }
                                } else {
                                    next3 = null;
                                }
                                r9 = (ᛱᲁᛱᛸ) next3;
                            }
                            r16 = r4;
                        } else {
                            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                            String str = ᛷᛸᛵᛴ.ᛸᲁᲈᲀ();
                            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str) && ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(r4, "直播默认画质: 尚未记忆用户选择", i) != 0) {
                                int length2 = "直播默认画质: 尚未记忆用户选择".length();
                                int i13 = 0;
                                r4 = r4;
                                while (i13 < length2) {
                                    ?? r18 = r4;
                                    int i14 = i13 + 2000;
                                    if (i14 > length2) {
                                        i14 = length2;
                                    }
                                    String strSubstring2 = "直播默认画质: 尚未记忆用户选择".substring(i13, i14);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                                    i13 = i14;
                                    r4 = r18;
                                }
                            }
                            r16 = r4;
                            Iterator it5 = arrayList2.iterator();
                            do {
                                if (!it5.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it5.next();
                            } while (!((ᛱᲁᛱᛸ) next).ᲈᛵᲇᛶ.equals(str));
                            r9 = (ᛱᲁᛱᛸ) next;
                        }
                        if (r9 == null) {
                            StringBuilder sb2 = new StringBuilder("直播默认画质: 没有匹配档位, mode=");
                            ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb2, i8, -1274355996168192L);
                            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                            sb2.append(ᛷᛸᛵᛴ.ᛸᲁᲈᲀ());
                            String string2 = sb2.toString();
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(r16);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                            if (string2.length() != 0) {
                                int length3 = string2.length();
                                int i15 = 0;
                                while (i15 < length3) {
                                    int i16 = i15 + 2000;
                                    if (i16 > length3) {
                                        i16 = length3;
                                    }
                                    String strSubstring3 = string2.substring(i15, i16);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring3);
                                    i15 = i16;
                                }
                            }
                        } else {
                            String str2 = r9.ᲈᛵᲇᛶ;
                            final Class<?> cls2 = r9.ᛶᛴᛵᲁ.getClass();
                            ᛵᛱᲇᲇ r1 = new ᛵᛱᲇᲇ(ᲇᛸᛴᲇ.ᲁᛳᛵᲀ(ᲁᲇᲁᲈ.ᲁᛱᲀᲈ(cls.getDeclaredFields()), new ᲀᛸᲁᛱ() { // from class: yyds.ᛴᛳᛷᲀ
                                static {
                                    NativeUtil.classesInit0(132);
                                }

                                @Override // yyds.ᲀᛸᲁᛱ
                                public final native Object ᲁᲈᲁᛶ(Object obj7);
                            }));
                            do {
                                if (!r1.hasNext()) {
                                    obj2 = null;
                                    break;
                                }
                                Field field2 = (Field) r1.next();
                                field2.setAccessible(true);
                                try {
                                    obj2 = field2.get(null);
                                } catch (Throwable th3) {
                                    obj2 = new ᛴᲇᛴᛶ(th3);
                                }
                                if (obj2 instanceof ᛴᲇᛴᛶ) {
                                    obj2 = null;
                                }
                            } while (obj2 == null);
                            ᛱᲁᛱᛸ r0 = obj2 != null ? ᲁᛵᛵᲈ.ᲀᛷᛲᲈ(obj2) : null;
                            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r0 != null ? r0.ᲈᛵᲇᛶ : null, str2)) {
                                String str3 = "直播默认画质: 当前已是 " + str2 + ", mode=" + i8;
                                if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(r16, str3, i3) != 0) {
                                    int length4 = str3.length();
                                    int i17 = 0;
                                    while (i17 < length4) {
                                        int i18 = i17 + 2000;
                                        if (i18 > length4) {
                                            i18 = length4;
                                        }
                                        String strSubstring4 = str3.substring(i17, i18);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring4);
                                        i17 = i18;
                                    }
                                }
                            } else {
                                try {
                                    objInvoke = method.invoke(null, obj4, str2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1274510614990848L), Boolean.FALSE);
                                } catch (Throwable th4) {
                                    objInvoke = new ᛴᲇᛴᛶ(th4);
                                }
                                if (!(objInvoke instanceof ᛴᲇᛴᛶ)) {
                                    String str4 = "直播默认画质: " + str2 + ", mode=" + i8;
                                    if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str4, i2) != 0) {
                                        int length5 = str4.length();
                                        int i19 = 0;
                                        while (i19 < length5) {
                                            int i20 = i19 + 2000;
                                            if (i20 > length5) {
                                                i20 = length5;
                                            }
                                            String strSubstring5 = str4.substring(i19, i20);
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring5);
                                            i19 = i20;
                                        }
                                    }
                                }
                                Throwable th5 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objInvoke);
                                if (th5 != null) {
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("应用直播默认画质失败", th5);
                                }
                            }
                        }
                    } else if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(r4, "直播默认画质: 无法解析宿主档位", i4) != 0) {
                        int length6 = "直播默认画质: 无法解析宿主档位".length();
                        int i21 = 0;
                        while (i21 < length6) {
                            int i22 = i21 + 2000;
                            if (i22 > length6) {
                                i22 = length6;
                            }
                            String strSubstring6 = "直播默认画质: 无法解析宿主档位".substring(i21, i22);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring6);
                            i21 = i22;
                        }
                    }
                } else if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(r4, "直播默认画质: 宿主未下发可用档位", i5) != 0) {
                    int length7 = "直播默认画质: 宿主未下发可用档位".length();
                    int i23 = 0;
                    while (i23 < length7) {
                        int i24 = i23 + 2000;
                        if (i24 > length7) {
                            i24 = length7;
                        }
                        String strSubstring7 = "直播默认画质: 宿主未下发可用档位".substring(i23, i24);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring7);
                        i23 = i24;
                    }
                }
            }
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    /* JADX WARN: Code duplicated, block: B:238:0x0480  */
    /* JADX WARN: Code duplicated, block: B:246:0x0491  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x00ba A[LOOP:0: B:19:0x0083->B:29:0x00ba, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:376:0x0711 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:377:0x0713  */
    /* JADX WARN: Code duplicated, block: B:381:0x0722 A[Catch: all -> 0x0792, TryCatch #8 {, blocks: (B:379:0x0718, B:381:0x0722, B:382:0x072a), top: B:486:0x0718 }] */
    /* JADX WARN: Code duplicated, block: B:387:0x0736 A[Catch: all -> 0x078f, TryCatch #7 {, blocks: (B:385:0x072e, B:387:0x0736, B:389:0x073e), top: B:484:0x072e }] */
    /* JADX WARN: Code duplicated, block: B:389:0x073e A[Catch: all -> 0x078f, TRY_LEAVE, TryCatch #7 {, blocks: (B:385:0x072e, B:387:0x0736, B:389:0x073e), top: B:484:0x072e }] */
    /* JADX WARN: Code duplicated, block: B:390:0x0743  */
    /* JADX WARN: Code duplicated, block: B:391:0x0745  */
    /* JADX WARN: Code duplicated, block: B:394:0x0749  */
    /* JADX WARN: Code duplicated, block: B:396:0x075a  */
    /* JADX WARN: Code duplicated, block: B:398:0x076a  */
    /* JADX WARN: Code duplicated, block: B:400:0x0773  */
    /* JADX WARN: Code duplicated, block: B:402:0x0779  */
    /* JADX WARN: Code duplicated, block: B:404:0x077d  */
    /* JADX WARN: Code duplicated, block: B:484:0x072e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:486:0x0718 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:498:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:539:0x077e A[SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) throws IllegalAccessException {
        boolean zBooleanValue;
        Object next;
        Object objValueOf;
        Object obj2;
        Object obj3;
        Object obj4;
        WeakHashMap weakHashMap;
        Object obj5;
        Object obj6;
        ᛴᲁᲈᛷ r13;
        boolean z;
        int length;
        int i;
        Object obj7;
        Object obj8;
        Object objInvoke;
        Object obj9;
        Object obj10;
        ViewGroup viewGroup;
        Object objInvoke2;
        Object obj11;
        ᲀᛱᛷᛸ r5;
        Object obj12;
        Object objValueOf2;
        Object obj13;
        PackageInfo packageInfo;
        List list;
        Object obj14;
        byte b = 2;
        boolean z2 = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        boolean z3 = false;
        int i2 = 0;
        int i3 = 0;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛶᛵᲁᛵ) this.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ((ᲇᛳᛷᛸ) this.ᲁᲈᲁᛶ);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 1:
                ᛳᛷᲈᛴ r2 = (ᛳᛷᲈᛴ) this.ᛲᛲᛸᲈ;
                ᲇᲇᛱᛱ r0 = (ᲇᲇᛱᛱ) this.ᲁᲈᲁᛶ;
                z2 = r0.ᛴᛱᛲᛵ || ((ᛵᛶᛸᛶ) obj).ᛴᛸᲁᛷ(r2);
                r0.ᛴᛱᛲᛵ = z2;
                return Boolean.valueOf(!z2);
            case 2:
                ᲈᛱᛴᲀ r3 = (ᲈᛱᛴᲀ) this.ᛲᛲᛸᲈ;
                ᲇᲇᛱᛱ r1 = (ᲇᲇᛱᛱ) this.ᲁᲈᲁᛶ;
                boolean z4 = r1.ᛴᛱᛲᛵ || ((ᛵᛶᛸᛶ) obj).ᛳᲈᲁᛲ(r3);
                r1.ᛴᛱᛲᛵ = z4;
                return Boolean.valueOf(!z4);
            case 3:
                ᲈᲀᲈᲀ r4 = (ᲈᲀᲈᲀ) this.ᛲᛲᛸᲈ;
                ᛳᲇᛱᲀ r6 = (ᛳᛲᲇᲇ) this.ᲁᲈᲁᛶ;
                ᲈᲀᲈᲀ.ᛸᛲᛵᲁ = System.currentTimeMillis();
                r4.ᲇᛲᛲᛳ.ᛴᛱᛲᛵ(((ᲁᲇᲇᛲ) r6).ᛸᛳᛱᛷ, obj);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 4:
                ᛶᲀᛳᛲ r7 = (ᛶᲀᛳᛲ) this.ᛲᛲᛸᲈ;
                Class cls = (Class) this.ᲁᲈᲁᛶ;
                ᛶᲇᲈᛴ r8 = ᛶᲇᲈᛴ.ᛲᛲᛸᲈ;
                if (r7.ᛴᛱᛲᛵ == null) {
                    Class<?> cls2 = obj.getClass();
                    r8.getClass();
                    ᛴᛸᲇᛶ r9 = new ᛴᛸᲇᛶ(ᛶᲇᲈᛴ.ᲀᲈᛳᲁ(cls2));
                    while (r9.hasNext()) {
                        Field field = (Field) r9.next();
                        if (Modifier.isStatic(field.getModifiers()) || field.isSynthetic()) {
                            zBooleanValue = false;
                        } else {
                            try {
                                field.setAccessible(true);
                                Object obj15 = field.get(obj);
                                objValueOf = Boolean.valueOf(ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj15 != null ? obj15.getClass() : null, cls));
                            } catch (Throwable th) {
                                objValueOf = new ᛴᲇᛴᛶ(th);
                            }
                            Boolean bool = Boolean.FALSE;
                            boolean z5 = objValueOf instanceof ᛴᲇᛴᛶ;
                            Object obj16 = objValueOf;
                            if (z5) {
                                obj16 = bool;
                            }
                            zBooleanValue = ((Boolean) obj16).booleanValue();
                        }
                        if (zBooleanValue) {
                            ᛴᛸᲇᛶ r10 = new ᛴᛸᲇᛶ(ᛶᲇᲈᛴ.ᛶᲈᛸ(obj.getClass()));
                            while (true) {
                                if (r10.hasNext()) {
                                    next = r10.next();
                                    Method method = (Method) next;
                                    if (Modifier.isStatic(method.getModifiers()) || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method.getReturnType(), Void.TYPE) || method.getParameterTypes().length != 1 || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method.getParameterTypes()[0], cls)) {
                                    }
                                } else {
                                    next = null;
                                }
                            }
                            Method method2 = (Method) next;
                            if (method2 != null) {
                                r7.ᛴᛱᛲᛵ = new ᲇᲀᛶᛲ(obj, method2);
                            }
                        }
                    }
                }
                return null;
            case 5:
                ᛲᛱᛴᲀ r11 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᛲᛷᛷᲈ r12 = (ᛲᛷᛷᲈ) this.ᛲᛲᛸᲈ;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.ᲁᲈᲁᛶ;
                ᲀᛶᲀᛶ r14 = (ᲀᛶᲀᛶ) obj;
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r14.ᲇᛲᛲᛳ, Boolean.TRUE) && (obj2 = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r14.ᲈᛵᲇᛶ)) != null && (obj3 = r14.ᛶᛴᛵᲁ) != null) {
                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                    boolean zBooleanValue2 = ((Boolean) ᛷᛸᛵᛴ.ᛷᲇᛲᛷ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[48])).booleanValue();
                    ᲀᲈᛶᛵ.ᛲᛲᛸᲈ.getClass();
                    Set set = ᲀᲈᛶᛵ.ᲁᲈᲁᛶ;
                    if ((zBooleanValue2 || (((Field) r12.ᲀᛵᛵᲁ) != null && !set.isEmpty())) && (obj4 = ((Field) r12.ᛲᛲᛸᲈ).get(obj2)) != null) {
                        Object obj17 = ((Field) r12.ᲁᲈᲁᛶ).get(obj4);
                        String str = obj17 instanceof String ? (String) obj17 : null;
                        if (str != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                            if (((Field) r12.ᲀᛵᛵᲁ) != null && !set.isEmpty() && ((Field) r12.ᲀᛵᛵᲁ).getBoolean(obj4)) {
                                Set set2 = set;
                                if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                                    Iterator it = set2.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, (String) it.next(), false)) {
                                            }
                                        } else if (zBooleanValue2) {
                                            synchronized (((WeakHashMap) r12.ᛷᲈᛸᲀ)) {
                                                weakHashMap = (WeakHashMap) r12.ᛷᲈᛸᲀ;
                                                obj5 = weakHashMap.get(obj3);
                                                obj6 = obj5;
                                                if (obj5 == null) {
                                                    ᛴᲁᲈᛷ r15 = new ᛴᲁᲈᛷ();
                                                    weakHashMap.put(obj3, r15);
                                                    obj6 = r15;
                                                }
                                                r13 = (ᛴᲁᲈᛷ) obj6;
                                                synchronized (r13) {
                                                    if (r13.ᲈᛵᲇᛶ.contains(obj2)) {
                                                        z = false;
                                                    } else if (r13.ᛶᛴᛵᲁ.add(str)) {
                                                        r13.ᲈᛵᲇᛶ.add(obj2);
                                                        z = false;
                                                    } else {
                                                        z = true;
                                                    }
                                                    if (z) {
                                                    }
                                                }
                                            }
                                        }
                                        ((Field) r12.ᛸᛳᛱᛷ).setBoolean(obj2, true);
                                        r14.ᲇᛲᛲᛳ = Boolean.TRUE;
                                        if (atomicBoolean.compareAndSet(false, true)) {
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940701461778432L);
                                            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                            if (ᛷᛸᛵᛴ.ᛶᛱᛳᛸ()) {
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                                if ("弹幕逐条过滤已生效".length() != 0) {
                                                    length = "弹幕逐条过滤已生效".length();
                                                    while (i3 < length) {
                                                        i = i3 + 2000;
                                                        if (i > length) {
                                                            i = length;
                                                        }
                                                        String strSubstring = "弹幕逐条过滤已生效".substring(i3, i);
                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                                                        i3 = i;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else if (zBooleanValue2) {
                                    synchronized (((WeakHashMap) r12.ᛷᲈᛸᲀ)) {
                                        weakHashMap = (WeakHashMap) r12.ᛷᲈᛸᲀ;
                                        obj5 = weakHashMap.get(obj3);
                                        obj6 = obj5;
                                        if (obj5 == null) {
                                            ᛴᲁᲈᛷ r16 = new ᛴᲁᲈᛷ();
                                            weakHashMap.put(obj3, r16);
                                            obj6 = r16;
                                        }
                                        r13 = (ᛴᲁᲈᛷ) obj6;
                                        synchronized (r13) {
                                            if (r13.ᲈᛵᲇᛶ.contains(obj2)) {
                                                z = false;
                                            } else if (r13.ᛶᛴᛵᲁ.add(str)) {
                                                r13.ᲈᛵᲇᛶ.add(obj2);
                                                z = false;
                                            } else {
                                                z = true;
                                            }
                                            if (z) {
                                                ((Field) r12.ᛸᛳᛱᛷ).setBoolean(obj2, true);
                                                r14.ᲇᛲᛲᛳ = Boolean.TRUE;
                                                if (atomicBoolean.compareAndSet(false, true)) {
                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940701461778432L);
                                                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                                    if (ᛷᛸᛵᛴ.ᛶᛱᛳᛸ()) {
                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                                        if ("弹幕逐条过滤已生效".length() != 0) {
                                                            length = "弹幕逐条过滤已生效".length();
                                                            while (i3 < length) {
                                                                i = i3 + 2000;
                                                                if (i > length) {
                                                                    i = length;
                                                                }
                                                                String strSubstring2 = "弹幕逐条过滤已生效".substring(i3, i);
                                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                                                                i3 = i;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (zBooleanValue2) {
                                synchronized (((WeakHashMap) r12.ᛷᲈᛸᲀ)) {
                                    weakHashMap = (WeakHashMap) r12.ᛷᲈᛸᲀ;
                                    obj5 = weakHashMap.get(obj3);
                                    obj6 = obj5;
                                    if (obj5 == null) {
                                        ᛴᲁᲈᛷ r17 = new ᛴᲁᲈᛷ();
                                        weakHashMap.put(obj3, r17);
                                        obj6 = r17;
                                    }
                                    r13 = (ᛴᲁᲈᛷ) obj6;
                                }
                                synchronized (r13) {
                                    if (r13.ᲈᛵᲇᛶ.contains(obj2)) {
                                        z = false;
                                    } else if (r13.ᛶᛴᛵᲁ.add(str)) {
                                        r13.ᲈᛵᲇᛶ.add(obj2);
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                }
                                if (z) {
                                    ((Field) r12.ᛸᛳᛱᛷ).setBoolean(obj2, true);
                                    r14.ᲇᛲᛲᛳ = Boolean.TRUE;
                                    if (atomicBoolean.compareAndSet(false, true)) {
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940701461778432L);
                                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                        if (ᛷᛸᛵᛴ.ᛶᛱᛳᛸ()) {
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                            if ("弹幕逐条过滤已生效".length() != 0) {
                                                length = "弹幕逐条过滤已生效".length();
                                                while (i3 < length) {
                                                    i = i3 + 2000;
                                                    if (i > length) {
                                                        i = length;
                                                    }
                                                    String strSubstring3 = "弹幕逐条过滤已生效".substring(i3, i);
                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring3);
                                                    i3 = i;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return r11;
            case 6:
                String str2 = (String) this.ᛲᛲᛸᲈ;
                Field field2 = (Field) this.ᲁᲈᲁᛶ;
                ᛲᛱᛴᲀ r18 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                Object obj18 = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(((ᲀᛲᲁᛸ) obj).ᲈᛵᲇᛶ);
                if (obj18 != null && obj18.getClass().getName().equals(str2)) {
                    try {
                        Object obj19 = field2.get(obj18);
                        obj7 = obj19 instanceof Set ? (Set) obj19 : null;
                    } catch (Throwable th2) {
                        obj7 = new ᛴᲇᛴᛶ(th2);
                    }
                    Set set3 = (Set) (obj7 instanceof ᛴᲇᛴᛶ ? null : obj7);
                    if (set3 != null) {
                        ᲀᲈᛶᛵ.ᛲᛲᛸᲈ.getClass();
                        ᲀᲈᛶᛵ.ᲀᲈᛳᲁ();
                        LinkedHashSet linkedHashSet = new LinkedHashSet(set3.size());
                        for (Object obj20 : set3) {
                            if ((obj20 instanceof String) && ((CharSequence) obj20).length() > 0) {
                                linkedHashSet.add(obj20);
                            }
                        }
                        try {
                            field2.set(obj18, new ᛵᲇᲇᛷ(linkedHashSet, new ᛸᛴᛴᲁ(b)));
                            obj8 = r18;
                        } catch (Throwable th3) {
                            obj8 = new ᛴᲇᛴᛶ(th3);
                        }
                        if (!(obj8 instanceof ᛴᲇᛴᛶ)) {
                            String str3 = "弹幕关键词过滤已接管屏蔽词过滤器: host=" + linkedHashSet.size();
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940701461778432L);
                            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                            if (ᛷᛸᛵᛴ.ᛶᛱᛳᛸ()) {
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                if (str3.length() != 0) {
                                    int length2 = str3.length();
                                    int i4 = 0;
                                    while (i4 < length2) {
                                        int i5 = i4 + 2000;
                                        if (i5 > length2) {
                                            i5 = length2;
                                        }
                                        String strSubstring4 = str3.substring(i4, i5);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring4);
                                        i4 = i5;
                                    }
                                }
                            }
                        }
                        Throwable th4 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj8);
                        if (th4 != null) {
                            String str4 = "弹幕关键词过滤替换词表失败: " + th4.getMessage();
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940701461778432L);
                            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                            if (ᛷᛸᛵᛴ.ᛶᛱᛳᛸ()) {
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                if (str4.length() != 0) {
                                    int length3 = str4.length();
                                    while (i2 < length3) {
                                        int i6 = i2 + 2000;
                                        if (i6 > length3) {
                                            i6 = length3;
                                        }
                                        String strSubstring5 = str4.substring(i2, i6);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring5);
                                        i2 = i6;
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                return r18;
            case 7:
                Method method3 = (Method) this.ᛲᛲᛸᲈ;
                Object obj21 = this.ᲁᲈᲁᛶ;
                if (method3 == null) {
                    return null;
                }
                try {
                    objInvoke = method3.invoke(obj, obj21);
                    break;
                } catch (Throwable th5) {
                    objInvoke = new ᛴᲇᛴᛶ(th5);
                }
                if (objInvoke instanceof ᛴᲇᛴᛶ) {
                    return null;
                }
                return objInvoke;
            case 8:
                Field field3 = (Field) this.ᛲᛲᛸᲈ;
                Class cls3 = (Class) this.ᲁᲈᲁᛶ;
                ᲀᛲᲁᛸ r19 = (ᲀᛲᲁᛸ) obj;
                ᛲᛱᛴᲀ r20 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ArrayList arrayList = r19.ᲈᛵᲇᛶ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᲇᛴᲈᲈ() && (obj9 = r19.ᛶᛴᛵᲁ) != null) {
                    Object obj22 = field3.get(obj9);
                    View view = obj22 instanceof View ? (View) obj22 : null;
                    if (view != null) {
                        Object obj23 = ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(0, arrayList);
                        Boolean bool2 = obj23 instanceof Boolean ? (Boolean) obj23 : null;
                        boolean z6 = ᛷᛸᛵᛴ.ᲇᛴᲈᲈ();
                        boolean z7 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲈᛵᛵᲇ.ᛶᛱᲇᛶ, "HOME");
                        Map map = ᛷᛴᛱᛶ.ᛶᛴᛵᲁ;
                        Activity activity = ᛷᛴᛱᛶ.ᛸᛲᛵᲁ(view.getContext());
                        if (z6 && z7 && cls3.isInstance(activity)) {
                            bool2 = Boolean.FALSE;
                        }
                        if (bool2 != null) {
                            arrayList.set(0, bool2);
                        }
                    }
                }
                return r20;
            case 9:
                ᛲᲀᲀᛶ r21 = (ᛲᲀᲀᛶ) this.ᛲᛲᛸᲈ;
                ᲁᲁᲀᛶ r22 = (ᲁᲁᲀᛶ) this.ᲁᲈᲁᛶ;
                long j = ᛳᛵᛸᛲ.ᲇᛸᛵᛶ(((ᛶᛱᛱ) obj).ᛶᛴᛵᲁ, 1.0f);
                int i7 = r22.ᛶᛵ;
                ᛲᲈᛵᲇ r23 = ᛷᲁᛸᛲ.ᛶᛴᛵᲁ;
                r21.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ(Float.valueOf(Float.intBitsToFloat((int) (i7 == 1 ? j & 4294967295L : j >> 32))));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 10:
                ᛶᲀᛳᛲ r24 = (ᛶᲀᛳᛲ) this.ᛲᛲᛸᲈ;
                IBinder iBinder = (IBinder) this.ᲁᲈᲁᛶ;
                try {
                    int i8 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                    ᲈᛳᛳᛲ r25 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj).ᛵᲇᛴᲇ();
                    r25.ᲁᲈᲁᛶ = "com.ss.android.ugc.aweme.feed.ui.PenetrateTouchRelativeLayout";
                    r25.ᛸᛲᛵᲁ();
                    ᲀᛱᲀᲈ r26 = (ᲀᛱᲀᲈ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r25.ᛶᛴᛵᲁ());
                    if (r26 == null || (viewGroup = (ViewGroup) r26.ᛵᛸᛵᛴ()) == null) {
                        obj10 = null;
                    } else {
                        boolean zIsAttachedToWindow = viewGroup.isAttachedToWindow();
                        obj10 = viewGroup;
                        if (!zIsAttachedToWindow) {
                            obj10 = null;
                        } else if (iBinder != null) {
                            boolean z8 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(viewGroup.getWindowToken(), iBinder);
                            obj10 = viewGroup;
                            if (!z8) {
                                obj10 = null;
                            }
                        }
                    }
                } catch (Throwable th6) {
                    obj10 = new ᛴᲇᛴᛶ(th6);
                }
                Object obj24 = obj10 instanceof ᛴᲇᛴᛶ ? null : obj10;
                r24.ᛴᛱᛲᛵ = obj24;
                if (obj24 != null) {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            case 11:
                Class cls4 = (Class) this.ᛲᛲᛸᲈ;
                try {
                    objInvoke2 = ((Method) obj).invoke(this.ᲁᲈᲁᛶ, null);
                    break;
                } catch (Throwable th7) {
                    objInvoke2 = new ᛴᲇᛴᛶ(th7);
                }
                if (objInvoke2 instanceof ᛴᲇᛴᛶ) {
                    objInvoke2 = null;
                }
                if (objInvoke2 == null || !cls4.isInstance(objInvoke2)) {
                    return null;
                }
                return objInvoke2;
            case 12:
                ᲀᛱᛷᛸ r27 = (ᲀᛱᛷᛸ) this.ᛲᛲᛸᲈ;
                String str5 = (String) this.ᲁᲈᲁᛶ;
                ᲀᛶᲀᛶ r28 = (ᲀᛶᲀᛶ) obj;
                try {
                    Object obj25 = r28.ᲇᛲᛲᛳ;
                    ViewGroup viewGroup2 = obj25 instanceof ViewGroup ? (ViewGroup) obj25 : null;
                    if (viewGroup2 != null) {
                        Object obj26 = r28.ᛶᛴᛵᲁ;
                        if (obj26 != null) {
                            ᛵᲈᲁᛴ.ᛲᛲᛸᲈ.getClass();
                            ᲀᛱᛷᛸ r29 = ᛵᲈᲁᛴ.ᛸᲀᲇᛲ(obj26);
                            if (r29 != null) {
                                r27 = r29;
                            }
                        }
                        ᛵᲈᲁᛴ r30 = ᛵᲈᲁᛴ.ᛲᛲᛸᲈ;
                        r30.getClass();
                        Map map2 = ᛵᲈᲁᛴ.ᲇᲈᛱᛵ;
                        synchronized (map2) {
                            r5 = (ᲀᛱᛷᛸ) map2.put(viewGroup2, r27);
                        }
                        if (r5 != null && r5 != r27) {
                            ᛵᲈᲁᛴ.ᲇᛱᲈᛵ(viewGroup2);
                        }
                        r30.ᲀᲈᛳᲁ(viewGroup2, r27, true, true);
                    }
                    obj11 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                } catch (Throwable th8) {
                    obj11 = new ᛴᲇᛴᛶ(th8);
                }
                Throwable th9 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj11);
                if (th9 != null) {
                    String str6 = ᲁᛸᛵᛴ.ᲇᛸᛵᛶ(-1206959369359360L, str5, -940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str6, th9);
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 13:
                ᲇᲈᲁᲈ r31 = (ᲇᲈᲁᲈ) this.ᛲᛲᛸᲈ;
                String str7 = (String) this.ᲁᲈᲁᛶ;
                ᲀᛶᲀᛶ r32 = (ᲀᛶᲀᛶ) obj;
                ᛲᛱᛴᲀ r33 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᛸᲀᲇᲁ r34 = ᛸᲀᲇᲁ.ᛲᛲᛸᲈ;
                try {
                    Object obj27 = r32.ᲇᛲᛲᛳ;
                    ViewGroup viewGroup3 = obj27 instanceof ViewGroup ? (ViewGroup) obj27 : null;
                    if (viewGroup3 != null) {
                        Object obj28 = r32.ᛶᛴᛵᲁ;
                        if (obj28 != null) {
                            r34.getClass();
                            ᲇᲈᲁᲈ r35 = ᛸᲀᲇᲁ.ᛸᛲᲁᲀ(obj28);
                            if (r35 != null) {
                                r31 = r35;
                            }
                        }
                        r34.getClass();
                        ᛸᲀᲇᲁ.ᛶᲈᛸ(viewGroup3, r31);
                    }
                    obj12 = r33;
                    break;
                } catch (Throwable th10) {
                    obj12 = new ᛴᲇᛴᛶ(th10);
                }
                Throwable th11 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj12);
                if (th11 != null) {
                    String str8 = ᲁᛸᛵᛴ.ᲇᛸᛵᛶ(-962760413810688L, str7, -940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str8, th11);
                }
                return r33;
            case 14:
                Object obj29 = this.ᛲᛲᛸᲈ;
                ImageView imageView = (ImageView) this.ᲁᲈᲁᛶ;
                Field field4 = (Field) obj;
                if (ImageView.class.isAssignableFrom(field4.getType())) {
                    try {
                        field4.setAccessible(true);
                        objValueOf2 = Boolean.valueOf(field4.get(obj29) == imageView);
                    } catch (Throwable th12) {
                        objValueOf2 = new ᛴᲇᛴᛶ(th12);
                    }
                    Boolean bool3 = Boolean.FALSE;
                    boolean z9 = objValueOf2 instanceof ᛴᲇᛴᛶ;
                    Object obj30 = objValueOf2;
                    if (z9) {
                        obj30 = bool3;
                    }
                    if (((Boolean) obj30).booleanValue()) {
                        z3 = true;
                    }
                    break;
                }
                return Boolean.valueOf(z3);
            case 15:
                ((ᛶᛵᲁᛵ) this.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ((ᲇᛵᲈᛷ) this.ᲁᲈᲁᛶ);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 16:
                ArrayList arrayList2 = (ArrayList) this.ᛲᛲᛸᲈ;
                Class cls5 = (Class) this.ᲁᲈᲁᛶ;
                if (obj != null && !arrayList2.isEmpty()) {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        try {
                            obj13 = ((Field) it2.next()).get(obj);
                        } catch (Throwable th13) {
                            obj13 = new ᛴᲇᛴᛶ(th13);
                        }
                        if (obj13 instanceof ᛴᲇᛴᛶ) {
                            obj13 = null;
                        }
                        if (cls5.isInstance(obj13)) {
                            z3 = true;
                        }
                        break;
                    }
                }
                return Boolean.valueOf(z3);
            case 17:
                ((ᛶᛴᛴᲇ) this.ᛲᛲᛸᲈ).ᛲᛲᛸᲈ.removeCallbacks((ᛲᲀᛱᲁ) this.ᲁᲈᲁᛶ);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 18:
                ᛶᛵᛲᛱ r36 = (ᛶᛵᛲᛱ) this.ᛲᛲᛸᲈ;
                Context context = (Context) this.ᲁᲈᲁᛶ;
                if (((ᲇᲈᲁᲈ) obj) == ᲇᲈᲁᲈ.ᛲᛴᲁᛷ) {
                    ᲇᲇᛶ.ᲁᲈᲁᛶ(r36, context);
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 19:
                ᛴᛳᛳᛵ.ᛸᲀᲇᛲ((ᛶᛴᛲᲀ) this.ᛲᛲᛸᲈ, (ArrayList) this.ᲁᲈᲁᛶ, ((Integer) obj).intValue());
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 20:
                ᛶᲀᛳᛲ r37 = (ᛶᲀᛳᛲ) this.ᛲᛲᛸᲈ;
                ᲁᲀᛵᲇ r38 = (ᲁᲀᛵᲇ) this.ᲁᲈᲁᛶ;
                List list2 = (List) obj;
                ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
                String str9 = ᛵᛸᛶᛳ.ᲁᛱᲇᛳ();
                Iterable iterable = (Iterable) r37.ᛴᛱᛲᛵ;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj31 : iterable) {
                    ᛳᛵᛳ r39 = (ᛳᛵᛳ) obj31;
                    String str10 = r39.ᛸᛲᛵᲁ();
                    if (str10 != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str10) && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r39.ᛸᛲᛵᲁ(), str9)) {
                        arrayList3.add(obj31);
                    }
                }
                ArrayList arrayList4 = ᲈᛴᛱᛵ.ᲈᛵᛷᛶ(arrayList3, list2);
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                for (Object obj32 : arrayList4) {
                    ᛳᛵᛳ r40 = (ᛳᛵᛳ) obj32;
                    if (hashSet.add(r40.ᛸᛲᛵᲁ() + ':' + r40.ᲇᛲᛲᛳ())) {
                        arrayList5.add(obj32);
                    }
                }
                r37.ᛴᛱᛲᛵ = new ArrayList(arrayList5);
                ᛳᛷᲁᲈ.ᛲᛲᛸᲈ(r38, r37);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 21:
                ᛵᛴᛶᛲ r41 = (ᛵᛴᛶᛲ) this.ᛲᛲᛸᲈ;
                ᛶᲁᛶᛴ r42 = (ᛶᲁᛶᛴ) this.ᲁᲈᲁᛶ;
                ᛲᛱᛴᲀ r43 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                Object obj33 = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(((ᲀᛶᲀᛶ) obj).ᲈᛵᲇᛶ);
                View view2 = obj33 instanceof View ? (View) obj33 : null;
                if (view2 != null) {
                    boolean z10 = r41.ᛶᛴᛵᲁ();
                    r42.getClass();
                    if (z10) {
                        ᛶᲁᛶᛴ.ᛷᲀᛴᛱ(new ᲀᛶᛱᲀ((Object) view2, (Object) r41, (byte) 11));
                    } else {
                        ᛶᲁᛶᛴ.ᛷᲀᛴᛱ(new ᛷᲀᛴᛱ(view2, (byte) 14));
                    }
                }
                return r43;
            case 22:
                return ᛶᛴᛵᲁ(obj);
            case 23:
                PackageManager packageManager = (PackageManager) this.ᛲᛲᛸᲈ;
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.ᲁᲈᲁᛶ;
                ApplicationInfo applicationInfo = (ApplicationInfo) obj;
                List list3 = MainActivity.ᛴᛸᲁᛷ;
                String str11 = applicationInfo.packageName;
                try {
                    packageInfo = Build.VERSION.SDK_INT >= 33 ? packageManager.getPackageInfo(str11, PackageManager.PackageInfoFlags.of(0L)) : packageManager.getPackageInfo(str11, 0);
                    break;
                } catch (Throwable unused) {
                    packageInfo = null;
                }
                List list4 = (List) linkedHashMap.get(applicationInfo.packageName);
                List list5 = list4;
                if (list4 == null) {
                    list5 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                }
                Bundle bundle = applicationInfo.metaData;
                String string = (bundle == null || (obj14 = bundle.get("UPDATE_VERSION_CODE")) == null) ? null : obj14.toString();
                if (string == null) {
                    string = "";
                }
                String str12 = string;
                String string2 = applicationInfo.loadLabel(packageManager).toString();
                String str13 = applicationInfo.packageName;
                String str14 = packageInfo != null ? packageInfo.versionName : null;
                if (str14 == null) {
                    str14 = "";
                }
                String str15 = str14;
                String strValueOf = packageInfo != null ? String.valueOf(packageInfo.getLongVersionCode()) : null;
                if (strValueOf == null) {
                    strValueOf = "";
                }
                String str16 = strValueOf;
                Drawable drawableLoadIcon = applicationInfo.loadIcon(packageManager);
                List list6 = ᲈᛴᛱᛵ.ᛲᛸᛱᛷ(list5);
                if (list6.size() <= 1) {
                    list = ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(list6);
                } else {
                    list = ᲈᛴᛱᛵ.ᲈᛲᛵᛶ(list6);
                    Collections.reverse(list);
                }
                return new ᲈᛶᛴᛵ(string2, str13, str15, str16, str12, drawableLoadIcon, list, !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str12) && list5.contains(str12));
            case 24:
                List list7 = (List) this.ᛲᛲᛸᲈ;
                ᛱᛷᛴᛷ r44 = (ᛱᛷᛴᛷ) this.ᲁᲈᲁᛶ;
                if (list7 == null || !list7.isEmpty()) {
                    Iterator it3 = list7.iterator();
                    while (it3.hasNext()) {
                        if (((ᛱᛷᛴᛷ) it3.next()).ᛶᛴᛵᲁ == r44.ᛶᛴᛵᲁ) {
                        }
                    }
                    list7.add(r44);
                } else {
                    list7.add(r44);
                }
                return new ᛴᛴᛴ(r44, b);
            case 25:
                return new ᲈᛱᛴᛸ((ᛱᲀᲀᲈ) this.ᛲᛲᛸᲈ, (ᛱᲀᲀᲈ) this.ᲁᲈᲁᛶ);
            case 26:
                return new ᲈᛱᛴᛸ((ᛱᛷᛴᛷ) this.ᛲᛲᛸᲈ, (ᛱᲀᲀᲈ) this.ᲁᲈᲁᛶ, z2 ? (byte) 1 : (byte) 0);
            case 27:
                ((ᛴᛵᛷᛳ) this.ᛲᛲᛸᲈ).ᲁᲈᲁᛶ.add(new ᲈᛳᲀᛱ(obj, (ᛴᛱᛳᛱ) this.ᲁᲈᲁᛶ));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 28:
                Set set4 = (Set) this.ᛲᛲᛸᲈ;
                ᛴᛵᛷᛳ r45 = (ᛴᛵᛷᛳ) this.ᲁᲈᲁᛶ;
                if (set4.contains(obj)) {
                    ᛴᲀᛶᛷ r46 = r45.ᛲᛲᛸᲈ;
                    ᛷᛲᛱᲇ r47 = r45.ᛸᛳᛱᛷ;
                    Object obj34 = r46.ᛲᛲᛸᲈ(obj);
                    if (obj34 != null) {
                        if (obj34 instanceof ᛷᛲᛱᲇ) {
                            ᛷᛲᛱᲇ r48 = (ᛷᛲᛱᲇ) obj34;
                            Object[] objArr = r48.ᲈᛵᲇᛶ;
                            long[] jArr = r48.ᛶᛴᛵᲁ;
                            int length4 = jArr.length - 2;
                            if (length4 >= 0) {
                                int i9 = 0;
                                while (true) {
                                    long j2 = jArr[i9];
                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i10 = 8 - ((~(i9 - length4)) >>> 31);
                                        for (int i11 = 0; i11 < i10; i11++) {
                                            if ((255 & j2) < 128) {
                                                r47.ᛶᛴᛵᲁ((ᲀᲈᲇᛷ) objArr[(i9 << 3) + i11]);
                                            }
                                            j2 >>= 8;
                                        }
                                        if (i10 == 8) {
                                            if (i9 != length4) {
                                                i9++;
                                            }
                                        }
                                    } else if (i9 != length4) {
                                        i9++;
                                    }
                                }
                            }
                        } else {
                            r47.ᛶᛴᛵᲁ((ᲀᲈᲇᛷ) obj34);
                        }
                    }
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            default:
                ᛲᛲᲇᲁ r49 = (ᛲᛲᲇᲁ) this.ᛲᛲᛸᲈ;
                ᛳᛱ r50 = (ᛳᛱ) this.ᲁᲈᲁᛶ;
                ᛵᲈᛸᛶ r51 = (ᛵᲈᛸᛶ) obj;
                long j3 = ((ᛷᲀᲈᛶ) r49.ᲈᛶᛱᛳ.ᲁᲈᲁᛶ(r51)).ᛶᛴᛵᲁ;
                long j4 = j3 >> 32;
                if (r49.ᛵᲇᛴᲇ) {
                    ᛵᲈᛸᛶ.ᛶᛲᲁᲀ(r51, r50, (int) j4, (int) (j3 & 4294967295L));
                } else {
                    ᛵᲈᛸᛶ.ᲈᛶᛱᛳ(r51, r50, (int) j4, (int) (j3 & 4294967295L), null, 12);
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
    }

    public /* synthetic */ ᲁᛱᲀᲈ(Object obj, Object obj2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
    }

    public /* synthetic */ ᲁᛱᲀᲈ(Method method, ᲀᛲᲁᛸ r2, Object obj) {
        this.ᛴᛱᛲᛵ = (byte) 7;
        this.ᛲᛲᛸᲈ = method;
        this.ᲁᲈᲁᛶ = obj;
    }
}
