package yyds;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.Trace;
import android.text.Editable;
import android.text.Selection;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import com.android.app.CustomRecyclerView;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛸᲀᲈᛷ implements ᛵᲀᛷᛸ, ᛱᛸᲇᛳ, ᛶᲁᲀ, ᛲᛱᛴ {
    public static volatile ᛸᲀᲈᛷ ᲀᛵᛵᲁ;
    public Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public Object ᛸᛳᛱᛷ;
    public Object ᲁᲈᲁᛶ;
    public static final Object ᛷᲈᛸᲀ = new Object();
    public static final ᛱᛶᛷᛷ ᲁᲈᛳᛸ = new ᛱᛶᛷᛷ(2);

    public ᛸᲀᲈᛷ(byte b) {
        this.ᛴᛱᛲᛵ = b;
        byte b2 = 1;
        byte b3 = 0;
        switch (b) {
            case 3:
                this.ᛸᛳᛱᛷ = new ᲁᛷᛱᲀ((byte) 17);
                break;
            case 10:
                this.ᲁᲈᲁᛶ = new AtomicInteger(0);
                this.ᛲᛲᛸᲈ = new AtomicBoolean(false);
                this.ᛸᛳᛱᛷ = new AtomicBoolean(false);
                break;
            case 13:
                this.ᲁᲈᲁᛶ = new ᛶᲀᛸᛱ((byte) 14);
                this.ᛲᛲᛸᲈ = new ᛶᲀᛸᛱ((byte) 14);
                this.ᛸᛳᛱᛷ = new ᛶᲀᛸᛱ((byte) 14);
                break;
            case 19:
                this.ᲁᲈᲁᛶ = new ᛴᲀᛶᛷ();
                break;
            case 27:
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(100);
                this.ᲁᲈᲁᛶ = concurrentHashMap;
                concurrentHashMap.put(Date.class, ᛶᲁᛱᛷ.ᲈᛵᲇᛶ);
                ᲈᛱᛳᲇ r3 = ᛱᛸᛶᛷ.ᲈᛵᲇᛶ;
                concurrentHashMap.put(int[].class, r3);
                ᲈᛱᛳᲇ r4 = ᛱᛸᛶᛷ.ᲇᛲᛲᛳ;
                concurrentHashMap.put(Integer[].class, r4);
                concurrentHashMap.put(short[].class, r3);
                concurrentHashMap.put(Short[].class, r4);
                concurrentHashMap.put(long[].class, ᛱᛸᛶᛷ.ᲁᲈᲁᛶ);
                concurrentHashMap.put(Long[].class, ᛱᛸᛶᛷ.ᛸᛳᛱᛷ);
                concurrentHashMap.put(byte[].class, ᛱᛸᛶᛷ.ᛸᛲᛵᲁ);
                concurrentHashMap.put(Byte[].class, ᛱᛸᛶᛷ.ᲇᛸᛵᛶ);
                concurrentHashMap.put(char[].class, ᛱᛸᛶᛷ.ᛴᛱᛲᛵ);
                concurrentHashMap.put(Character[].class, ᛱᛸᛶᛷ.ᛲᛲᛸᲈ);
                concurrentHashMap.put(float[].class, ᛱᛸᛶᛷ.ᲀᛵᛵᲁ);
                concurrentHashMap.put(Float[].class, ᛱᛸᛶᛷ.ᛷᲈᛸᲀ);
                concurrentHashMap.put(double[].class, ᛱᛸᛶᛷ.ᲁᲈᛳᛸ);
                concurrentHashMap.put(Double[].class, ᛱᛸᛶᛷ.ᛶᛲᲁᲀ);
                concurrentHashMap.put(boolean[].class, ᛱᛸᛶᛷ.ᲁᛱᲇᛳ);
                concurrentHashMap.put(Boolean[].class, ᛱᛸᛶᛷ.ᛲᛴᲁᛷ);
                ᛸᲈᲈᲀ r2 = new ᛸᲈᲈᲀ(this, b3);
                this.ᛲᛲᛸᲈ = r2;
                this.ᛸᛳᛱᛷ = new ᛸᲈᲈᲀ(this, b2);
                concurrentHashMap.put(ᲈᛵᲈᲀ.class, r2);
                concurrentHashMap.put(ᲀᲁᛳᛴ.class, r2);
                concurrentHashMap.put(ᛲᲈᲇᛲ.class, r2);
                concurrentHashMap.put(ᛶᛴᛱᲀ.class, r2);
                break;
            case 28:
                this.ᲁᲈᲁᛶ = new ReentrantLock();
                this.ᛲᛲᛸᲈ = new ConcurrentHashMap();
                this.ᛸᛳᛱᛷ = new LinkedList();
                break;
            default:
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ᛴᛳᛶᲇ(b3));
                this.ᲁᲈᲁᛶ = new HashMap();
                this.ᛲᛲᛸᲈ = new ReferenceQueue();
                executorServiceNewSingleThreadExecutor.execute(new ᛵᲁᲈᲁ(this, b2));
                break;
        }
    }

    private final void ᛶᛲᲈᲈ() {
    }

    public static int ᛷᲈᛸᲀ(ᛴᛷᛵᲇ r3, int i, int i2) {
        int i3;
        if ((i & 4096) == 0 || r3.ᲈᛵᲇᛶ >= 49) {
            i3 = 0;
        } else {
            r3.ᛸᛳᛱᛷ("Synthetic");
            i3 = 6;
        }
        if (i2 != 0) {
            r3.ᛸᛳᛱᛷ("Signature");
            i3 += 8;
        }
        if ((i & 131072) == 0) {
            return i3;
        }
        r3.ᛸᛳᛱᛷ("Deprecated");
        return i3 + 6;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    public static boolean ᲁᛱᲇᛳ(Editable editable, KeyEvent keyEvent, boolean z) {
        ᲀᛶᛵᲀ[] r1;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (r1 = (ᲀᛶᛵᲀ[]) editable.getSpans(selectionStart, selectionEnd, ᲀᛶᛵᲀ.class)) != null && r1.length > 0) {
                for (ᲀᛶᛵᲀ r4 : r1) {
                    int spanStart = editable.getSpanStart(r4);
                    int spanEnd = editable.getSpanEnd(r4);
                    if (z) {
                        if (spanStart != selectionStart) {
                            if (selectionStart > spanStart || selectionStart >= spanEnd) {
                            }
                        }
                    } else if (spanEnd != selectionStart) {
                        if (selectionStart > spanStart) {
                        }
                    }
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    private final void ᲇᛱᲈᛵ() {
    }

    public static void ᲇᲀᛴᛸ(ᛴᛷᛵᲇ r3, int i, int i2, ᛵᛴᲈᛲ r6) {
        if ((i & 4096) != 0 && r3.ᲈᛵᲇᛶ < 49) {
            r6.ᲀᛵᛵᲁ(r3.ᛸᛳᛱᛷ("Synthetic"));
            r6.ᛸᛳᛱᛷ(0);
        }
        if (i2 != 0) {
            r6.ᲀᛵᛵᲁ(r3.ᛸᛳᛱᛷ("Signature"));
            r6.ᛸᛳᛱᛷ(2);
            r6.ᲀᛵᛵᲁ(i2);
        }
        if ((i & 131072) != 0) {
            r6.ᲀᛵᛵᲁ(r3.ᛸᛳᛱᛷ("Deprecated"));
            r6.ᛸᛳᛱᛷ(0);
        }
    }

    public static boolean ᲈᛴᛱᲇ(ᲇᲈᲀᛶ r7, Editable editable, int i, int i2, boolean z) {
        int iMin;
        if (editable != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z) {
                    int iMax = Math.max(i, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && iMax >= 0) {
                        loop0: while (true) {
                            boolean z2 = false;
                            while (true) {
                                if (iMax != 0) {
                                    selectionStart--;
                                    if (selectionStart < 0) {
                                        if (!z2) {
                                            selectionStart = 0;
                                            break loop0;
                                        }
                                    } else {
                                        char cCharAt = editable.charAt(selectionStart);
                                        if (z2) {
                                            if (Character.isHighSurrogate(cCharAt)) {
                                                iMax--;
                                            }
                                        } else if (!Character.isSurrogate(cCharAt)) {
                                            iMax--;
                                        } else if (!Character.isHighSurrogate(cCharAt)) {
                                            z2 = true;
                                        }
                                    }
                                    selectionStart = -1;
                                    break loop0;
                                }
                                break loop0;
                            }
                        }
                    }
                    selectionStart = -1;
                    break loop0;
                    int iMax2 = Math.max(i2, 0);
                    iMin = editable.length();
                    if (selectionEnd >= 0 && iMin >= selectionEnd && iMax2 >= 0) {
                        loop2: while (true) {
                            boolean z3 = false;
                            while (true) {
                                if (iMax2 != 0) {
                                    if (selectionEnd >= iMin) {
                                        if (!z3) {
                                            break loop2;
                                        }
                                        break loop2;
                                    }
                                    char cCharAt2 = editable.charAt(selectionEnd);
                                    if (z3) {
                                        if (Character.isLowSurrogate(cCharAt2)) {
                                            iMax2--;
                                            selectionEnd++;
                                        }
                                    } else if (!Character.isSurrogate(cCharAt2)) {
                                        iMax2--;
                                        selectionEnd++;
                                    } else if (!Character.isLowSurrogate(cCharAt2)) {
                                        selectionEnd++;
                                        z3 = true;
                                    }
                                    iMin = -1;
                                    break loop2;
                                }
                                iMin = selectionEnd;
                                break loop2;
                            }
                        }
                    }
                    iMin = -1;
                    break loop2;
                    if (selectionStart != -1 && iMin != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i, 0);
                    iMin = Math.min(selectionEnd + i2, editable.length());
                }
                ᲀᛶᛵᲀ[] r9 = (ᲀᛶᛵᲀ[]) editable.getSpans(selectionStart, iMin, ᲀᛶᛵᲀ.class);
                if (r9 != null && r9.length > 0) {
                    for (ᲀᛶᛵᲀ r3 : r9) {
                        int spanStart = editable.getSpanStart(r3);
                        int spanEnd = editable.getSpanEnd(r3);
                        selectionStart = Math.min(spanStart, selectionStart);
                        iMin = Math.max(spanEnd, iMin);
                    }
                    int iMax3 = Math.max(selectionStart, 0);
                    int iMin2 = Math.min(iMin, editable.length());
                    r7.beginBatchEdit();
                    editable.delete(iMax3, iMin2);
                    r7.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public static ᛸᲀᲈᛷ ᲈᛶᛱᛳ(Context context) {
        if (ᲀᛵᛵᲁ == null) {
            synchronized (ᛷᲈᛸᲀ) {
                if (ᲀᛵᛵᲁ == null) {
                    ᲀᛵᛵᲁ = new ᛸᲀᲈᛷ(context);
                }
            }
        }
        return ᲀᛵᛵᲁ;
    }

    @Override // yyds.ᛱᛸᲇᛳ
    public final ᛳᛵᛳᲁ getSource() {
        return (ᲁᛴᛸᛳ) this.ᛲᛲᛸᲈ;
    }

    public final String toString() {
        switch (this.ᛴᛱᛲᛵ) {
            case 28:
                return ((ConcurrentHashMap) this.ᛲᛲᛸᲈ).toString();
            default:
                return super.toString();
        }
    }

    public final void ᛱᛸᛷᛸ(Class cls, ᛶᛶᛲᛵ r2) {
        ((ConcurrentHashMap) this.ᲁᲈᲁᛶ).put(cls, r2);
    }

    public final synchronized ᛲᲇᛶᛲ ᛲᛲᛸᲈ(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (ᛵᛴᲈᛳ r4 : (ArrayList) this.ᲁᲈᲁᛶ) {
                if (((HashSet) this.ᛲᛲᛸᲈ).contains(r4)) {
                    z = true;
                } else if (r4.ᛶᛴᛵᲁ.isAssignableFrom(cls) && r4.ᲈᛵᲇᛶ.isAssignableFrom(cls2)) {
                    ((HashSet) this.ᛲᛲᛸᲈ).add(r4);
                    arrayList.add(r4.ᲇᛲᛲᛳ.ᲁᛱᲇᛳ(this));
                    ((HashSet) this.ᛲᛲᛸᲈ).remove(r4);
                }
            }
            if (arrayList.size() > 1) {
                return new ᲇᛲᛲᛷ(arrayList, (ᛸᲀᲈᛷ) this.ᛸᛳᛱᛷ, (byte) 2);
            }
            if (arrayList.size() == 1) {
                return (ᛲᲇᛶᛲ) arrayList.get(0);
            }
            if (z) {
                return ᲁᲈᛳᛸ;
            }
            throw new ᲀᲁᛱ("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        } catch (Throwable th) {
            ((HashSet) this.ᛲᛲᛸᲈ).clear();
            throw th;
        }
    }

    public final void ᛲᛴᲁᛷ(Bundle bundle) {
        HashSet hashSet = (HashSet) this.ᛲᛲᛸᲈ;
        String string = ((Context) this.ᛸᛳᛱᛷ).getString(1712193565);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (ᛶᛸᲇᲈ.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ᲇᲈᛱᛵ((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e) {
                throw new ᲀᛸᛳᲀ(e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean ᛲᲀᛳᛶ(int i, ᛳᛶᛳᛶ r7, ᛷᛶᲈᛲ r8) {
        ᛵᲇᛵᛷ r5 = (ᛵᲇᛵᛷ) this.ᛲᛲᛸᲈ;
        int[] iArr = r8.ᛳᛶᲇᛵ;
        int[] iArr2 = r8.ᲈᛶᛱᛳ;
        r5.ᛶᛴᛵᲁ = iArr[0];
        r5.ᲈᛵᲇᛶ = iArr[1];
        r5.ᲇᛲᛲᛳ = r8.ᛲᛴᲁᛷ();
        r5.ᛸᛲᛵᲁ = r8.ᛸᛳᛱᛷ();
        r5.ᛸᛳᛱᛷ = false;
        r5.ᲀᛵᛵᲁ = i;
        boolean z = r5.ᛶᛴᛵᲁ == 3;
        boolean z2 = r5.ᲈᛵᲇᛶ == 3;
        boolean z3 = z && r8.ᛳᛱᲈᛳ > 0.0f;
        boolean z4 = z2 && r8.ᛳᛱᲈᛳ > 0.0f;
        if (z3 && iArr2[0] == 4) {
            r5.ᛶᛴᛵᲁ = 1;
        }
        if (z4 && iArr2[1] == 4) {
            r5.ᲈᛵᲇᛶ = 1;
        }
        r7.ᲈᛵᲇᛶ(r8, r5);
        r8.ᛵᛱᛲᛴ(r5.ᲇᛸᛵᛶ);
        r8.ᛵᛸᛵᛴ(r5.ᛴᛱᛲᛵ);
        r8.ᲇᛵᲀᛷ = r5.ᲁᲈᲁᛶ;
        int i2 = r5.ᛲᛲᛸᲈ;
        r8.ᛲᲁᛷᛶ = i2;
        r8.ᲇᛵᲀᛷ = i2 > 0;
        r5.ᲀᛵᛵᲁ = (byte) 0;
        return r5.ᛸᛳᛱᛷ;
    }

    public final boolean ᛳᲈᲁᛲ() {
        return !(((ᛱᛸᛷᛵ) ((ᛶᲀᛸᛱ) this.ᲁᲈᲁᛶ).ᛲᛲᛸᲈ).isEmpty() && ((ᛱᛸᛷᛵ) ((ᛶᲀᛸᛱ) this.ᛸᛳᛱᛷ).ᛲᛲᛸᲈ).isEmpty() && ((ᛱᛸᛷᛵ) ((ᛶᲀᛸᛱ) this.ᛲᛲᛸᲈ).ᛲᛲᛸᲈ).isEmpty());
    }

    public final synchronized ArrayList ᛴᛱᛲᛵ(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (ᛵᛴᲈᛳ r2 : (ArrayList) this.ᲁᲈᲁᛶ) {
                if (!((HashSet) this.ᛲᛲᛸᲈ).contains(r2) && r2.ᛶᛴᛵᲁ.isAssignableFrom(cls)) {
                    ((HashSet) this.ᛲᛲᛸᲈ).add(r2);
                    arrayList.add(r2.ᲇᛲᛲᛳ.ᲁᛱᲇᛳ(this));
                    ((HashSet) this.ᛲᛲᛸᲈ).remove(r2);
                }
            }
        } catch (Throwable th) {
            ((HashSet) this.ᛲᛲᛸᲈ).clear();
            throw th;
        }
        return arrayList;
    }

    public final void ᛵᛱᛲᛴ(ᛱᛳᲁᲇ r4, int i, int i2, int i3) {
        r4.getClass();
        int i4 = r4.ᲀᛷᛲᲈ;
        int i5 = r4.ᛸᲁᲈᲀ;
        r4.ᲀᛷᛲᲈ = 0;
        r4.ᛸᲁᲈᲀ = 0;
        r4.ᛵᛱᛲᛴ(i2);
        r4.ᛵᛸᛵᛴ(i3);
        if (i4 < 0) {
            r4.ᲀᛷᛲᲈ = 0;
        } else {
            r4.ᲀᛷᛲᲈ = i4;
        }
        if (i5 < 0) {
            r4.ᛸᲁᲈᲀ = 0;
        } else {
            r4.ᛸᲁᲈᲀ = i5;
        }
        ᛱᛳᲁᲇ r3 = (ᛱᛳᲁᲇ) this.ᛸᛳᛱᛷ;
        r3.ᲇᲀᛵᛴ = i;
        r3.ᛳᲁᲇ();
    }

    public final ᛱᲀᛱᲈ ᛵᛷᛶ() {
        return ((ᲀᛷᛶᛲ) this.ᛸᛳᛱᛷ).ᛴᛱᛲᛵ.ᲇᛲᛲᛳ;
    }

    public final void ᛵᛸᛵᛴ(ᛵᲇᛳᲀ r1) {
        ((ᲀᛷᛶᛲ) this.ᛸᛳᛱᛷ).ᛴᛱᛲᛵ.ᛶᛴᛵᲁ = r1;
    }

    public final ᛶᛶᛲᛵ ᛵᲇᛴᲇ(Class cls) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.ᲁᲈᲁᛶ;
        ᛶᛶᛲᛵ r1 = (ᛶᛶᛲᛵ) concurrentHashMap.get(cls);
        if (r1 != null) {
            return r1;
        }
        if (cls != null) {
            if (Map.class.isAssignableFrom(cls) || List.class.isAssignableFrom(cls)) {
                r1 = new ᲈᛱᛴᛶ(this, cls);
            }
            if (r1 != null) {
                concurrentHashMap.put(cls, r1);
                return r1;
            }
        }
        if (cls.isArray()) {
            ᛲᛷᲁᛷ r2 = new ᛲᛷᲁᛷ(this, cls);
            concurrentHashMap.putIfAbsent(cls, r2);
            return r2;
        }
        if (List.class.isAssignableFrom(cls)) {
            if (cls.isInterface()) {
                cls = ᛲᲈᲇᛲ.class;
            }
            ᛲᲁᛱᛷ.ᛶᛴᛵᲁ(cls);
            throw null;
        }
        if (!Map.class.isAssignableFrom(cls)) {
            ᛲᲁᛱᛷ.ᛶᛴᛵᲁ(cls);
            throw null;
        }
        if (cls.isInterface()) {
            cls = ᛶᛴᛱᲀ.class;
        }
        ᛲᲁᛱᛷ.ᛶᛴᛵᲁ(cls);
        throw null;
    }

    public final boolean ᛶᛱᛳᛸ(CharSequence charSequence, int i, int i2, ᛵᛸᲇᲇ r10) {
        if ((r10.ᲇᛲᛲᛳ & 3) == 0) {
            ᲇᛷᛱᛶ r6 = (ᲇᛷᛱᛶ) this.ᛸᛳᛱᛷ;
            ᛵᲁᲀᲇ r0 = r10.ᲈᛵᲇᛶ();
            int i3 = r0.ᛶᛴᛵᲁ(8);
            if (i3 != 0) {
                ((ByteBuffer) r0.ᛸᛳᛱᛷ).getShort(i3 + r0.ᛴᛱᛲᛵ);
            }
            r6.getClass();
            ThreadLocal threadLocal = ᲇᛷᛱᛶ.ᲈᛵᲇᛶ;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            boolean zHasGlyph = r6.ᛶᛴᛵᲁ.hasGlyph(sb.toString());
            int i4 = r10.ᲇᛲᛲᛳ & 4;
            r10.ᲇᛲᛲᛳ = zHasGlyph ? i4 | 2 : i4 | 1;
        }
        return (r10.ᲇᛲᛲᛳ & 3) == 2;
    }

    public final Bitmap ᛶᛲᲁᲀ(BitmapFactory.Options options) throws Throwable {
        switch (this.ᛴᛱᛲᛵ) {
            case 23:
                return ᛱᛵᲀᛸ.ᲇᲈᛱᛵ(new ᛳᛱᲇᲇ(ᛲᛱᛱᲀ.ᲇᛲᛲᛳ((ByteBuffer) this.ᲁᲈᲁᛶ)), options, this);
            case 24:
                ᛸᛵᲀᛷ r0 = (ᛸᛵᲀᛷ) ((ᛷᛲᛴᛵ) this.ᲁᲈᲁᛶ).ᛲᛲᛸᲈ;
                r0.reset();
                return ᛱᛵᲀᛸ.ᲇᲈᛱᛵ(r0, options, this);
            default:
                FileDescriptor fileDescriptor = ((com.bumptech.glide.load.data.ᛶᛴᛵᲁ) this.ᛸᛳᛱᛷ).ᛶᛴᛵᲁ().getFileDescriptor();
                Bitmap bitmap = null;
                if (Build.VERSION.SDK_INT != 34 || !ᛳᛴᛱᛸ.ᛸᛴᲈᛳ(options) || !ᛱᛵᲀᛸ.ᲁᛵᲀᛵ(this)) {
                    return BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                }
                Bitmap.Config config = options.inPreferredConfig;
                Bitmap.Config config2 = Bitmap.Config.HARDWARE;
                ᲀᛵᛴᛶ.ᲁᲈᲁᛶ("", config == config2);
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                try {
                    Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                    if (bitmapDecodeFileDescriptor == null) {
                        if (bitmapDecodeFileDescriptor != null) {
                        }
                        options.inPreferredConfig = config2;
                        return bitmap;
                    }
                    try {
                        bitmap = ᛱᛵᲀᛸ.ᲇᛵᲀᛷ(bitmapDecodeFileDescriptor);
                    } catch (Throwable th) {
                        th = th;
                        bitmap = bitmapDecodeFileDescriptor;
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        options.inPreferredConfig = Bitmap.Config.HARDWARE;
                        throw th;
                    }
                    break;
                    bitmapDecodeFileDescriptor.recycle();
                    options.inPreferredConfig = config2;
                    return bitmap;
                } catch (Throwable th2) {
                    th = th2;
                }
                break;
        }
    }

    public final Object ᛶᛴᛵᲁ() {
        Object obj = ((ᛳᲀᲈᛳ) this.ᛸᛳᛱᛷ).ᛶᛴᛵᲁ();
        if (obj == null) {
            obj = ((ᛳᛶᛲ) this.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ();
            if (Log.isLoggable("FactoryPools", 2)) {
                Log.v("FactoryPools", "Created new " + obj.getClass());
            }
        }
        if (obj instanceof ᛷᲇᛷᛳ) {
            ((ᛷᲇᛷᛳ) obj).ᲇᛲᛲᛳ().ᛶᛴᛵᲁ = false;
        }
        return obj;
    }

    public final void ᛶᛵ(ᛱᛳᲁᲇ r9) {
        ArrayList arrayList = (ArrayList) this.ᲁᲈᲁᛶ;
        arrayList.clear();
        int size = r9.ᛸᛸᛶᲈ.size();
        for (int i = 0; i < size; i++) {
            ᛷᛶᲈᛲ r4 = (ᛷᛶᲈᛲ) r9.ᛸᛸᛶᲈ.get(i);
            int[] iArr = r4.ᛳᛶᲇᛵ;
            if (iArr[0] == 3 || iArr[1] == 3) {
                arrayList.add(r4);
            }
        }
        r9.ᛲᛶᲀᲀ.ᛶᛴᛵᲁ = true;
    }

    public final void ᛶᲈᛸ(ᛱᲀᛱᲈ r1) {
        ((ᲀᛷᛶᛲ) this.ᛸᛳᛱᛷ).ᛴᛱᛲᛵ.ᲇᛲᛲᛳ = r1;
    }

    public final void ᛷᲀᛴᛱ(long j) {
        ((ᲀᛷᛶᛲ) this.ᛸᛳᛱᛷ).ᛴᛱᛲᛵ.ᛸᛲᛵᲁ = j;
    }

    /* JADX WARN: Code duplicated, block: B:113:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0152  */
    @Override // yyds.ᛵᲀᛷᛸ
    public final void ᛸᛲᛵᲁ(ᲀᛲᲁᛸ r19) throws IllegalAccessException, InvocationTargetException {
        Object obj;
        boolean z;
        boolean z2;
        Object objInvoke;
        Object obj2;
        Throwable th;
        Object obj3;
        Object obj4;
        Object obj5;
        Method method;
        Class<?> declaringClass;
        byte b = this.ᛴᛱᛲᛵ;
        Object obj6 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        switch (b) {
            case 5:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1099825705127936L);
                try {
                    ((ᛵᲀᛷᛸ) this.ᲁᲈᲁᛶ).ᛸᛲᛵᲁ(r19);
                    break;
                } catch (Throwable th2) {
                    obj6 = new ᛴᲇᛴᛶ(th2);
                }
                Class cls = (Class) this.ᛲᛲᛸᲈ;
                String str = (String) this.ᛸᛳᛱᛷ;
                Throwable th3 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj6);
                if (th3 != null) {
                    ᛳᛲᛴᲀ.ᛱᛸᛷᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1099864359833600L) + cls + '.' + str + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1099920194408448L) + th3.getMessage(), th3);
                    return;
                }
                return;
            default:
                Field field = (Field) this.ᲁᲈᲁᛶ;
                Field field2 = (Field) this.ᛲᛲᛸᲈ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-957718122205184L);
                ArrayList arrayList = r19.ᲈᛵᲇᛶ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (!((Boolean) ᛷᛸᛵᛴ.ᛳᛴᛴᛴ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[95])).booleanValue() || (obj = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(arrayList)) == null) {
                    return;
                }
                boolean z3 = true;
                if (field == null || (declaringClass = field.getDeclaringClass()) == null || !declaringClass.isInstance(obj)) {
                    z = false;
                    z2 = false;
                } else {
                    z = field.getBoolean(obj);
                    if (z) {
                        field.setBoolean(obj, false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                long j = 0;
                if (field2 == null || (method = (Method) this.ᛸᛳᛱᛷ) == null) {
                    z3 = false;
                    objInvoke = null;
                } else {
                    objInvoke = method.invoke(obj, null);
                    if (objInvoke == null || !field2.getDeclaringClass().isInstance(objInvoke)) {
                        z3 = false;
                    } else {
                        long j2 = field2.getLong(objInvoke);
                        if (j2 == 1) {
                            field2.setLong(objInvoke, 0L);
                        } else {
                            z3 = false;
                        }
                        j = j2;
                    }
                }
                if (z2 || z3) {
                    try {
                        Object objProceed = r19.ᛸᛲᛵᲁ.proceed(arrayList.toArray(new Object[0]));
                        if (z2) {
                            if (field != null) {
                                try {
                                    field.setBoolean(obj, z);
                                    obj5 = obj6;
                                } catch (Throwable th4) {
                                    obj5 = new ᛴᲇᛴᛶ(th4);
                                }
                            } else {
                                obj5 = null;
                            }
                            Throwable th5 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj5);
                            if (th5 != null) {
                                String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-957756776910848L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str2, th5);
                            }
                        }
                        if (z3 && objInvoke != null) {
                            if (field2 != null) {
                                try {
                                    field2.setLong(objInvoke, j);
                                } catch (Throwable th6) {
                                    obj4 = new ᛴᲇᛴᛶ(th6);
                                }
                            } else {
                                obj6 = null;
                            }
                            obj4 = obj6;
                            Throwable th7 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj4);
                            if (th7 != null) {
                                String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-957842676256768L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, th7);
                            }
                            break;
                        }
                        r19.ᛶᛴᛵᲁ(objProceed);
                        return;
                    } catch (Throwable th8) {
                        if (z2) {
                            if (field != null) {
                                try {
                                    field.setBoolean(obj, z);
                                    obj3 = obj6;
                                } catch (Throwable th9) {
                                    obj3 = new ᛴᲇᛴᛶ(th9);
                                }
                            } else {
                                obj3 = null;
                            }
                            Throwable th10 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj3);
                            if (th10 != null) {
                                String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-957932870569984L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str4, th10);
                            }
                        }
                        if (!z3 || objInvoke == null) {
                            throw th8;
                        }
                        if (field2 != null) {
                            try {
                                field2.setLong(objInvoke, j);
                            } catch (Throwable th11) {
                                obj2 = new ᛴᲇᛴᛶ(th11);
                                th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                                if (th != null) {
                                    throw th8;
                                }
                                String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-958018769915904L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str5, th);
                                throw th8;
                            }
                            break;
                        } else {
                            obj6 = null;
                        }
                        obj2 = obj6;
                        th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                        if (th != null) {
                            throw th8;
                        }
                        String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-958018769915904L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str6, th);
                        throw th8;
                    }
                }
                return;
        }
    }

    @Override // yyds.ᛱᛸᲇᛳ
    public final ᛶᲇᲇᛲ ᛸᛳᛱᛷ() {
        return (ᛵᛵᛲᛴ) this.ᛸᛳᛱᛷ;
    }

    public final synchronized ArrayList ᛸᛳᛶᲁ(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (ᛵᛴᲈᛳ r2 : (ArrayList) this.ᲁᲈᲁᛶ) {
            if (!arrayList.contains(r2.ᲈᛵᲇᛶ) && r2.ᛶᛴᛵᲁ.isAssignableFrom(cls)) {
                arrayList.add(r2.ᲈᛵᲇᛶ);
            }
        }
        return arrayList;
    }

    public final long ᛸᛴᲈᛳ() {
        return ((ᲀᛷᛶᛲ) this.ᛸᛳᛱᛷ).ᛴᛱᛲᛵ.ᛸᛲᛵᲁ;
    }

    @Override // yyds.ᛶᲁᲀ
    public final ᛳᛶᛴᲁ ᲀᛵᛵᲁ(ᛳᛶᛴᲁ r3, ᛲᛷᛴᛶ r4) {
        Drawable drawable = (Drawable) r3.get();
        if (drawable instanceof BitmapDrawable) {
            return ((ᛴᛶᛲᲀ) this.ᛲᛲᛸᲈ).ᲀᛵᛵᲁ(ᛷᛸᲇᲇ.ᲇᛲᛲᛳ(((BitmapDrawable) drawable).getBitmap(), (ᲇᛷᛴᛴ) this.ᲁᲈᲁᛶ), r4);
        }
        if (drawable instanceof ᛵᲁᲈᛴ) {
            return ((ᲁᛳᲀᛸ) this.ᛸᛳᛱᛷ).ᲀᛵᛵᲁ(r3, r4);
        }
        return null;
    }

    public final void ᲀᲈᛳᲁ(String str) {
        LinkedList linkedList = (LinkedList) this.ᛸᛳᛱᛷ;
        ReentrantLock reentrantLock = (ReentrantLock) this.ᲁᲈᲁᛶ;
        reentrantLock.lock();
        try {
            linkedList.removeFirstOccurrence(str);
            linkedList.addFirst(str);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void ᲁᛱᲀᲈ(ᲀᲈᲈᲁ r1) {
        ((ᲀᛷᛶᛲ) this.ᛸᛳᛱᛷ).ᛴᛱᛲᛵ.ᲈᛵᲇᛶ = r1;
    }

    public final void ᲁᛳᛵᲀ() {
        synchronized (this) {
            ((AtomicInteger) this.ᲁᲈᲁᛶ).decrementAndGet();
            if (((AtomicInteger) this.ᲁᲈᲁᛶ).get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
        }
    }

    public final Object ᲁᛵᛵᛶ(CharSequence charSequence, int i, int i2, int i3, boolean z, ᛷᛷᛳᛱ r22) {
        int i4;
        char c;
        ᛴᲀᛶᛶ r5 = new ᛴᲀᛶᛶ((ᲁᲇᲀᛵ) ((ᛶᛴᛲᲀ) this.ᛲᛲᛸᲈ).ᛸᛳᛱᛷ);
        int iCodePointAt = Character.codePointAt(charSequence, i);
        int i5 = 0;
        boolean z2 = true;
        int iCharCount = i;
        loop0: while (true) {
            i4 = iCharCount;
            while (true) {
                if (iCharCount < i2 && i5 < i3 && z2) {
                    ᲁᲇᲀᛵ r13 = (ᲁᲇᲀᛵ) r5.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ.get(iCodePointAt);
                    if (r5.ᛶᛴᛵᲁ == 2) {
                        if (r13 != null) {
                            r5.ᲇᛲᛲᛳ = r13;
                            r5.ᛴᛱᛲᛵ++;
                        } else {
                            if (iCodePointAt == 65038) {
                                r5.ᛶᛴᛵᲁ();
                            } else if (iCodePointAt != 65039) {
                                ᲁᲇᲀᛵ r14 = r5.ᲇᛲᛲᛳ;
                                if (r14.ᲈᛵᲇᛶ != null) {
                                    if (r5.ᛴᛱᛲᛵ != 1) {
                                        r5.ᛸᛲᛵᲁ = r14;
                                        r5.ᛶᛴᛵᲁ();
                                    } else if (r5.ᲈᛵᲇᛶ()) {
                                        r5.ᛸᛲᛵᲁ = r5.ᲇᛲᛲᛳ;
                                        r5.ᛶᛴᛵᲁ();
                                    } else {
                                        r5.ᛶᛴᛵᲁ();
                                    }
                                    c = 3;
                                } else {
                                    r5.ᛶᛴᛵᲁ();
                                }
                            }
                            c = 1;
                        }
                        c = 2;
                    } else if (r13 == null) {
                        r5.ᛶᛴᛵᲁ();
                        c = 1;
                    } else {
                        r5.ᛶᛴᛵᲁ = (byte) 2;
                        r5.ᲇᛲᛲᛳ = r13;
                        r5.ᛴᛱᛲᛵ = 1;
                        c = 2;
                    }
                    r5.ᲇᛸᛵᛶ = iCodePointAt;
                    if (c == 1) {
                        iCharCount = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                        if (iCharCount >= i2) {
                            break;
                        }
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        break;
                    }
                    if (c == 2) {
                        int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                        if (iCharCount2 < i2) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                        }
                        iCharCount = iCharCount2;
                    } else if (c == 3) {
                        if (!z && ᛶᛱᛳᛸ(charSequence, i4, iCharCount, r5.ᛸᛲᛵᲁ.ᲈᛵᲇᛶ)) {
                            break;
                        }
                        z2 = r22.ᲇᛲᛲᛳ(charSequence, i4, iCharCount, r5.ᛸᛲᛵᲁ.ᲈᛵᲇᛶ);
                        i5++;
                        break;
                    }
                } else {
                    break loop0;
                }
            }
        }
        if (r5.ᛶᛴᛵᲁ == 2 && r5.ᲇᛲᛲᛳ.ᲈᛵᲇᛶ != null && ((r5.ᛴᛱᛲᛵ > 1 || r5.ᲈᛵᲇᛶ()) && i5 < i3 && z2 && (z || !ᛶᛱᛳᛸ(charSequence, i4, iCharCount, r5.ᲇᛲᛲᛳ.ᲈᛵᲇᛶ)))) {
            r22.ᲇᛲᛲᛳ(charSequence, i4, iCharCount, r5.ᲇᛲᛲᛳ.ᲈᛵᲇᛶ);
        }
        return r22.ᛶᛴᛵᲁ();
    }

    public final ImageHeaderParser$ImageType ᲁᛵᲀᛵ() throws Throwable {
        switch (this.ᛴᛱᛲᛵ) {
            case 23:
                return ᲁᛲᲇᛳ.ᲇᲈᛱᛵ((ArrayList) this.ᛲᛲᛸᲈ, ᛲᛱᛱᲀ.ᲇᛲᛲᛳ((ByteBuffer) this.ᲁᲈᲁᛶ));
            case 24:
                ArrayList arrayList = (ArrayList) this.ᛸᛳᛱᛷ;
                ᛸᛵᲀᛷ r1 = (ᛸᛵᲀᛷ) ((ᛷᛲᛴᛵ) this.ᲁᲈᲁᛶ).ᛲᛲᛸᲈ;
                r1.reset();
                return ᲁᛲᲇᛳ.ᛲᛴᲁᛷ(arrayList, r1, (ᛶᛸᲀᲀ) this.ᛲᛲᛸᲈ);
            default:
                ArrayList arrayList2 = (ArrayList) this.ᛲᛲᛸᲈ;
                com.bumptech.glide.load.data.ᛶᛴᛵᲁ r2 = (com.bumptech.glide.load.data.ᛶᛴᛵᲁ) this.ᛸᛳᛱᛷ;
                ᛶᛸᲀᲀ r9 = (ᛶᛸᲀᲀ) this.ᲁᲈᲁᛶ;
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ᲇᛷᲁᛴ r4 = (ᲇᛷᲁᛴ) arrayList2.get(i);
                    ᛸᛵᲀᛷ r5 = null;
                    try {
                        ᛸᛵᲀᛷ r6 = new ᛸᛵᲀᛷ(new FileInputStream(r2.ᛶᛴᛵᲁ().getFileDescriptor()), r9);
                        try {
                            ImageHeaderParser$ImageType imageHeaderParser$ImageType = r4.ᛴᛱᛲᛵ(r6);
                            r6.ᲇᛲᛲᛳ();
                            r2.ᛶᛴᛵᲁ();
                            if (imageHeaderParser$ImageType != ImageHeaderParser$ImageType.UNKNOWN) {
                                return imageHeaderParser$ImageType;
                            }
                        } catch (Throwable th) {
                            th = th;
                            r5 = r6;
                            if (r5 != null) {
                                r5.ᲇᛲᛲᛳ();
                            }
                            r2.ᛶᛴᛵᲁ();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                return ImageHeaderParser$ImageType.UNKNOWN;
        }
    }

    @Override // yyds.ᛵᲀᛷᛸ
    public final void ᲁᲈᛳᛸ(ᲀᛶᲀᛶ r5) {
        Object obj;
        switch (this.ᛴᛱᛲᛵ) {
            case 5:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1099963144081408L);
                try {
                    ((ᛵᲀᛷᛸ) this.ᲁᲈᲁᛶ).ᲁᲈᛳᛸ(r5);
                    obj = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                } catch (Throwable th) {
                    obj = new ᛴᲇᛴᛶ(th);
                }
                Class cls = (Class) this.ᛲᛲᛸᲈ;
                String str = (String) this.ᛸᛳᛱᛷ;
                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
                if (th2 != null) {
                    ᛳᛲᛴᲀ.ᛱᛸᛷᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1100001798787072L) + cls + '.' + str + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1100053338394624L) + th2.getMessage(), th2);
                }
                break;
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1328171936387072L);
                break;
        }
    }

    public final void ᲁᲈᲁᛶ(ᛵᛵᛵᛱ r8) {
        ᛳᛶᛴᲁ r2;
        synchronized (this) {
            ((HashMap) this.ᲁᲈᲁᛶ).remove(r8.ᛶᛴᛵᲁ);
            if (!r8.ᲈᛵᲇᛶ || (r2 = r8.ᲇᛲᛲᛳ) == null) {
                return;
            }
            ((ᛱᛸᲈ) this.ᛸᛳᛱᛷ).ᛴᛱᛲᛵ(r8.ᛶᛴᛵᲁ, new ᛴᛸᛴᛴ(r2, true, false, r8.ᛶᛴᛵᲁ, (ᛱᛸᲈ) this.ᛸᛳᛱᛷ));
        }
    }

    public final void ᲇᛲᛲᛳ(int i, ᲀᛷᲈᲁ r5) {
        ᛶᲀᛸᛱ r0 = (ᛶᲀᛸᛱ) this.ᲁᲈᲁᛶ;
        ᛶᲀᛸᛱ r1 = (ᛶᲀᛸᛱ) this.ᛲᛲᛸᲈ;
        ᛶᲀᛸᛱ r3 = (ᛶᲀᛸᛱ) this.ᛸᛳᛱᛷ;
        int i2 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i);
        if (i2 == 0) {
            r0.ᛵᛷᛶ(r5);
            r3.ᛵᛷᛶ(r5);
            return;
        }
        if (i2 == 1) {
            r1.ᛵᛷᛶ(r5);
            r3.ᛵᛷᛶ(r5);
            return;
        }
        if (i2 == 2) {
            if (r5.ᛶᛲᲁᲀ != null) {
                r3.ᛵᛷᛶ(r5);
                return;
            } else {
                r0.ᛵᛷᛶ(r5);
                return;
            }
        }
        if (i2 != 3) {
            ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
        } else if (r5.ᛶᛲᲁᲀ != null) {
            r3.ᛵᛷᛶ(r5);
        } else {
            r1.ᛵᛷᛶ(r5);
        }
    }

    public final boolean ᲇᛵᲀᛷ(Object obj) {
        if (obj instanceof ᛷᲇᛷᛳ) {
            ((ᛷᲇᛷᛳ) obj).ᲇᛲᛲᛳ().ᛶᛴᛵᲁ = true;
        }
        ((ᛲᛸᲁᛷ) this.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ(obj);
        return ((ᛳᲀᲈᛳ) this.ᛸᛳᛱᛷ).ᲇᛲᛲᛳ(obj);
    }

    public final boolean ᲇᛸᛵᛶ() {
        synchronized (this) {
            if (((AtomicBoolean) this.ᛲᛲᛸᲈ).get()) {
                return false;
            }
            ((AtomicInteger) this.ᲁᲈᲁᛶ).incrementAndGet();
            return true;
        }
    }

    public final Object ᲇᲈᛱᛵ(Class cls, HashSet hashSet) {
        Object obj;
        HashMap map = (HashMap) this.ᲁᲈᲁᛶ;
        if (ᲇᲈᛱᲁ.ᛶᛴᛵᲁ()) {
            try {
                ᛱᛵᲀᛸ.ᲀᛵᛵᲁ(cls.getSimpleName());
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (map.containsKey(cls)) {
            obj = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                ᛶᛸᲇᲈ r1 = (ᛶᛸᲇᲈ) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> list = r1.ᛶᛴᛵᲁ();
                if (!list.isEmpty()) {
                    for (Class cls2 : list) {
                        if (!map.containsKey(cls2)) {
                            ᲇᲈᛱᛵ(cls2, hashSet);
                        }
                    }
                }
                obj = r1.ᲈᛵᲇᛶ((Context) this.ᛸᛳᛱᛷ);
                hashSet.remove(cls);
                map.put(cls, obj);
            } catch (Throwable th2) {
                throw new ᲀᛸᛳᲀ(th2);
            }
        }
        Trace.endSection();
        return obj;
    }

    public final boolean ᲇᲈᛷᲈ() throws Throwable {
        switch (this.ᛴᛱᛲᛵ) {
            case 23:
                ArrayList arrayList = (ArrayList) this.ᛲᛲᛸᲈ;
                ByteBuffer byteBuffer = ᛲᛱᛱᲀ.ᲇᛲᛲᛳ((ByteBuffer) this.ᲁᲈᲁᛶ);
                ᛶᛸᲀᲀ r11 = (ᛶᛸᲀᲀ) this.ᛸᛳᛱᛷ;
                if (byteBuffer == null) {
                    return false;
                }
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    try {
                        boolean z = ((ᲇᛷᲁᛴ) arrayList.get(i)).ᲈᛵᲇᛶ(byteBuffer, r11);
                        if (z) {
                            return true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return false;
            case 24:
                ArrayList arrayList2 = (ArrayList) this.ᛸᛳᛱᛷ;
                ᛸᛵᲀᛷ r3 = (ᛸᛵᲀᛷ) ((ᛷᛲᛴᛵ) this.ᲁᲈᲁᛶ).ᛲᛲᛸᲈ;
                r3.reset();
                ᛶᛸᲀᲀ r12 = (ᛶᛸᲀᲀ) this.ᛲᛲᛸᲈ;
                r3.mark(5242880);
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    try {
                        boolean z2 = ((ᲇᛷᲁᛴ) arrayList2.get(i2)).ᲇᛲᛲᛳ(r3, r12);
                        r3.reset();
                        if (z2) {
                            return true;
                        }
                    } catch (Throwable th2) {
                        r3.reset();
                        throw th2;
                    }
                }
                return false;
            default:
                ArrayList arrayList3 = (ArrayList) this.ᛲᛲᛸᲈ;
                com.bumptech.glide.load.data.ᛶᛴᛵᲁ r4 = (com.bumptech.glide.load.data.ᛶᛴᛵᲁ) this.ᛸᛳᛱᛷ;
                ᛶᛸᲀᲀ r13 = (ᛶᛸᲀᲀ) this.ᲁᲈᲁᛶ;
                int size3 = arrayList3.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    ᲇᛷᲁᛴ r6 = (ᲇᛷᲁᛴ) arrayList3.get(i3);
                    ᛸᛵᲀᛷ r7 = null;
                    try {
                        ᛸᛵᲀᛷ r8 = new ᛸᛵᲀᛷ(new FileInputStream(r4.ᛶᛴᛵᲁ().getFileDescriptor()), r13);
                        try {
                            boolean z3 = r6.ᲇᛲᛲᛳ(r8, r13);
                            r8.ᲇᛲᛲᛳ();
                            r4.ᛶᛴᛵᲁ();
                            if (z3) {
                                return true;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            r7 = r8;
                            if (r7 != null) {
                                r7.ᲇᛲᛲᛳ();
                            }
                            r4.ᛶᛴᛵᲁ();
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                return false;
        }
    }

    public final synchronized void ᲈᛵᲇᛶ(ᲈᛲᲀ r3, ᛴᛸᛴᛴ r4) {
        ᛵᛵᛵᛱ r5 = (ᛵᛵᛵᛱ) ((HashMap) this.ᲁᲈᲁᛶ).put(r3, new ᛵᛵᛵᛱ(r3, r4, (ReferenceQueue) this.ᛲᛲᛸᲈ));
        if (r5 != null) {
            r5.ᲇᛲᛲᛳ = null;
            r5.clear();
        }
    }

    public /* synthetic */ ᛸᲀᲈᛷ(Object obj, Object obj2, Object obj3, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᲁᲈᲁᛶ = obj;
        this.ᛲᛲᛸᲈ = obj2;
        this.ᛸᛳᛱᛷ = obj3;
    }

    public /* synthetic */ ᛸᲀᲈᛷ(Object obj, Object obj2, Object obj3, byte b, boolean z) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛸᛳᛱᛷ = obj;
        this.ᲁᲈᲁᛶ = obj2;
        this.ᛲᛲᛸᲈ = obj3;
    }

    public ᛸᲀᲈᛷ(ᛳᛱᲈᛴ r3, ᛵᛳᲇᛴ r4) {
        this.ᛴᛱᛲᛵ = (byte) 21;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-690588336263168L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-690609811099648L);
        this.ᲁᲈᲁᛶ = r3;
        this.ᛲᛲᛸᲈ = r4;
        this.ᛸᛳᛱᛷ = new WeakHashMap();
    }

    public /* synthetic */ ᛸᲀᲈᛷ(byte b, boolean z) {
        this.ᛴᛱᛲᛵ = b;
    }

    public ᛸᲀᲈᛷ(ᛶᛴᛲᲀ r3) {
        this.ᛴᛱᛲᛵ = (byte) 7;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛲᛲᛸᲈ = new ᲁᛴᛸᛳ((ᛷᛸᛳᛵ) r3.ᛸᛳᛱᛷ);
        this.ᛸᛳᛱᛷ = new ᛵᛵᛲᛴ((ᲇᛲᲇᛲ) r3.ᲀᛵᛵᲁ);
    }

    public ᛸᲀᲈᛷ(ᛸᲀᲈᛷ r2) {
        this.ᛴᛱᛲᛵ = (byte) 1;
        this.ᲁᲈᲁᛶ = new ArrayList();
        this.ᛲᛲᛸᲈ = new HashSet();
        this.ᛸᛳᛱᛷ = r2;
    }

    public ᛸᲀᲈᛷ(View view) {
        this.ᛴᛱᛲᛵ = (byte) 26;
        this.ᲁᲈᲁᛶ = view;
        this.ᛲᛲᛸᲈ = ᲈᲀᛳᛷ.ᲈᛶᛱᛳ(3, new ᛸᲇᛷᛶ((Object) this, (byte) 6));
        this.ᛸᛳᛱᛷ = new ᛸᛴᲀᲈ(view);
    }

    public ᛸᲀᲈᛷ(CustomRecyclerView customRecyclerView) {
        this.ᛴᛱᛲᛵ = (byte) 20;
        Context context = customRecyclerView.getContext();
        this.ᲁᲈᲁᛶ = ᛶᛵᲈ.ᲁᛱᲇᛳ(context, 1711800410);
        this.ᛲᛲᛸᲈ = ᛶᛵᲈ.ᲁᛱᲇᛳ(context, 1711800408);
        this.ᛸᛳᛱᛷ = ᲈᛳᛷᛷ.ᛸᛲᛵᲁ;
    }

    public ᛸᲀᲈᛷ(String str) {
        this.ᛴᛱᛲᛵ = (byte) 4;
        this.ᲁᲈᲁᛶ = str;
    }

    public ᛸᲀᲈᛷ(ᲀᛷᛶᛲ r2) {
        this.ᛴᛱᛲᛵ = (byte) 9;
        this.ᛸᛳᛱᛷ = r2;
        this.ᲁᲈᲁᛶ = new ᛶᲀᛸᛱ((Object) this, (byte) 9);
    }

    public ᛸᲀᲈᛷ(Context context) {
        this.ᛴᛱᛲᛵ = (byte) 0;
        this.ᛸᛳᛱᛷ = context.getApplicationContext();
        this.ᛲᛲᛸᲈ = new HashSet();
        this.ᲁᲈᲁᛶ = new HashMap();
    }

    public ᛸᲀᲈᛷ(ᛱᛳᲁᲇ r2) {
        this.ᛴᛱᛲᛵ = (byte) 6;
        this.ᲁᲈᲁᛶ = new ArrayList();
        this.ᛲᛲᛸᲈ = new ᛵᲇᛵᛷ();
        this.ᛸᛳᛱᛷ = r2;
    }

    public ᛸᲀᲈᛷ(ᛵᲀᛷᛸ r1, ᛳᛲᛴᲀ r2, Class cls, String str) {
        this.ᛴᛱᛲᛵ = (byte) 5;
        this.ᲁᲈᲁᛶ = r1;
        this.ᛲᛲᛸᲈ = cls;
        this.ᛸᛳᛱᛷ = str;
    }

    public ᛸᲀᲈᛷ(ᛶᛴᛲᲀ r8, ᛱᲇᛵ r9, ᲇᛷᛱᛶ r10, Set set) {
        this.ᛴᛱᛲᛵ = (byte) 16;
        this.ᲁᲈᲁᛶ = r9;
        this.ᛲᛲᛸᲈ = r8;
        this.ᛸᛳᛱᛷ = r10;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            ᲁᛵᛵᛶ(str, 0, str.length(), 1, true, new ᛶᲀᛸᛱ((Object) str, (byte) 18));
        }
    }

    public ᛸᲀᲈᛷ(ᛵᲈᛲᛸ r2, ArrayList arrayList, ᛶᛸᲀᲀ r4) {
        this.ᛴᛱᛲᛵ = (byte) 24;
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(r4, "Argument must not be null");
        this.ᛲᛲᛸᲈ = r4;
        this.ᛸᛳᛱᛷ = arrayList;
        this.ᲁᲈᲁᛶ = new ᛷᛲᛴᛵ(r2, r4);
    }

    public ᛸᲀᲈᛷ(ParcelFileDescriptor parcelFileDescriptor, ArrayList arrayList, ᛶᛸᲀᲀ r4) {
        this.ᛴᛱᛲᛵ = (byte) 25;
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(r4, "Argument must not be null");
        this.ᲁᲈᲁᛶ = r4;
        this.ᛲᛲᛸᲈ = arrayList;
        this.ᛸᛳᛱᛷ = new com.bumptech.glide.load.data.ᛶᛴᛵᲁ(parcelFileDescriptor);
    }

    public ᛸᲀᲈᛷ(ᛱᛸᲈ r2, ᛲᛴᲈᛸ r3, ᛸᛷᛱᛸ r4) {
        this.ᛴᛱᛲᛵ = (byte) 17;
        this.ᛸᛳᛱᛷ = r2;
        this.ᛲᛲᛸᲈ = r3;
        this.ᲁᲈᲁᛶ = r4;
    }
}
