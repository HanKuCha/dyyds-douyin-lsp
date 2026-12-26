package yyds;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲇᛷᲁ extends ᛳᛷᲀᛵ implements View.OnAttachStateChangeListener, AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener {
    public static final ᛱᛲᛲᛱ ᛴᛸᲁᛷ;
    public final ᛸᲁᲁᲁ ᛱᛸᛷᛸ;
    public final ᲁᛵᲁ ᛲᛴᲁᛷ;
    public ᲁᛵᛷᛱ ᛲᲀᛳᛶ;
    public boolean ᛳᲈᲁᛲ;
    public boolean ᛵᛱᛲᛴ;
    public int ᛵᛷᛶ;
    public final ᲁᛴᛱᛵ ᛵᛸᛵᛴ;
    public final ᛶᛸᛷᲈ ᛵᲇᛴᲇ;
    public final ᲇᛵᲇᛳ ᛶᛱᛳᛸ;
    public final ᛸᲁᲁᲁ ᛶᛲᲈᲈ;
    public final ᲈᛱᲈᛳ ᛶᛵ;
    public final String ᛶᲈᛸ;
    public ᛵᛶᲁᛱ ᛷᲀᛴᛱ;
    public final ᲈᛲᛵᛷ ᛸᛳᛱᛷ;
    public final ᛱᛲᛱᲀ ᛸᛳᛶᲁ;
    public int ᛸᛴᲈᛳ;
    public final String ᲀᲈᛳᲁ;
    public final ᛱᛲᛱᲀ ᲁᛱᲀᲈ;
    public List ᲁᛱᲇᛳ;
    public final ArrayList ᲁᛳᛵᲀ;
    public ᛱᛲᛱᲀ ᲁᛵᛵᛶ;
    public final ᛱᛲᛱᲀ ᲁᛵᲀᛵ;
    public final AccessibilityManager ᲁᲈᛳᛸ;
    public final ᲀᛱᛶ ᲇᛱᲈᛵ;
    public final ᛸᲁᲁᲁ ᲇᛵᲀᛷ;
    public final ᲇᲈᲈᲇ ᲇᲀᛴᛸ;
    public int ᲇᲈᛱᛵ;
    public final ᲁᲁᛴ ᲇᲈᛷᲈ;
    public Integer ᲈᛴᛱᲇ;
    public final ᛶᛸᛷᲈ ᲈᛶᛱᛳ;
    public int ᲀᛵᛵᲁ = Integer.MIN_VALUE;
    public final ᲈᛱᲈᛳ ᛷᲈᛸᲀ = new ᲈᛱᲈᛳ(this, 0);
    public long ᛶᛲᲁᲀ = 100;

    static {
        int[] iArr = {1711865895, 1711865896, 1711865907, 1711865918, 1711865921, 1711865922, 1711865923, 1711865924, 1711865925, 1711865926, 1711865897, 1711865898, 1711865899, 1711865900, 1711865901, 1711865902, 1711865903, 1711865904, 1711865905, 1711865906, 1711865908, 1711865909, 1711865910, 1711865911, 1711865912, 1711865913, 1711865914, 1711865915, 1711865916, 1711865917, 1711865919, 1711865920};
        int i = ᛶᛲᲈᛸ.ᛶᛴᛵᲁ;
        ᛱᛲᛲᛱ r2 = new ᛱᛲᛲᛱ(32);
        int i2 = r2.ᲈᛵᲇᛶ;
        if (i2 < 0) {
            ᲀᛵᛴᛶ.ᛶᲈᛸ("");
            throw null;
        }
        int i3 = i2 + 32;
        int[] iArrCopyOf = r2.ᛶᛴᛵᲁ;
        if (iArrCopyOf.length < i3) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, Math.max(i3, (iArrCopyOf.length * 3) / 2));
            r2.ᛶᛴᛵᲁ = iArrCopyOf;
        }
        int i4 = r2.ᲈᛵᲇᛶ;
        if (i2 != i4) {
            ᲁᲇᲁᲈ.ᛵᛱᛲᛴ(i3, i2, i4, iArrCopyOf, iArrCopyOf);
        }
        ᲁᲇᲁᲈ.ᛶᛵ(i2, 0, 12, iArr, iArrCopyOf);
        r2.ᲈᛵᲇᛶ += 32;
        ᛴᛸᲁᛷ = r2;
    }

    public ᛵᲇᛷᲁ(ᲈᛲᛵᛷ r6) {
        this.ᛸᛳᛱᛷ = r6;
        this.ᲁᲈᛳᛸ = (AccessibilityManager) r6.getContext().getSystemService("accessibility");
        new Handler(Looper.getMainLooper());
        this.ᛲᛴᲁᛷ = new ᲁᛵᲁ(this);
        this.ᲇᲈᛱᛵ = Integer.MIN_VALUE;
        this.ᛵᛷᛶ = Integer.MIN_VALUE;
        this.ᛸᛳᛶᲁ = new ᛱᛲᛱᲀ();
        this.ᲁᛵᲀᛵ = new ᛱᛲᛱᲀ();
        this.ᲈᛶᛱᛳ = new ᛶᛸᛷᲈ(0);
        this.ᛵᲇᛴᲇ = new ᛶᛸᛷᲈ(0);
        this.ᛸᛴᲈᛳ = -1;
        this.ᛶᛱᛳᛸ = new ᲇᛵᲇᛳ(0);
        this.ᲇᲈᛷᲈ = ᛱᛶᲀᲁ.ᛶᛴᛵᲁ(1, 0, 6);
        this.ᛳᲈᲁᛲ = true;
        ᛱᛲᛱᲀ r0 = ᲁᲁᲈᛲ.ᛶᛴᛵᲁ;
        this.ᲁᛵᛵᛶ = r0;
        this.ᲇᲀᛴᛸ = new ᲇᲈᲈᲇ();
        this.ᛱᛸᛷᛸ = new ᛸᲁᲁᲁ();
        this.ᲇᛵᲀᛷ = new ᛸᲁᲁᲁ();
        this.ᲀᲈᛳᲁ = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.ᛶᲈᛸ = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.ᛵᛸᛵᛴ = new ᲁᛴᛱᛵ((byte) 11);
        this.ᲁᛱᲀᲈ = new ᛱᛲᛱᲀ();
        this.ᛷᲀᛴᛱ = new ᛵᛶᲁᛱ(r6.getSemanticsOwner().ᛶᛴᛵᲁ(), r0);
        int i = ᛷᛴᛵᲀ.ᛶᛴᛵᲁ;
        this.ᛶᛲᲈᲈ = new ᛸᲁᲁᲁ();
        r6.addOnAttachStateChangeListener(this);
        this.ᲇᛱᲈᛵ = new ᲀᛱᛶ(this, (byte) 2);
        this.ᲁᛳᛵᲀ = new ArrayList();
        this.ᛶᛵ = new ᲈᛱᲈᛳ(this, (byte) 1);
    }

    public static /* synthetic */ void ᛲᲀᛳᛶ(ᛵᲇᛷᲁ r1, int i, int i2, Integer num, int i3) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        r1.ᛳᲈᲁᛲ(i, i2, num, null);
    }

    public static CharSequence ᛵᛱᛲᛴ(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i = 99999;
                }
                return charSequence.subSequence(0, i);
            }
        }
        return charSequence;
    }

    public static Rect ᛶᲈᛸ(ᛱᲈᛳᛲ r4, float f, float f2) {
        if (!(r4 instanceof ᛱᛷᲀᛴ) && !(r4 instanceof ᛷᲀᛴᛳ)) {
            return null;
        }
        ᲀᛸᛱᲇ r5 = r4.ᛶᛲᲁᲀ();
        return new Rect((int) (r5.ᛶᛴᛵᲁ + f), (int) (r5.ᲈᛵᲇᛶ + f2), (int) (r5.ᲇᛲᛲᛳ + f), (int) (r5.ᛸᛲᛵᲁ + f2));
    }

    public static Region ᛷᲀᛴᛱ(ᛱᲈᛳᛲ r7, float f, float f2) {
        if (!(r7 instanceof ᲈᛶᛵᛲ)) {
            return null;
        }
        ᲀᛱᛳᛷ r8 = ((ᲈᛶᛵᛲ) r7).ᛶᛲᲁᲀ;
        ᲀᛸᛱᲇ r1 = r8.ᲇᛲᛲᛳ().ᲇᛲᛲᛳ(f, f2);
        Region region = new Region(new Rect((int) (r1.ᛶᛴᛵᲁ + 0.0f), (int) (r1.ᲈᛵᲇᛶ + 0.0f), (int) (r1.ᲇᛲᛲᛳ + 0.0f), (int) (r1.ᛸᛲᛵᲁ + 0.0f)));
        Region region2 = new Region();
        if (r8 == null) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = r8.ᛶᛴᛵᲁ;
        path.offset(f, f2);
        region2.setPath(path, region);
        return region2;
    }

    public static float[] ᲁᛱᲀᲈ(ᛱᲈᛳᛲ r13) {
        if (!(r13 instanceof ᛷᲀᛴᛳ)) {
            return null;
        }
        ᛸᛷᛶᲈ r14 = ((ᛷᲀᛴᛳ) r13).ᛶᛲᲁᲀ;
        long j = r14.ᲁᲈᲁᛶ;
        long j2 = r14.ᛲᛲᛸᲈ;
        long j3 = r14.ᛴᛱᛲᛵ;
        long j4 = r14.ᲇᛸᛵᛶ;
        return new float[]{Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L))};
    }

    public static String ᲁᛵᲀᛵ(ᛵᛲᛸ r4) {
        ᲇᛶᛷᛵ r5;
        if (r4 != null) {
            ᛵᲁᛲᲇ r6 = r4.ᛸᛲᛵᲁ;
            ᛴᲀᛶᛷ r1 = r6.ᛴᛱᛲᛵ;
            ᲀᛳᛱᲇ r2 = ᛲᛵᲁᛷ.ᛶᛴᛵᲁ;
            if (r1.ᲇᛲᛲᛳ(r2)) {
                return ᛶᛱᛸᛷ.ᛶᛴᛵᲁ((List) r6.ᲇᛲᛲᛳ(r2), ",", null, 62);
            }
            ᲀᛳᛱᲇ r7 = ᛲᛵᲁᛷ.ᲇᛵᲀᛷ;
            if (r1.ᲇᛲᛲᛳ(r7)) {
                Object obj = r1.ᛲᛲᛸᲈ(r7);
                if (obj == null) {
                    obj = null;
                }
                ᲇᛶᛷᛵ r8 = (ᲇᛶᛷᛵ) obj;
                if (r8 != null) {
                    return r8.ᛲᛲᛸᲈ;
                }
            } else {
                Object obj2 = r1.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛲᲀᛳᛶ);
                if (obj2 == null) {
                    obj2 = null;
                }
                List list = (List) obj2;
                if (list != null && (r5 = (ᲇᛶᛷᛵ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(list)) != null) {
                    return r5.ᛲᛲᛸᲈ;
                }
            }
        }
        return null;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        this.ᲁᛱᲇᛳ = null;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        this.ᲁᛱᲇᛳ = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AccessibilityManager accessibilityManager = this.ᲁᲈᛳᛸ;
        if (accessibilityManager.isEnabled()) {
            this.ᲁᛱᲇᛳ = null;
        }
        accessibilityManager.addAccessibilityStateChangeListener(this);
        accessibilityManager.addTouchExplorationStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.ᛸᛳᛱᛷ.getHandler().removeCallbacks(this.ᲇᛱᲈᛵ);
        AccessibilityManager accessibilityManager = this.ᲁᲈᛳᛸ;
        accessibilityManager.removeAccessibilityStateChangeListener(this);
        accessibilityManager.removeTouchExplorationStateChangeListener(this);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x024c  */
    /* JADX WARN: Code duplicated, block: B:102:0x0258 A[LOOP:4: B:98:0x0248->B:102:0x0258, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:107:0x0266  */
    /* JADX WARN: Code duplicated, block: B:109:0x0279 A[LOOP:5: B:105:0x0262->B:109:0x0279, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x0298 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:116:0x029f  */
    /* JADX WARN: Code duplicated, block: B:118:0x02a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:123:0x02ad A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:125:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:128:0x02ef A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:130:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:132:0x031b  */
    /* JADX WARN: Code duplicated, block: B:133:0x0333  */
    /* JADX WARN: Code duplicated, block: B:135:0x0345  */
    /* JADX WARN: Code duplicated, block: B:137:0x034b  */
    /* JADX WARN: Code duplicated, block: B:140:0x0351  */
    /* JADX WARN: Code duplicated, block: B:145:0x0393  */
    /* JADX WARN: Code duplicated, block: B:147:0x039d  */
    /* JADX WARN: Code duplicated, block: B:193:0x045d  */
    /* JADX WARN: Code duplicated, block: B:194:0x0461 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:197:0x0470  */
    /* JADX WARN: Code duplicated, block: B:200:0x0483 A[LOOP:6: B:196:0x046e->B:200:0x0483, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:204:0x048e  */
    /* JADX WARN: Code duplicated, block: B:206:0x0492  */
    /* JADX WARN: Code duplicated, block: B:208:0x049d  */
    /* JADX WARN: Code duplicated, block: B:210:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:212:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:241:0x057a  */
    /* JADX WARN: Code duplicated, block: B:253:0x04c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x04be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x025f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x0261 A[EDGE_INSN: B:265:0x0261->B:104:0x0261 BREAK  A[LOOP:4: B:98:0x0248->B:102:0x0258], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x027c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x027e A[EDGE_INSN: B:267:0x027e->B:111:0x027e BREAK  A[LOOP:5: B:105:0x0262->B:109:0x0279], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x0486 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x047c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x011c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0122  */
    /* JADX WARN: Code duplicated, block: B:50:0x012a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0132  */
    /* JADX WARN: Code duplicated, block: B:54:0x013a  */
    /* JADX WARN: Code duplicated, block: B:55:0x013f  */
    /* JADX WARN: Code duplicated, block: B:56:0x014e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0158  */
    /* JADX WARN: Code duplicated, block: B:59:0x0169  */
    /* JADX WARN: Code duplicated, block: B:61:0x0173  */
    /* JADX WARN: Code duplicated, block: B:62:0x018a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0192  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:67:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:68:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:77:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:79:0x020e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0216  */
    /* JADX WARN: Code duplicated, block: B:83:0x021c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0222  */
    /* JADX WARN: Code duplicated, block: B:89:0x022a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0230  */
    /* JADX WARN: Code duplicated, block: B:95:0x0242  */
    /* JADX WARN: Code duplicated, block: B:96:0x0244  */
    public final void ᛱᛸᛷᛸ(ᛲᲁᛸᛳ r59) {
        Integer num;
        Integer num2;
        ArrayList arrayList;
        int[] iArr;
        long[] jArr;
        int i;
        Integer num3;
        ArrayList arrayList2;
        int[] iArr2;
        long[] jArr2;
        int i2;
        int i3;
        Integer num4;
        ᛵᲁᛲᲇ r42;
        ᛵᛲᛸ r1;
        int i4;
        boolean z;
        ᛴᲀᛶᛷ r14;
        int i5;
        int i6;
        ᛵᲁᛲᲇ r43;
        Integer num5;
        ArrayList arrayList3;
        int i7;
        long j;
        int i8;
        Integer num6;
        int i9;
        int i10;
        ᛱᛸᲈᲁ r13;
        boolean z2;
        ᲀᛳᛱᲇ r15;
        int i11;
        ᲀᛳᛱᲇ r16;
        String str;
        Integer num7;
        ᲀᛳᛱᲇ r2;
        int i12;
        int size;
        int i13;
        ᛱᛸᲈᲁ r3;
        Object obj;
        Object obj2;
        int i14;
        Object obj3;
        ᲇᛶᛷᛵ r4;
        String str2;
        Integer num8;
        Object obj4;
        ᲇᛶᛷᛵ r5;
        Object obj5;
        CharSequence charSequence;
        CharSequence charSequence2;
        int length;
        int length2;
        Integer num9;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z3;
        boolean z4;
        boolean z5;
        Integer num10;
        AccessibilityEvent accessibilityEvent;
        Object obj6;
        String str3;
        Object obj7;
        ᛲᲁᛸᛳ r6 = r59;
        Integer num11 = 64;
        ArrayList arrayList4 = this.ᲁᛳᛵᲀ;
        ArrayList arrayList5 = new ArrayList(arrayList4);
        arrayList4.clear();
        int[] iArr3 = r6.ᲈᛵᲇᛶ;
        long[] jArr3 = r6.ᛶᛴᛵᲁ;
        int i20 = 2;
        int length3 = jArr3.length - 2;
        int i21 = 0;
        Integer num12 = 0;
        if (length3 < 0) {
            return;
        }
        int i22 = 0;
        while (true) {
            long j2 = jArr3[i22];
            int i23 = i20;
            int i24 = length3;
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i25 = 8;
                int i26 = 8 - ((~(i22 - i24)) >>> 31);
                long j3 = j2;
                int i27 = i21;
                while (i27 < i26) {
                    if ((j3 & 255) < 128) {
                        int i28 = iArr3[(i22 << 3) + i27];
                        ᛵᛶᲁᛱ r7 = (ᛵᛶᲁᛱ) this.ᲁᛱᲀᲈ.ᲈᛵᲇᛶ(i28);
                        if (r7 != null) {
                            ᛵᲁᛲᲇ r8 = r7.ᛶᛴᛵᲁ;
                            ᛴᲀᛶᛷ r9 = r8.ᛴᛱᛲᛵ;
                            ᛶᲈᛲᲇ r17 = (ᛶᲈᛲᲇ) r6.ᲈᛵᲇᛶ(i28);
                            ᛵᛲᛸ r18 = r17 != null ? r17.ᛶᛴᛵᲁ : null;
                            if (r18 == null) {
                                throw ᲁᛸᛵᛴ.ᲁᛱᲇᛳ("no value for specified key");
                            }
                            int i29 = i25;
                            int i30 = r18.ᛴᛱᛲᛵ;
                            ᛵᲁᛲᲇ r10 = r18.ᛸᛲᛵᲁ;
                            iArr2 = iArr3;
                            ᛴᲀᛶᛷ r11 = r10.ᛴᛱᛲᛵ;
                            jArr2 = jArr3;
                            Object[] objArr = r11.ᲈᛵᲇᛶ;
                            Object[] objArr2 = r11.ᲇᛲᛲᛳ;
                            long[] jArr4 = r11.ᛶᛴᛵᲁ;
                            i = i27;
                            int length4 = jArr4.length - 2;
                            boolean z6 = true;
                            if (length4 >= 0) {
                                i3 = i26;
                                ᛵᛲᛸ r39 = r18;
                                int i31 = 0;
                                z = false;
                                while (true) {
                                    long j4 = jArr4[i31];
                                    int i32 = i31;
                                    int i33 = i30;
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i34 = 8 - ((~(i32 - length4)) >>> 31);
                                        int i35 = 0;
                                        while (i35 < i34) {
                                            if ((j4 & 255) < 128) {
                                                int i36 = (i32 << 3) + i35;
                                                Object obj8 = objArr[i36];
                                                int i37 = length4;
                                                Object obj9 = objArr2[i36];
                                                r43 = r8;
                                                ᲀᛳᛱᲇ r12 = (ᲀᛳᛱᲇ) obj8;
                                                i7 = i35;
                                                ᲀᛳᛱᲇ r19 = ᛲᛵᲁᛷ.ᛵᲇᛴᲇ;
                                                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, r19)) {
                                                    j = j4;
                                                } else {
                                                    j = j4;
                                                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᛸᛴᲈᛳ)) {
                                                        z2 = false;
                                                    }
                                                    if (z2) {
                                                        r15 = ᛲᛵᲁᛷ.ᛸᛲᛵᲁ;
                                                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, r15)) {
                                                            str3 = (String) obj9;
                                                            if (r9.ᲇᛲᛲᛳ(r15)) {
                                                                ᲁᛵᛵᛶ(str3, i28, i29);
                                                            }
                                                        } else {
                                                            i11 = i29;
                                                            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᲈᛵᲇᛶ)) {
                                                                ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num11, i11);
                                                                ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num12, i11);
                                                            } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᛵᛸᛵᛴ)) {
                                                                ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, 8192, 8);
                                                                ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num12, 8);
                                                            } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᛷᲀᛴᛱ)) {
                                                                ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, 3072, 8);
                                                            } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᲇᛲᛲᛳ)) {
                                                                ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num11, 8);
                                                                ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num12, 8);
                                                            } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᛶᲈᛸ)) {
                                                                obj6 = r11.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛶᛱᛳᛸ);
                                                                if (obj6 == null) {
                                                                    obj6 = null;
                                                                }
                                                                ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num11, 8);
                                                                ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num12, 8);
                                                            } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᛶᛴᛵᲁ)) {
                                                                ᛳᲈᲁᛲ(ᲈᛴᛱᲇ(i28), 2048, 4, (List) obj9);
                                                            } else {
                                                                r16 = ᛲᛵᲁᛷ.ᲇᛵᲀᛷ;
                                                                str = "";
                                                                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, r16)) {
                                                                    if (r11.ᲇᛲᛲᛳ(ᲈᛸᲇᲈ.ᲀᛵᛵᲁ)) {
                                                                        obj4 = r9.ᛲᛲᛸᲈ(r16);
                                                                        if (obj4 == null) {
                                                                            obj4 = null;
                                                                        }
                                                                        r5 = (ᲇᛶᛷᛵ) obj4;
                                                                        if (r5 == null) {
                                                                            r5 = "";
                                                                        }
                                                                        obj5 = r11.ᛲᛲᛸᲈ(r16);
                                                                        if (obj5 == null) {
                                                                            obj5 = null;
                                                                        }
                                                                        charSequence = (ᲇᛶᛷᛵ) obj5;
                                                                        if (charSequence == null) {
                                                                            charSequence = "";
                                                                        }
                                                                        charSequence2 = ᛵᛱᛲᛴ(charSequence);
                                                                        length = r5.length();
                                                                        length2 = charSequence.length();
                                                                        num9 = num12;
                                                                        if (length > length2) {
                                                                            i15 = length2;
                                                                        } else {
                                                                            i15 = length;
                                                                        }
                                                                        num5 = num11;
                                                                        i16 = 0;
                                                                        while (true) {
                                                                            i17 = i15;
                                                                            if (i16 < i15) {
                                                                                arrayList3 = arrayList5;
                                                                                break;
                                                                            }
                                                                            arrayList3 = arrayList5;
                                                                            if (r5.charAt(i16) == charSequence.charAt(i16)) {
                                                                                break;
                                                                            }
                                                                            i16++;
                                                                            i15 = i17;
                                                                            arrayList5 = arrayList3;
                                                                        }
                                                                        i18 = 0;
                                                                        while (true) {
                                                                            if (i18 < i17 - i16) {
                                                                                i19 = i18;
                                                                                break;
                                                                            }
                                                                            i19 = i18;
                                                                            if (r5.charAt((length - 1) - i18) == charSequence.charAt((length2 - 1) - i19)) {
                                                                                break;
                                                                            } else {
                                                                                i18 = i19 + 1;
                                                                            }
                                                                        }
                                                                        int i38 = (length - i19) - i16;
                                                                        int i39 = (length2 - i19) - i16;
                                                                        ᲀᛳᛱᲇ r20 = ᛲᛵᲁᛷ.ᲁᛱᲀᲈ;
                                                                        boolean z7 = r9.ᲇᛲᛲᛳ(r20);
                                                                        boolean z8 = r11.ᲇᛲᛲᛳ(r20);
                                                                        z3 = r9.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᲇᛵᲀᛷ);
                                                                        if (z3 || z7 || !z8) {
                                                                            z4 = false;
                                                                        } else {
                                                                            z4 = true;
                                                                        }
                                                                        if (z3 || !z7 || z8) {
                                                                            z5 = false;
                                                                        } else {
                                                                            z5 = true;
                                                                        }
                                                                        if (!z4 || z5) {
                                                                            i9 = i28;
                                                                            num10 = num9;
                                                                            accessibilityEvent = ᛲᛴᲁᛷ(ᲈᛴᛱᲇ(i28), num10, num9, Integer.valueOf(length2), charSequence2);
                                                                        } else {
                                                                            accessibilityEvent = ᲁᛱᲇᛳ(ᲈᛴᛱᲇ(i28), 16);
                                                                            accessibilityEvent.setFromIndex(i16);
                                                                            accessibilityEvent.setRemovedCount(i38);
                                                                            accessibilityEvent.setAddedCount(i39);
                                                                            accessibilityEvent.setBeforeText(r5);
                                                                            accessibilityEvent.getText().add(charSequence2);
                                                                            i9 = i28;
                                                                            num10 = num9;
                                                                        }
                                                                        accessibilityEvent.setClassName("android.widget.EditText");
                                                                        ᲇᲈᛷᲈ(accessibilityEvent);
                                                                        if (!z4 || z5) {
                                                                            num8 = num10;
                                                                            long j5 = ((ᛴᲁᲇ) r10.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᲀᲈᛳᲁ)).ᛶᛴᛵᲁ;
                                                                            accessibilityEvent.setFromIndex((int) (j5 >> 32));
                                                                            accessibilityEvent.setToIndex((int) (j5 & 4294967295L));
                                                                            ᲇᲈᛷᲈ(accessibilityEvent);
                                                                        } else {
                                                                            num8 = num10;
                                                                        }
                                                                    } else {
                                                                        num8 = num12;
                                                                        r9 = r9;
                                                                        num5 = num11;
                                                                        arrayList3 = arrayList5;
                                                                        i9 = i28;
                                                                        ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i9), 2048, Integer.valueOf(i23), 8);
                                                                    }
                                                                    r39 = r39;
                                                                    i10 = i33;
                                                                    i8 = i37;
                                                                    num6 = num8;
                                                                } else {
                                                                    num7 = num12;
                                                                    r9 = r9;
                                                                    num5 = num11;
                                                                    arrayList3 = arrayList5;
                                                                    i8 = i37;
                                                                    i9 = i28;
                                                                    r2 = ᛲᛵᲁᛷ.ᲀᲈᛳᲁ;
                                                                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, r2)) {
                                                                        obj3 = r11.ᛲᛲᛸᲈ(r16);
                                                                        if (obj3 == null) {
                                                                            obj3 = null;
                                                                        }
                                                                        r4 = (ᲇᛶᛷᛵ) obj3;
                                                                        if (r4 != null && (str2 = r4.ᛲᛲᛸᲈ) != null) {
                                                                            str = str2;
                                                                        }
                                                                        long j6 = ((ᛴᲁᲇ) r10.ᲇᛲᛲᛳ(r2)).ᛶᛴᛵᲁ;
                                                                        num6 = num7;
                                                                        ᲇᲈᛷᲈ(ᛲᛴᲁᛷ(ᲈᛴᛱᲇ(i9), Integer.valueOf((int) (j6 >> 32)), Integer.valueOf((int) (j6 & 4294967295L)), Integer.valueOf(str.length()), ᛵᛱᛲᛴ(str)));
                                                                        i10 = i33;
                                                                        ᲇᲀᛴᛸ(i10);
                                                                    } else {
                                                                        i10 = i33;
                                                                        num6 = num7;
                                                                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, r19) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᛸᛴᲈᛳ)) {
                                                                            i12 = 0;
                                                                            ᛸᛴᲈᛳ(r39.ᲇᛲᛲᛳ);
                                                                            size = arrayList4.size();
                                                                            i13 = i12;
                                                                            while (true) {
                                                                                if (i13 < size) {
                                                                                    r3 = null;
                                                                                    break;
                                                                                } else {
                                                                                    if (((ᛱᛸᲈᲁ) arrayList4.get(i13)).ᛴᛱᛲᛵ == i9) {
                                                                                        r3 = (ᛱᛸᲈᲁ) arrayList4.get(i13);
                                                                                        break;
                                                                                    }
                                                                                    i13++;
                                                                                }
                                                                            }
                                                                            obj = r11.ᛲᛲᛸᲈ(r19);
                                                                            if (obj == null) {
                                                                                obj = null;
                                                                            }
                                                                            if (obj == null) {
                                                                                ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                                                                                return;
                                                                            }
                                                                            r3.getClass();
                                                                            obj2 = r11.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛸᛴᲈᛳ);
                                                                            if (obj2 == null) {
                                                                                obj2 = null;
                                                                            }
                                                                            if (obj2 == null) {
                                                                                ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                                                                                return;
                                                                            } else if (r3.ᛲᛲᛸᲈ.contains(r3)) {
                                                                                this.ᛸᛳᛱᛷ.getSnapshotObserver().ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(r3, this.ᛶᛵ, new ᛸᲇᛷᛶ(r3, this));
                                                                            }
                                                                        } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᲁᲈᛳᛸ)) {
                                                                            if (((Boolean) obj9).booleanValue()) {
                                                                                i14 = 8;
                                                                                ᲇᲈᛷᲈ(ᲁᛱᲇᛳ(ᲈᛴᛱᲇ(i10), 8));
                                                                            } else {
                                                                                i14 = 8;
                                                                            }
                                                                            ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i10), 2048, num6, i14);
                                                                        } else {
                                                                            ᲀᛳᛱᲇ r21 = ᲈᛸᲇᲈ.ᛸᛴᲈᛳ;
                                                                            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, r21)) {
                                                                                List list = (List) r10.ᲇᛲᛲᛳ(r21);
                                                                                Object obj10 = r9.ᛲᛲᛸᲈ(r21);
                                                                                if (obj10 == null) {
                                                                                    obj10 = null;
                                                                                }
                                                                                List list2 = (List) obj10;
                                                                                if (list2 != null) {
                                                                                    int i40 = ᛲᛲᲈᛸ.ᛶᛴᛵᲁ;
                                                                                    ᛷᛲᛱᲇ r22 = new ᛷᛲᛱᲇ();
                                                                                    if (list.size() > 0) {
                                                                                        list.get(0).getClass();
                                                                                        ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                                                                                        return;
                                                                                    }
                                                                                    ᛷᛲᛱᲇ r23 = new ᛷᛲᛱᲇ();
                                                                                    if (list2.size() > 0) {
                                                                                        list2.get(0).getClass();
                                                                                        ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                                                                                        return;
                                                                                    }
                                                                                    z = !r22.equals(r23);
                                                                                } else if (!list.isEmpty()) {
                                                                                    z = true;
                                                                                }
                                                                            } else if (obj9 instanceof ᛵᲈᛲᛴ) {
                                                                                ᛵᲈᛲᛴ r24 = (ᛵᲈᛲᛴ) obj9;
                                                                                Object obj11 = r9.ᛲᛲᛸᲈ(r12);
                                                                                if (obj11 == null) {
                                                                                    obj11 = null;
                                                                                }
                                                                                if (r24 != obj11) {
                                                                                    if (obj11 instanceof ᛵᲈᛲᛴ) {
                                                                                        String str4 = r24.ᛶᛴᛵᲁ;
                                                                                        ᛵᲈᛲᛴ r25 = (ᛵᲈᛲᛴ) obj11;
                                                                                        ᛵᛲᛱᛴ r110 = r25.ᲈᛵᲇᛶ;
                                                                                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str4, r25.ᛶᛴᛵᲁ) || (r24.ᲈᛵᲇᛶ != null ? r110 == null : r110 != null)) {
                                                                                        }
                                                                                    }
                                                                                    z = true;
                                                                                }
                                                                                z = false;
                                                                            } else {
                                                                                z = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    r39 = r39;
                                                                }
                                                            }
                                                        }
                                                        num6 = num12;
                                                        r9 = r9;
                                                        num5 = num11;
                                                        arrayList3 = arrayList5;
                                                        r39 = r39;
                                                        i10 = i33;
                                                        i8 = i37;
                                                        i9 = i28;
                                                    } else {
                                                        obj7 = r9.ᛲᛲᛸᲈ(r12);
                                                        if (obj7 == null) {
                                                            obj7 = null;
                                                        }
                                                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj9, obj7)) {
                                                            num6 = num12;
                                                            r9 = r9;
                                                            num5 = num11;
                                                            arrayList3 = arrayList5;
                                                            r39 = r39;
                                                            i10 = i33;
                                                            i8 = i37;
                                                            i9 = i28;
                                                        } else {
                                                            r15 = ᛲᛵᲁᛷ.ᛸᛲᛵᲁ;
                                                            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, r15)) {
                                                                str3 = (String) obj9;
                                                                if (r9.ᲇᛲᛲᛳ(r15)) {
                                                                    ᲁᛵᛵᛶ(str3, i28, i29);
                                                                }
                                                            } else {
                                                                i11 = i29;
                                                                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᲈᛵᲇᛶ)) {
                                                                    ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num11, i11);
                                                                    ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num12, i11);
                                                                } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᛵᛸᛵᛴ)) {
                                                                    ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, 8192, 8);
                                                                    ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num12, 8);
                                                                } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᛷᲀᛴᛱ)) {
                                                                    ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, 3072, 8);
                                                                } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᲇᛲᛲᛳ)) {
                                                                    ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num11, 8);
                                                                    ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num12, 8);
                                                                } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᛶᲈᛸ)) {
                                                                    obj6 = r11.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛶᛱᛳᛸ);
                                                                    if (obj6 == null) {
                                                                        obj6 = null;
                                                                    }
                                                                    ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num11, 8);
                                                                    ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num12, 8);
                                                                } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᛶᛴᛵᲁ)) {
                                                                    ᛳᲈᲁᛲ(ᲈᛴᛱᲇ(i28), 2048, 4, (List) obj9);
                                                                } else {
                                                                    r16 = ᛲᛵᲁᛷ.ᲇᛵᲀᛷ;
                                                                    str = "";
                                                                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, r16)) {
                                                                        if (r11.ᲇᛲᛲᛳ(ᲈᛸᲇᲈ.ᲀᛵᛵᲁ)) {
                                                                            obj4 = r9.ᛲᛲᛸᲈ(r16);
                                                                            if (obj4 == null) {
                                                                                obj4 = null;
                                                                            }
                                                                            r5 = (ᲇᛶᛷᛵ) obj4;
                                                                            if (r5 == null) {
                                                                                r5 = "";
                                                                            }
                                                                            obj5 = r11.ᛲᛲᛸᲈ(r16);
                                                                            if (obj5 == null) {
                                                                                obj5 = null;
                                                                            }
                                                                            charSequence = (ᲇᛶᛷᛵ) obj5;
                                                                            if (charSequence == null) {
                                                                                charSequence = "";
                                                                            }
                                                                            charSequence2 = ᛵᛱᛲᛴ(charSequence);
                                                                            length = r5.length();
                                                                            length2 = charSequence.length();
                                                                            num9 = num12;
                                                                            if (length > length2) {
                                                                                i15 = length2;
                                                                            } else {
                                                                                i15 = length;
                                                                            }
                                                                            num5 = num11;
                                                                            i16 = 0;
                                                                            while (true) {
                                                                                i17 = i15;
                                                                                if (i16 < i15) {
                                                                                    arrayList3 = arrayList5;
                                                                                    break;
                                                                                }
                                                                                arrayList3 = arrayList5;
                                                                                if (r5.charAt(i16) == charSequence.charAt(i16)) {
                                                                                    break;
                                                                                    break;
                                                                                } else {
                                                                                    i16++;
                                                                                    i15 = i17;
                                                                                    arrayList5 = arrayList3;
                                                                                }
                                                                            }
                                                                            i18 = 0;
                                                                            while (true) {
                                                                                if (i18 < i17 - i16) {
                                                                                    i19 = i18;
                                                                                    break;
                                                                                }
                                                                                i19 = i18;
                                                                                if (r5.charAt((length - 1) - i18) == charSequence.charAt((length2 - 1) - i19)) {
                                                                                    break;
                                                                                    break;
                                                                                }
                                                                                i18 = i19 + 1;
                                                                            }
                                                                            int i310 = (length - i19) - i16;
                                                                            int i311 = (length2 - i19) - i16;
                                                                            ᲀᛳᛱᲇ r26 = ᛲᛵᲁᛷ.ᲁᛱᲀᲈ;
                                                                            boolean z9 = r9.ᲇᛲᛲᛳ(r26);
                                                                            boolean z10 = r11.ᲇᛲᛲᛳ(r26);
                                                                            z3 = r9.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᲇᛵᲀᛷ);
                                                                            if (z3) {
                                                                                z4 = false;
                                                                            } else {
                                                                                z4 = false;
                                                                            }
                                                                            if (z3) {
                                                                                z5 = false;
                                                                            } else {
                                                                                z5 = false;
                                                                            }
                                                                            if (z4) {
                                                                                i9 = i28;
                                                                                num10 = num9;
                                                                                accessibilityEvent = ᛲᛴᲁᛷ(ᲈᛴᛱᲇ(i28), num10, num9, Integer.valueOf(length2), charSequence2);
                                                                            } else {
                                                                                i9 = i28;
                                                                                num10 = num9;
                                                                                accessibilityEvent = ᛲᛴᲁᛷ(ᲈᛴᛱᲇ(i28), num10, num9, Integer.valueOf(length2), charSequence2);
                                                                            }
                                                                            accessibilityEvent.setClassName("android.widget.EditText");
                                                                            ᲇᲈᛷᲈ(accessibilityEvent);
                                                                            if (z4) {
                                                                                num8 = num10;
                                                                                long j7 = ((ᛴᲁᲇ) r10.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᲀᲈᛳᲁ)).ᛶᛴᛵᲁ;
                                                                                accessibilityEvent.setFromIndex((int) (j7 >> 32));
                                                                                accessibilityEvent.setToIndex((int) (j7 & 4294967295L));
                                                                                ᲇᲈᛷᲈ(accessibilityEvent);
                                                                            } else {
                                                                                num8 = num10;
                                                                                long j8 = ((ᛴᲁᲇ) r10.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᲀᲈᛳᲁ)).ᛶᛴᛵᲁ;
                                                                                accessibilityEvent.setFromIndex((int) (j8 >> 32));
                                                                                accessibilityEvent.setToIndex((int) (j8 & 4294967295L));
                                                                                ᲇᲈᛷᲈ(accessibilityEvent);
                                                                            }
                                                                        } else {
                                                                            num8 = num12;
                                                                            r9 = r9;
                                                                            num5 = num11;
                                                                            arrayList3 = arrayList5;
                                                                            i9 = i28;
                                                                            ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i9), 2048, Integer.valueOf(i23), 8);
                                                                        }
                                                                        r39 = r39;
                                                                        i10 = i33;
                                                                        i8 = i37;
                                                                        num6 = num8;
                                                                    } else {
                                                                        num7 = num12;
                                                                        r9 = r9;
                                                                        num5 = num11;
                                                                        arrayList3 = arrayList5;
                                                                        i8 = i37;
                                                                        i9 = i28;
                                                                        r2 = ᛲᛵᲁᛷ.ᲀᲈᛳᲁ;
                                                                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, r2)) {
                                                                            obj3 = r11.ᛲᛲᛸᲈ(r16);
                                                                            if (obj3 == null) {
                                                                                obj3 = null;
                                                                            }
                                                                            r4 = (ᲇᛶᛷᛵ) obj3;
                                                                            if (r4 != null) {
                                                                                str = str2;
                                                                            }
                                                                            long j9 = ((ᛴᲁᲇ) r10.ᲇᛲᛲᛳ(r2)).ᛶᛴᛵᲁ;
                                                                            num6 = num7;
                                                                            ᲇᲈᛷᲈ(ᛲᛴᲁᛷ(ᲈᛴᛱᲇ(i9), Integer.valueOf((int) (j9 >> 32)), Integer.valueOf((int) (j9 & 4294967295L)), Integer.valueOf(str.length()), ᛵᛱᛲᛴ(str)));
                                                                            i10 = i33;
                                                                            ᲇᲀᛴᛸ(i10);
                                                                        } else {
                                                                            i10 = i33;
                                                                            num6 = num7;
                                                                            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, r19)) {
                                                                                i12 = 0;
                                                                            } else {
                                                                                i12 = 0;
                                                                            }
                                                                            ᛸᛴᲈᛳ(r39.ᲇᛲᛲᛳ);
                                                                            size = arrayList4.size();
                                                                            i13 = i12;
                                                                            while (true) {
                                                                                if (i13 < size) {
                                                                                    r3 = null;
                                                                                    break;
                                                                                } else {
                                                                                    if (((ᛱᛸᲈᲁ) arrayList4.get(i13)).ᛴᛱᛲᛵ == i9) {
                                                                                        r3 = (ᛱᛸᲈᲁ) arrayList4.get(i13);
                                                                                        break;
                                                                                    }
                                                                                    i13++;
                                                                                }
                                                                            }
                                                                            obj = r11.ᛲᛲᛸᲈ(r19);
                                                                            if (obj == null) {
                                                                                obj = null;
                                                                            }
                                                                            if (obj == null) {
                                                                                ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                                                                                return;
                                                                            }
                                                                            r3.getClass();
                                                                            obj2 = r11.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛸᛴᲈᛳ);
                                                                            if (obj2 == null) {
                                                                                obj2 = null;
                                                                            }
                                                                            if (obj2 == null) {
                                                                                ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                                                                                return;
                                                                            } else if (r3.ᛲᛲᛸᲈ.contains(r3)) {
                                                                                this.ᛸᛳᛱᛷ.getSnapshotObserver().ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(r3, this.ᛶᛵ, new ᛸᲇᛷᛶ(r3, this));
                                                                            }
                                                                        }
                                                                        r39 = r39;
                                                                    }
                                                                }
                                                            }
                                                            num6 = num12;
                                                            r9 = r9;
                                                            num5 = num11;
                                                            arrayList3 = arrayList5;
                                                            r39 = r39;
                                                            i10 = i33;
                                                            i8 = i37;
                                                            i9 = i28;
                                                        }
                                                    }
                                                }
                                                int size2 = arrayList5.size();
                                                int i41 = 0;
                                                while (true) {
                                                    if (i41 >= size2) {
                                                        r13 = null;
                                                        break;
                                                    }
                                                    int i42 = size2;
                                                    if (((ᛱᛸᲈᲁ) arrayList5.get(i41)).ᛴᛱᛲᛵ == i28) {
                                                        r13 = (ᛱᛸᲈᲁ) arrayList5.get(i41);
                                                        break;
                                                    } else {
                                                        i41++;
                                                        size2 = i42;
                                                    }
                                                }
                                                if (r13 != null) {
                                                    z2 = false;
                                                } else {
                                                    r13 = new ᛱᛸᲈᲁ(i28, arrayList4);
                                                    z2 = true;
                                                }
                                                arrayList4.add(r13);
                                                if (z2) {
                                                    r15 = ᛲᛵᲁᛷ.ᛸᛲᛵᲁ;
                                                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, r15)) {
                                                        str3 = (String) obj9;
                                                        if (r9.ᲇᛲᛲᛳ(r15)) {
                                                            ᲁᛵᛵᛶ(str3, i28, i29);
                                                        }
                                                    } else {
                                                        i11 = i29;
                                                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᲈᛵᲇᛶ)) {
                                                            ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num11, i11);
                                                            ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num12, i11);
                                                        } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᛵᛸᛵᛴ)) {
                                                            ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, 8192, 8);
                                                            ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num12, 8);
                                                        } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᛷᲀᛴᛱ)) {
                                                            ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, 3072, 8);
                                                        } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᲇᛲᛲᛳ)) {
                                                            ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num11, 8);
                                                            ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num12, 8);
                                                        } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᛶᲈᛸ)) {
                                                            obj6 = r11.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛶᛱᛳᛸ);
                                                            if (obj6 == null) {
                                                                obj6 = null;
                                                            }
                                                            ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num11, 8);
                                                            ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num12, 8);
                                                        } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᛶᛴᛵᲁ)) {
                                                            ᛳᲈᲁᛲ(ᲈᛴᛱᲇ(i28), 2048, 4, (List) obj9);
                                                        } else {
                                                            r16 = ᛲᛵᲁᛷ.ᲇᛵᲀᛷ;
                                                            str = "";
                                                            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, r16)) {
                                                                if (r11.ᲇᛲᛲᛳ(ᲈᛸᲇᲈ.ᲀᛵᛵᲁ)) {
                                                                    obj4 = r9.ᛲᛲᛸᲈ(r16);
                                                                    if (obj4 == null) {
                                                                        obj4 = null;
                                                                    }
                                                                    r5 = (ᲇᛶᛷᛵ) obj4;
                                                                    if (r5 == null) {
                                                                        r5 = "";
                                                                    }
                                                                    obj5 = r11.ᛲᛲᛸᲈ(r16);
                                                                    if (obj5 == null) {
                                                                        obj5 = null;
                                                                    }
                                                                    charSequence = (ᲇᛶᛷᛵ) obj5;
                                                                    if (charSequence == null) {
                                                                        charSequence = "";
                                                                    }
                                                                    charSequence2 = ᛵᛱᛲᛴ(charSequence);
                                                                    length = r5.length();
                                                                    length2 = charSequence.length();
                                                                    num9 = num12;
                                                                    if (length > length2) {
                                                                        i15 = length2;
                                                                    } else {
                                                                        i15 = length;
                                                                    }
                                                                    num5 = num11;
                                                                    i16 = 0;
                                                                    while (true) {
                                                                        i17 = i15;
                                                                        if (i16 < i15) {
                                                                            arrayList3 = arrayList5;
                                                                            break;
                                                                        }
                                                                        arrayList3 = arrayList5;
                                                                        if (r5.charAt(i16) == charSequence.charAt(i16)) {
                                                                            break;
                                                                            break;
                                                                        } else {
                                                                            i16++;
                                                                            i15 = i17;
                                                                            arrayList5 = arrayList3;
                                                                        }
                                                                    }
                                                                    i18 = 0;
                                                                    while (true) {
                                                                        if (i18 < i17 - i16) {
                                                                            i19 = i18;
                                                                            break;
                                                                        }
                                                                        i19 = i18;
                                                                        if (r5.charAt((length - 1) - i18) == charSequence.charAt((length2 - 1) - i19)) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        i18 = i19 + 1;
                                                                    }
                                                                    int i312 = (length - i19) - i16;
                                                                    int i313 = (length2 - i19) - i16;
                                                                    ᲀᛳᛱᲇ r27 = ᛲᛵᲁᛷ.ᲁᛱᲀᲈ;
                                                                    boolean z11 = r9.ᲇᛲᛲᛳ(r27);
                                                                    boolean z12 = r11.ᲇᛲᛲᛳ(r27);
                                                                    z3 = r9.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᲇᛵᲀᛷ);
                                                                    if (z3) {
                                                                        z4 = false;
                                                                    } else {
                                                                        z4 = false;
                                                                    }
                                                                    if (z3) {
                                                                        z5 = false;
                                                                    } else {
                                                                        z5 = false;
                                                                    }
                                                                    if (z4) {
                                                                        i9 = i28;
                                                                        num10 = num9;
                                                                        accessibilityEvent = ᛲᛴᲁᛷ(ᲈᛴᛱᲇ(i28), num10, num9, Integer.valueOf(length2), charSequence2);
                                                                    } else {
                                                                        i9 = i28;
                                                                        num10 = num9;
                                                                        accessibilityEvent = ᛲᛴᲁᛷ(ᲈᛴᛱᲇ(i28), num10, num9, Integer.valueOf(length2), charSequence2);
                                                                    }
                                                                    accessibilityEvent.setClassName("android.widget.EditText");
                                                                    ᲇᲈᛷᲈ(accessibilityEvent);
                                                                    if (z4) {
                                                                        num8 = num10;
                                                                        long j10 = ((ᛴᲁᲇ) r10.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᲀᲈᛳᲁ)).ᛶᛴᛵᲁ;
                                                                        accessibilityEvent.setFromIndex((int) (j10 >> 32));
                                                                        accessibilityEvent.setToIndex((int) (j10 & 4294967295L));
                                                                        ᲇᲈᛷᲈ(accessibilityEvent);
                                                                    } else {
                                                                        num8 = num10;
                                                                        long j11 = ((ᛴᲁᲇ) r10.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᲀᲈᛳᲁ)).ᛶᛴᛵᲁ;
                                                                        accessibilityEvent.setFromIndex((int) (j11 >> 32));
                                                                        accessibilityEvent.setToIndex((int) (j11 & 4294967295L));
                                                                        ᲇᲈᛷᲈ(accessibilityEvent);
                                                                    }
                                                                } else {
                                                                    num8 = num12;
                                                                    r9 = r9;
                                                                    num5 = num11;
                                                                    arrayList3 = arrayList5;
                                                                    i9 = i28;
                                                                    ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i9), 2048, Integer.valueOf(i23), 8);
                                                                }
                                                                r39 = r39;
                                                                i10 = i33;
                                                                i8 = i37;
                                                                num6 = num8;
                                                            } else {
                                                                num7 = num12;
                                                                r9 = r9;
                                                                num5 = num11;
                                                                arrayList3 = arrayList5;
                                                                i8 = i37;
                                                                i9 = i28;
                                                                r2 = ᛲᛵᲁᛷ.ᲀᲈᛳᲁ;
                                                                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, r2)) {
                                                                    obj3 = r11.ᛲᛲᛸᲈ(r16);
                                                                    if (obj3 == null) {
                                                                        obj3 = null;
                                                                    }
                                                                    r4 = (ᲇᛶᛷᛵ) obj3;
                                                                    if (r4 != null) {
                                                                        str = str2;
                                                                    }
                                                                    long j12 = ((ᛴᲁᲇ) r10.ᲇᛲᛲᛳ(r2)).ᛶᛴᛵᲁ;
                                                                    num6 = num7;
                                                                    ᲇᲈᛷᲈ(ᛲᛴᲁᛷ(ᲈᛴᛱᲇ(i9), Integer.valueOf((int) (j12 >> 32)), Integer.valueOf((int) (j12 & 4294967295L)), Integer.valueOf(str.length()), ᛵᛱᛲᛴ(str)));
                                                                    i10 = i33;
                                                                    ᲇᲀᛴᛸ(i10);
                                                                } else {
                                                                    i10 = i33;
                                                                    num6 = num7;
                                                                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, r19)) {
                                                                        i12 = 0;
                                                                    } else {
                                                                        i12 = 0;
                                                                    }
                                                                    ᛸᛴᲈᛳ(r39.ᲇᛲᛲᛳ);
                                                                    size = arrayList4.size();
                                                                    i13 = i12;
                                                                    while (true) {
                                                                        if (i13 < size) {
                                                                            r3 = null;
                                                                            break;
                                                                        } else {
                                                                            if (((ᛱᛸᲈᲁ) arrayList4.get(i13)).ᛴᛱᛲᛵ == i9) {
                                                                                r3 = (ᛱᛸᲈᲁ) arrayList4.get(i13);
                                                                                break;
                                                                            }
                                                                            i13++;
                                                                        }
                                                                    }
                                                                    obj = r11.ᛲᛲᛸᲈ(r19);
                                                                    if (obj == null) {
                                                                        obj = null;
                                                                    }
                                                                    if (obj == null) {
                                                                        ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                                                                        return;
                                                                    }
                                                                    r3.getClass();
                                                                    obj2 = r11.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛸᛴᲈᛳ);
                                                                    if (obj2 == null) {
                                                                        obj2 = null;
                                                                    }
                                                                    if (obj2 == null) {
                                                                        ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                                                                        return;
                                                                    } else if (r3.ᛲᛲᛸᲈ.contains(r3)) {
                                                                        this.ᛸᛳᛱᛷ.getSnapshotObserver().ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(r3, this.ᛶᛵ, new ᛸᲇᛷᛶ(r3, this));
                                                                    }
                                                                }
                                                                r39 = r39;
                                                            }
                                                        }
                                                    }
                                                    num6 = num12;
                                                    r9 = r9;
                                                    num5 = num11;
                                                    arrayList3 = arrayList5;
                                                    r39 = r39;
                                                    i10 = i33;
                                                    i8 = i37;
                                                    i9 = i28;
                                                } else {
                                                    obj7 = r9.ᛲᛲᛸᲈ(r12);
                                                    if (obj7 == null) {
                                                        obj7 = null;
                                                    }
                                                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj9, obj7)) {
                                                        r15 = ᛲᛵᲁᛷ.ᛸᛲᛵᲁ;
                                                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, r15)) {
                                                            str3 = (String) obj9;
                                                            if (r9.ᲇᛲᛲᛳ(r15)) {
                                                                ᲁᛵᛵᛶ(str3, i28, i29);
                                                            }
                                                        } else {
                                                            i11 = i29;
                                                            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᲈᛵᲇᛶ)) {
                                                                ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num11, i11);
                                                                ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num12, i11);
                                                            } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᛵᛸᛵᛴ)) {
                                                                ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, 8192, 8);
                                                                ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num12, 8);
                                                            } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᛷᲀᛴᛱ)) {
                                                                ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, 3072, 8);
                                                            } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᲇᛲᛲᛳ)) {
                                                                ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num11, 8);
                                                                ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num12, 8);
                                                            } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᛶᲈᛸ)) {
                                                                obj6 = r11.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛶᛱᛳᛸ);
                                                                if (obj6 == null) {
                                                                    obj6 = null;
                                                                }
                                                                ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num11, 8);
                                                                ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i28), 2048, num12, 8);
                                                            } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ᛲᛵᲁᛷ.ᛶᛴᛵᲁ)) {
                                                                ᛳᲈᲁᛲ(ᲈᛴᛱᲇ(i28), 2048, 4, (List) obj9);
                                                            } else {
                                                                r16 = ᛲᛵᲁᛷ.ᲇᛵᲀᛷ;
                                                                str = "";
                                                                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, r16)) {
                                                                    if (r11.ᲇᛲᛲᛳ(ᲈᛸᲇᲈ.ᲀᛵᛵᲁ)) {
                                                                        obj4 = r9.ᛲᛲᛸᲈ(r16);
                                                                        if (obj4 == null) {
                                                                            obj4 = null;
                                                                        }
                                                                        r5 = (ᲇᛶᛷᛵ) obj4;
                                                                        if (r5 == null) {
                                                                            r5 = "";
                                                                        }
                                                                        obj5 = r11.ᛲᛲᛸᲈ(r16);
                                                                        if (obj5 == null) {
                                                                            obj5 = null;
                                                                        }
                                                                        charSequence = (ᲇᛶᛷᛵ) obj5;
                                                                        if (charSequence == null) {
                                                                            charSequence = "";
                                                                        }
                                                                        charSequence2 = ᛵᛱᛲᛴ(charSequence);
                                                                        length = r5.length();
                                                                        length2 = charSequence.length();
                                                                        num9 = num12;
                                                                        if (length > length2) {
                                                                            i15 = length2;
                                                                        } else {
                                                                            i15 = length;
                                                                        }
                                                                        num5 = num11;
                                                                        i16 = 0;
                                                                        while (true) {
                                                                            i17 = i15;
                                                                            if (i16 < i15) {
                                                                                arrayList3 = arrayList5;
                                                                                break;
                                                                            }
                                                                            arrayList3 = arrayList5;
                                                                            if (r5.charAt(i16) == charSequence.charAt(i16)) {
                                                                                break;
                                                                                break;
                                                                            } else {
                                                                                i16++;
                                                                                i15 = i17;
                                                                                arrayList5 = arrayList3;
                                                                            }
                                                                        }
                                                                        i18 = 0;
                                                                        while (true) {
                                                                            if (i18 < i17 - i16) {
                                                                                i19 = i18;
                                                                                break;
                                                                            }
                                                                            i19 = i18;
                                                                            if (r5.charAt((length - 1) - i18) == charSequence.charAt((length2 - 1) - i19)) {
                                                                                break;
                                                                                break;
                                                                            }
                                                                            i18 = i19 + 1;
                                                                        }
                                                                        int i314 = (length - i19) - i16;
                                                                        int i315 = (length2 - i19) - i16;
                                                                        ᲀᛳᛱᲇ r28 = ᛲᛵᲁᛷ.ᲁᛱᲀᲈ;
                                                                        boolean z13 = r9.ᲇᛲᛲᛳ(r28);
                                                                        boolean z14 = r11.ᲇᛲᛲᛳ(r28);
                                                                        z3 = r9.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᲇᛵᲀᛷ);
                                                                        if (z3) {
                                                                            z4 = false;
                                                                        } else {
                                                                            z4 = false;
                                                                        }
                                                                        if (z3) {
                                                                            z5 = false;
                                                                        } else {
                                                                            z5 = false;
                                                                        }
                                                                        if (z4) {
                                                                            i9 = i28;
                                                                            num10 = num9;
                                                                            accessibilityEvent = ᛲᛴᲁᛷ(ᲈᛴᛱᲇ(i28), num10, num9, Integer.valueOf(length2), charSequence2);
                                                                        } else {
                                                                            i9 = i28;
                                                                            num10 = num9;
                                                                            accessibilityEvent = ᛲᛴᲁᛷ(ᲈᛴᛱᲇ(i28), num10, num9, Integer.valueOf(length2), charSequence2);
                                                                        }
                                                                        accessibilityEvent.setClassName("android.widget.EditText");
                                                                        ᲇᲈᛷᲈ(accessibilityEvent);
                                                                        if (z4) {
                                                                            num8 = num10;
                                                                            long j13 = ((ᛴᲁᲇ) r10.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᲀᲈᛳᲁ)).ᛶᛴᛵᲁ;
                                                                            accessibilityEvent.setFromIndex((int) (j13 >> 32));
                                                                            accessibilityEvent.setToIndex((int) (j13 & 4294967295L));
                                                                            ᲇᲈᛷᲈ(accessibilityEvent);
                                                                        } else {
                                                                            num8 = num10;
                                                                            long j14 = ((ᛴᲁᲇ) r10.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᲀᲈᛳᲁ)).ᛶᛴᛵᲁ;
                                                                            accessibilityEvent.setFromIndex((int) (j14 >> 32));
                                                                            accessibilityEvent.setToIndex((int) (j14 & 4294967295L));
                                                                            ᲇᲈᛷᲈ(accessibilityEvent);
                                                                        }
                                                                    } else {
                                                                        num8 = num12;
                                                                        r9 = r9;
                                                                        num5 = num11;
                                                                        arrayList3 = arrayList5;
                                                                        i9 = i28;
                                                                        ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i9), 2048, Integer.valueOf(i23), 8);
                                                                    }
                                                                    r39 = r39;
                                                                    i10 = i33;
                                                                    i8 = i37;
                                                                    num6 = num8;
                                                                } else {
                                                                    num7 = num12;
                                                                    r9 = r9;
                                                                    num5 = num11;
                                                                    arrayList3 = arrayList5;
                                                                    i8 = i37;
                                                                    i9 = i28;
                                                                    r2 = ᛲᛵᲁᛷ.ᲀᲈᛳᲁ;
                                                                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, r2)) {
                                                                        obj3 = r11.ᛲᛲᛸᲈ(r16);
                                                                        if (obj3 == null) {
                                                                            obj3 = null;
                                                                        }
                                                                        r4 = (ᲇᛶᛷᛵ) obj3;
                                                                        if (r4 != null) {
                                                                            str = str2;
                                                                        }
                                                                        long j15 = ((ᛴᲁᲇ) r10.ᲇᛲᛲᛳ(r2)).ᛶᛴᛵᲁ;
                                                                        num6 = num7;
                                                                        ᲇᲈᛷᲈ(ᛲᛴᲁᛷ(ᲈᛴᛱᲇ(i9), Integer.valueOf((int) (j15 >> 32)), Integer.valueOf((int) (j15 & 4294967295L)), Integer.valueOf(str.length()), ᛵᛱᛲᛴ(str)));
                                                                        i10 = i33;
                                                                        ᲇᲀᛴᛸ(i10);
                                                                    } else {
                                                                        i10 = i33;
                                                                        num6 = num7;
                                                                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, r19)) {
                                                                            i12 = 0;
                                                                        } else {
                                                                            i12 = 0;
                                                                        }
                                                                        ᛸᛴᲈᛳ(r39.ᲇᛲᛲᛳ);
                                                                        size = arrayList4.size();
                                                                        i13 = i12;
                                                                        while (true) {
                                                                            if (i13 < size) {
                                                                                r3 = null;
                                                                                break;
                                                                            } else {
                                                                                if (((ᛱᛸᲈᲁ) arrayList4.get(i13)).ᛴᛱᛲᛵ == i9) {
                                                                                    r3 = (ᛱᛸᲈᲁ) arrayList4.get(i13);
                                                                                    break;
                                                                                }
                                                                                i13++;
                                                                            }
                                                                        }
                                                                        obj = r11.ᛲᛲᛸᲈ(r19);
                                                                        if (obj == null) {
                                                                            obj = null;
                                                                        }
                                                                        if (obj == null) {
                                                                            ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                                                                            return;
                                                                        }
                                                                        r3.getClass();
                                                                        obj2 = r11.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛸᛴᲈᛳ);
                                                                        if (obj2 == null) {
                                                                            obj2 = null;
                                                                        }
                                                                        if (obj2 == null) {
                                                                            ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                                                                            return;
                                                                        } else if (r3.ᛲᛲᛸᲈ.contains(r3)) {
                                                                            this.ᛸᛳᛱᛷ.getSnapshotObserver().ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(r3, this.ᛶᛵ, new ᛸᲇᛷᛶ(r3, this));
                                                                        }
                                                                    }
                                                                    r39 = r39;
                                                                }
                                                            }
                                                        }
                                                        num6 = num12;
                                                        r9 = r9;
                                                        num5 = num11;
                                                        arrayList3 = arrayList5;
                                                        r39 = r39;
                                                        i10 = i33;
                                                        i8 = i37;
                                                        i9 = i28;
                                                    } else {
                                                        num6 = num12;
                                                        r9 = r9;
                                                        num5 = num11;
                                                        arrayList3 = arrayList5;
                                                        r39 = r39;
                                                        i10 = i33;
                                                        i8 = i37;
                                                        i9 = i28;
                                                    }
                                                }
                                            } else {
                                                r43 = r8;
                                                num5 = num11;
                                                arrayList3 = arrayList5;
                                                i7 = i35;
                                                j = j4;
                                                i8 = length4;
                                                num6 = num12;
                                                i9 = i28;
                                                r9 = r9;
                                                r39 = r39;
                                                i10 = i33;
                                            }
                                            i35 = i7 + 1;
                                            r39 = r39;
                                            i33 = i10;
                                            i29 = 8;
                                            i28 = i9;
                                            length4 = i8;
                                            num12 = num6;
                                            num11 = num5;
                                            arrayList5 = arrayList3;
                                            r9 = r9;
                                            j4 = j >> 8;
                                            r8 = r43;
                                        }
                                        num4 = num12;
                                        r42 = r8;
                                        r14 = r9;
                                        num3 = num11;
                                        arrayList2 = arrayList5;
                                        i5 = i33;
                                        i6 = length4;
                                        i4 = i28;
                                        r1 = r39;
                                        if (i34 != i29) {
                                            break;
                                        }
                                    } else {
                                        num4 = num12;
                                        r42 = r8;
                                        r14 = r9;
                                        num3 = num11;
                                        arrayList2 = arrayList5;
                                        i5 = i33;
                                        i6 = length4;
                                        i4 = i28;
                                        r1 = r39;
                                    }
                                    if (i32 == i6) {
                                        break;
                                    }
                                    i31 = i32 + 1;
                                    r39 = r1;
                                    i30 = i5;
                                    i28 = i4;
                                    length4 = i6;
                                    num12 = num4;
                                    r9 = r14;
                                    r8 = r42;
                                    num11 = num3;
                                    arrayList5 = arrayList2;
                                    i29 = 8;
                                }
                            } else {
                                r42 = r8;
                                num3 = num11;
                                arrayList2 = arrayList5;
                                i3 = i26;
                                r1 = r18;
                                num4 = num12;
                                i4 = i28;
                                z = false;
                            }
                            if (!z) {
                                Iterator it = r42.iterator();
                                do {
                                    if (!it.hasNext()) {
                                        z6 = false;
                                        break;
                                    }
                                } while (r1.ᛷᲈᛸᲀ().ᛴᛱᛲᛵ.ᲇᛲᛲᛳ((ᲀᛳᛱᲇ) ((Map.Entry) it.next()).getKey()));
                                z = z6;
                            }
                            if (z) {
                                i2 = 8;
                                ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i4), 2048, num4, 8);
                            } else {
                                i2 = 8;
                            }
                        } else {
                            i = i27;
                            num3 = num11;
                            arrayList2 = arrayList5;
                            iArr2 = iArr3;
                            jArr2 = jArr3;
                            i2 = i25;
                            i3 = i26;
                            num4 = num12;
                        }
                    } else {
                        i = i27;
                        num3 = num11;
                        arrayList2 = arrayList5;
                        iArr2 = iArr3;
                        jArr2 = jArr3;
                        i2 = i25;
                        i3 = i26;
                        num4 = num12;
                    }
                    j3 >>= i2;
                    i27 = i + 1;
                    r6 = r59;
                    i25 = i2;
                    num12 = num4;
                    iArr3 = iArr2;
                    jArr3 = jArr2;
                    i26 = i3;
                    num11 = num3;
                    arrayList5 = arrayList2;
                }
                num2 = num11;
                arrayList = arrayList5;
                iArr = iArr3;
                jArr = jArr3;
                int i43 = i25;
                int i44 = i26;
                num = num12;
                if (i44 != i43) {
                    return;
                }
            } else {
                num = num12;
                num2 = num11;
                arrayList = arrayList5;
                iArr = iArr3;
                jArr = jArr3;
            }
            if (i22 == i24) {
                return;
            }
            i22++;
            r6 = r59;
            num12 = num;
            i20 = i23;
            iArr3 = iArr;
            jArr3 = jArr;
            num11 = num2;
            arrayList5 = arrayList;
            i21 = 0;
            length3 = i24;
        }
    }

    public final AccessibilityEvent ᛲᛴᲁᛷ(int i, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEvent = ᲁᛱᲇᛳ(i, 8192);
        if (num != null) {
            accessibilityEvent.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEvent.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEvent.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
        return accessibilityEvent;
    }

    public final boolean ᛳᲈᲁᛲ(int i, int i2, Integer num, List list) {
        if (i == Integer.MIN_VALUE || !ᛵᲇᛴᲇ()) {
            return false;
        }
        AccessibilityEvent accessibilityEvent = ᲁᛱᲇᛳ(i, i2);
        if (num != null) {
            accessibilityEvent.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEvent.setContentDescription(ᛶᛱᛸᛷ.ᛶᛴᛵᲁ(list, ",", null, 62));
        }
        return ᲇᲈᛷᲈ(accessibilityEvent);
    }

    public final int ᛵᛷᛶ(ᛵᛲᛸ r3) {
        ᛵᲁᛲᲇ r4 = r3.ᛸᛲᛵᲁ;
        if (!r4.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᛶᛴᛵᲁ)) {
            ᲀᛳᛱᲇ r0 = ᛲᛵᲁᛷ.ᲀᲈᛳᲁ;
            if (r4.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(r0)) {
                return (int) (((ᛴᲁᲇ) r4.ᲇᛲᛲᛳ(r0)).ᛶᛴᛵᲁ >> 32);
            }
        }
        return this.ᛸᛴᲈᛳ;
    }

    public final Rect ᛵᛸᛵᛴ(float f, float f2, float f3, float f4) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
        ᲈᛲᛵᛷ r7 = this.ᛸᛳᛱᛷ;
        long j = r7.ᛸᛳᛶᲁ(jFloatToRawIntBits);
        long j2 = r7.ᛸᛳᛶᲁ((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L));
        int i = (int) (j >> 32);
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j & 4294967295L);
        int i4 = (int) (j2 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.floor(Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))));
    }

    public final boolean ᛵᲇᛴᲇ() {
        AccessibilityManager accessibilityManager = this.ᲁᲈᛳᛸ;
        if (!accessibilityManager.isEnabled()) {
            return false;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = this.ᲁᛱᲇᛳ;
        if (enabledAccessibilityServiceList == null) {
            enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1);
            this.ᲁᛱᲇᛳ = enabledAccessibilityServiceList;
        }
        return !enabledAccessibilityServiceList.isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0088 A[LOOP:1: B:15:0x004c->B:28:0x0088, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x008b A[EDGE_INSN: B:44:0x008b->B:29:0x008b BREAK  A[LOOP:1: B:15:0x004c->B:28:0x0088], SYNTHETIC] */
    public final void ᛶᛱᛳᛸ(ᛵᛲᛸ r20, ᛵᛶᲁᛱ r21) {
        int[] iArr = ᲈᲀᛶᛸ.ᛶᛴᛵᲁ;
        ᲇᲈᲈᲇ r3 = new ᲇᲈᲈᲇ();
        List list = r20.ᛸᛳᛱᛷ((4 & 1) != 0 ? !r20.ᲈᛵᲇᛶ : false, (4 & 2) == 0);
        ᲀᛷᲈᲁ r6 = r20.ᲇᛲᛲᛳ;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ᛵᛲᛸ r10 = (ᛵᛲᛸ) list.get(i);
            ᛲᲁᛸᛳ r11 = ᛸᛳᛶᲁ();
            int i2 = r10.ᛴᛱᛲᛵ;
            if (r11.ᛶᛴᛵᲁ(i2)) {
                if (!r21.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ(i2)) {
                    ᛸᛴᲈᛳ(r6);
                    return;
                }
                r3.ᛶᛴᛵᲁ(i2);
            }
        }
        ᲇᲈᲈᲇ r2 = r21.ᲈᛵᲇᛶ;
        int[] iArr2 = r2.ᲈᛵᲇᛶ;
        long[] jArr = r2.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128 && !r3.ᲈᛵᲇᛶ(iArr2[(i3 << 3) + i5])) {
                            ᛸᛴᲈᛳ(r6);
                            return;
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 != length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        List list2 = r20.ᛸᛳᛱᛷ((4 & 1) != 0 ? !r20.ᲈᛵᲇᛶ : false, (4 & 2) == 0);
        int size2 = list2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            ᛵᛲᛸ r4 = (ᛵᛲᛸ) list2.get(i6);
            ᛵᛶᲁᛱ r5 = (ᛵᛶᲁᛱ) this.ᲁᛱᲀᲈ.ᲈᛵᲇᛶ(r4.ᛴᛱᛲᛵ);
            if (r5 != null && ᛸᛳᛶᲁ().ᛶᛴᛵᲁ(r4.ᛴᛱᛲᛵ)) {
                ᛶᛱᛳᛸ(r4, r5);
            }
        }
    }

    public final void ᛶᛲᲁᲀ() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (ᛵᲇᛴᲇ()) {
                ᛶᛱᛳᛸ(this.ᛸᛳᛱᛷ.getSemanticsOwner().ᛶᛴᛵᲁ(), this.ᛷᲀᛴᛱ);
            }
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                ᛱᛸᛷᛸ(ᛸᛳᛶᲁ());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    ᛶᛲᲈᲈ();
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01ec A[EDGE_INSN: B:102:0x01ec->B:84:0x01ec BREAK  A[LOOP:6: B:67:0x0189->B:83:0x01e9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:20:0x006f  */
    /* JADX WARN: Code duplicated, block: B:22:0x007b  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x01e9 A[LOOP:6: B:67:0x0189->B:83:0x01e9, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void ᛶᛲᲈᲈ() {
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        long[] jArr2;
        long j4;
        int i;
        int iNumberOfTrailingZeros;
        char c2;
        ᛵᛶᲁᛱ r8;
        ᲇᲈᲈᲇ r1 = new ᲇᲈᲈᲇ();
        ᲇᲈᲈᲇ r2 = this.ᲇᲀᛴᛸ;
        int[] iArr = r2.ᲈᛵᲇᛶ;
        long[] jArr3 = r2.ᛶᛴᛵᲁ;
        int length = jArr3.length - 2;
        ᛱᛲᛱᲀ r6 = this.ᲁᛱᲀᲈ;
        int i2 = 8;
        if (length >= 0) {
            int i3 = 0;
            j = 128;
            j2 = 255;
            while (true) {
                long j5 = jArr3[i3];
                char c3 = 7;
                j3 = -9187201950435737472L;
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((j5 & 255) < 128) {
                            int i6 = iArr[(i3 << 3) + i5];
                            c2 = c3;
                            ᛶᲈᛲᲇ r9 = (ᛶᲈᛲᲇ) ᛸᛳᛶᲁ().ᲈᛵᲇᛶ(i6);
                            Object obj = null;
                            ᛵᛲᛸ r10 = r9 != null ? r9.ᛶᛴᛵᲁ : null;
                            if (r10 != null) {
                                if (!r10.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᛸᛲᛵᲁ)) {
                                    r1.ᛶᛴᛵᲁ(i6);
                                    r8 = (ᛵᛶᲁᛱ) r6.ᲈᛵᲇᛶ(i6);
                                    if (r8 != null) {
                                        Object obj2 = r8.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛸᛲᛵᲁ);
                                        obj = (String) (obj2 != null ? obj2 : null);
                                    }
                                    ᲁᛵᛵᛶ(obj, i6, 32);
                                }
                            } else {
                                r1.ᛶᛴᛵᲁ(i6);
                                r8 = (ᛵᛶᲁᛱ) r6.ᲈᛵᲇᛶ(i6);
                                if (r8 != null) {
                                    Object obj3 = r8.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛸᛲᛵᲁ);
                                    obj = (String) (obj3 != null ? obj3 : null);
                                }
                                ᲁᛵᛵᛶ(obj, i6, 32);
                            }
                        } else {
                            c2 = c3;
                        }
                        j5 >>= 8;
                        i5++;
                        c3 = c2;
                    }
                    c = c3;
                    if (i4 != 8) {
                        break;
                    }
                } else {
                    c = 7;
                }
                if (i3 == length) {
                    break;
                } else {
                    i3++;
                }
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
        }
        int[] iArr2 = r1.ᲈᛵᲇᛶ;
        long[] jArr4 = r1.ᛶᛴᛵᲁ;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i7 = 0;
            while (true) {
                long j6 = jArr4[i7];
                if ((((~j6) << c) & j6 & j3) != j3) {
                    int i8 = 8 - ((~(i7 - length2)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j6 & j2) < j) {
                            int i10 = iArr2[(i7 << 3) + i9];
                            int iHashCode = Integer.hashCode(i10) * (-862048943);
                            int i11 = iHashCode ^ (iHashCode << 16);
                            int i12 = i11 & 127;
                            int i13 = r2.ᲇᛲᛲᛳ;
                            int i14 = (i11 >>> 7) & i13;
                            i = i2;
                            int i15 = 0;
                            while (true) {
                                long[] jArr5 = r2.ᛶᛴᛵᲁ;
                                int i16 = i14 >> 3;
                                jArr2 = jArr4;
                                int i17 = (i14 & 7) << 3;
                                j4 = j6;
                                long j7 = (jArr5[i16] >>> i17) | ((jArr5[i16 + 1] << (64 - i17)) & ((-i17) >> 63));
                                int i18 = i13;
                                long j8 = (((long) i12) * 72340172838076673L) ^ j7;
                                for (long j9 = (j8 - 72340172838076673L) & (~j8) & j3; j9 != 0; j9 &= j9 - 1) {
                                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j9) >> 3) + i14) & i18;
                                    if (r2.ᲈᛵᲇᛶ[iNumberOfTrailingZeros] == i10) {
                                        break;
                                    }
                                }
                                if ((j7 & ((~j7) << 6) & j3) != 0) {
                                    iNumberOfTrailingZeros = -1;
                                    break;
                                }
                                i15 += 8;
                                i14 = (i14 + i15) & i18;
                                i13 = i18;
                                jArr4 = jArr2;
                                j6 = j4;
                            }
                            if (iNumberOfTrailingZeros >= 0) {
                                r2.ᛴᛱᛲᛵ(iNumberOfTrailingZeros);
                            }
                        } else {
                            jArr2 = jArr4;
                            j4 = j6;
                            i = i2;
                        }
                        j6 = j4 >> i;
                        i9++;
                        i2 = i;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    if (i8 != i2) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                }
                if (i7 == length2) {
                    break;
                }
                i7++;
                jArr4 = jArr;
                i2 = 8;
            }
        }
        r6.ᲇᛲᛲᛳ();
        ᛲᲁᛸᛳ r3 = ᛸᛳᛶᲁ();
        int[] iArr3 = r3.ᲈᛵᲇᛶ;
        Object[] objArr = r3.ᲇᛲᛲᛳ;
        long[] jArr6 = r3.ᛶᛴᛵᲁ;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i19 = 0;
            while (true) {
                long j10 = jArr6[i19];
                if ((((~j10) << c) & j10 & j3) == j3) {
                    if (i19 != length3) {
                        break;
                        break;
                    }
                    i19++;
                } else {
                    int i20 = 8 - ((~(i19 - length3)) >>> 31);
                    for (int i21 = 0; i21 < i20; i21++) {
                        if ((j10 & j2) < j) {
                            int i22 = (i19 << 3) + i21;
                            int i23 = iArr3[i22];
                            ᛵᛲᛸ r11 = ((ᛶᲈᛲᲇ) objArr[i22]).ᛶᛴᛵᲁ;
                            ᛵᲁᛲᲇ r13 = r11.ᛸᛲᛵᲁ;
                            ᲀᛳᛱᲇ r15 = ᛲᛵᲁᛷ.ᛸᛲᛵᲁ;
                            if (r13.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(r15) && r2.ᛶᛴᛵᲁ(i23)) {
                                ᲁᛵᛵᛶ((String) r11.ᛸᛲᛵᲁ.ᲇᛲᛲᛳ(r15), i23, 16);
                            }
                            r6.ᛲᛲᛸᲈ(i23, new ᛵᛶᲁᛱ(r11, ᛸᛳᛶᲁ()));
                        }
                        j10 >>= 8;
                    }
                    if (i20 != 8) {
                        break;
                    } else if (i19 != length3) {
                        break;
                    } else {
                        i19++;
                    }
                }
            }
        }
        this.ᛷᲀᛴᛱ = new ᛵᛶᲁᛱ(this.ᛸᛳᛱᛷ.getSemanticsOwner().ᛶᛴᛵᲁ(), ᛸᛳᛶᲁ());
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008c A[Catch: all -> 0x014a, TRY_ENTER, TryCatch #1 {all -> 0x014a, blocks: (B:13:0x0030, B:22:0x005a, B:26:0x006f, B:28:0x0077, B:31:0x0084, B:35:0x008c, B:37:0x009b, B:39:0x00a9, B:41:0x00b1, B:44:0x00ba, B:45:0x00bf, B:46:0x00c0, B:47:0x00c5, B:43:0x00b7, B:49:0x00ca, B:51:0x00d2, B:18:0x0044, B:21:0x004b), top: B:76:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x009b A[Catch: all -> 0x014a, TryCatch #1 {all -> 0x014a, blocks: (B:13:0x0030, B:22:0x005a, B:26:0x006f, B:28:0x0077, B:31:0x0084, B:35:0x008c, B:37:0x009b, B:39:0x00a9, B:41:0x00b1, B:44:0x00ba, B:45:0x00bf, B:46:0x00c0, B:47:0x00c5, B:43:0x00b7, B:49:0x00ca, B:51:0x00d2, B:18:0x0044, B:21:0x004b), top: B:76:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d2 A[Catch: all -> 0x014a, TRY_LEAVE, TryCatch #1 {all -> 0x014a, blocks: (B:13:0x0030, B:22:0x005a, B:26:0x006f, B:28:0x0077, B:31:0x0084, B:35:0x008c, B:37:0x009b, B:39:0x00a9, B:41:0x00b1, B:44:0x00ba, B:45:0x00bf, B:46:0x00c0, B:47:0x00c5, B:43:0x00b7, B:49:0x00ca, B:51:0x00d2, B:18:0x0044, B:21:0x004b), top: B:76:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:57:0x010b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:59:0x0116 A[EDGE_INSN: B:59:0x0116->B:61:0x011d BREAK  A[LOOP:0: B:33:0x0088->B:43:0x00b7]] */
    /* JADX WARN: Code duplicated, block: B:77:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x00b7 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0135 -> B:65:0x0138). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:80:0x00b7
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object ᛷᲈᛸᲀ(yyds.ᲀᛶᛲᲀ r20) {
        /*
            Method dump skipped, instruction units count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᛵᲇᛷᲁ.ᛷᲈᛸᲀ(yyds.ᲀᛶᛲᲀ):java.lang.Object");
    }

    public final ᛲᲁᛸᛳ ᛸᛳᛶᲁ() {
        if (this.ᛳᲈᲁᛲ) {
            this.ᛳᲈᲁᛲ = false;
            ᲈᛲᛵᛷ r0 = this.ᛸᛳᛱᛷ;
            this.ᲁᛵᛵᛶ = ᲁᛱᛶᛷ.ᛶᛲᲁᲀ(r0.getSemanticsOwner(), ᲀᛷᛱᲁ.ᛸᛳᛱᛷ);
            if (ᛵᲇᛴᲇ()) {
                ᛱᛲᛱᲀ r1 = this.ᲁᛵᛵᛶ;
                Resources resources = r0.getContext().getResources();
                ᛸᲁᲁᲁ r2 = this.ᛱᛸᛷᛸ;
                r2.ᛶᛴᛵᲁ();
                ᛸᲁᲁᲁ r3 = this.ᲇᛵᲀᛷ;
                r3.ᛶᛴᛵᲁ();
                ᛶᲈᛲᲇ r4 = (ᛶᲈᛲᲇ) r1.ᲈᛵᲇᛶ(-1);
                ᛵᛲᛸ r5 = r4 != null ? r4.ᛶᛴᛵᲁ : null;
                ArrayList arrayList = ᲈᛳᛶᛴ.ᲈᛵᲇᛶ(r5, new ᲁᛷᛸᲇ(r1, (byte) 4), new ᲁᛷᛸᲇ(resources, (byte) 5), Collections.singletonList(r5));
                int i = ᛸᲁᛴᛵ.ᛵᛷᛶ(arrayList);
                int i2 = 1;
                if (1 <= i) {
                    while (true) {
                        int i3 = ((ᛵᛲᛸ) arrayList.get(i2 - 1)).ᛴᛱᛲᛵ;
                        int i4 = ((ᛵᛲᛸ) arrayList.get(i2)).ᛴᛱᛲᛵ;
                        r2.ᛴᛱᛲᛵ(i3, i4);
                        r3.ᛴᛱᛲᛵ(i4, i3);
                        if (i2 == i) {
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
        return this.ᲁᛵᛵᛶ;
    }

    public final void ᛸᛴᲈᛳ(ᲀᛷᲈᲁ r2) {
        if (this.ᛶᛱᛳᛸ.add(r2)) {
            this.ᲇᲈᛷᲈ.ᛸᛳᛶᲁ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r0v36 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v36 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v37 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v37 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v38 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v38 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v39 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v39 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v4 ??, new type: yyds.ᲈᛲᛵᛷ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v4 ??, new type: yyds.ᲈᛲᛵᛷ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v18 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v19 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v20 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v20 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v38 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v38 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v15 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v15 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v16 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v17 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v21 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v22 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v22 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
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
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v15 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public final void ᲀᛵᛵᲁ(int r22, yyds.ᛴᛲᲈᲇ r23, java.lang.String r24, android.os.Bundle r25) {
        /*
            Method dump skipped, instruction units count: 1092
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᛵᲇᛷᲁ.ᲀᛵᛵᲁ(int, yyds.ᛴᛲᲈᲇ, java.lang.String, android.os.Bundle):void");
    }

    public final boolean ᲀᲈᛳᲁ(ᛵᛲᛸ r11, int i, int i2, boolean z) {
        String str;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        ᛵᲁᛲᲇ r0 = r11.ᛸᛲᛵᲁ;
        int i3 = r11.ᛴᛱᛲᛵ;
        ᲀᛳᛱᲇ r2 = ᲈᛸᲇᲈ.ᛸᛳᛱᛷ;
        if (r0.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(r2) && ᛳᛲᛵᲁ.ᲇᛸᛵᛶ(r11)) {
            ᛱᲀᛶᲁ r10 = (ᛱᲀᛶᲁ) ((ᛵᲈᛲᛴ) r11.ᛸᛲᛵᲁ.ᲇᛲᛲᛳ(r2)).ᲈᛵᲇᛶ;
            if (r10 != null) {
                return ((Boolean) r10.ᲇᛸᛵᛶ(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
            }
        } else if ((i != i2 || i2 != this.ᛸᛴᲈᛳ) && (str = ᲁᛵᲀᛵ(r11)) != null) {
            if (i < 0 || i != i2 || i2 > str.length()) {
                i = -1;
            }
            this.ᛸᛴᲈᛳ = i;
            boolean z2 = str.length() > 0;
            int i4 = ᲈᛴᛱᲇ(i3);
            if (z2) {
                numValueOf = Integer.valueOf(this.ᛸᛴᲈᛳ);
                numValueOf2 = Integer.valueOf(this.ᛸᛴᲈᛳ);
                numValueOf3 = Integer.valueOf(str.length());
            } else {
                numValueOf = null;
                numValueOf2 = null;
                numValueOf3 = null;
            }
            ᲇᲈᛷᲈ(ᛲᛴᲁᛷ(i4, numValueOf, numValueOf2, numValueOf3, str));
            ᲇᲀᛴᛸ(i3);
            return true;
        }
        return false;
    }

    public final AccessibilityEvent ᲁᛱᲇᛳ(int i, int i2) {
        ᛶᲈᛲᲇ r2;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        ᲈᛲᛵᛷ r0 = this.ᛸᛳᛱᛷ;
        accessibilityEventObtain.setPackageName(r0.getContext().getPackageName());
        accessibilityEventObtain.setSource(r0, i);
        if (ᛵᲇᛴᲇ() && (r2 = (ᛶᲈᛲᲇ) ᛸᛳᛶᲁ().ᲈᛵᲇᛶ(i)) != null) {
            ᛵᛲᛸ r3 = r2.ᛶᛴᛵᲁ;
            accessibilityEventObtain.setPassword(r3.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᲁᛱᲀᲈ));
            Object obj = r3.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᲁᛱᲇᛳ);
            if (obj == null) {
                obj = null;
            }
            boolean z = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, Boolean.TRUE);
            if (Build.VERSION.SDK_INT >= 34) {
                ᲈᛷᛵᛱ.ᛸᛳᛱᛷ(accessibilityEventObtain, z);
            }
        }
        return accessibilityEventObtain;
    }

    public final void ᲁᛵᛵᛶ(String str, int i, int i2) {
        AccessibilityEvent accessibilityEvent = ᲁᛱᲇᛳ(ᲈᛴᛱᲇ(i), 32);
        accessibilityEvent.setContentChangeTypes(i2);
        if (str != null) {
            accessibilityEvent.getText().add(str);
        }
        ᲇᲈᛷᲈ(accessibilityEvent);
    }

    public final void ᲁᲈᛳᛸ(long j, boolean z) {
        ᲀᛳᛱᲇ r2;
        int i;
        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return;
        }
        ᛲᲁᛸᛳ r3 = ᛸᛳᛶᲁ();
        if (ᛳᛵᛸᛲ.ᛶᛴᛵᲁ(j, 9205357640488583168L) || (((9223372034707292159L & j) + 36028792732385279L) & (-9223372034707292160L)) != 0) {
            return;
        }
        if (z) {
            r2 = ᛲᛵᲁᛷ.ᛸᛴᲈᛳ;
        } else {
            if (z) {
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return;
            }
            r2 = ᛲᛵᲁᛷ.ᛵᲇᛴᲇ;
        }
        Object[] objArr = r3.ᲇᛲᛲᛳ;
        long[] jArr = r3.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8;
                int i4 = 8 - ((~(i2 - length)) >>> 31);
                int i5 = 0;
                while (i5 < i4) {
                    if ((255 & j2) < 128) {
                        ᛶᲈᛲᲇ r14 = (ᛶᲈᛲᲇ) objArr[(i2 << 3) + i5];
                        ᛱᲈᲇᲁ r15 = r14.ᲈᛵᲇᛶ;
                        float f = r15.ᛶᛴᛵᲁ;
                        float f2 = r15.ᲈᛵᲇᛶ;
                        i = i3;
                        float f3 = r15.ᲇᛲᛲᛳ;
                        float f4 = r15.ᛸᛲᛵᲁ;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
                        if (!((fIntBitsToFloat >= f) & (fIntBitsToFloat < f3) & (fIntBitsToFloat2 >= f2)) || !(fIntBitsToFloat2 < f4)) {
                            continue;
                        } else {
                            Object obj = r14.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(r2);
                            if (obj == null) {
                                obj = null;
                            }
                            if (obj != null) {
                                ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                                return;
                            }
                        }
                    } else {
                        i = i3;
                    }
                    j2 >>= i;
                    i5++;
                    i3 = i;
                }
                if (i4 != i3) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    public final void ᲇᛵᲀᛷ(ᲀᛷᲈᲁ r6, ᲇᲈᲈᲇ r7) {
        ᛵᲁᛲᲇ r0;
        if (!r6.ᲇᛵᲀᛷ() || this.ᛸᛳᛱᛷ.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(r6)) {
            return;
        }
        ᲀᛷᲈᲁ r2 = null;
        if (!r6.ᛶᲈᛸ.ᲇᛲᛲᛳ(8)) {
            r6 = r6.ᛸᛳᛶᲁ();
            while (true) {
                if (r6 == null) {
                    r6 = null;
                    break;
                } else if (r6.ᛶᲈᛸ.ᲇᛲᛲᛳ(8)) {
                    break;
                } else {
                    r6 = r6.ᛸᛳᛶᲁ();
                }
            }
        }
        if (r6 == null || (r0 = r6.ᛵᲇᛴᲇ()) == null) {
            return;
        }
        if (!r0.ᲁᲈᲁᛶ) {
            for (ᲀᛷᲈᲁ r1 = r6.ᛸᛳᛶᲁ(); r1 != null; r1 = r1.ᛸᛳᛶᲁ()) {
                ᛵᲁᛲᲇ r4 = r1.ᛵᲇᛴᲇ();
                if (r4 != null && r4.ᲁᲈᲁᛶ) {
                    r2 = r1;
                    break;
                }
            }
            if (r2 != null) {
                r6 = r2;
            }
        }
        int i = r6.ᛲᛲᛸᲈ;
        if (r7.ᛶᛴᛵᲁ(i)) {
            ᛲᲀᛳᛶ(this, ᲈᛴᛱᲇ(i), 2048, 1, 8);
        }
    }

    public final void ᲇᲀᛴᛸ(int i) {
        ᲁᛵᛷᛱ r0 = this.ᛲᲀᛳᛶ;
        if (r0 != null) {
            ᛵᛲᛸ r1 = r0.ᛶᛴᛵᲁ;
            if (i != r1.ᛴᛱᛲᛵ) {
                return;
            }
            if (SystemClock.uptimeMillis() - r0.ᛴᛱᛲᛵ <= 1000) {
                AccessibilityEvent accessibilityEvent = ᲁᛱᲇᛳ(ᲈᛴᛱᲇ(r1.ᛴᛱᛲᛵ), 131072);
                accessibilityEvent.setFromIndex(r0.ᛸᛲᛵᲁ);
                accessibilityEvent.setToIndex(r0.ᲇᛸᛵᛶ);
                accessibilityEvent.setAction(r0.ᲈᛵᲇᛶ);
                accessibilityEvent.setMovementGranularity(r0.ᲇᛲᛲᛳ);
                accessibilityEvent.getText().add(ᲁᛵᲀᛵ(r1));
                ᲇᲈᛷᲈ(accessibilityEvent);
            }
        }
        this.ᛲᲀᛳᛶ = null;
    }

    public final int ᲇᲈᛱᛵ(ᛵᛲᛸ r3) {
        ᛵᲁᛲᲇ r4 = r3.ᛸᛲᛵᲁ;
        if (!r4.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᛶᛴᛵᲁ)) {
            ᲀᛳᛱᲇ r0 = ᛲᛵᲁᛷ.ᲀᲈᛳᲁ;
            if (r4.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(r0)) {
                return (int) (((ᛴᲁᲇ) r4.ᲇᛲᛲᛳ(r0)).ᛶᛴᛵᲁ & 4294967295L);
            }
        }
        return this.ᛸᛴᲈᛳ;
    }

    public final boolean ᲇᲈᛷᲈ(AccessibilityEvent accessibilityEvent) {
        if (!ᛵᲇᛴᲇ()) {
            return false;
        }
        if (accessibilityEvent.getEventType() != 2048) {
            accessibilityEvent.getEventType();
        }
        return ((Boolean) this.ᛷᲈᛸᲀ.ᲁᲈᲁᛶ(accessibilityEvent)).booleanValue();
    }

    public final int ᲈᛴᛱᲇ(int i) {
        if (i == this.ᛸᛳᛱᛷ.getSemanticsOwner().ᛶᛴᛵᲁ().ᛴᛱᛲᛵ) {
            return -1;
        }
        return i;
    }

    @Override // yyds.ᛳᛷᲀᛵ
    public final ᛷᛲᛴᛵ ᲈᛵᲇᛶ(View view) {
        return this.ᛲᛴᲁᛷ;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0074 A[LOOP:0: B:4:0x0016->B:35:0x0074, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x0077 A[EDGE_INSN: B:46:0x0077->B:36:0x0077 BREAK  A[LOOP:0: B:4:0x0016->B:35:0x0074], SYNTHETIC] */
    public final ᲀᛸᛱᲇ ᲈᛶᛱᛳ(ᛵᛲᛸ r10, Rect rect, ᛸᛴᲇᲈ r12) {
        ᛲᲁᲇᛸ r0 = new ᛲᲁᲇᛸ(r12);
        ᲀᛷᲈᲁ r11 = r10.ᲇᛲᛲᛳ;
        ᲁᛱᛵᲁ r13 = (ᲁᛱᛵᲁ) r11.ᛶᲈᛸ.ᛷᲈᛸᲀ;
        ᛳᲈᲀᛳ r2 = null;
        if ((r13.ᛸᛳᛱᛷ & 8) != 0) {
            loop0: while (r13 != null) {
                if ((r13.ᲁᲈᲁᛶ & 8) == 0) {
                    if ((r13.ᛸᛳᛱᛷ & 8) != 0) {
                        break;
                        break;
                    }
                    r13 = r13.ᛷᲈᛸᲀ;
                } else {
                    ᲁᛱᛵᲁ r1 = r13;
                    ᛵᲈᛴᛳ r5 = null;
                    while (r1 != null) {
                        if (r1 instanceof ᲇᛲᛳᛷ) {
                            ((ᲇᛲᛳᛷ) r1).ᛶᲈᛸ(r0);
                            if (r0.ᛴᛱᛲᛵ) {
                                r2 = r1;
                                break loop0;
                            }
                        } else if ((r1.ᲁᲈᲁᛶ & 8) != 0 && (r1 instanceof ᛵᛶᛴ)) {
                            int i = 0;
                            for (ᲁᛱᛵᲁ r6 = ((ᛵᛶᛴ) r1).ᛵᲇᛴᲇ; r6 != null; r6 = r6.ᛷᲈᛸᲀ) {
                                if ((r6.ᲁᲈᲁᛶ & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        r1 = r6;
                                    } else {
                                        if (r5 == null) {
                                            r5 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                        }
                                        if (r1 != null) {
                                            r5.ᲈᛵᲇᛶ(r1);
                                            r1 = null;
                                        }
                                        r5.ᲈᛵᲇᛶ(r6);
                                    }
                                }
                            }
                            if (i != 1) {
                            }
                        }
                        r1 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r5);
                    }
                    if ((r13.ᛸᛳᛱᛷ & 8) != 0) {
                        break;
                    }
                    r13 = r13.ᛷᲈᛸᲀ;
                }
            }
        }
        ᛳᲈᲀᛳ r3 = (ᲇᛲᛳᛷ) r2;
        if (r3 == null || !((ᲁᛱᛵᲁ) r3).ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
            return ᛳᛱᛶᛸ.ᛲᛲᛸᲈ((ᛴᛶᛴᲀ) r11.ᛶᲈᛸ.ᛸᛳᛱᛷ, false);
        }
        ᛴᛶᛴᲀ r14 = ᛴᛵᲈᛷ.ᲁᛱᲇᛳ(r3);
        ᲀᛸᛱᲇ r15 = ᛳᛱᛶᛸ.ᛶᛲᲁᲀ(r14).ᲇᲈᛷᲈ(r14, false);
        Rect rect2 = ᛵᛸᛵᛴ(r15.ᛶᛴᛵᲁ, r15.ᲈᛵᲇᛶ, r15.ᲇᛲᛲᛳ, r15.ᛸᛲᛵᲁ);
        float f = rect2.left - rect.left;
        float f2 = rect2.top - rect.top;
        return new ᲀᛸᛱᲇ(f, f2, rect2.width() + f, rect2.height() + f2);
    }
}
