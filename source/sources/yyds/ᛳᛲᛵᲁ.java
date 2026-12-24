package yyds;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Binder;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.ScrollView;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ᛳᛲᛵᲁ {
    public static final ᲁᲁᲇᛶ ᛶᛴᛵᲁ = new ᲁᲁᲇᛶ();
    public static final ᛳᲇᛶᛵ ᲈᛵᲇᛶ = new ᛳᲇᛶᛵ();
    public static final ᛱᲇᛵ ᲇᛲᛲᛳ = new ᛱᲇᛵ((byte) 17);
    public static final Class[] ᛸᛲᛵᲁ = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};
    public static final ᛸᛲᲈᛴ ᲇᛸᛵᛶ = new ᛸᛲᲈᛴ("NULL", (byte) 1);
    public static final ᛵᲁᲀᲈ ᛴᛱᛲᛵ = new ᛵᲁᲀᲈ(0, new long[0], new Object[0]);

    public static void ᛱᛸᛷᛸ(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        int i = 1;
        while (i > 0) {
            int next = xmlResourceParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }

    public static final boolean ᛲᛲᛸᲈ(long j, long j2) {
        return j == j2;
    }

    public static final void ᛲᛴᲁᛷ(Throwable th, ᲁᲇᛷᛱ r5) {
        Throwable runtimeException;
        Iterator it = ᲇᲇᛵᲇ.ᛶᛴᛵᲁ.iterator();
        while (it.hasNext()) {
            try {
                ((ᛴᲈᲁᲈ) it.next()).ᲀᛵᛵᲁ(th, r5);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    ᛷᛵᛷᛳ.ᲇᛸᛵᛶ(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            ᛷᛵᛷᛳ.ᲇᛸᛵᛶ(th, new ᛸᛴᲀᲇ(r5));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static List ᛲᲀᛳᛶ(Resources resources, int i) {
        if (i == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (typedArrayObtainTypedArray.getType(0) == 1) {
                for (int i2 = 0; i2 < typedArrayObtainTypedArray.length(); i2++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    public static void ᛳᲈᲁᛲ(int i, int[] iArr, int[] iArr2, boolean z) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        int i5 = i - i3;
        if (!z) {
            int length = iArr.length;
            int i6 = 0;
            while (i2 < length) {
                int i7 = iArr[i2];
                iArr2[i6] = i5;
                i5 += i7;
                i2++;
                i6++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i8 = iArr[length2];
            iArr2[length2] = i5;
            i5 += i8;
        }
    }

    public static final void ᛴᛱᛲᛵ(ᲁᲇᛷᛱ r1) {
        ᛵᛳᛵᛶ r2 = (ᛵᛳᛵᛶ) r1.ᛳᲈᲁᛲ(ᛴᛶᛲᲀ.ᛲᛴᲁᛷ);
        if (r2 != null && !r2.ᲈᛵᲇᛶ()) {
            throw r2.ᛵᛷᛶ();
        }
    }

    public static final boolean ᛵᛷᛶ(ᲁᲇᛷᛱ r1) {
        ᛵᛳᛵᛶ r2 = (ᛵᛳᛵᛶ) r1.ᛳᲈᲁᛲ(ᛴᛶᛲᲀ.ᛲᛴᲁᛷ);
        if (r2 != null) {
            return r2.ᲈᛵᲇᛶ();
        }
        return true;
    }

    public static ᲁᲀᛴᛲ ᛵᲇᛴᲇ(XmlResourceParser xmlResourceParser, Resources resources) throws Throwable {
        int next;
        TypedArray typedArray;
        do {
            next = xmlResourceParser.next();
            int i = 2;
            if (next == 2) {
                xmlResourceParser.require(2, null, "font-family");
                if (!xmlResourceParser.getName().equals("font-family")) {
                    ᛱᛸᛷᛸ(xmlResourceParser);
                    return null;
                }
                TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), ᛲᛵᛸᛵ.ᲈᛵᲇᛶ);
                int i2 = 0;
                String string = typedArrayObtainAttributes.getString(0);
                String string2 = typedArrayObtainAttributes.getString(5);
                String string3 = typedArrayObtainAttributes.getString(6);
                String string4 = typedArrayObtainAttributes.getString(2);
                int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
                int i3 = 3;
                int integer = typedArrayObtainAttributes.getInteger(3, 1);
                int integer2 = typedArrayObtainAttributes.getInteger(4, 500);
                String string5 = typedArrayObtainAttributes.getString(7);
                typedArrayObtainAttributes.recycle();
                if (string == null || string2 == null) {
                    ArrayList arrayList = new ArrayList();
                    while (xmlResourceParser.next() != 3) {
                        if (xmlResourceParser.getEventType() == 2) {
                            if (xmlResourceParser.getName().equals("font")) {
                                TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), ᛲᛵᛸᛵ.ᲇᛲᛲᛳ);
                                int i4 = typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(8) ? 8 : 1, 400);
                                boolean z = 1 == typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(6) ? 6 : 2, 0);
                                int i5 = typedArrayObtainAttributes2.hasValue(9) ? 9 : 3;
                                String string6 = typedArrayObtainAttributes2.getString(typedArrayObtainAttributes2.hasValue(7) ? 7 : 4);
                                int i6 = typedArrayObtainAttributes2.getInt(i5, 0);
                                int i7 = typedArrayObtainAttributes2.hasValue(5) ? 5 : 0;
                                int resourceId2 = typedArrayObtainAttributes2.getResourceId(i7, 0);
                                typedArrayObtainAttributes2.getString(i7);
                                typedArrayObtainAttributes2.recycle();
                                while (xmlResourceParser.next() != 3) {
                                    ᛱᛸᛷᛸ(xmlResourceParser);
                                }
                                arrayList.add(new ᛳᲁᛲᲇ(i4, z, string6, i6, resourceId2));
                            } else {
                                ᛱᛸᛷᛸ(xmlResourceParser);
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return null;
                    }
                    return new ᛷᲈᲀᲀ((ᛳᲁᛲᲇ[]) arrayList.toArray(new ᛳᲁᛲᲇ[0]));
                }
                List list = ᛲᲀᛳᛶ(resources, resourceId);
                ArrayList arrayList2 = new ArrayList();
                while (xmlResourceParser.next() != i3) {
                    if (xmlResourceParser.getEventType() == i) {
                        if (xmlResourceParser.getName().equals("fallback")) {
                            TypedArray typedArrayObtainAttributes3 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), ᛲᛵᛸᛵ.ᛸᛲᛵᲁ);
                            try {
                                String string7 = typedArrayObtainAttributes3.getString(i2);
                                String string8 = typedArrayObtainAttributes3.getString(1);
                                String string9 = typedArrayObtainAttributes3.getString(i);
                                if (string7 == null) {
                                    typedArray = typedArrayObtainAttributes3;
                                    throw new XmlPullParserException("query attribute must be set in fallback element");
                                }
                                while (xmlResourceParser.next() != i3) {
                                    ᛱᛸᛷᛸ(xmlResourceParser);
                                }
                                try {
                                    typedArray = typedArrayObtainAttributes3;
                                    try {
                                        ᲈᛵᛱᛷ r7 = new ᲈᛵᛱᛷ(string, string2, string7, list, string8, string9);
                                        typedArray.recycle();
                                        arrayList2.add(r7);
                                    } catch (Throwable th) {
                                        th = th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    typedArray = typedArrayObtainAttributes3;
                                }
                                th = th;
                            } catch (Throwable th3) {
                                th = th3;
                                typedArray = typedArrayObtainAttributes3;
                            }
                            typedArray.recycle();
                            throw th;
                        }
                        ᛱᛸᛷᛸ(xmlResourceParser);
                        i3 = i3;
                        integer = integer;
                        i = 2;
                        i2 = 0;
                    }
                }
                int i8 = integer;
                if (!arrayList2.isEmpty()) {
                    return new ᲇᛶᲀᲀ(arrayList2, i8, integer2, string5);
                }
                if (string3 == null) {
                    ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("The provider font XML requires query attribute or fallback children.");
                    return null;
                }
                arrayList2.add(new ᲈᛵᛱᛷ(string, string2, string3, list, null, null));
                if (string4 != null) {
                    arrayList2.add(new ᲈᛵᛱᛷ(string, string2, string4, list, null, null));
                }
                return new ᲇᛶᲀᲀ(arrayList2, i8, integer2, string5);
            }
        } while (next != 1);
        throw new XmlPullParserException("No start tag found");
    }

    public static void ᛶᛱᛳᛸ(int i, int[] iArr, int[] iArr2, boolean z) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float f = (i - i3) / 2.0f;
        if (!z) {
            int length = iArr.length;
            int i5 = 0;
            while (i2 < length) {
                int i6 = iArr[i2];
                iArr2[i5] = Math.round(f);
                f += i6;
                i2++;
                i5++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i7 = iArr[length2];
            iArr2[length2] = Math.round(f);
            f += i7;
        }
    }

    public static final String ᛶᛲᲁᲀ(ᛵᛲᛸ r7, Resources resources) {
        int iOrdinal;
        ᛵᲁᛲᲇ r0 = r7.ᛸᛲᛵᲁ;
        ᛵᲁᛲᲇ r1 = r7.ᛸᛲᛵᲁ;
        Object string = r0.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᲈᛵᲇᛶ);
        String string2 = null;
        if (string == null) {
            string = null;
        }
        ᛴᲀᛶᛷ r3 = r1.ᛴᛱᛲᛵ;
        Object obj = r3.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛵᛸᛵᛴ);
        if (obj == null) {
            obj = null;
        }
        ᛱᛳᛵᛸ r4 = (ᛱᛳᛵᛸ) obj;
        Object obj2 = r3.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛶᛱᛳᛸ);
        if (obj2 == null) {
            obj2 = null;
        }
        if (r4 != null && (iOrdinal = r4.ordinal()) != 0 && iOrdinal != 1) {
            if (iOrdinal != 2) {
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return null;
            }
            if (string == null) {
                string = resources.getString(1712193588);
            }
        }
        Object obj3 = r3.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛶᲈᛸ);
        if (obj3 == null) {
            obj3 = null;
        }
        Boolean bool = (Boolean) obj3;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (string == null) {
                string = zBooleanValue ? resources.getString(1712193600) : resources.getString(1712193591);
            }
        }
        Object obj4 = r3.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᲇᛲᛲᛳ);
        if (obj4 == null) {
            obj4 = null;
        }
        ᲀᛳᛷᲈ r5 = (ᲀᛳᛷᲈ) obj4;
        if (r5 != null) {
            if (r5 != ᲀᛳᛷᲈ.ᲈᛵᲇᛶ) {
                if (string == null) {
                    string = resources.getString(1712193608, 0);
                }
            } else if (string == null) {
                string = resources.getString(1712193587);
            }
        }
        ᲀᛳᛱᲇ r6 = ᛲᛵᲁᛷ.ᲇᛵᲀᛷ;
        if (r3.ᲇᛲᛲᛳ(r6)) {
            ᛴᲀᛶᛷ r8 = new ᛵᛲᛸ(r7.ᛶᛴᛵᲁ, true, r7.ᲇᛲᛲᛳ, r1).ᛷᲈᛸᲀ().ᛴᛱᛲᛵ;
            Object obj5 = r8.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛶᛴᛵᲁ);
            if (obj5 == null) {
                obj5 = null;
            }
            Collection collection = (Collection) obj5;
            if (collection == null || collection.isEmpty()) {
                Object obj6 = r8.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛲᲀᛳᛶ);
                if (obj6 == null) {
                    obj6 = null;
                }
                Collection collection2 = (Collection) obj6;
                if (collection2 == null || collection2.isEmpty()) {
                    Object obj7 = r8.ᛲᛲᛸᲈ(r6);
                    if (obj7 == null) {
                        obj7 = null;
                    }
                    CharSequence charSequence = (CharSequence) obj7;
                    if (charSequence == null || charSequence.length() == 0) {
                        string2 = resources.getString(1712193602);
                    }
                }
            }
            string = string2;
        }
        return (String) string;
    }

    public static final void ᛶᛴᛵᲁ(ᛶᲁᛵᛸ r9, ᛳᛸᛷᛴ r10, ᲁᛷᛷᛴ r11, ᛶᲁᲀᲁ r12, int i) {
        ᛳᛸᛷᛴ r2;
        r12.ᲇᛳᛸᛱ(380139498);
        int i2 = (r12.ᛴᛱᛲᛵ(r9) ? 4 : 2) | i | 432;
        byte b = 1;
        if (r12.ᛶᛵ(i2 & 1, (i2 & 1171) != 1170)) {
            ᛳᛸᛷᛴ r3 = ᛶᲀᲇᛶ.ᛸᛳᛱᛷ;
            ᲁᛱᲈᛷ r4 = ᛵᲀᲇᲇ.ᲇᛲᛲᛳ(r3, false);
            boolean z = r12.ᛴᛱᛲᛵ(r4);
            Object obj = r12.ᛶᛲᲈᲈ();
            if (z || obj == ᛷᲈᲀᛵ.ᛶᛴᛵᲁ) {
                obj = new ᛲᲀᛳᛶ(r4, r11, b);
                r12.ᲇᛴᲈᲈ(obj);
            }
            ᛸᲁᲇᛱ.ᲇᛲᛲᛳ(r9, (ᛶᲀᲇᲁ) obj, r12, i2 & 14, 0);
            r2 = r3;
        } else {
            r12.ᛶᛱᛸᛲ();
            r2 = r10;
        }
        ᛸᛳᲇᲇ r6 = r12.ᛸᛳᛶᲁ();
        if (r6 != null) {
            r6.ᛸᛲᛵᲁ = new ᛶᛱᲇᲇ(r9, r2, r11, i, (byte) 2);
        }
    }

    public static final String ᛷᲈᛸᲀ(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final long ᛸᛲᛵᲁ() {
        return Thread.currentThread().getId();
    }

    public static String ᛸᛳᛱᛷ(long j) {
        if (j <= 0) {
            return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-344890713575424L);
        }
        String[] strArr = {ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-344907893444608L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-344916483379200L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-344929368281088L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-344942253182976L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-344955138084864L)};
        double d = j;
        int i = 0;
        while (d >= 1024.0d && i < 4) {
            d /= 1024.0d;
            i++;
        }
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            return ᲁᛴᛸᛱ.ᛶᛲᲁᲀ(-344968022986752L, sb);
        }
        String str = String.format(Locale.getDefault(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-344980907888640L), Arrays.copyOf(new Object[]{Double.valueOf(d), strArr[i]}, 2));
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-345015267627008L);
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    public static final boolean ᛸᛳᛶᲁ(ᛵᛲᛸ r4, Resources resources) {
        boolean z;
        Object obj = r4.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛶᛴᛵᲁ);
        ᲀᛷᲈᲁ r1 = null;
        if (obj == null) {
            obj = null;
        }
        List list = (List) obj;
        boolean z2 = ((list != null ? (String) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(list) : null) == null && ᲁᛱᲇᛳ(r4) == null && ᛶᛲᲁᲀ(r4, resources) == null && !ᲁᲈᛳᛸ(r4)) ? false : true;
        if (!ᲁᛱᛶᛷ.ᛸᛴᲈᛳ(r4)) {
            if (!r4.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ) {
                if (r4.ᲁᛱᲇᛳ() || !ᛵᛲᛸ.ᲀᛵᛵᲁ(4, r4).isEmpty()) {
                    z = false;
                } else {
                    for (ᲀᛷᲈᲁ r5 = r4.ᲇᛲᛲᛳ.ᛸᛳᛶᲁ(); r5 != null; r5 = r5.ᛸᛳᛶᲁ()) {
                        ᛵᲁᛲᲇ r0 = r5.ᛵᲇᛴᲇ();
                        if (r0 != null && r0.ᲁᲈᲁᛶ) {
                            r1 = r5;
                            break;
                        }
                    }
                    if (r1 == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (!z || !z2) {
                }
            }
            return true;
        }
        return false;
    }

    public static BigDecimal ᛸᛴᲈᛳ(String str) {
        ᲇᛲᛲᛳ(str);
        BigDecimal bigDecimal = new BigDecimal(str);
        if (Math.abs(bigDecimal.scale()) < 10000) {
            return bigDecimal;
        }
        throw new NumberFormatException("Number has unsupported scale: ".concat(str));
    }

    public static String ᲀᛵᛵᲁ(float f) {
        float f2 = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(f, 0.0f, 1.0f) * 100.0f;
        if (f2 >= 99.95f) {
            return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-344787634360320L);
        }
        String str = String.format(Locale.getDefault(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-344809109196800L), Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1));
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-344839173967872L);
        return str;
    }

    public static final String ᲀᲈᛳᲁ(ᛲᛲᛷ r3) {
        Object obj;
        if (r3 instanceof ᛴᛷᛴᛸ) {
            return ((ᛴᛷᛴᛸ) r3).toString();
        }
        try {
            obj = r3 + '@' + ᛷᲈᛸᲀ(r3);
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        if (ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj) != null) {
            obj = r3.getClass().getName() + '@' + ᛷᲈᛸᲀ(r3);
        }
        return (String) obj;
    }

    public static final ᲇᛶᛷᛵ ᲁᛱᲇᛳ(ᛵᛲᛸ r3) {
        Object obj = r3.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᲇᛵᲀᛷ);
        if (obj == null) {
            obj = null;
        }
        ᲇᛶᛷᛵ r0 = (ᲇᛶᛷᛵ) obj;
        Object obj2 = r3.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛲᲀᛳᛶ);
        if (obj2 == null) {
            obj2 = null;
        }
        List list = (List) obj2;
        return r0 == null ? list != null ? (ᲇᛶᛷᛵ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(list) : null : r0;
    }

    public static final ᛶᛴᛶᛵ ᲁᛵᛵᛶ(Object obj, ᛶᲁᲀᲁ r3) {
        Object obj2 = r3.ᛶᛲᲈᲈ();
        if (obj2 == ᛷᲈᲀᛵ.ᛶᛴᛵᲁ) {
            obj2 = ᲈᛶᛱᛳ(obj);
            r3.ᲇᛴᲈᲈ(obj2);
        }
        ᛶᛴᛶᛵ r0 = (ᛶᛴᛶᛵ) obj2;
        r0.setValue(obj);
        return r0;
    }

    public static Animation ᲁᛵᲀᛵ(Context context, int i) {
        Context context2 = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ();
        if (context2 != null) {
            context = context2;
        }
        if (context != null && i != 0) {
            try {
                return AnimationUtils.loadAnimation(context, i);
            } catch (Throwable unused) {
            }
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 1.0f);
        alphaAnimation.setDuration(180L);
        return alphaAnimation;
    }

    public static final boolean ᲁᲈᛳᛸ(ᛵᛲᛸ r4) {
        Object obj = r4.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛵᛸᛵᛴ);
        if (obj == null) {
            obj = null;
        }
        ᛱᛳᛵᛸ r0 = (ᛱᛳᛵᛸ) obj;
        ᛴᲀᛶᛷ r5 = r4.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ;
        Object obj2 = r5.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛶᛱᛳᛸ);
        if (obj2 == null) {
            obj2 = null;
        }
        boolean z = r0 != null;
        Object obj3 = r5.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛶᲈᛸ);
        if (((Boolean) (obj3 != null ? obj3 : null)) != null) {
            return true;
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0053 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0054 A[RETURN] */
    public static double ᲁᲈᲁᛶ(double d, double d2) {
        double d3 = ᛵᛳᲁᲈ.ᛵᛷᛶ(d, d2);
        if (d3 < 0.0d) {
            d3 = 100.0d;
        }
        double dMax = Math.max(0.0d, ᛵᛳᲁᲈ.ᛸᛳᛱᛷ(d, d2));
        double d4 = ᛵᛳᲁᲈ.ᲈᛴᛱᲇ(d3, d);
        double d5 = ᛵᛳᲁᲈ.ᲈᛴᛱᲇ(dMax, d);
        if (Math.rint(d) >= 60.0d) {
            if (d5 >= d2 || d5 >= d4) {
                return dMax;
            }
            return d3;
        }
        boolean z = Math.abs(d4 - d5) < 0.1d && d4 < d2 && d5 < d2;
        if (d4 >= d2 || d4 >= d5 || z) {
            return d3;
        }
        return dMax;
    }

    public static void ᲇᛲᛲᛳ(String str) {
        if (str.length() <= 10000) {
            return;
        }
        throw new NumberFormatException("Number string too large: " + str.substring(0, 30) + "...");
    }

    public static void ᲇᛵᲀᛷ(Class cls, ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, reflectiveOperationException);
    }

    public static final boolean ᲇᛸᛵᛶ(ᛵᛲᛸ r1) {
        return !r1.ᛷᲈᛸᲀ().ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᲀᛵᛵᲁ);
    }

    public static void ᲇᲀᛴᛸ(Context context) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-301524428787712L);
        View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context).inflate(1712062564, (ViewGroup) null, false);
        int i = 1711866383;
        EditText editText = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866383);
        if (editText != null) {
            i = 1711866396;
            EditText editText2 = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866396);
            if (editText2 != null) {
                i = 1711866397;
                EditText editText3 = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866397);
                if (editText3 != null) {
                    i = 1711866398;
                    EditText editText4 = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866398);
                    if (editText4 != null) {
                        i = 1711866399;
                        EditText editText5 = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866399);
                        if (editText5 != null) {
                            i = 1711866402;
                            EditText editText6 = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866402);
                            if (editText6 != null) {
                                final ᛸᛵᛱ r3 = new ᛸᛵᛱ((ScrollView) viewInflate, editText, editText2, editText3, editText4, editText5, editText6);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-301558788526080L);
                                ᛱᛷᲇᛸ r11 = ᛱᛷᲇᛸ.ᲁᛳᛵᲀ(context);
                                r11.ᛱᛸᛷᛸ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-301614623100928L);
                                r11.ᛶᛷᛷᛶ();
                                r11.ᲇᲀᛴᛸ = new ᛸᛶᛸᛷ(r3, (byte) 3);
                                r11.ᛶᛷᛷᛶ();
                                final byte b = 2;
                                r11.ᛳᛱᲈᛳ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-301636097937408L), new ᲀᲀᛳᛴ() { // from class: yyds.ᛷᛳᲀᲀ
                                    @Override // yyds.ᲀᲀᛳᛴ
                                    public final boolean ᛶᛴᛵᲁ(ᛱᛴᲀᲁ r7) {
                                        byte b2 = b;
                                        Object obj = r3;
                                        switch (b2) {
                                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                                Iterator it = ((ArrayList) obj).iterator();
                                                while (true) {
                                                    boolean z = false;
                                                    while (true) {
                                                        if (!it.hasNext()) {
                                                            if (z) {
                                                                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-296941698682880L));
                                                            } else {
                                                                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-297001828225024L));
                                                            }
                                                            return true;
                                                        }
                                                        ᲇᲈᲁᲈ r0 = (ᲇᲈᲁᲈ) it.next();
                                                        ᛷᛷᛵᛶ r4 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
                                                        if (ᛷᛷᛵᛶ.ᛸᛲᛵᲁ(r0) || z) {
                                                            z = true;
                                                        }
                                                    }
                                                }
                                                break;
                                            case 1:
                                                ᛱᛷᛵᛴ r6 = (ᛱᛷᛵᛴ) obj;
                                                String str = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r6.ᲁᛱᲇᛳ);
                                                String str2 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r6.ᲁᲈᲁᛶ);
                                                if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                                                    if (Pattern.compile(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-128054994669568L)).matcher(Pattern.compile(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-128007750029312L)).matcher(str).replaceAll(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-128050699702272L))).find()) {
                                                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-128106534277120L));
                                                        return true;
                                                    }
                                                }
                                                ᛷᛸᛵᛴ r1 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                                                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                                                    str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-128162368851968L);
                                                }
                                                r1.getClass();
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-15385117593600L);
                                                ᲈᲀᲈᲀ r2 = ᛷᛸᛵᛴ.ᛱᛳᲀᛳ;
                                                ᛳᛲᲇᲇ[] r5 = ᛷᛸᛵᛴ.ᲈᛵᲇᛶ;
                                                r2.ᲇᛲᛲᛳ(r5[111], str);
                                                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
                                                    str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-128265448067072L);
                                                }
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-15488196808704L);
                                                ᛷᛸᛵᛴ.ᛳᲁᛳᲇ.ᲇᛲᛲᛳ(r5[114], str2);
                                                ᛷᛸᛵᛴ.ᲇᛲᛳᲀ.ᲇᛲᛲᛳ(r5[115], Boolean.valueOf(r6.ᛸᛳᛱᛷ.isChecked()));
                                                ᛷᛸᛵᛴ.ᛸᛶᛴᛴ.ᲇᛲᛲᛳ(r5[116], Boolean.valueOf(r6.ᛲᛲᛸᲈ.isChecked()));
                                                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-128351347412992L));
                                                return false;
                                            default:
                                                ᛸᛵᛱ r8 = (ᛸᛵᛱ) obj;
                                                String string = r8.ᛲᛲᛸᲈ.getText().toString();
                                                String string2 = r8.ᲀᛵᛵᲁ.getText().toString();
                                                ᛷᛸᛵᛴ r9 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                                                Integer num = ᲇᛱᛴᛱ.ᲁᛳᛵᲀ(string2);
                                                int iIntValue = num != null ? num.intValue() : 0;
                                                r9.getClass();
                                                ᲈᲀᲈᲀ r10 = ᛷᛸᛵᛴ.ᲁᲀᲈᛳ;
                                                ᛳᛲᲇᲇ[] r12 = ᛷᛸᛵᛴ.ᲈᛵᲇᛶ;
                                                r10.ᲇᛲᛲᛳ(r12[103], Integer.valueOf(iIntValue));
                                                Integer num2 = ᲇᛱᛴᛱ.ᲁᛳᛵᲀ(r8.ᲁᲈᛳᛸ.getText().toString());
                                                ᛷᛸᛵᛴ.ᲀᲇᛲᛱ.ᲇᛲᛲᛳ(r12[104], Integer.valueOf(num2 != null ? num2.intValue() : 0));
                                                Integer num3 = ᲇᛱᛴᛱ.ᲁᛳᛵᲀ(r8.ᲁᲈᲁᛶ.getText().toString());
                                                ᛷᛸᛵᛴ.ᲇᛶᲀᛶ.ᲇᛲᛲᛳ(r12[105], Integer.valueOf(num3 != null ? num3.intValue() : 0));
                                                Integer num4 = ᲇᛱᛴᛱ.ᲁᛳᛵᲀ(r8.ᛸᛳᛱᛷ.getText().toString());
                                                ᛷᛸᛵᛴ.ᛸᛳᛶ.ᲇᛲᛲᛳ(r12[106], Integer.valueOf(num4 != null ? num4.intValue() : 0));
                                                Integer num5 = ᲇᛱᛴᛱ.ᲁᛳᛵᲀ(r8.ᛷᲈᛸᲀ.getText().toString());
                                                ᛷᛸᛵᛴ.ᛱᛳᛷᛶ.ᲇᛲᛲᛳ(r12[107], Integer.valueOf(num5 != null ? num5.intValue() : 0));
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-15247678640128L);
                                                ᛷᛸᛵᛴ.ᛲᲈᛷᛳ.ᲇᛲᛲᛳ(r12[102], string);
                                                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-301661867741184L));
                                                return false;
                                        }
                                    }
                                });
                                r11.ᲀᛱᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-301648982839296L));
                                r11.ᲇᛳᛸᛱ();
                                return;
                            }
                        }
                    }
                }
            }
        }
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1431229676654592L).concat(viewInflate.getResources().getResourceName(i)));
    }

    public static final ᛳᛸᲈᛴ ᲇᲈᛱᛵ(ᛵᛳᛵᛶ r9, boolean z, ᲈᛶᛱᲁ r11) {
        if (r9 instanceof ᛱᲈᲀᲈ) {
            return ((ᛱᲈᲀᲈ) r9).ᛳᲁᲇ(z, r11);
        }
        return r9.ᛸᛲᛵᲁ(r11.ᲁᲈᛳᛸ(), z, new ᛶᛲᲈᲈ(1, r11, ᲈᛶᛱᲁ.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, (byte) 28));
    }

    public static void ᲇᲈᛷᲈ(int[] iArr, int[] iArr2, boolean z) {
        int i = 0;
        if (!z) {
            int length = iArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i < length) {
                int i4 = iArr[i];
                iArr2[i2] = i3;
                i3 += i4;
                i++;
                i2++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i5 = iArr[length2];
            iArr2[length2] = i;
            i += i5;
        }
    }

    public static void ᲈᛴᛱᲇ(String str) {
        try {
            Class<?> cls = Class.forName(str);
            try {
                throw new RuntimeException("Expected instanceof GlideModule, but found: " + cls.getDeclaredConstructor(null).newInstance(null));
            } catch (IllegalAccessException e) {
                ᲇᛵᲀᛷ(cls, e);
                throw null;
            } catch (InstantiationException e2) {
                ᲇᛵᲀᛷ(cls, e2);
                throw null;
            } catch (NoSuchMethodException e3) {
                ᲇᛵᲀᛷ(cls, e3);
                throw null;
            } catch (InvocationTargetException e4) {
                ᲇᛵᲀᛷ(cls, e4);
                throw null;
            }
        } catch (ClassNotFoundException e5) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e5);
        }
    }

    public static final boolean ᲈᛵᲇᛶ(Object obj) {
        if (obj instanceof ᲇᛵᛷᛷ) {
            ᲇᛵᛷᛷ r3 = (ᲇᛵᛷᛷ) obj;
            if (r3.ᛸᛲᛵᲁ() == ᛴᛶᛲᲀ.ᲇᲈᛱᛵ || r3.ᛸᛲᛵᲁ() == ᛴᛶᛲᲀ.ᛸᛳᛶᲁ || r3.ᛸᛲᛵᲁ() == ᛴᛶᛲᲀ.ᛵᛷᛶ) {
                Object value = r3.getValue();
                if (value != null) {
                    return ᲈᛵᲇᛶ(value);
                }
                return true;
            }
        } else if (!(obj instanceof ᛵᛲᛱᛴ) || !(obj instanceof Serializable)) {
            for (int i = 0; i < 7; i++) {
                if (ᛸᛲᛵᲁ[i].isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static ᛳᛷᲀᛴ ᲈᛶᛱᛳ(Object obj) {
        return new ᛳᛷᲀᛴ(obj, ᛴᛶᛲᲀ.ᛸᛳᛶᲁ);
    }
}
