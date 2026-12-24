package yyds;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.text.Editable;
import android.text.Layout;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.Switch;
import android.widget.TextView;
import com.android.app.CustomRecyclerView;
import com.ss.android.ugc.awemes.WardDatabase;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class ᲈᲀᛳᛷ {
    public static final ᲁᛷᛷᛴ ᛶᛴᛵᲁ = new ᲁᛷᛷᛴ(850027511, false, new ᛴᛶᲈᛱ((byte) 3));
    public static final ᲁᛷᛷᛴ ᲈᛵᲇᛶ = new ᲁᛷᛷᛴ(911761639, false, new ᛴᛶᲈᛱ((byte) 4));
    public static final ᲁᛷᛷᛴ ᲇᛲᛲᛳ = new ᲁᛷᛷᛴ(1622818567, false, new ᛴᛶᲈᛱ((byte) 5));
    public static final ᲁᛷᛷᛴ ᛸᛲᛵᲁ = new ᲁᛷᛷᛴ(2108860378, false, new ᛴᛶᲈᛱ((byte) 6));
    public static final ᲁᛷᛷᛴ ᲇᛸᛵᛶ = new ᲁᛷᛷᛴ(135466248, false, new ᛴᛶᲈᛱ((byte) 7));
    public static final ᲁᛷᛷᛴ ᛴᛱᛲᛵ = new ᲁᛷᛷᛴ(1779875035, false, new ᛴᛶᲈᛱ((byte) 8));
    public static final ᛴᲀᲁᛸ ᛲᛲᛸᲈ = new ᛴᲀᲁᛸ(0.31006f, 0.31616f);
    public static final ᛴᲀᲁᛸ ᲁᲈᲁᛶ = new ᛴᲀᲁᛸ(0.34567f, 0.3585f);
    public static final ᛴᲀᲁᛸ ᛸᛳᛱᛷ = new ᛴᲀᲁᛸ(0.32168f, 0.33767f);
    public static final ᛴᲀᲁᛸ ᲀᛵᛵᲁ = new ᛴᲀᲁᛸ(0.31271f, 0.32902f);
    public static final float[] ᛷᲈᛸᲀ = {0.964212f, 1.0f, 0.825188f};
    public static final int[] ᲁᲈᛳᛸ = {R.attr.state_pressed};
    public static final int[] ᛶᛲᲁᲀ = {R.attr.state_selected, R.attr.state_pressed};
    public static final int[] ᲁᛱᲇᛳ = {R.attr.state_selected};

    public static final ᛸᛶᲀᛳ ᛱᛸᛷᛸ(long j) {
        float f;
        int i = ᛸᛲᛶ.ᛶᛴᛵᲁ;
        float f2 = ((int) (ᲀᛷᛳᲇ.ᛴᛱᛲᛵ(j) * 255.0f)) / 255.0f;
        float f3 = ((int) (ᲀᛷᛳᲇ.ᲇᛸᛵᛶ(j) * 255.0f)) / 255.0f;
        float f4 = ((int) (ᲀᛷᛳᲇ.ᛸᛲᛵᲁ(j) * 255.0f)) / 255.0f;
        float fMax = Math.max(f2, Math.max(f3, f4));
        float fMin = fMax - Math.min(f2, Math.min(f3, f4));
        if (fMin == 0.0f) {
            f = 0.0f;
        } else if (fMax == f2) {
            f = ((((f3 - f4) / fMin) * 60.0f) + 360.0f) % 360.0f;
        } else {
            f = fMax == f3 ? ((((f4 - f2) / fMin) * 60.0f) + 120.0f) % 360.0f : ((((f2 - f3) / fMin) * 60.0f) + 240.0f) % 360.0f;
        }
        float[] fArr = {ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(f, 0.0f, 360.0f), ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(fMax > 0.0f ? fMin / fMax : 0.0f, 0.0f, 1.0f), ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(fMax, 0.0f, 1.0f)};
        return new ᛸᛶᲀᛳ(fArr[0], ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(fArr[1] * 100.0f, 0.0f, 100.0f), ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(fArr[2] * 100.0f, 0.0f, 100.0f));
    }

    public static void ᛲᛲᛸᲈ(Dialog dialog, Context context) {
        Window window = dialog.getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, (int) (context.getResources().getDisplayMetrics().heightPixels * 0.85f));
            window.setWindowAnimations(R.style.Animation.InputMethod);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(16);
        }
    }

    public static final float ᛲᛴᲁᛷ(Layout layout, int i, Paint paint) {
        float width;
        float width2;
        ThreadLocal threadLocal = ᛶᛴᛶ.ᛶᛴᛵᲁ;
        if (layout.getEllipsisCount(i) <= 0) {
            return 0.0f;
        }
        if (layout.getParagraphDirection(i) != -1 || layout.getWidth() >= layout.getLineRight(i)) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getLineRight(i) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i) + layout.getLineStart(i)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i);
        if ((paragraphAlignment != null ? ᛴᛸᛳᲈ.ᛶᛴᛵᲁ[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i);
            width2 = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i);
            width2 = layout.getWidth() - fMeasureText;
        }
        return width - width2;
    }

    public static final long ᛲᲀᛳᛶ(String str, long j, long j2, long j3) {
        String property;
        int i = ᛵᲀᛷᲀ.ᛶᛴᛵᲁ;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j;
        }
        Long l = ᲇᛱᛴᛱ.ᛶᛵ(10, property);
        if (l == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = l.longValue();
        if (j2 <= jLongValue && jLongValue <= j3) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j2 + ".." + j3 + ", but is '" + jLongValue + '\'').toString());
    }

    public static final void ᛳᲈᲁᛲ(ᛴᛱᛳᲁ r2, ᛶᛸᲁᛳ r3) {
        String str;
        ᛱᛸᛷᛸ r4 = (ᛱᛸᛷᛸ) ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(((Spinner) r3.ᲇᲈᛱᛵ).getSelectedItemPosition(), r2);
        if (r4 == null) {
            r4 = ᛱᛸᛷᛸ.ᛸᛳᛱᛷ;
        }
        TextView textView = (TextView) r3.ᛸᛳᛱᛷ;
        ᛸᛳᛶᲁ.ᛶᛴᛵᲁ.getClass();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-707811155120128L);
        switch (r4.ordinal()) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-707832629956608L);
                break;
            case 1:
                str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-707935709171712L);
                break;
            case 2:
                str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-708000133681152L);
                break;
            case 3:
                str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-708051673288704L);
                break;
            case 4:
                str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-708094622961664L);
                break;
            case 5:
                str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-708150457536512L);
                break;
            case 6:
                str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-708189112242176L);
                break;
            default:
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return;
        }
        textView.setText(str);
    }

    public static final ᲈᲀᲈᲀ ᛴᛱᛲᛵ(Object obj) {
        ᛴᛶᲈᛱ r0;
        ᛴᛶᲈᛱ r1;
        if (obj instanceof String) {
            r0 = new ᛴᛶᲈᛱ((byte) 9);
            r1 = new ᛴᛶᲈᛱ((byte) 14);
        } else if (obj instanceof Boolean) {
            r0 = new ᛴᛶᲈᛱ((byte) 15);
            r1 = new ᛴᛶᲈᛱ((byte) 16);
        } else if (obj instanceof Integer) {
            r0 = new ᛴᛶᲈᛱ((byte) 17);
            r1 = new ᛴᛶᲈᛱ((byte) 18);
        } else if (obj instanceof Long) {
            r0 = new ᛴᛶᲈᛱ((byte) 19);
            r1 = new ᛴᛶᲈᛱ((byte) 20);
        } else if (obj instanceof Float) {
            r0 = new ᛴᛶᲈᛱ((byte) 10);
            r1 = new ᛴᛶᲈᛱ((byte) 11);
        } else {
            if (!(obj instanceof Set)) {
                ᛶᲀᲁᛲ.ᲇᲈᛷᲈ(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(obj.getClass()), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-693951295655936L));
                return null;
            }
            r0 = new ᛴᛶᲈᛱ((byte) 12);
            r1 = new ᛴᛶᲈᛱ((byte) 13);
        }
        return new ᲈᲀᲈᲀ(obj, r0, r1);
    }

    public static boolean ᛵᛷᛶ(Activity activity) {
        return activity == null || activity.isDestroyed() || activity.isFinishing();
    }

    public static final ᛶᛱᛱᲈ ᛵᲇᛴᲇ(ᲈᛸᛴᲈ r117, boolean z) {
        long j = r117.ᲁᛵᲀᛵ;
        long j2 = r117.ᲈᛴᛱᲇ;
        long j3 = r117.ᲈᛶᛱᛳ;
        long j4 = ᛷᲈᛸᲀ(ᲀᛷᛳᲇ.ᲈᛵᲇᛶ(j3, 0.8f), j);
        long j5 = ᛷᲈᛸᲀ(ᲀᛷᛳᲇ.ᲈᛵᲇᛶ(j3, 0.8f), j2);
        long j6 = r117.ᛶᛴᛵᲁ;
        long j7 = ᛷᲈᛸᲀ(ᲀᛷᛳᲇ.ᲈᛵᲇᛶ(j6, 0.2f), j);
        long j8 = ᛷᲈᛸᲀ(ᲀᛷᛳᲇ.ᲈᛵᲇᛶ(j6, 0.38f), j);
        long j9 = r117.ᲈᛵᲇᛶ;
        long j10 = ᛷᲈᛸᲀ(ᲀᛷᛳᲇ.ᲈᛵᲇᛶ(j9, 0.38f), j8);
        long j11 = ᛷᲈᛸᲀ(ᲀᛷᛳᲇ.ᲈᛵᲇᛶ(j6, 0.38f), j);
        long j12 = ᛷᲈᛸᲀ(ᲀᛷᛳᲇ.ᲈᛵᲇᛶ(j9, 0.6f), j11);
        long j13 = ᛷᲈᛸᲀ(ᲀᛷᛳᲇ.ᲈᛵᲇᛶ(j6, 0.38f), j);
        long j14 = ᛷᲈᛸᲀ(ᲀᛷᛳᲇ.ᲈᛵᲇᛶ(r117.ᛳᲈᲁᛲ, 0.5f), j);
        long j15 = ᛷᲈᛸᲀ(ᲀᛷᛳᲇ.ᲈᛵᲇᛶ(j3, 0.38f), j14);
        long j16 = ᛷᲈᛸᲀ(ᲀᛷᛳᲇ.ᲈᛵᲇᛶ(j2, 0.6f), j);
        long j17 = ᛷᲈᛸᲀ(ᲀᛷᛳᲇ.ᲈᛵᲇᛶ(j3, 0.38f), j16);
        long j18 = r117.ᛶᛴᛵᲁ;
        long j19 = r117.ᲈᛵᲇᛶ;
        long j20 = r117.ᲇᛲᛲᛳ;
        long j21 = r117.ᛸᛲᛵᲁ;
        long j22 = r117.ᲇᛸᛵᛶ;
        long j23 = r117.ᛴᛱᛲᛵ;
        long j24 = r117.ᛲᛲᛸᲈ;
        long j25 = r117.ᲁᲈᲁᛶ;
        long j26 = r117.ᛸᛳᛱᛷ;
        long j27 = r117.ᲀᛵᛵᲁ;
        long j28 = r117.ᛳᲈᲁᛲ;
        long j29 = r117.ᲇᲈᛷᲈ;
        long j30 = r117.ᲈᛴᛱᲇ;
        long j31 = r117.ᲈᛶᛱᛳ;
        long j32 = r117.ᛶᛲᲁᲀ;
        long j33 = r117.ᲁᛱᲇᛳ;
        long j34 = r117.ᛶᛱᛳᛸ;
        long j35 = r117.ᛲᲀᛳᛶ;
        long j36 = r117.ᛲᛴᲁᛷ;
        long j37 = r117.ᲇᲈᛱᛵ;
        return new ᛶᛱᛱᲈ(j18, j19, j20, j21, j22, j23, j24, j25, j8, j10, j11, j12, j13, j26, j27, j28, j29, j30, j31, j14, j15, j16, j17, j32, j33, j34, j35, j36, j37, j37, r117.ᛵᛷᛶ, r117.ᛸᛳᛶᲁ, j18, r117.ᲁᛵᲀᛵ, j31, r117.ᛵᲇᛴᲇ, j4, j35, j35, j31, r117.ᛸᛴᲈᛳ, j31, j35, j30, j5, j34, j31, j29, j28, ᲀᛷᛳᲇ.ᲈᛵᲇᛶ(ᲀᛷᛳᲇ.ᲈᛵᲇᛶ, z ? 0.6f : 0.3f), r117.ᛶᛴᛵᲁ, r117.ᲈᛴᛱᲇ, j7);
    }

    public static void ᛶᛱᛳᛸ(Window window, boolean z) {
        if (Build.VERSION.SDK_INT >= 35) {
            window.setDecorFitsSystemWindows(z);
            return;
        }
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z ? systemUiVisibility & (-257) : systemUiVisibility | 256);
        window.setDecorFitsSystemWindows(z);
    }

    public static final float ᛶᛲᲁᲀ(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static ArrayList ᛶᛴᛵᲁ(Object... objArr) {
        ArrayList arrayList = new ArrayList(objArr.length);
        if (objArr.length != 0) {
            for (Object obj : objArr) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final long ᛷᲈᛸᲀ(long j, long j2) {
        ᲁᛴᲇᲈ r8;
        long j3;
        if (ᲀᛷᛳᲇ.ᲇᛲᛲᛳ(j) >= 1.0f) {
            return j;
        }
        float f = ᲀᛷᛳᲇ.ᲇᛲᛲᛳ(j);
        float f2 = ᲀᛷᛳᲇ.ᲇᛲᛲᛳ(j2);
        float f3 = 1.0f - f;
        float f4 = (f2 * f3) + f;
        if (f4 == 0.0f) {
            r8 = ᲇᛲᲀᲇ.ᲇᛸᛵᛶ;
            j3 = ᛴᛸᛳᛶ.ᛶᛴᛵᲁ(0.0f, 0.0f, 0.0f, 0.0f, r8);
        } else {
            float f5 = (((ᲀᛷᛳᲇ.ᛴᛱᛲᛵ(j2) * f2) * f3) + (ᲀᛷᛳᲇ.ᛴᛱᛲᛵ(j) * f)) / f4;
            float f6 = (((ᲀᛷᛳᲇ.ᲇᛸᛵᛶ(j2) * f2) * f3) + (ᲀᛷᛳᲇ.ᲇᛸᛵᛶ(j) * f)) / f4;
            float f7 = (((ᲀᛷᛳᲇ.ᛸᛲᛵᲁ(j2) * f2) * f3) + (ᲀᛷᛳᲇ.ᛸᛲᛵᲁ(j) * f)) / f4;
            r8 = ᲇᛲᲀᲇ.ᲇᛸᛵᛶ;
            j3 = ᛴᛸᛳᛶ.ᛶᛴᛵᲁ(f5, f6, f7, f4, r8);
        }
        return ᛴᛸᛳᛶ.ᛶᛴᛵᲁ(ᲀᛷᛳᲇ.ᛴᛱᛲᛵ(j3), ᲀᛷᛳᲇ.ᲇᛸᛵᛶ(j3), ᲀᛷᛳᲇ.ᛸᛲᛵᲁ(j3), 1.0f, r8);
    }

    public static final int ᛸᛲᛵᲁ(long j, long j2) {
        boolean z = ᲁᛵᲀᛵ(j);
        if (z != ᲁᛵᲀᛵ(j2)) {
            return z ? -1 : 1;
        }
        int iSignum = (int) Math.signum(ᛶᛲᲁᲀ(j) - ᛶᛲᲁᲀ(j2));
        if (Math.min(ᛶᛲᲁᲀ(j), ᛶᛲᲁᲀ(j2)) < 0.0f || ᛸᛳᛶᲁ(j) == ᛸᛳᛶᲁ(j2)) {
            return iSignum;
        }
        return ᛸᛳᛶᲁ(j) ? -1 : 1;
    }

    public static boolean ᛸᛳᛱᛷ(ArrayList arrayList, ᲁᛱᛴᛵ r3) {
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (ᲈᛴᛱᲇ(r3.ᲀᛵᛵᲁ(), ((ᲁᛱᛴᛵ) it.next()).ᲀᛵᛵᲁ())) {
                return true;
            }
        }
        return false;
    }

    public static final boolean ᛸᛳᛶᲁ(long j) {
        return (j & 2) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ᛸᛴᲈᛳ(ᲈᲇᛱᲁ r19, ᛸᛳᛱᛷ r20) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        String string;
        ᛱᛸᛷᛸ r12;
        String str;
        String str2;
        String str3;
        String str4;
        boolean z;
        String str5;
        String string2;
        String string3;
        String string4;
        Object obj;
        ᛸᛳᛶᲁ.ᛶᛴᛵᲁ.getClass();
        ConcurrentHashMap concurrentHashMap = ᛸᛳᛶᲁ.ᲇᛲᛲᛳ;
        byte b = 0;
        byte b2 = 1;
        if (!concurrentHashMap.isEmpty() && ᛸᛳᛶᲁ.ᲇᛸᛵᛶ.compareAndSet(true, false)) {
            synchronized (ᛸᛳᛶᲁ.ᛲᛲᛸᲈ) {
                try {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(ᛸᛳᛶᲁ.ᛶᛴᛵᲁ());
                    for (Map.Entry entry : concurrentHashMap.entrySet()) {
                        String str6 = (String) entry.getKey();
                        ᲇᛲᛲᛳ r6 = (ᲇᛲᛲᛳ) entry.getValue();
                        linkedHashMap.put(str6, ᲇᛲᛲᛳ.ᛶᛴᛵᲁ(r6, ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(2000, r6.ᲇᛲᛲᛳ), ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(2000, r6.ᛸᛲᛵᲁ), null, 51));
                    }
                    Map map = ᛲᲈᛴᛵ.ᛶᛱᛳᛸ(linkedHashMap);
                    ᲈᛶᲇᛷ.ᛶᛴᛵᲁ().putString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-708914961715200L), ᛸᛳᛶᲁ.ᲈᛵᲇᛶ.ᛴᛱᛲᛵ(ᲈᛴᛱᛵ.ᛲᛶᲀᲀ(map.values(), new ᲁᛶᛳᲈ((byte) 6))));
                    ᛸᛳᛶᲁ.ᛸᛳᛱᛷ = map;
                    obj = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                } catch (Throwable th) {
                    obj = new ᛴᲇᛴᛶ(th);
                }
                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
                if (th2 != null) {
                    ᛸᛳᛶᲁ.ᲇᛸᛵᛶ.set(true);
                    String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-709022335897600L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str7, th2);
                }
            }
        }
        Map map2 = ᛸᛳᛶᲁ.ᲈᛵᲇᛶ();
        Map map3 = ᛸᛳᛶᲁ.ᛶᛴᛵᲁ();
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
        for (String str8 : map2.keySet()) {
            if (str8 != null && (string4 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str8).toString()) != null) {
                if (string4.length() <= 0) {
                    string4 = null;
                }
                if (string4 != null) {
                    linkedHashSet.add(string4);
                }
            }
        }
        for (String str9 : map3.keySet()) {
            if (str9 != null && (string3 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str9).toString()) != null) {
                if (string3.length() <= 0) {
                    string3 = null;
                }
                if (string3 != null) {
                    linkedHashSet.add(string3);
                }
            }
        }
        Set<String> setKeySet = ᛸᛳᛶᲁ.ᲇᛲᛲᛳ.keySet();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-707115370418176L);
        for (String str10 : setKeySet) {
            if (str10 != null && (string2 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str10).toString()) != null) {
                if (string2.length() <= 0) {
                    string2 = null;
                }
                if (string2 != null) {
                    linkedHashSet.add(string2);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(linkedHashSet, 10));
        for (String str11 : linkedHashSet) {
            ᲇᛲᛲᛳ r8 = (ᲇᛲᛲᛳ) ᛸᛳᛶᲁ.ᲇᛲᛲᛳ.get(str11);
            ᲇᛲᛲᛳ r9 = r8 == null ? (ᲇᛲᛲᛳ) map3.get(str11) : r8;
            ᛸᛲᛵᲁ r15 = (ᛸᛲᛵᲁ) map2.get(str11);
            if (r15 == null || (r12 = r15.ᲈᛵᲇᛶ) == null) {
                r12 = r9 != null ? r9.ᲈᛵᲇᛶ : ᛱᛸᛷᛸ.ᛸᛳᛱᛷ;
            }
            if (r9 != null) {
                str2 = r9.ᲇᛲᛲᛳ;
                String str12 = r9.ᛸᛲᛵᲁ;
                str3 = r9.ᲇᛸᛵᛶ;
                str = str12;
            } else {
                str = null;
                str2 = null;
                str3 = null;
            }
            if (r8 != null) {
                str4 = str2;
                z = true;
                str5 = r8.ᛲᛲᛸᲈ;
            } else {
                str4 = str2;
                z = false;
                str5 = null;
            }
            new ᲇᛸᛵᛶ(str11, r12, str4, str, str3, r15, z, str5);
            arrayList2.add(r11);
        }
        List list = ᲈᛴᛱᛵ.ᛲᛶᲀᲀ(arrayList2, new ᛵᛷᛶ(new ᛵᛷᛶ(new ᛵᛷᛶ(new ᲁᛶᛳᲈ((byte) 5), b2), (byte) 2), b));
        Editable text = ((EditText) r19.ᛷᲈᛸᲀ).getText();
        String string5 = (text == null || (string = text.toString()) == null) ? null : ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(string).toString();
        if (string5 == null) {
            string5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-373993411973120L);
        }
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string5)) {
            arrayList = list;
        } else {
            Locale locale = Locale.ROOT;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-373997706940416L);
            String lowerCase = string5.toLowerCase(locale);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-374019181776896L);
            arrayList = new ArrayList();
            for (Object obj2 : list) {
                ᲇᛸᛵᛶ r10 = (ᲇᛸᛵᛶ) obj2;
                String str13 = r10.ᛶᛴᛵᲁ;
                Locale locale2 = Locale.ROOT;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-374092196220928L);
                String lowerCase2 = str13.toLowerCase(locale2);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-374113671057408L);
                if (!ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(lowerCase2, lowerCase, false)) {
                    String str14 = r10.ᲈᛵᲇᛶ.ᛴᛱᛲᛵ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-374186685501440L);
                    String lowerCase3 = str14.toLowerCase(locale2);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-374208160337920L);
                    if (!ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(lowerCase3, lowerCase, false)) {
                        String str15 = r10.ᲇᛲᛲᛳ;
                        if (str15 == null) {
                            str15 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-374281174781952L);
                        }
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-374285469749248L);
                        String lowerCase4 = str15.toLowerCase(locale2);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-374306944585728L);
                        if (!ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(lowerCase4, lowerCase, false)) {
                            ᛸᛲᛵᲁ r11 = r10.ᛴᛱᛲᛵ;
                            String str16 = r11 != null ? r11.ᲇᛲᛲᛳ : null;
                            if (str16 == null) {
                                str16 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-374379959029760L);
                            }
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-374384253997056L);
                            String lowerCase5 = str16.toLowerCase(locale2);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-374405728833536L);
                            if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(lowerCase5, lowerCase, false)) {
                            }
                        }
                    }
                }
                arrayList.add(obj2);
            }
        }
        r20.getClass();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-364544483921920L);
        ArrayList arrayList3 = r20.ᛸᛲᛵᲁ;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        r20.ᲇᛲᛲᛳ();
        if (list.isEmpty()) {
            i = 0;
        } else {
            Iterator it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((ᲇᛸᛵᛶ) it.next()).ᛴᛱᛲᛵ != null && (i = i + 1) < 0) {
                    ᛸᲁᛴᛵ.ᛷᲀᛴᛱ();
                    throw null;
                }
            }
        }
        if (list.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it2 = list.iterator();
            i2 = 0;
            while (it2.hasNext()) {
                ᛸᛲᛵᲁ r13 = ((ᲇᛸᛵᛶ) it2.next()).ᛴᛱᛲᛵ;
                if (r13 != null && r13.ᛸᛲᛵᲁ && (i2 = i2 + 1) < 0) {
                    ᛸᲁᛴᛵ.ᛷᲀᛴᛱ();
                    throw null;
                }
            }
        }
        if (list.isEmpty()) {
            i3 = 0;
        } else {
            Iterator it3 = list.iterator();
            i3 = 0;
            while (it3.hasNext()) {
                if (((ᲇᛸᛵᛶ) it3.next()).ᛲᛲᛸᲈ && (i3 = i3 + 1) < 0) {
                    ᛸᲁᛴᛵ.ᛷᲀᛴᛱ();
                    throw null;
                }
            }
        }
        ((TextView) r19.ᲁᲈᛳᛸ).setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-374478743277568L) + list.size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-374500218114048L) + i3 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-374538872819712L) + i + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-374568937590784L) + i2 + (char) 65289);
        ((TextView) r19.ᲁᲈᲁᛶ).setVisibility(arrayList.isEmpty() ? 0 : 8);
        ((CustomRecyclerView) r19.ᛸᛳᛱᛷ).setVisibility(arrayList.isEmpty() ? (byte) 8 : (byte) 0);
    }

    public static final ᛴᲇᛴᛶ ᲀᛵᛵᲁ(Throwable th) {
        return new ᛴᲇᛴᛶ(th);
    }

    public static final Object ᲀᲈᛳᲁ(ᲁᲇᛷᛱ r1, Object obj, Object obj2, ᛶᲀᲇᲁ r4, ᛲᛲᛷ r5) {
        Object obj3 = ᛲᛸᛸᛲ.ᲈᛴᛱᲇ(r1, obj2);
        try {
            ᛱᛴᲈᲇ r0 = new ᛱᛴᲈᲇ(r5, r1);
            ᛶᛸᛵᛶ.ᛴᛱᛲᛵ(2, r4);
            return r4.ᛴᛱᛲᛵ(obj, r0);
        } finally {
            ᛲᛸᛸᛲ.ᲁᛵᲀᛵ(r1, obj3);
        }
    }

    public static final float ᲁᛱᲇᛳ(Layout layout, int i, Paint paint) {
        float fAbs;
        float width;
        float lineLeft = layout.getLineLeft(i);
        ThreadLocal threadLocal = ᛶᛴᛶ.ᛶᛴᛵᲁ;
        if (layout.getEllipsisCount(i) <= 0 || layout.getParagraphDirection(i) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i) + layout.getLineStart(i)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i);
        if ((paragraphAlignment == null ? -1 : ᛴᛸᛳᲈ.ᛶᛴᛵᲁ[paragraphAlignment.ordinal()]) == 1) {
            fAbs = Math.abs(lineLeft);
            width = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            fAbs = Math.abs(lineLeft);
            width = layout.getWidth() - fMeasureText;
        }
        return width + fAbs;
    }

    public static int ᲁᛵᛵᛶ(String str, int i, int i2) {
        return (int) ᛲᲀᛳᛶ(str, i, 1L, (i2 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
    }

    public static final boolean ᲁᛵᲀᛵ(long j) {
        return (j & 1) != 0;
    }

    public static boolean ᲁᲈᛳᛸ(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        if (str.hashCode() == str2.hashCode()) {
            return true;
        }
        int length = str.length();
        if (length != str2.length()) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (str.charAt(i) != str2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static boolean ᲁᲈᲁᛶ(String str, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (ᲈᛴᛱᲇ(((ᲁᛱᛴᛵ) it.next()).ᲀᛵᛵᲁ(), str)) {
                return true;
            }
        }
        return false;
    }

    public static final void ᲇᛲᛲᛳ(TextView textView, float f) {
        textView.setText(ᲁᛸᛵᛴ.ᲁᲈᛳᛸ(new Object[]{Float.valueOf(f)}, 1, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-329557680328704L), -329579155165184L).concat("x"));
    }

    public static final double ᲇᛵᲀᛷ(long j) {
        return ((j >>> 11) * 2048.0d) + (j & 2047);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object ᲇᛸᛵᛶ(WardDatabase wardDatabase, ᲀᛸᲁᛱ r4, ᛲᛲᛷ r5) {
        if (wardDatabase.ᲁᲈᲁᛶ() && wardDatabase.ᛷᲈᛸᲀ() && wardDatabase.ᛸᛳᛱᛷ()) {
            return r4.ᲁᲈᲁᛶ(r5);
        }
        if (r5.ᛶᛴᛵᲁ().ᛳᲈᲁᛲ(ᲇᛷᛷᛴ.ᲁᲈᲁᛶ) == null) {
            return r4.ᲁᲈᲁᛶ(r5);
        }
        ᛵᛱᛲᛴ r0 = new ᛵᛱᛲᛴ(r4, 0 == true ? 1 : 0, (byte) 12);
        ᲈᛱᛴᛳ r6 = (ᲈᛱᛴᛳ) r5.ᛶᛴᛵᲁ().ᛳᲈᲁᛲ(ᲈᛱᛴᛳ.ᛲᛲᛸᲈ);
        ᛴᛶᛲᛳ r7 = r6 != null ? r6.ᛴᛱᛲᛵ : null;
        if (r7 != null) {
            return ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r7, r0, r5);
        }
        ᛶᛴᛲᛵ r8 = new ᛶᛴᛲᛵ(1, ᛷᛴᛱᲀ.ᛸᛴᲈᛳ(r5));
        r8.ᲈᛴᛱᲇ();
        try {
            ᛴᛸᛲᛶ r9 = wardDatabase.ᛸᛲᛵᲁ;
            (r9 != null ? r9 : null).execute(new ᲇᛸᛳᛵ(r8, wardDatabase, r0, (byte) 3));
        } catch (RejectedExecutionException e) {
            r8.ᛲᛴᲁᛷ(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e));
        }
        return r8.ᲁᛵᲀᛵ();
    }

    public static final void ᲇᲀᛴᛸ(Object obj) {
        if (obj instanceof ᛴᲇᛴᛶ) {
            throw ((ᛴᲇᛴᛶ) obj).ᛴᛱᛲᛵ;
        }
    }

    public static final int ᲇᲈᛱᛵ(ᲇᛵᲇᛳ r4, Object obj, int i) {
        int i2 = r4.ᲁᲈᲁᛶ;
        if (i2 == 0) {
            return -1;
        }
        try {
            int i3 = ᛵᛳᲁᲈ.ᛶᛴᛵᲁ(i2, i, r4.ᛴᛱᛲᛵ);
            if (i3 < 0 || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, r4.ᛲᛲᛸᲈ[i3])) {
                return i3;
            }
            int i4 = i3 + 1;
            while (i4 < i2 && r4.ᛴᛱᛲᛵ[i4] == i) {
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, r4.ᛲᛲᛸᲈ[i4])) {
                    return i4;
                }
                i4++;
            }
            for (int i5 = i3 - 1; i5 >= 0 && r4.ᛴᛱᛲᛵ[i5] == i; i5--) {
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, r4.ᛲᛲᛸᲈ[i5])) {
                    return i5;
                }
            }
            return ~i4;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static void ᲇᲈᛷᲈ(Context context, ᲇᛸᛵᛶ r27, ᛷᛲᲁᛶ r28) {
        ᛱᛸᛷᛸ r8;
        String str;
        String str2;
        String str3 = null;
        byte b = 0;
        View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context).inflate(1712062519, (ViewGroup) null, false);
        int i = 1711865868;
        TextView textView = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865868);
        if (textView != null) {
            i = 1711865869;
            TextView textView2 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865869);
            if (textView2 != null) {
                i = 1711865870;
                Switch r11 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865870);
                if (r11 != null) {
                    i = 1711865871;
                    TextView textView3 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865871);
                    if (textView3 != null) {
                        i = 1711865872;
                        TextView textView4 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865872);
                        if (textView4 != null) {
                            i = 1711865873;
                            EditText editText = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865873);
                            if (editText != null) {
                                i = 1711865874;
                                TextView textView5 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865874);
                                if (textView5 != null) {
                                    i = 1711865875;
                                    TextView textView6 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865875);
                                    if (textView6 != null) {
                                        i = 1711865876;
                                        Spinner spinner = (Spinner) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865876);
                                        if (spinner != null) {
                                            i = 1711865877;
                                            EditText editText2 = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865877);
                                            if (editText2 != null) {
                                                LinearLayout linearLayout = (LinearLayout) viewInflate;
                                                ᛶᛸᲁᛳ r20 = new ᛶᛸᲁᛳ(linearLayout, textView, textView2, r11, textView3, textView4, editText, textView5, textView6, spinner, editText2);
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-374590412427264L);
                                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                ᛴᲁᲀᛱ.ᛵᲇᛴᲇ(linearLayout);
                                                Dialog dialog = new Dialog(context, R.style.Theme.Translucent.NoTitleBar);
                                                dialog.setContentView(linearLayout);
                                                dialog.setCanceledOnTouchOutside(false);
                                                ᛲᛲᛸᲈ(dialog, context);
                                                ᛴᛱᛳᲁ r3 = ᛱᛸᛷᛸ.ᲇᲈᛱᛵ;
                                                ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(r3, 10));
                                                ᲈᛴᛸᲀ r9 = new ᲈᛴᛸᲀ(r3, b);
                                                while (r9.hasNext()) {
                                                    arrayList.add(((ᛱᛸᛷᛸ) r9.next()).ᛴᛱᛲᛵ);
                                                }
                                                ᲇᲀᛴᛸ r10 = new ᲇᲀᛴᛸ(context, arrayList);
                                                r10.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
                                                spinner.setAdapter((SpinnerAdapter) r10);
                                                ᛸᛲᛵᲁ r0 = r27 != null ? r27.ᛴᛱᛲᛵ : null;
                                                ((TextView) r20.ᛷᲈᛸᲀ).setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(r0 == null ? -374646247002112L : -374689196675072L));
                                                EditText editText3 = (EditText) r20.ᲁᛱᲇᛳ;
                                                String str4 = r27 != null ? r27.ᛶᛴᛵᲁ : null;
                                                if (str4 == null) {
                                                    str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-374732146348032L);
                                                }
                                                editText3.setText(str4);
                                                if (r0 == null || (r8 = r0.ᲈᛵᲇᛶ) == null) {
                                                    r8 = r27 != null ? r27.ᲈᛵᲇᛶ : ᛱᛸᛷᛸ.ᛸᛳᛱᛷ;
                                                }
                                                int iIndexOf = r3.indexOf(r8);
                                                if (iIndexOf < 0) {
                                                    iIndexOf = 0;
                                                }
                                                spinner.setSelection(iIndexOf);
                                                EditText editText4 = (EditText) r20.ᛲᛴᲁᛷ;
                                                if (r0 != null) {
                                                    str = r0.ᲇᛲᛲᛳ;
                                                } else {
                                                    if (r27 != null && (str2 = r27.ᲇᛲᛲᛳ) != null && !str2.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-374736441315328L))) {
                                                        str3 = str2;
                                                    }
                                                    str = str3 == null ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-374757916151808L) : str3;
                                                }
                                                editText4.setText(str);
                                                byte b2 = 1;
                                                ((Switch) r20.ᛶᛲᲁᲀ).setChecked(r0 != null ? r0.ᛸᛲᛵᲁ : true);
                                                textView2.setVisibility(r0 == null ? 8 : 0);
                                                spinner.setOnItemSelectedListener(new ᲈᛳᲀᲀ(r3, r20, (byte) 2));
                                                ᛳᲈᲁᛲ(r3, r20);
                                                ((TextView) r20.ᛲᛲᛸᲈ).setOnClickListener(new ᛶᛱᛳᛸ(dialog, (byte) 0));
                                                textView2.setOnClickListener(new ᲈᛶᛱᛳ(r0, r28, dialog, b2));
                                                ((TextView) r20.ᲀᛵᛵᲁ).setOnClickListener(new ᲇᲈᛷᲈ((Object) r20, (Object) r3, (Object) r28, (Object) dialog, (Object) r0, (byte) 0));
                                                dialog.setOnShowListener(new ᛸᛴᲈᛳ(dialog, (byte) 1));
                                                dialog.setOnDismissListener(new ᲈᛴᛱᲇ(dialog, (byte) 1));
                                                dialog.show();
                                                return;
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
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1432054310375424L).concat(viewInflate.getResources().getResourceName(i)));
    }

    public static boolean ᲈᛴᛱᲇ(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        if (str.hashCode() == str2.hashCode()) {
            return true;
        }
        int length = str.length();
        if (length != str2.length()) {
            return false;
        }
        for (int i = length - 1; i >= 0; i--) {
            if (str.charAt(i) != str2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static void ᲈᛵᲇᛶ(Context context, View view) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-329428831309824L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-329463191048192L);
        TextView textView = (TextView) view.findViewById(1711866805);
        Switch r1 = (Switch) view.findViewById(1711866701);
        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-329484665884672L);
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        byte b = 1;
        textView.setText(ᲁᛸᛵᛴ.ᲁᲈᛳᛸ(new Object[]{Float.valueOf(ᛷᛸᛵᛴ.ᛶᛱᲇᛶ())}, 1, str, -329506140721152L).concat("x"));
        r1.setChecked(ᛷᛸᛵᛴ.ᛲᛲᛱᲀ());
        List list = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(Float.valueOf(1.0f), Float.valueOf(1.5f), Float.valueOf(2.0f), Float.valueOf(2.5f), Float.valueOf(3.0f));
        TextView textView2 = (TextView) view.findViewById(1711866687);
        View viewFindViewById = view.findViewById(1711866365);
        Switch r7 = (Switch) view.findViewById(1711866364);
        View viewFindViewById2 = view.findViewById(1711866686);
        ᲇᛲᛲᛳ(textView2, ᛷᛸᛵᛴ.ᛳᛷᲀᛵ());
        r7.setChecked(ᛷᛸᛵᛴ.ᲇᲀᛴᛸ());
        boolean z = ᛷᛸᛵᛴ.ᲇᲀᛴᛸ();
        viewFindViewById2.setEnabled(z);
        viewFindViewById2.setAlpha(z ? 1.0f : 0.45f);
        r7.setOnCheckedChangeListener(new ᛲᲀᛴᛷ(viewFindViewById2, (byte) 6));
        viewFindViewById.setOnClickListener(new ᛳᛳᲁᲇ(r7, (byte) 8));
        r1.setOnCheckedChangeListener(new ᛵᛸᲁ((byte) 29));
        r1.setOnClickListener(new ᲀᲇᲈᛷ((byte) 2));
        ((LinearLayout) view.findViewById(1711866804)).setOnClickListener(new ᛶᛵᛸᲈ(context, textView, b));
        viewFindViewById2.setOnClickListener(new ᲈᛶᛱᛳ((Object) view, (Object) list, (Object) textView2, (byte) 19));
    }

    public static ᲀᛳᲈᲈ ᲈᛶᛱᛳ(int i, ᛷᛲᲁᛶ r3) {
        ᛱᲇᛵ r0 = ᛱᲇᛵ.ᲇᲈᛱᛵ;
        int i2 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i);
        if (i2 == 0) {
            return new ᛷᲀᛲᛶ(r3);
        }
        if (i2 == 1) {
            ᲀᛸᛸᲇ r2 = new ᲀᛸᛸᲇ();
            r2.ᛴᛱᛲᛵ = r3;
            r2.ᛲᛲᛸᲈ = r0;
            return r2;
        }
        if (i2 != 2) {
            ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
            return null;
        }
        ᛶᛲᛶᲀ r4 = new ᛶᛲᛶᲀ();
        r4.ᛴᛱᛲᛵ = r3;
        r4.ᛲᛲᛸᲈ = r0;
        return r4;
    }
}
