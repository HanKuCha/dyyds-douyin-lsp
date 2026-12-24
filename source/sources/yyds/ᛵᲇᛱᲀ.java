package yyds;

import com.bytedance.im.core.model.Message;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛵᲇᛱᲀ {
    public static final Set ᛶᛴᛵᲁ = ᛱᛲᛷᲀ.ᲁᛵᛵᛶ(2, 5);

    public static void ᛲᛲᛸᲈ(String str) {
        String str2 = ᲁᛸᛵᛴ.ᲇᛸᛵᛶ(-823049422639104L, str, -940667102040064L);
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
    }

    public static ᛳᲈᛶᛸ ᛴᛱᛲᛵ(String str) {
        String str2 = ᲁᛸᛵᛴ.ᲇᛸᛵᛶ(-822989293096960L, str, -940667102040064L);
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
        return ᛳᲈᛶᛸ.ᲁᲈᲁᛶ;
    }

    public static ArrayList ᛶᛴᛵᲁ(Object obj) {
        List list = obj instanceof List ? (List) obj : null;
        if (list != null) {
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!(it.next() instanceof Message)) {
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof Message) {
                    arrayList.add(obj2);
                }
            }
            return arrayList;
        }
        return null;
    }

    public static ᛶᛴᛳᲇ ᛸᛲᛵᲁ(Object obj, Method method, Object... objArr) {
        Object obj2;
        if (method == null || obj == null) {
            return new ᛶᛴᛳᲇ();
        }
        try {
            method.setAccessible(true);
            obj2 = new ᛶᛴᛳᲇ(method.invoke(obj, Arrays.copyOf(objArr, objArr.length)), true);
        } catch (Throwable th) {
            obj2 = new ᛴᲇᛴᛶ(th);
        }
        Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
        if (th2 != null) {
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-822817494405120L) + method.getDeclaringClass().getName() + '.' + method.getName();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th2);
        }
        ᛶᛴᛳᲇ r4 = new ᛶᛴᛳᲇ();
        if (obj2 instanceof ᛴᲇᛴᛶ) {
            obj2 = r4;
        }
        return (ᛶᛴᛳᲇ) obj2;
    }

    public static long ᲇᛲᛲᛳ(Message message) {
        Object objValueOf;
        try {
            objValueOf = Long.valueOf(message.getCreatedAt());
        } catch (Throwable th) {
            objValueOf = new ᛴᲇᛴᛶ(th);
        }
        if (objValueOf instanceof ᛴᲇᛴᛶ) {
            objValueOf = 0L;
        }
        return ((Number) objValueOf).longValue();
    }

    public static long ᲇᛸᛵᛶ(Message message) {
        Object objValueOf;
        try {
            objValueOf = Long.valueOf(message.getOrderIndex());
        } catch (Throwable th) {
            objValueOf = new ᛴᲇᛴᛶ(th);
        }
        if (objValueOf instanceof ᛴᲇᛴᛶ) {
            objValueOf = Long.MIN_VALUE;
        }
        return ((Number) objValueOf).longValue();
    }

    /* JADX WARN: Code duplicated, block: B:115:0x02df  */
    /* JADX WARN: Code duplicated, block: B:61:0x0182  */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x014c, code lost:
    
        if (r1 == null) goto L59;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ᛳᲈᛶᛸ ᲈᛵᲇᛶ(String str, boolean z) {
        Object obj;
        Boolean bool;
        Long lValueOf;
        long j;
        Object objValueOf;
        Object objValueOf2;
        boolean z2;
        Object objValueOf3;
        Object objValueOf4;
        Object objValueOf5;
        String str2 = str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-821627788464128L);
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
            return ᛴᛱᛲᛵ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-821666443169792L));
        }
        Method method = ᲈᛵᛵᲇ.ᛸᛲᛱᲀ;
        Long l = null;
        if (method == null) {
            bool = null;
        } else {
            try {
                method.setAccessible(true);
                Object objInvoke = method.invoke(null, null);
                obj = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
            } catch (Throwable th) {
                obj = new ᛴᲇᛴᛶ(th);
            }
            Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
            if (th2 != null) {
                String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-821992860684288L) + method.getDeclaringClass().getName() + '.' + method.getName();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, th2);
            }
            if (obj instanceof ᛴᲇᛴᛶ) {
                obj = null;
            }
            bool = (Boolean) obj;
        }
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool, Boolean.FALSE)) {
            return ᛴᛱᛲᛵ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-821705097875456L));
        }
        if (bool == null) {
            return ᛴᛱᛲᛵ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-821748047548416L));
        }
        if (!bool.equals(Boolean.TRUE)) {
            ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
            return null;
        }
        ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
        Object obj2 = ᛵᛸᛶᛳ.ᛶᛲᲁᲀ();
        if (obj2 == null) {
            return ᛴᛱᛲᛵ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-821795292188672L));
        }
        if (z) {
            Long l2 = ᲇᛱᛴᛱ.ᛶᛵ(10, str2);
            if (l2 == null) {
                ᛲᛲᛸᲈ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-822074465062912L).concat(str2));
                str2 = null;
            } else {
                if (l2.longValue() <= 0) {
                    l2 = null;
                }
                if (l2 != null) {
                    long jLongValue = l2.longValue();
                    ᛶᛴᛳᲇ r1 = ᛸᛲᛵᲁ(obj2, ᲈᛵᛵᲇ.ᛸᲀᲇᛲ, new Object[0]);
                    Object obj3 = r1.ᲈᛵᲇᛶ;
                    if (!r1.ᛶᛴᛵᲁ || obj3 == null) {
                        ᛲᛲᛸᲈ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-822121709703168L) + jLongValue);
                    } else {
                        ᛶᛴᛳᲇ r2 = ᛸᛲᛵᲁ(obj3, ᲈᛵᛵᲇ.ᲇᛴᲈᲈ, 0, l2);
                        if (r2.ᛶᛴᛵᲁ) {
                            Object obj4 = r2.ᲈᛵᲇᛶ;
                            str2 = obj4 instanceof String ? (String) obj4 : null;
                            if (str2 != null) {
                                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
                                    str2 = null;
                                }
                            }
                            ᛲᛲᛸᲈ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-822272033558528L) + jLongValue);
                        } else {
                            ᛲᛲᛸᲈ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-822194724147200L) + jLongValue);
                        }
                    }
                } else {
                    ᛲᛲᛸᲈ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-822074465062912L).concat(str2));
                }
                str2 = null;
            }
        } else if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
            str2 = null;
        }
        if (str2 == null) {
            return ᛳᲈᛶᛸ.ᲁᲈᲁᛶ;
        }
        ᛶᛴᛳᲇ r0 = ᛸᛲᛵᲁ(obj2, ᲈᛵᛵᲇ.ᛲᛲᛱᲀ, new Object[0]);
        Object obj5 = r0.ᲈᛵᲇᛶ;
        if (!r0.ᛶᛴᛵᲁ || obj5 == null) {
            return ᛴᛱᛲᛵ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-821911256305664L).concat(str2));
        }
        TimeZone timeZone = TimeZone.getDefault();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-822920573620224L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-822881918914560L);
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(jCurrentTimeMillis);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.add(5, 1);
        long timeInMillis2 = calendar.getTimeInMillis();
        Object obj6 = ᛸᛲᛵᲁ(obj5, ᲈᛵᛵᲇ.ᛶᛵᛵᛷ, str2).ᲈᛵᲇᛶ;
        Message message = obj6 instanceof Message ? (Message) obj6 : null;
        long j2 = 1;
        if (message != null) {
            long j3 = ᲇᛲᛲᛳ(message);
            if (j3 < timeInMillis2 && timeInMillis <= j3) {
                return ᛳᲈᛶᛸ.ᛴᛱᛲᛵ;
            }
            if (1 <= j3 && j3 < timeInMillis) {
                return ᛳᲈᛶᛸ.ᛲᛲᛸᲈ;
            }
        }
        String str4 = ᛵᛸᛶᛳ.ᲁᛱᲇᛳ();
        ᛶᛴᛳᲇ r3 = ᛸᛲᛵᲁ(obj5, ᲈᛵᛵᲇ.ᛳᛵᲀᛶ, str2, Long.valueOf(timeInMillis - 1), 200, null);
        if (!r3.ᛶᛴᛵᲁ) {
            return ᛴᛱᛲᛵ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-822340753035264L).concat(str2));
        }
        ArrayList arrayList = ᛶᛴᛵᲁ(r3.ᲈᛵᲇᛶ);
        if (arrayList == null) {
            return ᛴᛱᛲᛵ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-822405177544704L).concat(str2));
        }
        long jLongValue2 = Long.MAX_VALUE;
        ArrayList<Message> arrayList2 = arrayList;
        int i = 0;
        while (true) {
            if (!arrayList2.isEmpty()) {
                for (Message message2 : arrayList2) {
                    try {
                        objValueOf = Boolean.valueOf(message2.isSelf());
                    } catch (Throwable th3) {
                        objValueOf = new ᛴᲇᛴᛶ(th3);
                    }
                    Object obj7 = Boolean.FALSE;
                    long j4 = j2;
                    if (objValueOf instanceof ᛴᲇᛴᛶ) {
                        objValueOf = obj7;
                    }
                    boolean zBooleanValue = ((Boolean) objValueOf).booleanValue();
                    if (str4.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-822808904470528L))) {
                        z2 = false;
                    } else {
                        try {
                            objValueOf2 = Boolean.valueOf(ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(String.valueOf(message2.getSender()), str4));
                        } catch (Throwable th4) {
                            objValueOf2 = new ᛴᲇᛴᛶ(th4);
                        }
                        Object obj8 = Boolean.FALSE;
                        if (objValueOf2 instanceof ᛴᲇᛴᛶ) {
                            objValueOf2 = obj8;
                        }
                        if (((Boolean) objValueOf2).booleanValue()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    if (zBooleanValue || z2) {
                        try {
                            objValueOf3 = Boolean.valueOf(!message2.isDeleted());
                        } catch (Throwable th5) {
                            objValueOf3 = new ᛴᲇᛴᛶ(th5);
                        }
                        Object obj9 = Boolean.FALSE;
                        if (objValueOf3 instanceof ᛴᲇᛴᛶ) {
                            objValueOf3 = obj9;
                        }
                        if (((Boolean) objValueOf3).booleanValue()) {
                            try {
                                objValueOf4 = Boolean.valueOf(ᛶᛴᛵᲁ.contains(Integer.valueOf(message2.getMsgStatus())));
                            } catch (Throwable th6) {
                                objValueOf4 = new ᛴᲇᛴᛶ(th6);
                            }
                            Object obj10 = Boolean.FALSE;
                            if (objValueOf4 instanceof ᛴᲇᛴᛶ) {
                                objValueOf4 = obj10;
                            }
                            if (((Boolean) objValueOf4).booleanValue()) {
                                try {
                                    objValueOf5 = Boolean.valueOf(message2.msgType != 1);
                                } catch (Throwable th7) {
                                    objValueOf5 = new ᛴᲇᛴᛶ(th7);
                                }
                                Object obj11 = Boolean.FALSE;
                                if (objValueOf5 instanceof ᛴᲇᛴᛶ) {
                                    objValueOf5 = obj11;
                                }
                                if (((Boolean) objValueOf5).booleanValue()) {
                                    long j5 = ᲇᛲᛲᛳ(message2);
                                    if (timeInMillis <= j5 && j5 < timeInMillis2) {
                                        return ᛳᲈᛶᛸ.ᛴᛱᛲᛵ;
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    }
                    j2 = j4;
                    l = l;
                }
            }
            Long l3 = l;
            long j6 = j2;
            if (arrayList2.size() < 200) {
                return ᛳᲈᛶᛸ.ᛲᛲᛸᲈ;
            }
            if (i > 0) {
                if (!arrayList2.isEmpty()) {
                    Iterator it = arrayList2.iterator();
                    do {
                        if (it.hasNext()) {
                            j = ᲇᛲᛲᛳ((Message) it.next());
                            if (j6 > j) {
                                break;
                            }
                        }
                    } while (j < timeInMillis);
                }
                return ᛳᲈᛶᛸ.ᛲᛲᛸᲈ;
            }
            int i2 = i + 1;
            if (i2 >= 100) {
                return ᛴᛱᛲᛵ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-822486781923328L).concat(str2));
            }
            Iterator it2 = arrayList2.iterator();
            if (it2.hasNext()) {
                lValueOf = Long.valueOf(ᲇᛸᛵᛶ((Message) it2.next()));
                while (it2.hasNext()) {
                    Long lValueOf2 = Long.valueOf(ᲇᛸᛵᛶ((Message) it2.next()));
                    if (lValueOf.compareTo(lValueOf2) > 0) {
                        lValueOf = lValueOf2;
                    }
                }
            } else {
                lValueOf = l3;
            }
            if (lValueOf != null) {
                long jLongValue3 = lValueOf.longValue();
                if (jLongValue3 <= Long.MIN_VALUE || jLongValue3 >= jLongValue2) {
                    lValueOf = l3;
                }
                if (lValueOf != null) {
                    jLongValue2 = lValueOf.longValue();
                    ᛶᛴᛳᲇ r4 = ᛸᛲᛵᲁ(obj5, ᲈᛵᛵᲇ.ᛱᲀᛲᲀ, str2, lValueOf, Long.MIN_VALUE, 200);
                    if (!r4.ᛶᛴᛵᲁ) {
                        return ᛴᛱᛲᛵ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-822671465517056L).concat(str2));
                    }
                    arrayList2 = ᛶᛴᛵᲁ(r4.ᲈᛵᲇᛶ);
                    if (arrayList2 == null) {
                        return ᛴᛱᛲᛵ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-822731595059200L).concat(str2));
                    }
                    j2 = j6;
                    i = i2;
                    l = l3;
                }
            }
            return ᛴᛱᛲᛵ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-822602746040320L).concat(str2));
        }
    }
}
