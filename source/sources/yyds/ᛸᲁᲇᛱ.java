package yyds;

import android.app.Activity;
import android.content.Context;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.IBinder;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.zip.GZIPInputStream;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import org.xmlpull.v1.XmlPullParserException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ᛸᲁᲇᛱ {
    public static GradientDrawable ᛴᛱᛲᛵ;
    public static View ᲇᛸᛵᛶ;
    public static final double[][] ᛶᛴᛵᲁ = {new double[]{0.401288d, 0.650173d, -0.051461d}, new double[]{-0.250268d, 1.204414d, 0.045854d}, new double[]{-0.002079d, 0.048952d, 0.953127d}};
    public static final ᛴᛲᲇ ᲈᛵᲇᛶ = new ᛴᛲᲇ(20);
    public static final ᲁᛳᲀᛸ ᲇᛲᛲᛳ = new ᲁᛳᲀᛸ((byte) 16);
    public static final Object ᛸᛲᛵᲁ = new Object();

    public static ᛷᛸᲇᲇ ᛲᛲᛸᲈ(ᲇᛷᛴᛴ r7, Drawable drawable, int i, int i2) {
        Bitmap bitmap;
        Drawable current = drawable.getCurrent();
        boolean z = false;
        if (current instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) current).getBitmap();
        } else if (current instanceof Animatable) {
            bitmap = null;
        } else {
            if (i != Integer.MIN_VALUE || current.getIntrinsicWidth() > 0) {
                if (i2 != Integer.MIN_VALUE || current.getIntrinsicHeight() > 0) {
                    if (current.getIntrinsicWidth() > 0) {
                        i = current.getIntrinsicWidth();
                    }
                    if (current.getIntrinsicHeight() > 0) {
                        i2 = current.getIntrinsicHeight();
                    }
                    Lock lock = ᲇᲀᲇᛳ.ᛸᛲᛵᲁ;
                    lock.lock();
                    Bitmap bitmap2 = r7.ᛸᛲᛵᲁ(i, i2, Bitmap.Config.ARGB_8888);
                    try {
                        Canvas canvas = new Canvas(bitmap2);
                        current.setBounds(0, 0, i, i2);
                        current.draw(canvas);
                        canvas.setBitmap(null);
                        lock.unlock();
                        bitmap = bitmap2;
                    } catch (Throwable th) {
                        lock.unlock();
                        throw th;
                    }
                } else if (Log.isLoggable("DrawableToBitmap", 5)) {
                    Log.w("DrawableToBitmap", "Unable to draw " + current + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic height");
                }
                z = true;
            } else if (Log.isLoggable("DrawableToBitmap", 5)) {
                Log.w("DrawableToBitmap", "Unable to draw " + current + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic width");
            }
            bitmap = null;
            z = true;
        }
        if (!z) {
            r7 = ᲈᛵᲇᛶ;
        }
        return ᛷᛸᲇᲇ.ᲇᛲᛲᛳ(bitmap, r7);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class ᛲᛴᲁᛷ(ᛱᛲᛸᲁ r1) {
        Class cls = r1.ᛶᛴᛵᲁ();
        if (cls.isPrimitive()) {
            return cls;
        }
        String name = cls.getName();
        switch (name.hashCode()) {
            case -2056817302:
                if (name.equals("java.lang.Integer")) {
                    return Integer.TYPE;
                }
                return null;
            case -527879800:
                if (name.equals("java.lang.Float")) {
                    return Float.TYPE;
                }
                return null;
            case -515992664:
                if (name.equals("java.lang.Short")) {
                    return Short.TYPE;
                }
                return null;
            case 155276373:
                if (name.equals("java.lang.Character")) {
                    return Character.TYPE;
                }
                return null;
            case 344809556:
                if (name.equals("java.lang.Boolean")) {
                    return Boolean.TYPE;
                }
                return null;
            case 398507100:
                if (name.equals("java.lang.Byte")) {
                    return Byte.TYPE;
                }
                return null;
            case 398795216:
                if (name.equals("java.lang.Long")) {
                    return Long.TYPE;
                }
                return null;
            case 399092968:
                if (name.equals("java.lang.Void")) {
                    return Void.TYPE;
                }
                return null;
            case 761287205:
                if (name.equals("java.lang.Double")) {
                    return Double.TYPE;
                }
                return null;
            default:
                return null;
        }
    }

    public static final Object ᛲᲀᛳᛶ(ᲁᲇᛷᛱ r8, ᛶᲀᲇᲁ r9, ᛲᛲᛷ r10) {
        Unsafe unsafe;
        long j;
        ᲁᲇᛷᛱ r0 = r10.ᛶᛴᛵᲁ();
        ᲁᲇᛷᛱ r11 = !((Boolean) r8.ᲇᛸᛵᛶ(Boolean.FALSE, new ᛴᛶᲈᛱ((byte) 22))).booleanValue() ? r0.ᲇᲀᛴᛸ(r8) : ᛴᛸᛳᛶ.ᛶᛲᲁᲀ(r0, r8, false);
        ᛳᛲᛵᲁ.ᛴᛱᛲᛵ(r11);
        if (r11 == r0) {
            ᲁᛸᛸᲀ r1 = new ᲁᛸᛸᲀ(r10, r11);
            return ᛷᛵᛷᛳ.ᛶᛱᛳᛸ(r1, r1, r9);
        }
        ᛱᲇᛵ r2 = ᛱᲇᛵ.ᲁᲈᲁᛶ;
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r11.ᛳᲈᲁᛲ(r2), r0.ᛳᲈᲁᛲ(r2))) {
            ᲀᛷᛱᛱ r3 = new ᲀᛷᛱᛱ(r10, r11);
            ᲁᲇᛷᛱ r12 = r3.ᲁᲈᲁᛶ;
            Object obj = ᛲᛸᛸᛲ.ᲈᛴᛱᲇ(r12, null);
            try {
                return ᛷᛵᛷᛳ.ᛶᛱᛳᛸ(r3, r3, r9);
            } finally {
                ᛲᛸᛸᛲ.ᲁᛵᲀᛵ(r12, obj);
            }
        }
        ᲈᛸᛱᲈ r4 = new ᲈᛸᛱᲈ(r10, r11);
        try {
            ᛴᛸᛳᛶ.ᛵᲇᛴᲇ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ, ᛷᛴᛱᲀ.ᛸᛴᲈᛳ(ᛷᛴᛱᲀ.ᲀᛵᛵᲁ(r4, r4, r9)));
            do {
                unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                j = ᲈᛸᛱᲈ.ᲀᛵᛵᲁ;
                int intVolatile = unsafe.getIntVolatile(r4, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Already suspended");
                        return null;
                    }
                    Object obj2 = ᛵᛳᲁᲈ.ᲇᲀᛴᛸ(r4.ᲇᛱᲈᛵ());
                    if (obj2 instanceof ᲈᛸᛷᛶ) {
                        throw ((ᲈᛸᛷᛶ) obj2).ᛶᛴᛵᲁ;
                    }
                    return obj2;
                }
            } while (!unsafe.compareAndSwapInt(r4, j, 0, 1));
            return ᛱᲇᛶ.ᛴᛱᛲᛵ;
        } catch (Throwable th) {
            r4.ᛷᲈᛸᲀ(new ᛴᲇᛴᛶ(th));
            throw th;
        }
    }

    public static void ᛳᲈᲁᛲ(Context context, String str, String str2, Set set, ᲀᛸᲁᛱ r12) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-349640947404800L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-349675307143168L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-349701076946944L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-349752616554496L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-349817041063936L);
        ᛶᲀᛳᛲ r6 = new ᛶᲀᛳᛲ();
        r6.ᛴᛱᛲᛵ = ᲈᛴᛱᛵ.ᛲᛵᛱᛲ(set);
        View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context).inflate(1712062534, (ViewGroup) null, false);
        int i = 1711866432;
        TextView textView = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866432);
        if (textView != null) {
            i = 1711866433;
            TextView textView2 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866433);
            if (textView2 != null) {
                i = 1711866434;
                EditText editText = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866434);
                if (editText != null) {
                    ᲈᲀᛴ r3 = new ᲈᲀᛴ((LinearLayout) viewInflate, textView, textView2, editText);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-349890055507968L);
                    ᛱᛷᲇᛸ r0 = ᛱᛷᲇᛸ.ᲁᛳᛵᲀ(context);
                    r0.ᲁᛱᲀᲈ = false;
                    r0.ᛱᛸᛷᛸ = str;
                    r0.ᛶᛷᛷᛶ();
                    r0.ᲇᲀᛴᛸ = new ᲈᲀᛶ(r3, str2, set, r6, (byte) 0);
                    r0.ᛶᛷᛷᛶ();
                    r0.ᛳᛱᲈᛳ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-349945890082816L), new ᛱᲀᲈᛴ(r12, r6, (byte) 1));
                    r0.ᲀᛱᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-349958774984704L));
                    r0.ᛷᲀᛸᛶ(context);
                    return;
                }
            }
        }
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1438432336809984L).concat(viewInflate.getResources().getResourceName(i)));
    }

    public static ᛷᛶᛳᛴ ᛴᛱᛲᛵ(ᛷᲈᛱᲈ r2, ᛶᲀᲇᲁ r3) {
        ᛷᛶᛳᛴ r0 = new ᛷᛶᛳᛴ(ᛴᛸᛳᛶ.ᛵᛷᛶ(r2, ᛲᛲᲈᛶ.ᛴᛱᛲᛵ), true);
        r0.ᛶᛵᛵᛷ(1, r0, r3);
        return r0;
    }

    public static ᛲᛶᛵᛴ ᛵᛷᛶ(int i, ᲁᲇᛷᛱ r2, ᛷᲈᛱᲈ r3, ᛶᲀᲇᲁ r4) {
        if ((i & 1) != 0) {
            r2 = ᛲᛲᲈᛶ.ᛴᛱᛲᛵ;
        }
        return ᲇᲈᛱᛵ((i & 2) != 0 ? 1 : 4, r2, r3, r4);
    }

    public static ᛷᛲᲀᛶ ᛵᲇᛴᲇ(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        ᛷᛲᲀᛶ r0 = new ᛷᛲᲀᛶ();
        xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
        xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "permission");
        while (true) {
            int next = xmlResourceParser.next();
            String name = xmlResourceParser.getName();
            if (next == 3 && ᲈᲀᛳᛷ.ᲁᲈᛳᛸ("receiver", name)) {
                return r0;
            }
            if (next == 2) {
                if (ᲈᲀᛳᛷ.ᲁᲈᛳᛸ("intent-filter", name)) {
                    ArrayList arrayList = r0.ᛶᛴᛵᲁ;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        r0.ᛶᛴᛵᲁ = arrayList;
                    }
                    arrayList.add(ᛸᛴᲈᛳ(xmlResourceParser));
                } else if (ᲈᲀᛳᛷ.ᲁᲈᛳᛸ("meta-data", name)) {
                    ArrayList arrayList2 = r0.ᲈᛵᲇᛶ;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        r0.ᲈᛵᲇᛶ = arrayList2;
                    }
                    arrayList2.add(ᲈᛴᛱᲇ(xmlResourceParser));
                }
            }
        }
    }

    public static ᛷᛲᲀᛶ ᛶᛱᛳᛸ(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        ᛷᛲᲀᛶ r0 = new ᛷᛲᲀᛶ();
        xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
        xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "permission");
        while (true) {
            int next = xmlResourceParser.next();
            String name = xmlResourceParser.getName();
            if (next == 3 && ᲈᲀᛳᛷ.ᲁᲈᛳᛸ("service", name)) {
                return r0;
            }
            if (next == 2) {
                if (ᲈᲀᛳᛷ.ᲁᲈᛳᛸ("intent-filter", name)) {
                    ArrayList arrayList = r0.ᛶᛴᛵᲁ;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        r0.ᛶᛴᛵᲁ = arrayList;
                    }
                    arrayList.add(ᛸᛴᲈᛳ(xmlResourceParser));
                } else if (ᲈᲀᛳᛷ.ᲁᲈᛳᛸ("meta-data", name)) {
                    ArrayList arrayList2 = r0.ᲈᛵᲇᛶ;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        r0.ᲈᛵᲇᛶ = arrayList2;
                    }
                    arrayList2.add(ᲈᛴᛱᲇ(xmlResourceParser));
                }
            }
        }
    }

    public static final ᛱᛲᛸᲁ ᛶᛲᲁᲀ(Annotation annotation) {
        return ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(annotation.annotationType());
    }

    public static final void ᛶᛴᛵᲁ(ᛶᲁᛵᛸ r38, ᲁᛷᛷᛴ r39, ᲁᛷᛷᛴ r40, ᲁᛷᛷᛴ r41, int i, ᲁᛷᛷᛴ r43, int i2, ᲁᛷᛷᛴ r45, ᲁᛷᛷᛴ r46, final long j, ᛶᛶᲁᛲ r49, final ᲁᛷᛷᛴ r50, ᛶᲁᲀᲁ r51, final int i3) {
        ᛶᲁᛵᛸ r1;
        final ᲁᛷᛷᛴ r25;
        final ᲁᛷᛷᛴ r26;
        final ᲁᛷᛷᛴ r27;
        final int i4;
        final ᲁᛷᛷᛴ r29;
        final int i5;
        final ᲁᛷᛷᛴ r31;
        final ᲁᛷᛷᛴ r32;
        final ᛶᛶᲁᛲ r35;
        ᛶᛶᲁᛲ r9;
        final ᲁᛷᛷᛴ r15;
        final ᲁᛷᛷᛴ r17;
        final ᲁᛷᛷᛴ r18;
        final ᲁᛷᛷᛴ r20;
        final ᲁᛷᛷᛴ r16;
        final ᲁᛷᛷᛴ r22;
        final int i6;
        final int i7;
        r51.ᲇᛳᛸᛱ(-420946813);
        int i8 = i3 | 115043760;
        if (r51.ᛶᛵ(i8 & 1, (306783379 & i8) != 306783378)) {
            r51.ᛶᛷᛷᛶ();
            if ((i3 & 1) == 0 || r51.ᲇᲈᛷᲈ()) {
                ᲁᛷᛷᛴ r2 = ᲈᲀᛳᛷ.ᛶᛴᛵᲁ;
                ᲁᛷᛷᛴ r3 = ᲈᲀᛳᛷ.ᲈᛵᲇᛶ;
                ᲁᛷᛷᛴ r4 = ᲈᲀᛳᛷ.ᲇᛲᛲᛳ;
                ᲁᛷᛷᛴ r5 = ᲈᲀᛳᛷ.ᛸᛲᛵᲁ;
                ᲁᛷᛷᛴ r6 = ᲈᲀᛳᛷ.ᲇᛸᛵᛶ;
                ᲁᛷᛷᛴ r7 = ᲈᲀᛳᛷ.ᛴᛱᛲᛵ;
                WeakHashMap weakHashMap = ᛷᛷᛴᛵ.ᛸᛴᲈᛳ;
                r9 = new ᛶᛶᲁᛲ(ᛶᛸᛵᛶ.ᛷᲈᛸᲀ(r51).ᛲᛲᛸᲈ, ᛶᛸᛵᛶ.ᛷᲈᛸᲀ(r51).ᲈᛵᲇᛶ);
                r15 = r2;
                r17 = r3;
                r18 = r4;
                r20 = r5;
                r16 = r6;
                r22 = r7;
                i6 = 2;
                i7 = 7;
            } else {
                r51.ᛶᛱᛸᛲ();
                r15 = r39;
                r17 = r40;
                r18 = r41;
                i6 = i;
                r20 = r43;
                i7 = i2;
                r16 = r45;
                r22 = r46;
                r9 = r49;
            }
            r51.ᛵᛷᛶ();
            boolean z = r51.ᛴᛱᛲᛵ(r9);
            Object obj = r51.ᛶᛲᲈᲈ();
            Object obj2 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
            if (z || obj == obj2) {
                obj = new ᛴᲁᲀᛵ(r9);
                r51.ᲇᛴᲈᲈ(obj);
            }
            final ᛴᲁᲀᛵ r8 = (ᛴᲁᲀᛵ) obj;
            Object obj3 = r51.ᛶᛲᲈᲈ();
            if (obj3 == obj2) {
                obj3 = new ᛱᲀᲀᲈ();
                r51.ᲇᛴᲈᲈ(obj3);
            }
            final ᛱᲀᲀᲈ r11 = (ᛱᲀᲀᲈ) obj3;
            Object obj4 = r51.ᛶᛲᲈᲈ();
            if (obj4 == obj2) {
                obj4 = new ᛱᲀᲀᲈ();
                r51.ᲇᛴᲈᲈ(obj4);
            }
            final ᛱᲀᲀᲈ r12 = (ᛱᲀᲀᲈ) obj4;
            List list = (List) r51.ᲀᛵᛵᲁ(ᲈᛳᛸᛷ.ᲇᛲᛲᛳ);
            final List list2 = list == null ? r12 : list;
            List list3 = (List) r51.ᲀᛵᛵᲁ(ᲈᛳᛸᛷ.ᛸᛲᛵᲁ);
            final List list4 = list3 == null ? r11 : list3;
            boolean z2 = r51.ᛴᛱᛲᛵ(r8) | r51.ᛴᛱᛲᛵ(r9);
            Object obj5 = r51.ᛶᛲᲈᲈ();
            if (z2 || obj5 == obj2) {
                obj5 = new ᛲᛳᛱ((Object) r8, (Object) r9, (byte) 5);
                r51.ᲇᛴᲈᲈ(obj5);
            }
            r1 = r38;
            final ᛶᲁᛵᛸ r10 = ᛳᛱᛶᛸ.ᛸᛳᛶᲁ(r1, (ᲀᛸᲁᛱ) obj5);
            final ᲁᛷᛷᛴ r13 = ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(388464071, new ᛶᲀᲇᲁ() { // from class: yyds.ᛱᛲᛴᲁ
                @Override // yyds.ᛶᲀᲇᲁ
                public final Object ᛴᛱᛲᛵ(Object obj6, Object obj7) {
                    ᛶᲁᲀᲁ r14 = (ᛶᲁᲀᲁ) obj6;
                    int iIntValue = ((Integer) obj7).intValue();
                    if (r14.ᛶᛵ(iIntValue & 1, (iIntValue & 3) != 2)) {
                        ᛷᛵᛷᛳ.ᲈᛵᲇᛶ(new ᛱᛶᛷᛳ[]{ᲈᛳᛸᛷ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(r11), ᲈᛳᛸᛷ.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ(r12), ᲈᛳᛸᛷ.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ(list2), ᲈᛳᛸᛷ.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ(list4)}, ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(-1647484281, new ᛱᲇᛵᲀ(r15, r16, r17, r18, i6, r20, i7, r22, r8, r50), r14), r14, 56);
                    } else {
                        r14.ᛶᛱᛸᛲ();
                    }
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            }, r51);
            ᲀᛷᛳᲇ r14 = (ᲀᛷᛳᲇ) ((ᛶᛱᛱᲈ) r51.ᲀᛵᛵᲁ(ᛶᛶᛷᛶ.ᛶᛴᛵᲁ)).ᲁᛱᲀᲈ.getValue();
            long j2 = r14.ᛶᛴᛵᲁ;
            final float f = ((ᛵᲇᛳᲀ) r51.ᲀᛵᛵᲁ(ᛶᛲᲈᲇ.ᲁᲈᲁᛶ)).ᲁᛵᲀᛵ(0.0f);
            ᛷᛵᛷᛳ.ᛶᛴᛵᲁ(ᲇᛴᛴᛳ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(r14), ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(-28473432, new ᛶᲀᲇᲁ() { // from class: yyds.ᛸᛷᛲᛱ
                @Override // yyds.ᛶᲀᲇᲁ
                public final Object ᛴᛱᛲᛵ(Object obj6, Object obj7) {
                    ᛴᲈᲇᛴ r0 = ᲁᛲᲇᛳ.ᛲᛲᛸᲈ;
                    ᛶᲁᲀᲁ r19 = (ᛶᲁᲀᲁ) obj6;
                    int iIntValue = ((Integer) obj7).intValue();
                    if (r19.ᛶᛵ(iIntValue & 1, (iIntValue & 3) != 2)) {
                        Object obj8 = r19.ᛶᛲᲈᲈ();
                        if (obj8 == ᛷᲈᲀᛵ.ᛶᛴᛵᲁ) {
                            obj8 = new ᛳᛵᲀᛸ((byte) 5);
                            r19.ᲇᛴᲈᲈ(obj8);
                        }
                        AtomicInteger atomicInteger = ᛲᲇᲈᛷ.ᛶᛴᛵᲁ;
                        ᛶᲁᛵᛸ r21 = ᛳᛴᛱᛸ.ᲀᲈᛳᲁ(r10.ᲇᛲᛲᛳ(new ᛷᛳᲈᲇ((ᲀᛸᲁᛱ) obj8)), r0, j, f);
                        ᲁᛱᲈᛷ r23 = ᛵᲀᲇᲇ.ᲇᛲᛲᛳ(ᛶᲀᲇᛶ.ᛸᛳᛱᛷ, true);
                        int iHashCode = Long.hashCode(r19.ᛶᛷᛷᛶ);
                        ᲁᲁᛶ r24 = r19.ᲁᲈᛳᛸ();
                        ᛶᲁᛵᛸ r28 = ᛳᛴᛱᛸ.ᲈᛶᛱᛳ(r19, r21);
                        ᛲᲈᲁᲇ.ᲇᛲᛲᛳ.getClass();
                        ᛸᛴᲁᛱ r30 = ᛲᛵᛶᲇ.ᲈᛵᲇᛶ;
                        r19.ᛷᲇᛲᛷ();
                        if (r19.ᛸᛲᲁᲀ) {
                            r19.ᛷᲈᛸᲀ(r30);
                        } else {
                            r19.ᛳᛵᲀᛶ();
                        }
                        ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r23, ᛲᛵᛶᲇ.ᲇᛸᛵᛶ, r19);
                        ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r24, ᛲᛵᛶᲇ.ᛸᛲᛵᲁ, r19);
                        ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(Integer.valueOf(iHashCode), ᛲᛵᛶᲇ.ᛴᛱᛲᛵ, r19);
                        ᛱᛶᲀᲁ.ᛳᲈᲁᛲ(r19, ᛲᛵᛶᲇ.ᛲᛲᛸᲈ);
                        ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r28, ᛲᛵᛶᲇ.ᲇᛲᛲᛳ, r19);
                        r13.ᛴᛱᛲᛵ(r19, 0);
                        r19.ᲇᲈᛱᛵ(true);
                    } else {
                        r19.ᛶᛱᛸᛲ();
                    }
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            }, r51), r51, 56);
            r35 = r9;
            r25 = r15;
            r31 = r16;
            r26 = r17;
            r27 = r18;
            i4 = i6;
            r29 = r20;
            i5 = i7;
            r32 = r22;
        } else {
            r1 = r38;
            r51.ᛶᛱᛸᛲ();
            r25 = r39;
            r26 = r40;
            r27 = r41;
            i4 = i;
            r29 = r43;
            i5 = i2;
            r31 = r45;
            r32 = r46;
            r35 = r49;
        }
        ᛸᛳᲇᲇ r0 = r51.ᛸᛳᛶᲁ();
        if (r0 != null) {
            final ᛶᲁᛵᛸ r24 = r1;
            r0.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ(r25, r26, r27, i4, r29, i5, r31, r32, j, r35, r50, i3) { // from class: yyds.ᛸᛷᛵᛵ
                public final /* synthetic */ ᲁᛷᛷᛴ ᛲᛲᛸᲈ;
                public final /* synthetic */ long ᛲᛴᲁᛷ;
                public final /* synthetic */ ᲁᛷᛷᛴ ᛵᛷᛶ;
                public final /* synthetic */ ᲁᛷᛷᛴ ᛶᛲᲁᲀ;
                public final /* synthetic */ ᲁᛷᛷᛴ ᛷᲈᛸᲀ;
                public final /* synthetic */ ᲁᛷᛷᛴ ᛸᛳᛱᛷ;
                public final /* synthetic */ byte ᲀᛵᛵᲁ;
                public final /* synthetic */ ᲁᛷᛷᛴ ᲁᛱᲇᛳ;
                public final /* synthetic */ byte ᲁᲈᛳᛸ;
                public final /* synthetic */ ᲁᛷᛷᛴ ᲁᲈᲁᛶ;
                public final /* synthetic */ ᛶᛶᲁᛲ ᲇᲈᛱᛵ;

                @Override // yyds.ᛶᲀᲇᲁ
                public final Object ᛴᛱᛲᛵ(Object obj6, Object obj7) {
                    ((Integer) obj7).getClass();
                    int i9 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(805306375);
                    ᛸᲁᲇᛱ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, (ᛶᲁᲀᲁ) obj6, i9);
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            };
        }
    }

    public static ᛴᛵᲈ ᛷᲈᛸᲀ(double d, double d2) {
        ᛷᛷᲇᛵ r0;
        ᲀᛶᛶᲁ r1 = new ᲀᛶᛶᲁ(d, d2);
        int i = 100;
        int i2 = 0;
        while (i2 < i) {
            int i3 = (i2 + i) / 2;
            int i4 = i3 + 1;
            boolean z = r1.ᛶᛴᛵᲁ(i3) < r1.ᛶᛴᛵᲁ(i4);
            if (r1.ᛶᛴᛵᲁ(i3) >= r1.ᲈᛵᲇᛶ - 0.01d) {
                if (Math.abs(i2 - 50) < Math.abs(i - 50)) {
                    i = i3;
                } else {
                    if (i2 == i3) {
                        r0 = ᛳᲁᛲᲁ.ᲁᲈᛳᛸ(r1.ᛶᛴᛵᲁ, r1.ᲈᛵᲇᛶ, i2);
                        return new ᛴᛵᲈ(d, d2, r0);
                    }
                    i2 = i3;
                }
            } else if (z) {
                i2 = i4;
            } else {
                i = i3;
            }
        }
        r0 = ᛳᲁᛲᲁ.ᲁᲈᛳᛸ(r1.ᛶᛴᛵᲁ, r1.ᲈᛵᲇᛶ, i2);
        return new ᛴᛵᲈ(d, d2, r0);
    }

    public static final void ᛸᛲᛵᲁ(ᲁᲀᛸᛱ r8, ᛶᲁᛵᛸ r9, ᛶᲀᲇᲁ r10, ᛶᲁᲀᲁ r11, int i) {
        int i2;
        r11.ᲇᛳᛸᛱ(-511989831);
        if ((i & 6) == 0) {
            i2 = (r11.ᲁᲈᲁᛶ(r8) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= r11.ᛴᛱᛲᛵ(r9) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= r11.ᲁᲈᲁᛶ(r10) ? 256 : 128;
        }
        if (r11.ᛶᛵ(i2 & 1, (i2 & 147) != 146)) {
            int iHashCode = Long.hashCode(r11.ᛶᛷᛷᛶ);
            ᲁᛶᲈᛲ r1 = ᛴᛵᲈᛷ.ᲁᲈᛳᛸ(r11);
            ᛶᲁᛵᛸ r2 = ᛳᛴᛱᛸ.ᲈᛶᛱᛳ(r11, r9);
            ᲁᲁᛶ r5 = r11.ᲁᲈᛳᛸ();
            ᛸᛴᲁᛱ r6 = ᛸᛴᲁᛱ.ᲁᲈᛳᛸ;
            r11.ᛷᲇᛲᛷ();
            if (r11.ᛸᛲᲁᲀ) {
                r11.ᛷᲈᛸᲀ(r6);
            } else {
                r11.ᛳᛵᲀᛶ();
            }
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r8, r8.ᲈᛵᲇᛶ, r11);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r1, r8.ᲇᛲᛲᛳ, r11);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r10, r8.ᛸᛲᛵᲁ, r11);
            ᛲᲈᲁᲇ.ᲇᛲᛲᛳ.getClass();
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r5, ᛲᛵᛶᲇ.ᛸᛲᛵᲁ, r11);
            ᛱᛶᲀᲁ.ᛳᲈᲁᛲ(r11, ᛲᛵᛶᲇ.ᛲᛲᛸᲈ);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r2, ᛲᛵᛶᲇ.ᲇᛲᛲᛳ, r11);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(Integer.valueOf(iHashCode), ᛲᛵᛶᲇ.ᛴᛱᛲᛵ, r11);
            r11.ᲇᲈᛱᛵ(true);
            if (r11.ᛲᲀᛳᛶ()) {
                r11.ᛷᲀᛸᛶ(-1259187287);
                r11.ᲇᲈᛱᛵ(false);
            } else {
                r11.ᛷᲀᛸᛶ(-1259245908);
                boolean z = r11.ᲁᲈᲁᛶ(r8);
                Object obj = r11.ᛶᛲᲈᲈ();
                if (z || obj == ᛷᲈᲀᛵ.ᛶᛴᛵᲁ) {
                    obj = new ᛸᲇᛷᛶ((Object) r8, (byte) 11);
                    r11.ᲇᛴᲈᲈ(obj);
                }
                ᛱᛵᲀᛸ.ᲇᛸᛵᛶ((ᛷᛲᲁᛶ) obj, r11);
                r11.ᲇᲈᛱᛵ(false);
            }
        } else {
            r11.ᛶᛱᛸᛲ();
        }
        ᛸᛳᲇᲇ r12 = r11.ᛸᛳᛶᲁ();
        if (r12 != null) {
            r12.ᛸᛲᛵᲁ = new ᛱᛷᛸᛶ(r8, r9, r10, i);
        }
    }

    public static final float ᛸᛳᛱᛷ(float f) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((((long) Float.floatToRawIntBits(f)) & 8589934591L) / 3)) + 709952852);
        float f2 = fIntBitsToFloat - ((fIntBitsToFloat - (f / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f2 - ((f2 - (f / (f2 * f2))) * 0.33333334f);
    }

    public static final ᛶᲁᛵᛸ ᛸᛳᛶᲁ(ᛶᲁᛵᛸ r1, ᲀᛸᲁᛱ r2) {
        return r1.ᲇᛲᛲᛳ(new ᛶᛳᲈ(r2));
    }

    public static ᛷᛲᲀᛶ ᛸᛴᲈᛳ(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        ᛷᛲᲀᛶ r0 = new ᛷᛲᲀᛶ();
        r0.ᛶᛴᛵᲁ = new ArrayList();
        r0.ᲈᛵᲇᛶ = new ArrayList();
        while (true) {
            int next = xmlResourceParser.next();
            String name = xmlResourceParser.getName();
            if (next == 3 && ᲈᲀᛳᛷ.ᲁᲈᛳᛸ("intent-filter", name)) {
                return r0;
            }
            if (next == 2) {
                if (ᲈᲀᛳᛷ.ᲁᲈᛳᛸ("action", name)) {
                    r0.ᛶᛴᛵᲁ.add(xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name"));
                } else if (ᲈᲀᛳᛷ.ᲁᲈᛳᛸ("category", name)) {
                    r0.ᲈᛵᲇᛶ.add(xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name"));
                }
            }
        }
    }

    public static View ᲀᛵᛵᲁ(int i) {
        Window window;
        View decorView;
        if (i == -1 || i == 0) {
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-392663634808832L) + i;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
            if (str.length() != 0) {
                int length = str.length();
                int i2 = 0;
                while (i2 < length) {
                    int i3 = i2 + 2000;
                    if (i3 > length) {
                        i3 = length;
                    }
                    String strSubstring = str.substring(i2, i3);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                    i2 = i3;
                }
            }
        } else {
            ᛶᲀᛳᛲ r0 = new ᛶᲀᛳᛲ();
            Activity topActivity = ActivityStack.getTopActivity();
            IBinder windowToken = (topActivity == null || (window = topActivity.getWindow()) == null || (decorView = window.getDecorView()) == null) ? null : decorView.getWindowToken();
            ᛵᛸᛶᛳ r3 = ᛵᛸᛶᛳ.ᛶᛴᛵᲁ;
            ᲁᛱᲀᲈ r4 = new ᲁᛱᲀᲈ((Object) r0, (Object) windowToken, (byte) 10);
            r3.getClass();
            ᛵᛸᛶᛳ.ᛲᛴᲁᛷ(r4);
            ViewGroup viewGroup = (ViewGroup) r0.ᛴᛱᛲᛵ;
            if (viewGroup == null) {
                viewGroup = null;
            } else {
                ViewGroup viewGroup2 = ᛴᛵᛲᲈ.ᛷᲈᛸᲀ(viewGroup);
                if (viewGroup2 != null) {
                    viewGroup = viewGroup2;
                }
            }
            if (viewGroup != null) {
                return viewGroup.findViewById(i);
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class ᲁᛱᲇᛳ(ᛱᛲᛸᲁ r2) {
        Class cls = r2.ᛶᛴᛵᲁ();
        if (cls.isPrimitive()) {
            String name = cls.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return cls;
    }

    public static ᛷᛲᲀᛶ ᲁᛵᲀᛵ(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        ᛷᛲᲀᛶ r0 = new ᛷᛲᲀᛶ();
        xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
        xmlResourceParser.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "supportsPictureInPicture", false);
        while (true) {
            int next = xmlResourceParser.next();
            String name = xmlResourceParser.getName();
            if (next == 3 && (ᲈᲀᛳᛷ.ᲁᲈᛳᛸ("activity", name) || ᲈᲀᛳᛷ.ᲁᲈᛳᛸ("activity-alias", name))) {
                break;
            }
            if (next == 2) {
                if (ᲈᲀᛳᛷ.ᲁᲈᛳᛸ("intent-filter", name)) {
                    ArrayList arrayList = r0.ᛶᛴᛵᲁ;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        r0.ᛶᛴᛵᲁ = arrayList;
                    }
                    arrayList.add(ᛸᛴᲈᛳ(xmlResourceParser));
                } else if (ᲈᲀᛳᛷ.ᲁᲈᛳᛸ("meta-data", name)) {
                    ArrayList arrayList2 = r0.ᲈᛵᲇᛶ;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        r0.ᲈᛵᲇᛶ = arrayList2;
                    }
                    arrayList2.add(ᲈᛴᛱᲇ(xmlResourceParser));
                }
            }
        }
        return r0;
    }

    public static ᛳᛲᲈᛸ ᲁᲈᛳᛸ(String str) throws IOException {
        if (str.equals("http/1.0")) {
            return ᛳᛲᲈᛸ.ᛲᛲᛸᲈ;
        }
        if (str.equals("http/1.1")) {
            return ᛳᛲᲈᛸ.ᲁᲈᲁᛶ;
        }
        if (str.equals("h2_prior_knowledge")) {
            return ᛳᛲᲈᛸ.ᛷᲈᛸᲀ;
        }
        if (str.equals("h2")) {
            return ᛳᛲᲈᛸ.ᲀᛵᛵᲁ;
        }
        if (str.equals("spdy/3.1")) {
            return ᛳᛲᲈᛸ.ᛸᛳᛱᛷ;
        }
        if (str.equals("quic")) {
            return ᛳᛲᲈᛸ.ᲁᲈᛳᛸ;
        }
        if (ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, "h3", false)) {
            return ᛳᛲᲈᛸ.ᛶᛲᲁᲀ;
        }
        ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("Unexpected protocol: ".concat(str));
        return null;
    }

    public static String ᲁᲈᲁᛶ(String str, String str2, String str3, String str4) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IOException, InvalidAlgorithmParameterException {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-937759409180672L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-937806653820928L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-937845308526592L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-937883963232256L);
        byte[] bArrDecode = Base64.getDecoder().decode(str);
        byte[] bArr = ᲁᲇᲁᲈ.ᛶᛱᛸᛲ(bArrDecode, 0, 16);
        byte[] bArr2 = ᲁᲇᲁᲈ.ᛶᛱᛸᛲ(bArrDecode, 16, 32);
        byte[] bArr3 = ᲁᲇᲁᲈ.ᛶᛱᛸᛲ(bArrDecode, 32, bArrDecode.length);
        char[] charArray = ᲁᛸᛵᛴ.ᛴᛱᛲᛵ(str2, str3, str4).toCharArray();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-937922617937920L);
        byte[] encoded = SecretKeyFactory.getInstance(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-937995632381952L)).generateSecret(new PBEKeySpec(charArray, bArr, 10000, 256)).getEncoded();
        if (bArr3.length != 0) {
            byte[] bArr4 = new byte[bArr3.length];
            int length = bArr3.length - 1;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    bArr4[length - i] = bArr3[i];
                    if (i == length) {
                        break;
                    }
                    i++;
                }
            }
            bArr3 = bArr4;
        }
        byte[] bArr5 = new byte[bArr3.length];
        int length2 = bArr3.length;
        for (int i2 = 0; i2 < length2; i2++) {
            bArr5[i2] = (byte) (bArr3[i2] ^ encoded[i2 % encoded.length]);
        }
        Cipher cipher = Cipher.getInstance(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-938085826695168L));
        cipher.init(2, new SecretKeySpec(encoded, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-938176021008384L)), new IvParameterSpec(bArr2));
        GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(cipher.doFinal(bArr5)));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, gZIPInputStream.available()));
        ᛲᛸᛸᛲ.ᛸᛳᛱᛷ(gZIPInputStream, byteArrayOutputStream, 8192);
        return new String(byteArrayOutputStream.toByteArray(), ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
    }

    public static final void ᲇᛲᛲᛳ(ᛶᲁᛵᛸ r4, ᛶᲀᲇᲁ r5, ᛶᲁᲀᲁ r6, int i, int i2) {
        int i3;
        r6.ᲇᛳᛸᛱ(-1298353104);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (r6.ᛴᛱᛲᛵ(r4) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= r6.ᲁᲈᲁᛶ(r5) ? 32 : 16;
        }
        if (r6.ᛶᛵ(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                r4 = ᲇᛲᲁᛸ.ᛶᛴᛵᲁ;
            }
            Object obj = r6.ᛶᛲᲈᲈ();
            if (obj == ᛷᲈᲀᛵ.ᛶᛴᛵᲁ) {
                obj = new ᲁᲀᛸᛱ();
                r6.ᲇᛴᲈᲈ(obj);
            }
            ᛸᛲᛵᲁ((ᲁᲀᛸᛱ) obj, r4, r5, r6, (i3 << 3) & 1008);
        } else {
            r6.ᛶᛱᛸᛲ();
        }
        ᛸᛳᲇᲇ r7 = r6.ᛸᛳᛶᲁ();
        if (r7 != null) {
            r7.ᛸᛲᛵᲁ = new ᛸᛲᛶᛵ(r4, r5, i, i2);
        }
    }

    public static final ᛷᛳᲁᛵ ᲇᛸᛵᛶ(ᛷᛳᲁᛵ r0) {
        if (r0 == null) {
            r0 = null;
        }
        if (r0 != null) {
            return r0;
        }
        ᛱᛶᛲᛵ.ᲈᛵᲇᛶ("Inconsistent composition");
        throw new ᲀᛸᛳᲀ();
    }

    public static final ᛲᛶᛵᛴ ᲇᲈᛱᛵ(int i, ᲁᲇᛷᛱ r2, ᛷᲈᛱᲈ r3, ᛶᲀᲇᲁ r4) {
        ᲁᲇᛷᛱ r5 = ᛴᛸᛳᛶ.ᛵᛷᛶ(r3, r2);
        ᛲᛶᛵᛴ r6 = i == 2 ? new ᛲᛱᲈᛳ(r5, r4) : new ᛲᛶᛵᛴ(r5, true);
        r6.ᛶᛵᛵᛷ(i, r6, r4);
        return r6;
    }

    public static final void ᲇᲈᛷᲈ(ᛱᛵᲇᛱ r2, ᛸᛴᛶᲀ r3, int i) {
        while (true) {
            int i2 = r2.ᛸᛴᲈᛳ;
            if (i > i2 && i < r2.ᛵᲇᛴᲇ) {
                return;
            }
            if (i2 == 0 && i == 0) {
                return;
            }
            r2.ᛶᛲᲈᲈ();
            if (r2.ᛶᛱᛳᛸ(r2.ᛸᛴᲈᛳ)) {
                r3.ᛶᛲᲁᲀ();
            }
            r2.ᛸᛳᛱᛷ();
        }
    }

    public static ᛲᛶᲈ ᲈᛴᛱᲇ(XmlResourceParser xmlResourceParser) {
        ᛲᛶᲈ r0 = new ᛲᛶᲈ();
        r0.ᛶᛴᛵᲁ = "";
        r0.ᛶᛴᛵᲁ = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
        r0.ᲈᛵᲇᛶ = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "value");
        xmlResourceParser.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "resource", 0);
        return r0;
    }

    public static final void ᲈᛵᲇᛶ(ᲁᛷᛷᛴ r26, ᲁᛷᛷᛴ r27, ᲁᛷᛷᛴ r28, ᲁᛷᛷᛴ r29, final int i, ᲁᛷᛷᛴ r31, final int i2, ᲁᛷᛷᛴ r33, final ᛸᛵᲈᲇ r34, ᲁᛷᛷᛴ r35, ᛶᲁᲀᲁ r36, int i3) {
        r36.ᲇᛳᛸᛱ(794821603);
        int i4 = i3 | (r36.ᲁᲈᲁᛶ(r26) ? 4 : 2) | (r36.ᲁᲈᲁᛶ(r27) ? 32 : 16) | (r36.ᲁᲈᲁᛶ(r28) ? 256 : 128) | (r36.ᲁᲈᲁᛶ(r29) ? 2048 : 1024) | (r36.ᛸᛲᛵᲁ(i) ? 16384 : 8192) | (r36.ᲁᲈᲁᛶ(r31) ? 131072 : 65536) | (r36.ᛸᛲᛵᲁ(i2) ? 1048576 : 524288) | (r36.ᲁᲈᲁᛶ(r33) ? 8388608 : 4194304) | (r36.ᛴᛱᛲᛵ(r34) ? 67108864 : 33554432) | (r36.ᲁᲈᲁᛶ(r35) ? 536870912 : 268435456);
        if (r36.ᛶᛵ(i4 & 1, (i4 & 306783379) != 306783378)) {
            Object obj = r36.ᛶᛲᲈᲈ();
            Object obj2 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
            if (obj == obj2) {
                obj = new ᛳᛱᛵᲀ();
                r36.ᲇᛴᲈᲈ(obj);
            }
            final ᛳᛱᛵᲀ r11 = (ᛳᛱᛵᲀ) obj;
            boolean z = (i4 & 29360128) == 8388608;
            Object obj3 = r36.ᛶᛲᲈᲈ();
            if (z || obj3 == obj2) {
                obj3 = new ᲁᛷᛷᛴ(-798983350, true, new ᛴᛷᛲᛶ(r33, (byte) 4));
                r36.ᲇᛴᲈᲈ(obj3);
            }
            final ᛶᲀᲇᲁ r12 = (ᛶᲀᲇᲁ) obj3;
            boolean z2 = (i4 & 14) == 4;
            Object obj4 = r36.ᛶᛲᲈᲈ();
            if (z2 || obj4 == obj2) {
                obj4 = new ᲁᛷᛷᛴ(-1509973434, true, new ᛴᛷᛲᛶ(r26, (byte) 5));
                r36.ᲇᛴᲈᲈ(obj4);
            }
            final ᛶᲀᲇᲁ r8 = (ᛶᲀᲇᲁ) obj4;
            boolean z3 = (i4 & 112) == 32;
            Object obj5 = r36.ᛶᛲᲈᲈ();
            if (z3 || obj5 == obj2) {
                obj5 = new ᲁᛷᛷᛴ(-636394913, true, new ᛴᛷᛲᛶ(r27, (byte) 6));
                r36.ᲇᛴᲈᲈ(obj5);
            }
            final ᛶᲀᲇᲁ r7 = (ᛶᲀᲇᲁ) obj5;
            boolean z4 = (i4 & 7168) == 2048;
            Object obj6 = r36.ᛶᛲᲈᲈ();
            if (z4 || obj6 == obj2) {
                obj6 = new ᲁᛷᛷᛴ(-987087274, true, new ᛴᛷᛲᛶ(r29, (byte) 7));
                r36.ᲇᛴᲈᲈ(obj6);
            }
            final ᛶᲀᲇᲁ r2 = (ᛶᲀᲇᲁ) obj6;
            boolean z5 = (458752 & i4) == 131072;
            Object obj7 = r36.ᛶᛲᲈᲈ();
            if (z5 || obj7 == obj2) {
                obj7 = new ᲁᛷᛷᛴ(-1570830911, true, new ᛴᛷᛲᛶ(r31, (byte) 8));
                r36.ᲇᛴᲈᲈ(obj7);
            }
            final ᛶᲀᲇᲁ r4 = (ᛶᲀᲇᲁ) obj7;
            boolean z6 = (1879048192 & i4) == 536870912;
            Object obj8 = r36.ᛶᛲᲈᲈ();
            if (z6 || obj8 == obj2) {
                obj8 = new ᲁᛷᛷᛴ(1864807395, true, new ᛲᲀᛳᛶ((Object) r35, (Object) r11, (byte) 11));
                r36.ᲇᛴᲈᲈ(obj8);
            }
            final ᛶᲀᲇᲁ r6 = (ᛶᲀᲇᲁ) obj8;
            boolean z7 = (i4 & 896) == 256;
            Object obj9 = r36.ᛶᛲᲈᲈ();
            if (z7 || obj9 == obj2) {
                obj9 = new ᲁᛷᛷᛴ(-1195340018, true, new ᛴᛷᛲᛶ(r28, (byte) 3));
                r36.ᲇᛴᲈᲈ(obj9);
            }
            final ᛶᲀᲇᲁ r9 = (ᛶᲀᲇᲁ) obj9;
            boolean z8 = ((234881024 & i4) == 67108864) | r36.ᛴᛱᛲᛵ(r12) | r36.ᛴᛱᛲᛵ(r8) | r36.ᛴᛱᛲᛵ(r7) | r36.ᛴᛱᛲᛵ(r2) | ((57344 & i4) == 16384) | r36.ᛴᛱᛲᛵ(r9) | r36.ᛴᛱᛲᛵ(r4) | r36.ᛴᛱᛲᛵ(r6) | ((i4 & 3670016) == 1048576);
            Object obj10 = r36.ᛶᛲᲈᲈ();
            if (z8 || obj10 == obj2) {
                Object obj11 = new ᛶᲀᲇᲁ() { // from class: yyds.ᛸᛷᲇᛷ
                    @Override // yyds.ᛶᲀᲇᲁ
                    public final Object ᛴᛱᛲᛵ(Object obj12, Object obj13) {
                        int i5;
                        int i6;
                        ᛸᛸᛳᛶ r3;
                        Integer numValueOf;
                        int i7;
                        int iIntValue;
                        int i8;
                        int i9;
                        final ᲁᲇᲀᲀ r10 = (ᲁᲇᲀᲀ) obj12;
                        ᛴᲁᛸᛵ r1 = (ᛴᲁᛸᛵ) obj13;
                        final int i10 = ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(r1.ᛶᛴᛵᲁ);
                        long j = r1.ᛶᛴᛵᲁ;
                        final int i11 = ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j);
                        int i12 = ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(j);
                        int i13 = ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j);
                        if (i12 < 0 || i13 < 0) {
                            ᛷᛴᛸᲀ.ᛶᛴᛵᲁ("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
                        }
                        long j2 = ᛴᛸᛶᛶ.ᛲᛲᛸᲈ(0, i12, 0, i13);
                        final ᛸᛵᲈᲇ r5 = r34;
                        final int i14 = r5.ᲈᛵᲇᛶ(r10);
                        final int i15 = r5.ᛶᛴᛵᲁ(r10, r10.getLayoutDirection());
                        final int i16 = r5.ᲇᛲᛲᛳ(r10, r10.getLayoutDirection());
                        final int i17 = r5.ᛸᛲᛵᲁ(r10);
                        final ᛳᛱ r18 = ((ᛲᲈᲀᲇ) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(r10.ᲇᲀᛴᛸ(ᲀᲁᲇᛴ.ᛷᲈᛸᲀ, r12))).ᲇᛸᛵᛶ(j2);
                        final ᛳᛱ r13 = ((ᛲᲈᲀᲇ) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(r10.ᲇᲀᛴᛸ(ᲀᲁᲇᛴ.ᛴᛱᛲᛵ, r8))).ᲇᛸᛵᛶ(j2);
                        int i18 = (-i15) - i16;
                        int i19 = -i17;
                        final ᛳᛱ r14 = ((ᛲᲈᲀᲇ) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(r10.ᲇᲀᛴᛸ(ᲀᲁᲇᛴ.ᲁᲈᲁᛶ, r7))).ᲇᛸᛵᛶ(ᛴᛸᛶᛶ.ᲁᲈᲁᛶ(i18, i19, j2));
                        final ᛳᛱ r15 = ((ᛲᲈᲀᲇ) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(r10.ᲇᲀᛴᛸ(ᲀᲁᲇᛴ.ᲀᛵᛵᲁ, r2))).ᲇᛸᛵᛶ(ᛴᛸᛶᛶ.ᲁᲈᲁᛶ(i18, i19, j2));
                        int i20 = r15.ᛴᛱᛲᛵ;
                        byte b = i;
                        ᲀᲈᲈᲁ r16 = ᲀᲈᲈᲁ.ᛴᛱᛲᛵ;
                        if (i20 == 0 && r15.ᛲᛲᛸᲈ == 0) {
                            r3 = null;
                        } else {
                            int i21 = r15.ᛲᛲᛸᲈ;
                            if (b == 0) {
                                if (r10.getLayoutDirection() == r16) {
                                    i5 = r10.ᛲᲀᛳᛶ(12.0f);
                                    i6 = i5 + i15;
                                } else {
                                    i6 = ((i10 - r10.ᛲᲀᛳᛶ(12.0f)) - i20) - i16;
                                }
                            } else if (b != 2 && b != 3) {
                                i6 = (((i10 - i20) + i15) - i16) / 2;
                            } else if (r10.getLayoutDirection() == r16) {
                                i6 = ((i10 - r10.ᛲᲀᛳᛶ(12.0f)) - i20) - i16;
                            } else {
                                i5 = r10.ᛲᲀᛳᛶ(12.0f);
                                i6 = i5 + i15;
                            }
                            r3 = new ᛸᛸᛳᛶ();
                            r3.ᛶᛴᛵᲁ = i6;
                            r3.ᲈᛵᲇᛶ = i21;
                        }
                        final ᛳᛱ r17 = ((ᛲᲈᲀᲇ) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(r10.ᲇᲀᛴᛸ(ᲀᲁᲇᛴ.ᛲᛲᛸᲈ, r9))).ᲇᛸᛵᛶ(j2);
                        boolean z9 = r17.ᛴᛱᛲᛵ == 0 && r17.ᛲᛲᛸᲈ == 0;
                        if (r3 != null) {
                            int i22 = r3.ᲈᛵᲇᛶ;
                            if (z9 || b == 3) {
                                i8 = r10.ᛲᲀᛳᛶ(12.0f) + i22;
                                i9 = r5.ᛸᛲᛵᲁ(r10);
                            } else {
                                i8 = r17.ᛲᛲᛸᲈ + i22;
                                i9 = r10.ᛲᲀᛳᛶ(12.0f);
                            }
                            numValueOf = Integer.valueOf(i9 + i8);
                        } else {
                            numValueOf = null;
                        }
                        int i23 = r14.ᛲᛲᛸᲈ;
                        if (i23 != 0) {
                            if (numValueOf != null) {
                                iIntValue = numValueOf.intValue();
                            } else {
                                Integer numValueOf2 = z9 ? null : Integer.valueOf(r17.ᛲᛲᛸᲈ);
                                iIntValue = numValueOf2 != null ? numValueOf2.intValue() : r5.ᛸᛲᛵᲁ(r10);
                            }
                            i7 = i23 + iIntValue;
                        } else {
                            i7 = 0;
                        }
                        final Integer num = numValueOf;
                        final ᛳᛱ r19 = ((ᛲᲈᲀᲇ) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(r10.ᲇᲀᛴᛸ(ᲀᲁᲇᛴ.ᛸᛳᛱᛷ, r4))).ᲇᛸᛵᛶ(ᛴᛸᛶᛶ.ᲁᲈᲁᛶ(i18, i19, j2));
                        boolean z10 = r19.ᛴᛱᛲᛵ == 0 && r19.ᛲᛲᛸᲈ == 0;
                        float f = (r13.ᛴᛱᛲᛵ == 0 && r13.ᛲᛲᛸᲈ == 0) ? r10.ᛷᲀᛸᛶ(r5.ᲈᛵᲇᛶ(r10)) : r10.ᛷᲀᛸᛶ(r13.ᛲᛲᛸᲈ);
                        float f2 = z9 ? r10.ᛷᲀᛸᛶ(r5.ᛸᛲᛵᲁ(r10)) : r10.ᛷᲀᛸᛶ(r17.ᛲᛲᛸᲈ);
                        final boolean z11 = z10;
                        ᲀᲈᲈᲁ layoutDirection = r10.getLayoutDirection();
                        float f3 = layoutDirection == r16 ? r10.ᛷᲀᛸᛶ(r5.ᛶᛴᛵᲁ(r10, layoutDirection)) : r10.ᛷᲀᛸᛶ(r5.ᲇᛲᛲᛳ(r10, layoutDirection));
                        ᲀᲈᲈᲁ layoutDirection2 = r10.getLayoutDirection();
                        r11.ᛶᛴᛵᲁ.setValue(new ᛸᲈᛲᛶ(f3, f, layoutDirection2 == r16 ? r10.ᛷᲀᛸᛶ(r5.ᲇᛲᛲᛳ(r10, layoutDirection2)) : r10.ᛷᲀᛸᛶ(r5.ᛶᛴᛵᲁ(r10, layoutDirection2)), f2));
                        final ᛳᛱ r20 = ((ᛲᲈᲀᲇ) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(r10.ᲇᲀᛴᛸ(ᲀᲁᲇᛴ.ᲁᲈᛳᛸ, r6))).ᲇᛸᛵᛶ(j2);
                        final byte b2 = i2;
                        final int i24 = i7;
                        final ᛸᛸᛳᛶ r110 = r3;
                        return r10.ᲀᛱᛶ(i10, i11, ᛶᲇᛵᲈ.ᛴᛱᛲᛵ, new ᲀᛸᲁᛱ() { // from class: yyds.ᛳᛴᲇᛵ
                            @Override // yyds.ᲀᛸᲁᛱ
                            public final Object ᲁᲈᲁᛶ(Object obj14) {
                                ᛵᲈᛸᛶ r21 = (ᛵᲈᛸᛶ) obj14;
                                ᛵᲈᛸᛶ.ᛲᛲᛸᲈ(r21, r20, 0, 0);
                                ᛳᛱ r22 = r13;
                                ᛵᲈᛸᛶ.ᛲᛲᛸᲈ(r21, r22, 0, 0);
                                ᛳᛱ r23 = r14;
                                int i25 = r23.ᛴᛱᛲᛵ;
                                int i26 = i10;
                                ᲁᲇᲀᲀ r24 = r10;
                                ᲀᲈᲈᲁ layoutDirection3 = r24.getLayoutDirection();
                                ᛸᛵᲈᲇ r25 = r5;
                                int i27 = ((r25.ᛶᛴᛵᲁ(r24, layoutDirection3) + (i26 - i25)) - r25.ᲇᛲᛲᛳ(r24, r24.getLayoutDirection())) / 2;
                                int i28 = i11;
                                ᛵᲈᛸᛶ.ᛲᛲᛸᲈ(r21, r23, i27, i28 - i24);
                                ᛳᛱ r30 = r17;
                                ᛵᲈᛸᛶ.ᛲᛲᛸᲈ(r21, r30, 0, i28 - r30.ᛲᛲᛸᲈ);
                                if (!z11) {
                                    ᛳᛱ r32 = r19;
                                    int i29 = r32.ᛴᛱᛲᛵ;
                                    int i30 = r32.ᛲᛲᛸᲈ;
                                    ᛳᛸᛷᛴ r111 = ᛶᲀᲇᛶ.ᲇᲈᛱᛵ;
                                    byte b3 = b2;
                                    if (b3 == 0) {
                                        r111 = ᛶᲀᲇᛶ.ᛸᛳᛱᛷ;
                                    } else if (b3 == 1) {
                                        r111 = ᛶᲀᲇᛶ.ᲁᲈᛳᛸ;
                                    } else if (b3 == 2) {
                                        r111 = ᛶᲀᲇᛶ.ᛲᛴᲁᛷ;
                                    } else if (b3 == 3) {
                                        r111 = ᛶᲀᲇᛶ.ᛷᲈᛸᲀ;
                                    } else if (b3 == 4) {
                                        r111 = ᛶᲀᲇᛶ.ᲁᛱᲇᛳ;
                                    } else if (b3 == 5) {
                                        r111 = ᛶᲀᲇᛶ.ᛵᛷᛶ;
                                    } else if (b3 == 6) {
                                        r111 = ᛶᲀᲇᛶ.ᲀᛵᛵᲁ;
                                    }
                                    ᛳᛸᛷᛴ r112 = r111;
                                    int i31 = i15;
                                    int i32 = (i26 - i31) - i16;
                                    int i33 = i28 - r22.ᛲᛲᛸᲈ;
                                    int i34 = i14;
                                    long j3 = r112.ᛶᛴᛵᲁ((((long) i29) << 32) | (((long) i30) & 4294967295L), (((long) i32) << 32) | (((long) ((i33 - i34) - i17)) & 4294967295L), r24.getLayoutDirection());
                                    ᛵᲈᛸᛶ.ᛲᛲᛸᲈ(r21, r32, i31 + ((int) (j3 >> 32)), ((r22.ᛲᛲᛸᲈ + i34) + ((int) (j3 & 4294967295L))) - r21.ᛲᲀᛳᛶ(4.0f));
                                }
                                ᛸᛸᛳᛶ r37 = r110;
                                if (r37 != null) {
                                    ᛵᲈᛸᛶ.ᛲᛲᛸᲈ(r21, r15, r37.ᛶᛴᛵᲁ, i28 - num.intValue());
                                }
                                ᛵᲈᛸᛶ.ᛲᛲᛸᲈ(r21, r18, 0, 0);
                                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                            }
                        });
                    }
                };
                r36.ᲇᛴᲈᲈ(obj11);
                obj10 = obj11;
            }
            ᲇᛲᛲᛳ(null, (ᛶᲀᲇᲁ) obj10, r36, 0, 1);
        } else {
            r36.ᛶᛱᛸᛲ();
        }
        ᛸᛳᲇᲇ r13 = r36.ᛸᛳᛶᲁ();
        if (r13 != null) {
            r13.ᛸᛲᛵᲁ = new ᛱᲇᛵᲀ(r26, r27, r28, r29, i, r31, i2, r33, r34, r35, i3);
        }
    }

    public static ᲁᲁᲁᛷ ᲈᛶᛱᛳ(Context context, int i) throws IOException {
        ᛷᛲᲈᛲ r12;
        ᲁᲁᲁᛷ r0 = new ᲁᲁᲁᛷ();
        XmlResourceParser xmlResourceParserOpenXmlResourceParser = context.getAssets().openXmlResourceParser(i, "AndroidManifest.xml");
        do {
            try {
                if (xmlResourceParserOpenXmlResourceParser.getEventType() == 2) {
                    String name = xmlResourceParserOpenXmlResourceParser.getName();
                    if (ᲈᲀᛳᛷ.ᲁᲈᛳᛸ("manifest", name)) {
                        String attributeValue = xmlResourceParserOpenXmlResourceParser.getAttributeValue(null, "package");
                        if (attributeValue == null) {
                            attributeValue = "";
                        }
                        r0.ᛲᛲᛸᲈ = attributeValue;
                    }
                    if (ᲈᲀᛳᛷ.ᲁᲈᛳᛸ("uses-sdk", name)) {
                        xmlResourceParserOpenXmlResourceParser.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minSdkVersion", 0);
                    }
                    if (ᲈᲀᛳᛷ.ᲁᲈᛳᛸ("uses-permission", name) || ᲈᲀᛳᛷ.ᲁᲈᛳᛸ("uses-permission-sdk-23", name) || ᲈᲀᛳᛷ.ᲁᲈᛳᛸ("uses-permission-sdk-m", name)) {
                        ArrayList arrayList = (ArrayList) r0.ᲁᲈᲁᛶ;
                        ᲈᲇᛶᲇ r8 = new ᲈᲇᛶᲇ();
                        r8.ᲈᛵᲇᛶ = Integer.MAX_VALUE;
                        r8.ᛶᛴᛵᲁ = xmlResourceParserOpenXmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
                        r8.ᲈᛵᲇᛶ = xmlResourceParserOpenXmlResourceParser.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxSdkVersion", Integer.MAX_VALUE);
                        xmlResourceParserOpenXmlResourceParser.getAttributeIntValue("http://schemas.android.com/apk/res/android", "usesPermissionFlags", 0);
                        arrayList.add(r8);
                    }
                    if (ᲈᲀᛳᛷ.ᲁᲈᛳᛸ("queries", name)) {
                        ArrayList arrayList2 = (ArrayList) r0.ᛸᛳᛱᛷ;
                        String attributeValue2 = xmlResourceParserOpenXmlResourceParser.getAttributeValue(null, "package");
                        arrayList2.add(attributeValue2 != null ? attributeValue2 : "");
                    }
                    if (ᲈᲀᛳᛷ.ᲁᲈᛳᛸ("application", name)) {
                        ᛷᛲᲈᛲ r1 = new ᛷᛲᲈᛲ();
                        xmlResourceParserOpenXmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
                        r1.ᛶᛴᛵᲁ = xmlResourceParserOpenXmlResourceParser.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "requestLegacyExternalStorage", false);
                        r0.ᛶᛲᲁᲀ = r1;
                    }
                    if (ᲈᲀᛳᛷ.ᲁᲈᛳᛸ("activity", name) || ᲈᲀᛳᛷ.ᲁᲈᛳᛸ("activity-alias", name)) {
                        ((ArrayList) r0.ᲀᛵᛵᲁ).add(ᲁᛵᲀᛵ(xmlResourceParserOpenXmlResourceParser));
                    }
                    if (ᲈᲀᛳᛷ.ᲁᲈᛳᛸ("service", name)) {
                        ((ArrayList) r0.ᛷᲈᛸᲀ).add(ᛶᛱᛳᛸ(xmlResourceParserOpenXmlResourceParser));
                    }
                    if (ᲈᲀᛳᛷ.ᲁᲈᛳᛸ("receiver", name)) {
                        ((ArrayList) r0.ᲁᲈᛳᛸ).add(ᛵᲇᛴᲇ(xmlResourceParserOpenXmlResourceParser));
                    }
                    if (ᲈᲀᛳᛷ.ᲁᲈᛳᛸ("meta-data", name) && (r12 = (ᛷᛲᲈᛲ) r0.ᛶᛲᲁᲀ) != null) {
                        if (((ArrayList) r12.ᲈᛵᲇᛶ) == null) {
                            r12.ᲈᛵᲇᛶ = new ArrayList();
                        }
                        ((ArrayList) ((ᛷᛲᲈᛲ) r0.ᛶᛲᲁᲀ).ᲈᛵᲇᛶ).add(ᲈᛴᛱᲇ(xmlResourceParserOpenXmlResourceParser));
                    }
                }
            } catch (Throwable th) {
                if (xmlResourceParserOpenXmlResourceParser != null) {
                    try {
                        xmlResourceParserOpenXmlResourceParser.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } while (xmlResourceParserOpenXmlResourceParser.next() != 1);
        xmlResourceParserOpenXmlResourceParser.close();
        return r0;
    }
}
