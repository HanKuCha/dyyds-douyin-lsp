package yyds;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import com.android.NativeUtil;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛳᛴᲁ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛳᛴᲁ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0043  */
    /* JADX WARN: Code duplicated, block: B:18:0x0065  */
    /* JADX WARN: Code duplicated, block: B:21:0x0076 A[Catch: all -> 0x007b, TRY_LEAVE, TryCatch #3 {all -> 0x007b, blocks: (B:19:0x006e, B:21:0x0076), top: B:233:0x006e }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0079  */
    /* JADX WARN: Code duplicated, block: B:281:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x008b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x0098 A[EDGE_INSN: B:283:0x0098->B:35:0x0098 BREAK  A[LOOP:14: B:16:0x005f->B:284:0x005f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:0x005f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:0x005f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0086  */
    private final Object ᛶᛴᛵᲁ(Object obj) {
        String str;
        Object next;
        Object obj2;
        Object next2;
        ᛷᛲᛶᲈ r0;
        Method method;
        Object objInvoke;
        Object next3;
        Object next4;
        ᛵᛱᲇᲇ r8;
        Object obj3;
        Object obj4;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᲀᛶᲀᛶ r2 = (ᲀᛶᲀᛶ) obj;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1288533683212288L);
        Object obj5 = r2.ᛶᛴᛵᲁ;
        if (obj5 != null) {
            ᲁᛵᛵᲈ r3 = ᲁᛵᛵᲈ.ᛲᛲᛸᲈ;
            Object obj6 = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r2.ᲈᛵᲇᛶ);
            r3.getClass();
            if (obj6 == null) {
                str = null;
                break;
            }
            Object obj7 = ᲁᛵᛵᲈ.ᛸᛲᲁᲀ(obj6, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1278251531505664L));
            str = obj7 instanceof String ? (String) obj7 : null;
            if (str != null) {
                if (!ᲁᛵᛵᲈ.ᛳᛱᲈᛳ(str)) {
                    str = null;
                }
                if (str == null) {
                    r8 = new ᛵᛱᲇᲇ(ᲇᛸᛴᲇ.ᲁᛳᛵᲀ(new ᛵᛴᛲᛷ(new ᲇᛱᛳᲈ(obj6.getClass(), null), (byte) 3), new ᲁᛴᛶᛳ((byte) 6)));
                    while (true) {
                        if (r8.hasNext()) {
                            str = null;
                            break;
                        }
                        Field field = (Field) r8.next();
                        field.setAccessible(true);
                        obj4 = field.get(obj6);
                        if (obj4 instanceof String) {
                            obj3 = (String) obj4;
                        } else {
                            obj3 = null;
                        }
                        if (obj3 instanceof ᛴᲇᛴᛶ) {
                            obj3 = null;
                        }
                        str = (String) obj3;
                        if (str != null) {
                            ᲁᛵᛵᲈ.ᛲᛲᛸᲈ.getClass();
                            if (ᲁᛵᛵᲈ.ᛳᛱᲈᛳ(str)) {
                                break;
                                break;
                            }
                        }
                    }
                }
            } else {
                r8 = new ᛵᛱᲇᲇ(ᲇᛸᛴᲇ.ᲁᛳᛵᲀ(new ᛵᛴᛲᛷ(new ᲇᛱᛳᲈ(obj6.getClass(), null), (byte) 3), new ᲁᛴᛶᛳ((byte) 6)));
                while (true) {
                    if (r8.hasNext()) {
                        str = null;
                        break;
                    }
                    Field field2 = (Field) r8.next();
                    field2.setAccessible(true);
                    try {
                        obj4 = field2.get(obj6);
                        if (obj4 instanceof String) {
                            obj3 = (String) obj4;
                        } else {
                            obj3 = null;
                        }
                    } catch (Throwable th) {
                        obj3 = new ᛴᲇᛴᛶ(th);
                    }
                    if (obj3 instanceof ᛴᲇᛴᛶ) {
                        obj3 = null;
                    }
                    str = (String) obj3;
                    if (str != null) {
                        ᲁᛵᛵᲈ.ᛲᛲᛸᲈ.getClass();
                        if (ᲁᛵᛵᲈ.ᛳᛱᲈᛳ(str)) {
                            break;
                        }
                    }
                }
            }
            if (str == null) {
                Object obj8 = ᲁᛵᛵᲈ.ᛸᛲᲁᲀ(obj5, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1276202832105472L));
                str = obj8 instanceof String ? (String) obj8 : null;
                if (str == null) {
                    Object obj9 = ᲁᛵᛵᲈ.ᛸᛲᲁᲀ(obj5, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1276288731451392L));
                    str = obj9 instanceof String ? (String) obj9 : null;
                }
            }
            Map map = ᲁᛵᛵᲈ.ᲁᛱᲇᛳ;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1276366040862720L);
            synchronized (map) {
                ᛴᲀᛳᛸ r9 = (ᛴᲀᛳᛸ) map.get(obj5);
                if (r9 == null) {
                    r9 = new ᛴᲀᛳᛸ();
                }
                if (str != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1229615321845760L);
                    r9.ᛶᛴᛵᲁ = str;
                }
                r9.ᲇᛲᛲᛳ = System.currentTimeMillis();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1276426170404864L);
                map.put(obj5, r9);
            }
            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
            if (ᛷᛸᛵᛴ.ᲈᛴᛸᲀ() != 0 && !ᲁᛵᛵᲈ.ᲁᲈᛳᛸ.get()) {
                String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1276486299947008L) + ᛷᛸᛵᛴ.ᲈᛴᛸᲀ();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if (str2.length() != 0) {
                    int length = str2.length();
                    int i = 0;
                    while (i < length) {
                        int i2 = i + 2000;
                        if (i2 > length) {
                            i2 = length;
                        }
                        String strSubstring = str2.substring(i, i2);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i = i2;
                    }
                }
                Map map2 = ᲁᛵᛵᲈ.ᛶᛲᲁᲀ;
                int i3 = ᛷᛸᛵᛴ.ᲈᛴᛸᲀ();
                if (i3 != 0) {
                    Object obj10 = ᲁᛵᛵᲈ.ᛸᛲᲁᲀ(obj5, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1276567904325632L));
                    String str3 = obj10 instanceof String ? (String) obj10 : null;
                    if (str3 == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str3)) {
                        String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1276653803671552L);
                        if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str4, -940568317792256L) != 0) {
                            int length2 = str4.length();
                            int i4 = 0;
                            while (i4 < length2) {
                                int i5 = i4 + 2000;
                                if (i5 > length2) {
                                    i5 = length2;
                                }
                                String strSubstring2 = str4.substring(i4, i5);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                                i4 = i5;
                            }
                        }
                    } else {
                        ᛵᛱᲇᲇ r13 = new ᛵᛱᲇᲇ(ᲇᛸᛴᲇ.ᲀᛱᛶ(new ᛵᛴᛲᛷ(ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1278045373075456L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1278122682486784L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1278191401963520L)), (byte) 1), new ᛸᛵᛳᛲ(obj5, (byte) 6)));
                        do {
                            if (!r13.hasNext()) {
                                next = null;
                                break;
                            }
                            next = r13.next();
                        } while (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ((String) next));
                        String str5 = (String) next;
                        if (str5 == null) {
                            str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1278247236538368L);
                        }
                        StringBuilder sb = new StringBuilder(str5);
                        sb.append('|');
                        sb.append(str3.hashCode());
                        sb.append('|');
                        sb.append(i3);
                        sb.append('|');
                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                        sb.append(ᛷᛸᛵᛴ.ᛸᲁᲈᲀ());
                        String string = sb.toString();
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(map2.get(obj5), string)) {
                            try {
                                obj2 = ᲁᛵᛵᲈ.ᛵᛱᛲᛴ(new JSONObject(str3));
                            } catch (Throwable th2) {
                                obj2 = new ᛴᲇᛴᛶ(th2);
                            }
                            Object obj11 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                            if (obj2 instanceof ᛴᲇᛴᛶ) {
                                obj2 = obj11;
                            }
                            List list = (List) obj2;
                            if (list.isEmpty()) {
                                String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1276774062755840L);
                                if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str6, -940568317792256L) != 0) {
                                    int length3 = str6.length();
                                    int i6 = 0;
                                    while (i6 < length3) {
                                        int i7 = i6 + 2000;
                                        if (i7 > length3) {
                                            i7 = length3;
                                        }
                                        String strSubstring3 = str6.substring(i6, i7);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring3);
                                        i6 = i7;
                                    }
                                }
                            } else {
                                if (i3 == 1) {
                                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                    String str7 = ᛷᛸᛵᛴ.ᛸᲁᲈᲀ();
                                    Iterator it = list.iterator();
                                    do {
                                        if (!it.hasNext()) {
                                            next2 = null;
                                            break;
                                        }
                                        next2 = it.next();
                                    } while (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᛷᛲᛶᲈ) next2).ᛶᛴᛵᲁ, str7));
                                    r0 = (ᛷᛲᛶᲈ) next2;
                                } else if (i3 == 2) {
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj12 : list) {
                                        if (((ᛷᛲᛶᲈ) obj12).ᲈᛵᲇᛶ > 0) {
                                            arrayList.add(obj12);
                                        }
                                    }
                                    Iterator it2 = arrayList.iterator();
                                    if (it2.hasNext()) {
                                        next3 = it2.next();
                                        if (it2.hasNext()) {
                                            long j = ((ᛷᛲᛶᲈ) next3).ᲈᛵᲇᛶ;
                                            do {
                                                Object next5 = it2.next();
                                                long j2 = ((ᛷᛲᛶᲈ) next5).ᲈᛵᲇᛶ;
                                                if (j < j2) {
                                                    next3 = next5;
                                                    j = j2;
                                                }
                                            } while (it2.hasNext());
                                        }
                                    } else {
                                        next3 = null;
                                    }
                                    r0 = (ᛷᛲᛶᲈ) next3;
                                } else if (i3 != 3) {
                                    r0 = null;
                                } else {
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Object obj13 : list) {
                                        if (((ᛷᛲᛶᲈ) obj13).ᲈᛵᲇᛶ > 0) {
                                            arrayList2.add(obj13);
                                        }
                                    }
                                    Iterator it3 = arrayList2.iterator();
                                    if (it3.hasNext()) {
                                        next4 = it3.next();
                                        if (it3.hasNext()) {
                                            long j3 = ((ᛷᛲᛶᲈ) next4).ᲈᛵᲇᛶ;
                                            do {
                                                Object next6 = it3.next();
                                                long j4 = ((ᛷᛲᛶᲈ) next6).ᲈᛵᲇᛶ;
                                                if (j3 > j4) {
                                                    j3 = j4;
                                                    next4 = next6;
                                                }
                                            } while (it3.hasNext());
                                        }
                                    } else {
                                        next4 = null;
                                    }
                                    r0 = (ᛷᛲᛶᲈ) next4;
                                }
                                if (r0 == null) {
                                    StringBuilder sb2 = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1276872847003648L));
                                    ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb2, i3, -1276993106087936L);
                                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                    sb2.append(ᛷᛸᛵᛴ.ᛸᲁᲈᲀ());
                                    String string2 = sb2.toString();
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                    if (string2.length() != 0) {
                                        int length4 = string2.length();
                                        int i8 = 0;
                                        while (i8 < length4) {
                                            int i9 = i8 + 2000;
                                            if (i9 > length4) {
                                                i9 = length4;
                                            }
                                            String strSubstring4 = string2.substring(i8, i9);
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring4);
                                            i8 = i9;
                                        }
                                    }
                                } else {
                                    String str8 = r0.ᛶᛴᛵᲁ;
                                    Object obj14 = ᲁᛵᛵᲈ.ᛸᛲᲁᲀ(obj5, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1277053235630080L));
                                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj14 instanceof String ? (String) obj14 : null, str8)) {
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1277143429943296L);
                                        map2.put(obj5, string);
                                        String str9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1277259394060288L) + str8 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1277345293406208L) + i3;
                                        if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str9, -940568317792256L) != 0) {
                                            int length5 = str9.length();
                                            int i10 = 0;
                                            while (i10 < length5) {
                                                int i11 = i10 + 2000;
                                                if (i11 > length5) {
                                                    i11 = length5;
                                                }
                                                String strSubstring5 = str9.substring(i10, i11);
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring5);
                                                i10 = i11;
                                            }
                                        }
                                    } else {
                                        Method[] methods = obj5.getClass().getMethods();
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1277379653144576L);
                                        int length6 = methods.length;
                                        int i12 = 0;
                                        while (true) {
                                            if (i12 >= length6) {
                                                method = null;
                                                break;
                                            }
                                            method = methods[i12];
                                            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method.getName(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1277448372621312L)) && Arrays.equals(method.getParameterTypes(), new Class[]{String.class, String.class, Map.class}) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method.getReturnType(), Void.TYPE)) {
                                                break;
                                            }
                                            i12++;
                                        }
                                        if (method == null) {
                                            String str10 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1277521387065344L);
                                            if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str10, -940568317792256L) != 0) {
                                                int length7 = str10.length();
                                                int i13 = 0;
                                                while (i13 < length7) {
                                                    int i14 = i13 + 2000;
                                                    if (i14 > length7) {
                                                        i14 = length7;
                                                    }
                                                    String strSubstring6 = str10.substring(i13, i14);
                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring6);
                                                    i13 = i14;
                                                }
                                            }
                                        } else {
                                            method.setAccessible(true);
                                            try {
                                                objInvoke = method.invoke(obj5, str8, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1277671710920704L), null);
                                            } catch (Throwable th3) {
                                                objInvoke = new ᛴᲇᛴᛶ(th3);
                                            }
                                            if (!(objInvoke instanceof ᛴᲇᛴᛶ)) {
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1277749020332032L);
                                                map2.put(obj5, string);
                                                String str11 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1277864984449024L) + str8 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1277937998893056L) + i3;
                                                if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str11, -940568317792256L) != 0) {
                                                    int length8 = str11.length();
                                                    int i15 = 0;
                                                    while (i15 < length8) {
                                                        int i16 = i15 + 2000;
                                                        if (i16 > length8) {
                                                            i16 = length8;
                                                        }
                                                        String strSubstring7 = str11.substring(i15, i16);
                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring7);
                                                        i15 = i16;
                                                    }
                                                }
                                            }
                                            Throwable th4 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objInvoke);
                                            if (th4 != null) {
                                                String str12 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1277972358631424L);
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str12, th4);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return r1;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0306  */
    /* JADX WARN: Code duplicated, block: B:119:0x030b  */
    /* JADX WARN: Code duplicated, block: B:126:0x034a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0358  */
    /* JADX WARN: Code duplicated, block: B:129:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:132:0x044f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0457 A[LOOP:3: B:130:0x0449->B:134:0x0457, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:139:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:141:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:143:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:145:0x058b  */
    /* JADX WARN: Code duplicated, block: B:328:0x0463 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x020f  */
    /* JADX WARN: Instruction removed from duplicated block: B:127:0x0358, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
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
    public final Object ᲁᲈᲁᛶ(Object obj) {
        Window window;
        View decorView;
        Object obj2;
        Object obj3;
        String str;
        View view;
        ᛲᛲᲁᲀ r4;
        final ᛷᛷᛳᛸ r14;
        AlertDialog alertDialogShow;
        Button button;
        ᛲᛲᲁᲀ r5;
        ᛷᛷᛳᛸ r6;
        List list;
        AlertDialog alertDialogShow2;
        Button button2;
        int i;
        View view2;
        byte b = 24;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        final byte b2 = 1;
        str = null;
        String str2 = null;
        ᛵᛴᛶᛲ = null;
        ᛵᛴᛶᛲ r13 = null;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Integer num = (Integer) obj;
                num.getClass();
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᛷᛸᛵᛴ.ᛱᛸᛷᛸ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[27], num);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 1:
                Integer num2 = (Integer) obj;
                num2.getClass();
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᛷᛸᛵᛴ.ᛲᲀᛳᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[24], num2);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 2:
                Integer num3 = (Integer) obj;
                num3.getClass();
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᛷᛸᛵᛴ.ᲀᲈᛳᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[29], num3);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 3:
                Integer num4 = (Integer) obj;
                num4.getClass();
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᛷᛸᛵᛴ.ᛶᲈᛸ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[30], num4);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 4:
                ᲀᛲᲁᛸ r0 = (ᲀᛲᲁᛸ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1020038097670144L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (((Boolean) ᛷᛸᛵᛴ.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[1])).booleanValue()) {
                    r0.ᛶᛴᛵᲁ(null);
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 5:
                ᲀᛲᲁᛸ r1 = (ᲀᛲᲁᛸ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1019935018455040L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (((Boolean) ᛷᛸᛵᛴ.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[1])).booleanValue()) {
                    r1.ᛶᛴᛵᲁ(null);
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 6:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1022602193145856L);
                ᛷᛲᛵᛱ r2 = ᛷᛲᛵᛱ.ᛲᛲᛸᲈ;
                Object obj4 = ((ᲀᛶᲀᛶ) obj).ᛶᛴᛵᲁ;
                ᛶᛴᛳᛲ r3 = ᛶᛴᛳᛲ.ON_CREATE;
                r2.getClass();
                ᛷᛲᛵᛱ.ᲀᲈᛳᲁ(obj4, r3);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 7:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1022670912622592L);
                ᛷᛲᛵᛱ r7 = ᛷᛲᛵᛱ.ᛲᛲᛸᲈ;
                Object obj5 = ((ᲀᛶᲀᛶ) obj).ᛶᛴᛵᲁ;
                ᛶᛴᛳᛲ r8 = ᛶᛴᛳᛲ.ON_START;
                r7.getClass();
                ᛷᛲᛵᛱ.ᲀᲈᛳᲁ(obj5, r8);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 8:
                ᛲᛱᛴᲀ r9 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1022739632099328L);
                ᛷᛲᛵᛱ r10 = ᛷᛲᛵᛱ.ᛲᛲᛸᲈ;
                Object obj6 = ((ᲀᛶᲀᛶ) obj).ᛶᛴᛵᲁ;
                ᛶᛴᛳᛲ r11 = ᛶᛴᛳᛲ.ON_RESUME;
                r10.getClass();
                ᛷᛲᛵᛱ.ᲀᲈᛳᲁ(obj6, r11);
                Activity activity = obj6 instanceof Activity ? (Activity) obj6 : null;
                if (activity != null && (window = activity.getWindow()) != null && (decorView = window.getDecorView()) != null) {
                    decorView.post(new ᛷᛲᛴ(activity, (byte) 1));
                }
                return r9;
            case 9:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1022808351576064L);
                ᛷᛲᛵᛱ r12 = ᛷᛲᛵᛱ.ᛲᛲᛸᲈ;
                Object obj7 = ((ᲀᛲᲁᛸ) obj).ᛶᛴᛵᲁ;
                ᛶᛴᛳᛲ r15 = ᛶᛴᛳᛲ.ON_PAUSE;
                r12.getClass();
                ᛷᛲᛵᛱ.ᲀᲈᛳᲁ(obj7, r15);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 10:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1022881366020096L);
                ᛷᛲᛵᛱ r16 = ᛷᛲᛵᛱ.ᛲᛲᛸᲈ;
                Object obj8 = ((ᲀᛲᲁᛸ) obj).ᛶᛴᛵᲁ;
                ᛶᛴᛳᛲ r17 = ᛶᛴᛳᛲ.ON_STOP;
                r16.getClass();
                ᛷᛲᛵᛱ.ᲀᲈᛳᲁ(obj8, r17);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 11:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1022954380464128L);
                ᛷᛲᛵᛱ r18 = ᛷᛲᛵᛱ.ᛲᛲᛸᲈ;
                Object obj9 = ((ᲀᛲᲁᛸ) obj).ᛶᛴᛵᲁ;
                ᛶᛴᛳᛲ r19 = ᛶᛴᛳᛲ.ON_DESTROY;
                r18.getClass();
                ᛷᛲᛵᛱ.ᲀᲈᛳᲁ(obj9, r19);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 12:
                ᲀᛶᲀᛶ r20 = (ᲀᛶᲀᛶ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-979442066788352L);
                ᛲᲁᛵᛶ r21 = ᛲᲁᛵᛶ.ᛶᛴᛵᲁ;
                Object obj10 = r20.ᲈᛵᲇᛶ.get(0);
                Context context = obj10 instanceof Context ? (Context) obj10 : null;
                Object obj11 = r20.ᲈᛵᲇᛶ.get(1);
                Resources resources = obj11 instanceof Resources ? (Resources) obj11 : null;
                if (resources != null && ᛲᲁᛵᛶ.ᛴᛱᛲᛵ()) {
                    try {
                        ᛷᛲᛴᛵ r22 = ᛲᲁᛵᛶ.ᲈᛵᲇᛶ;
                        Object obj12 = ((ThreadLocal) r22.ᛲᛲᛸᲈ).get();
                        Boolean bool = Boolean.TRUE;
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj12, bool)) {
                            ((ThreadLocal) r22.ᛲᛲᛸᲈ).set(bool);
                            try {
                                if (resources == ((Resources) ᛲᲁᛵᛶ.ᲇᛲᛲᛳ.getValue())) {
                                    r21.ᛸᛲᛵᲁ(resources, null);
                                } else if (context != null && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(context.getPackageName(), ᛲᲁᛵᛶ.ᲇᛸᛵᛶ)) {
                                    ᛲᲁᛵᛶ.ᲇᛲᛲᛳ(resources);
                                }
                            } finally {
                                ((ThreadLocal) r22.ᛲᛲᛸᲈ).set(Boolean.FALSE);
                            }
                        }
                    } catch (Throwable th) {
                        String strConcat = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-945370091229184L).concat(th.getClass().getSimpleName());
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                        if (strConcat.length() != 0) {
                            int length = strConcat.length();
                            while (i2 < length) {
                                int i10 = i2 + 2000;
                                if (i10 > length) {
                                    i10 = length;
                                }
                                String strSubstring = strConcat.substring(i2, i10);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                                i2 = i10;
                            }
                        }
                    }
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 13:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-979510786265088L);
                ᛲᲁᛵᛶ r23 = ᛲᲁᛵᛶ.ᛶᛴᛵᲁ;
                Object obj13 = ((ᲀᛲᲁᛸ) obj).ᲈᛵᲇᛶ.get(0);
                Context context2 = obj13 instanceof Context ? (Context) obj13 : null;
                if (context2 != null && ᛲᲁᛵᛶ.ᛴᛱᛲᛵ()) {
                    try {
                        ᛷᛲᛴᛵ r24 = ᛲᲁᛵᛶ.ᲈᛵᲇᛶ;
                        Object obj14 = ((ThreadLocal) r24.ᛲᛲᛸᲈ).get();
                        Boolean bool2 = Boolean.TRUE;
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj14, bool2)) {
                            ((ThreadLocal) r24.ᛲᛲᛸᲈ).set(bool2);
                            try {
                                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(context2.getPackageName(), ᛲᲁᛵᛶ.ᲇᛸᛵᛶ)) {
                                    Resources resources2 = context2.getResources();
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-945438810705920L);
                                    ᛲᲁᛵᛶ.ᲇᛲᛲᛳ(resources2);
                                }
                            } finally {
                                ((ThreadLocal) r24.ᛲᛲᛸᲈ).set(Boolean.FALSE);
                            }
                        }
                    } catch (Throwable th2) {
                        String strConcat2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-945516120117248L).concat(th2.getClass().getSimpleName());
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                        if (strConcat2.length() != 0) {
                            int length2 = strConcat2.length();
                            while (i9 < length2) {
                                int i11 = i9 + 2000;
                                if (i11 > length2) {
                                    i11 = length2;
                                }
                                String strSubstring2 = strConcat2.substring(i9, i11);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                                i9 = i11;
                            }
                        }
                    }
                    break;
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 14:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1021343767728128L);
                ((ᲇᲀᛲᛲ) obj).ᛶᛴᛵᲁ(new ᛳᛴᲁ((byte) 15));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 15:
                ᲀᛶᲀᛶ r25 = (ᲀᛶᲀᛶ) obj;
                ᛲᛱᛴᲀ r26 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1020922860933120L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (((Boolean) ᛷᛸᛵᛴ.ᛲᛶᲀᲀ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[67])).booleanValue() && (obj2 = r25.ᲈᛵᲇᛶ.get(0)) != null) {
                    ᲈᛶᛲᲇ.ᛲᛲᛸᲈ.getClass();
                    Object obj15 = ᛳᛲᛴᲀ.ᲁᛵᛵᛶ(obj2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1020974400540672L), new Object[0]);
                    String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1021176264003584L) + ᛳᛲᛴᲀ.ᲁᛵᛵᛶ(obj15, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1021008760279040L), new Object[0]) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1021206328774656L) + ᛳᛲᛴᲀ.ᲁᛵᛵᛶ(obj15, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1021038825050112L), new Object[0]) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1021253573414912L) + ᛳᛲᛴᲀ.ᲁᛵᛵᛶ(ᛳᛲᛴᲀ.ᲁᛵᛵᛶ(obj15, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1021081774723072L), new Object[0]), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1021116134461440L), new Object[0]) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1021292228120576L) + ᛳᛲᛴᲀ.ᲁᛵᛵᛶ(r25.ᲇᛲᛲᛳ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1021154789167104L), new Object[0]) + '\n';
                    if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str3, -940568317792256L) != 0) {
                        int length3 = str3.length();
                        while (i8 < length3) {
                            int i12 = i8 + 2000;
                            if (i12 > length3) {
                                i12 = length3;
                            }
                            String strSubstring3 = str3.substring(i8, i12);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring3);
                            i8 = i12;
                        }
                    }
                }
                return r26;
            case 16:
                ᛲᛱᛴᲀ r27 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1053577497284608L);
                ArrayList arrayList = ((ᲀᛶᲀᛶ) obj).ᲈᛵᲇᛶ;
                Object obj16 = ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(0, arrayList);
                List list2 = obj16 instanceof List ? (List) obj16 : null;
                if (list2 != null && !list2.isEmpty()) {
                    Object obj17 = ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(1, arrayList);
                    Number number = obj17 instanceof Number ? (Number) obj17 : null;
                    String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1053646216761344L) + list2.size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1053706346303488L) + (number != null ? number.intValue() : -1) + ' ' + list2;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                    if (str4.length() != 0) {
                        int length4 = str4.length();
                        while (i7 < length4) {
                            int i13 = i7 + 2000;
                            if (i13 > length4) {
                                i13 = length4;
                            }
                            String strSubstring4 = str4.substring(i7, i13);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring4);
                            i7 = i13;
                        }
                    }
                }
                return r27;
            case 17:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151927953395712L);
                ((ᲇᲀᛲᛲ) obj).ᲈᛵᲇᛶ(new ᛳᛴᲁ((byte) 19));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 18:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1152735407247360L);
                ((ᲇᲀᛲᛲ) obj).ᲈᛵᲇᛶ(new ᛳᛴᲁ((byte) 20));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 19:
                ᲀᛲᲁᛸ r28 = (ᲀᛲᲁᛸ) obj;
                ᛲᛱᛴᲀ r29 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151850643984384L);
                Object obj18 = r28.ᲈᛵᲇᛶ.get(0);
                List list3 = obj18 instanceof List ? (List) obj18 : null;
                if (list3 != null && !list3.isEmpty()) {
                    String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151906478559232L) + ᛳᛳᛵᲀ.ᲁᲈᲁᛶ + ' ' + list3.size();
                    if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str5, -940568317792256L) != 0) {
                        int length5 = str5.length();
                        while (i6 < length5) {
                            int i14 = i6 + 2000;
                            if (i14 > length5) {
                                i14 = length5;
                            }
                            String strSubstring5 = str5.substring(i6, i14);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring5);
                            i6 = i14;
                        }
                    }
                    int i15 = ᛳᛳᛵᲀ.ᲁᲈᲁᛶ;
                    if (i15 >= 0 && i15 <= list3.size() - 1) {
                        r28.ᛶᛴᛵᲁ(list3.get(ᛳᛳᛵᲀ.ᲁᲈᲁᛶ));
                    }
                }
                return r29;
            case 20:
                ᲀᛲᲁᛸ r30 = (ᲀᛲᲁᛸ) obj;
                ᛲᛱᛴᲀ r31 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1152048212480000L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (((Boolean) ᛷᛸᛵᛴ.ᛸᛸᛷᛱ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[164])).booleanValue()) {
                    Object obj19 = r30.ᲈᛵᲇᛶ.get(0);
                    String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1152104047054848L);
                    Object[] objArr = new Object[0];
                    final byte b3 = 2;
                    if (obj19 != null) {
                        try {
                            int i16 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                            ᛷᛲᛴᛵ r32 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj19);
                            ((ᛷᛵᲁᛶ) r32.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                            ᛱᛱᛷᛲ r33 = r32.ᛳᲈᲁᛲ();
                            r33.ᛸᛲᛵᲁ();
                            r33.ᲈᛵᲇᛶ = str6;
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                            ᛴᛳᲁᛳ r34 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r33.ᛶᛴᛵᲁ());
                            if (r34 != null) {
                                obj3 = r34.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                            } else {
                                obj3 = null;
                            }
                            if (!(obj3 instanceof String)) {
                                obj3 = null;
                            }
                            str = (String) obj3;
                        } catch (Exception e) {
                            String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1152138406793216L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str7, e);
                            str = null;
                        }
                        ᛳᛳᛵᲀ r35 = ᛳᛳᛵᲀ.ᛲᛲᛸᲈ;
                        Object obj20 = r30.ᛶᛴᛵᲁ;
                        String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1152211421237248L);
                        r35.getClass();
                        view = (View) ᛳᛲᛴᲀ.ᛸᛲᛵᲁ(obj20, str8);
                        if (view == null) {
                            ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1152391809863680L));
                        } else {
                            ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1152494889078784L) + str + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1152529248817152L) + view + ' ' + ᛳᛳᛵᲀ.ᲁᲈᲁᛶ);
                            ᛴᲁᲀᛱ r36 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                            Context context3 = view.getContext();
                            r36.getClass();
                            ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context3);
                            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1152567903522816L))) {
                                Context context4 = view.getContext();
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1152585083392000L);
                                r5 = new ᛲᛲᲁᲀ(r30, (byte) 0);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151159154249728L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151193513988096L);
                                View viewInflate = LayoutInflater.from(context4).inflate(1712062535, (ViewGroup) null);
                                r6 = new ᛷᛷᛳᛸ();
                                r6.ᛴᛱᛲᛵ = -1;
                                View viewFindViewById = viewInflate.findViewById(1711866171);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151240758628352L);
                                View viewFindViewById2 = viewInflate.findViewById(1711866172);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151318068039680L);
                                View viewFindViewById3 = viewInflate.findViewById(1711866173);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151395377451008L);
                                View viewFindViewById4 = viewInflate.findViewById(1711866174);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151472686862336L);
                                View viewFindViewById5 = viewInflate.findViewById(1711866175);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151549996273664L);
                                View viewFindViewById6 = viewInflate.findViewById(1711866176);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151627305684992L);
                                list = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(viewFindViewById, viewFindViewById2, viewFindViewById3, viewFindViewById4, viewFindViewById5, viewFindViewById6);
                                for (Object obj21 : list) {
                                    i = i5 + 1;
                                    if (i5 >= 0) {
                                        ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                                        throw null;
                                    }
                                    ((LinearLayout) obj21).setOnClickListener(new ᛷᛶᛲᛲ(i5, list, r6));
                                    i5 = i;
                                }
                                alertDialogShow2 = new AlertDialog.Builder(context4).setTitle(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151704615096320L)).setView(viewInflate).setNegativeButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151734679867392L), (DialogInterface.OnClickListener) null).setNeutralButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151747564769280L), new ᛳᛲᛶᛵ(r5, (byte) 2)).setPositiveButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151760449671168L), (DialogInterface.OnClickListener) null).show();
                                button2 = alertDialogShow2.getButton(-1);
                                if (button2 != null) {
                                    button2.setOnClickListener(new ᲈᛶᛱᛳ((Object) r6, (Object) r5, (Object) alertDialogShow2, (byte) 9));
                                }
                                r30.ᛶᛴᛵᲁ(null);
                            } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1152653802868736L))) {
                                Context context5 = view.getContext();
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1152666687770624L);
                                r4 = new ᛲᛲᲁᲀ(r30, (byte) 1);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151008830394368L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151043190132736L);
                                View viewInflate2 = LayoutInflater.from(context5).inflate(1712062556, (ViewGroup) null);
                                LinearLayout linearLayout = (LinearLayout) viewInflate2.findViewById(1711866179);
                                LinearLayout linearLayout2 = (LinearLayout) viewInflate2.findViewById(1711866178);
                                LinearLayout linearLayout3 = (LinearLayout) viewInflate2.findViewById(1711866177);
                                final List list4 = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(linearLayout, linearLayout3, linearLayout2);
                                r14 = new ᛷᛷᛳᛸ();
                                r14.ᛴᛱᛲᛵ = -1;
                                linearLayout.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛱᛴᲇᲀ
                                    static {
                                        NativeUtil.classesInit0(267);
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final native void onClick(View view3);
                                });
                                final byte b4 = i2 == true ? (byte) 1 : (byte) 0;
                                linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛱᛴᲇᲀ
                                    static {
                                        NativeUtil.classesInit0(267);
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final native void onClick(View view3);
                                });
                                linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛱᛴᲇᲀ
                                    static {
                                        NativeUtil.classesInit0(267);
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final native void onClick(View view3);
                                });
                                alertDialogShow = new AlertDialog.Builder(context5).setTitle(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151090434772992L)).setView(viewInflate2).setNegativeButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151120499544064L), (DialogInterface.OnClickListener) null).setNeutralButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151133384445952L), new ᛳᛲᛶᛵ(r4, (byte) 1)).setPositiveButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151146269347840L), (DialogInterface.OnClickListener) null).show();
                                button = alertDialogShow.getButton(-1);
                                if (button != null) {
                                    button.setOnClickListener(new ᲈᛶᛱᛳ((Object) r14, (Object) r4, (Object) alertDialogShow, (byte) 8));
                                }
                                r30.ᛶᛴᛵᲁ(null);
                            }
                        }
                        break;
                    } else {
                        obj3 = null;
                        if (!(obj3 instanceof String)) {
                            obj3 = null;
                        }
                        str = (String) obj3;
                        ᛳᛳᛵᲀ r37 = ᛳᛳᛵᲀ.ᛲᛲᛸᲈ;
                        Object obj22 = r30.ᛶᛴᛵᲁ;
                        String str9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1152211421237248L);
                        r37.getClass();
                        view = (View) ᛳᛲᛴᲀ.ᛸᛲᛵᲁ(obj22, str9);
                        if (view == null) {
                            ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1152391809863680L));
                        } else {
                            ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1152494889078784L) + str + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1152529248817152L) + view + ' ' + ᛳᛳᛵᲀ.ᲁᲈᲁᛶ);
                            ᛴᲁᲀᛱ r38 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                            Context context6 = view.getContext();
                            r38.getClass();
                            ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context6);
                            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1152567903522816L))) {
                                Context context7 = view.getContext();
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1152585083392000L);
                                r5 = new ᛲᛲᲁᲀ(r30, (byte) 0);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151159154249728L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151193513988096L);
                                View viewInflate3 = LayoutInflater.from(context7).inflate(1712062535, (ViewGroup) null);
                                r6 = new ᛷᛷᛳᛸ();
                                r6.ᛴᛱᛲᛵ = -1;
                                View viewFindViewById7 = viewInflate3.findViewById(1711866171);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151240758628352L);
                                View viewFindViewById8 = viewInflate3.findViewById(1711866172);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151318068039680L);
                                View viewFindViewById9 = viewInflate3.findViewById(1711866173);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151395377451008L);
                                View viewFindViewById10 = viewInflate3.findViewById(1711866174);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151472686862336L);
                                View viewFindViewById11 = viewInflate3.findViewById(1711866175);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151549996273664L);
                                View viewFindViewById12 = viewInflate3.findViewById(1711866176);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151627305684992L);
                                list = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(viewFindViewById7, viewFindViewById8, viewFindViewById9, viewFindViewById10, viewFindViewById11, viewFindViewById12);
                                while (r9.hasNext()) {
                                    i = i5 + 1;
                                    if (i5 >= 0) {
                                        ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                                        throw null;
                                    }
                                    ((LinearLayout) obj21).setOnClickListener(new ᛷᛶᛲᛲ(i5, list, r6));
                                    i5 = i;
                                }
                                alertDialogShow2 = new AlertDialog.Builder(context7).setTitle(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151704615096320L)).setView(viewInflate3).setNegativeButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151734679867392L), (DialogInterface.OnClickListener) null).setNeutralButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151747564769280L), new ᛳᛲᛶᛵ(r5, (byte) 2)).setPositiveButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151760449671168L), (DialogInterface.OnClickListener) null).show();
                                button2 = alertDialogShow2.getButton(-1);
                                if (button2 != null) {
                                    button2.setOnClickListener(new ᲈᛶᛱᛳ((Object) r6, (Object) r5, (Object) alertDialogShow2, (byte) 9));
                                }
                                r30.ᛶᛴᛵᲁ(null);
                            } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1152653802868736L))) {
                                Context context8 = view.getContext();
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1152666687770624L);
                                r4 = new ᛲᛲᲁᲀ(r30, (byte) 1);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151008830394368L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151043190132736L);
                                View viewInflate4 = LayoutInflater.from(context8).inflate(1712062556, (ViewGroup) null);
                                LinearLayout linearLayout4 = (LinearLayout) viewInflate4.findViewById(1711866179);
                                LinearLayout linearLayout5 = (LinearLayout) viewInflate4.findViewById(1711866178);
                                LinearLayout linearLayout6 = (LinearLayout) viewInflate4.findViewById(1711866177);
                                final List list5 = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(linearLayout4, linearLayout6, linearLayout5);
                                r14 = new ᛷᛷᛳᛸ();
                                r14.ᛴᛱᛲᛵ = -1;
                                linearLayout4.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛱᛴᲇᲀ
                                    static {
                                        NativeUtil.classesInit0(267);
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final native void onClick(View view3);
                                });
                                final byte b5 = i2 == true ? (byte) 1 : (byte) 0;
                                linearLayout6.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛱᛴᲇᲀ
                                    static {
                                        NativeUtil.classesInit0(267);
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final native void onClick(View view3);
                                });
                                linearLayout5.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛱᛴᲇᲀ
                                    static {
                                        NativeUtil.classesInit0(267);
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final native void onClick(View view3);
                                });
                                alertDialogShow = new AlertDialog.Builder(context8).setTitle(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151090434772992L)).setView(viewInflate4).setNegativeButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151120499544064L), (DialogInterface.OnClickListener) null).setNeutralButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151133384445952L), new ᛳᛲᛶᛵ(r4, (byte) 1)).setPositiveButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151146269347840L), (DialogInterface.OnClickListener) null).show();
                                button = alertDialogShow.getButton(-1);
                                if (button != null) {
                                    button.setOnClickListener(new ᲈᛶᛱᛳ((Object) r14, (Object) r4, (Object) alertDialogShow, (byte) 8));
                                }
                                r30.ᛶᛴᛵᲁ(null);
                            }
                        }
                    }
                }
                return r31;
            case 21:
                ᲀᛲᲁᛸ r39 = (ᲀᛲᲁᛸ) obj;
                ᛲᛱᛴᲀ r40 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1193924143616000L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᛲᲁᛷᛶ()) {
                    String str10 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1193997158060032L);
                    if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str10, -940568317792256L) != 0) {
                        int length6 = str10.length();
                        while (i4 < length6) {
                            int i17 = i4 + 2000;
                            if (i17 > length6) {
                                i17 = length6;
                            }
                            String strSubstring6 = str10.substring(i4, i17);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring6);
                            i4 = i17;
                        }
                    }
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛳᲈᲁᛲ(r39);
                }
                return r40;
            case 22:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1308363547217920L);
                ((ᲇᲀᛲᛲ) obj).ᛶᛴᛵᲁ(new ᛳᛴᲁ(b));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 23:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1308410791858176L);
                ᛶᲁᛶᛴ r41 = ᛶᲁᛶᛴ.ᛲᛲᛸᲈ;
                Object obj23 = ((ᲀᛶᲀᛶ) obj).ᛶᛴᛵᲁ;
                r41.getClass();
                if (obj23 != null) {
                    for (Class<?> superclass = obj23.getClass(); superclass != null && !superclass.equals(Object.class); superclass = superclass.getSuperclass()) {
                        ᛵᛴᛶᛲ r42 = (ᛵᛴᛶᛲ) ᛶᲁᛶᛴ.ᲁᲈᲁᛶ.get(superclass.getName());
                        if (r42 != null) {
                            r13 = r42;
                            if (r13 != null) {
                                Map map = ᛶᲁᛶᛴ.ᲀᛵᛵᲁ;
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1307985590095872L);
                                map.put(obj23, r13);
                                if (r13.ᛶᛴᛵᲁ() && (view2 = ᛶᲁᛶᛴ.ᲀᲈᛳᲁ(obj23)) != null) {
                                    ᛶᲁᛶᛴ.ᛷᲀᛴᛱ(new ᲀᛶᛱᲀ(view2, r13, (byte) 11));
                                }
                            }
                        }
                    }
                    if (r13 != null) {
                        Map map2 = ᛶᲁᛶᛴ.ᲀᛵᛵᲁ;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1307985590095872L);
                        map2.put(obj23, r13);
                        if (r13.ᛶᛴᛵᲁ()) {
                            ᛶᲁᛶᛴ.ᛷᲀᛴᛱ(new ᲀᛶᛱᲀ(view2, r13, (byte) 11));
                        }
                    }
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 24:
                ᛲᛱᛴᲀ r43 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1308088669310976L);
                Object obj24 = ((ᲀᛶᲀᛶ) obj).ᲇᛲᛲᛳ;
                Class cls = obj24 instanceof Class ? (Class) obj24 : null;
                if (cls != null && (cls.getName().equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1308140208918528L)) || ᛶᲁᛶᛴ.ᲁᲈᲁᛶ.containsKey(cls.getName()) || ᛶᲁᛶᛴ.ᛸᛳᛱᛷ.contains(cls.getName()))) {
                    ᛶᲁᛶᛴ r44 = ᛶᲁᛶᛴ.ᛲᛲᛸᲈ;
                    ClassLoader classLoader = cls.getClassLoader();
                    if (classLoader == null) {
                        classLoader = r44.ᛶᛴᛵᲁ();
                    }
                    String str11 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1308299122708480L);
                    r44.getClass();
                    ᛶᲁᛶᛴ.ᛶᲈᛸ(classLoader, str11);
                }
                return r43;
            case 25:
                ᛲᛱᛴᲀ r45 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1288464963735552L);
                Object obj25 = ((ᲀᛶᲀᛶ) obj).ᛶᛴᛵᲁ;
                if (obj25 != null) {
                    ᲁᛵᛵᲈ.ᛲᛲᛸᲈ.getClass();
                    ᲁᛵᛵᲈ.ᛶᛲᲁᲀ.remove(obj25);
                    ᲁᛵᛵᲈ.ᲁᛱᲇᛳ.remove(obj25);
                }
                return r45;
            case 26:
                return ᛶᛴᛵᲁ(obj);
            case 27:
                ᛲᛱᛴᲀ r46 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᲀᛲᲁᛸ r47 = (ᲀᛲᲁᛸ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1288602402689024L);
                Object obj26 = r47.ᛶᛴᛵᲁ;
                if (obj26 != null) {
                    Object obj27 = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r47.ᲈᛵᲇᛶ);
                    JSONObject jSONObject = obj27 instanceof JSONObject ? (JSONObject) obj27 : null;
                    if (jSONObject != null) {
                        String strOptString = jSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1288675417133056L));
                        if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(strOptString) && !strOptString.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1288731251707904L))) {
                            str2 = strOptString;
                        }
                        if (str2 != null) {
                            Map map3 = ᲁᛵᛵᲈ.ᲁᛱᲇᛳ;
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1288752726544384L);
                            synchronized (map3) {
                                ᛴᲀᛳᛸ r48 = (ᛴᲀᛳᛸ) map3.get(obj26);
                                if (r48 == null) {
                                    r48 = new ᛴᲀᛳᛸ();
                                }
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1229649681584128L);
                                r48.ᲈᛵᲇᛶ = str2;
                                r48.ᲇᛲᛲᛳ = System.currentTimeMillis();
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1288812856086528L);
                                map3.put(obj26, r48);
                            }
                        }
                    }
                }
                return r46;
            case 28:
                ᛲᛱᛴᲀ r49 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1288872985628672L);
                ArrayList arrayList2 = ((ᲀᛶᲀᛶ) obj).ᲈᛵᲇᛶ;
                Object obj28 = ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(1, arrayList2);
                String str12 = obj28 instanceof String ? (String) obj28 : null;
                if (str12 != null) {
                    Object obj29 = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(arrayList2);
                    String str13 = obj29 instanceof String ? (String) obj29 : null;
                    if (str13 != null && !ᲁᛵᛵᲈ.ᲁᲈᛳᛸ.get() && ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str12, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1288941705105408L), true) && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str13)) {
                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-16909830983680L);
                        ᛷᛸᛵᛴ.ᛲᛴᲇᲇ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[202], str13);
                        String str14 = ᲁᛸᛵᛴ.ᲇᛸᛵᛶ(-1288993244712960L, str13, -940667102040064L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                        if (str14.length() != 0) {
                            int length7 = str14.length();
                            while (i3 < length7) {
                                int i18 = i3 + 2000;
                                if (i18 > length7) {
                                    i18 = length7;
                                }
                                String strSubstring7 = str14.substring(i3, i18);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring7);
                                i3 = i18;
                            }
                        }
                    }
                }
                return r49;
            default:
                ᛲᛱᛴᲀ r50 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1289036194385920L);
                Object obj30 = ((ᲀᛶᲀᛶ) obj).ᛶᛴᛵᲁ;
                if (obj30 != null) {
                    ᲁᛵᛵᲈ.ᛲᛲᛸᲈ.getClass();
                    ᲁᛵᛵᲈ.ᛶᛲᲁᲀ.remove(obj30);
                    ᲁᛵᛵᲈ.ᲁᛱᲇᛳ.remove(obj30);
                }
                return r50;
        }
    }
}
