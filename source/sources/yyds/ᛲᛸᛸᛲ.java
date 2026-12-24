package yyds;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ᛲᛸᛸᛲ {
    public static final ᲈᛴᛴ ᛶᛴᛵᲁ = new ᲈᛴᛴ();
    public static final ᛷᛷᛶᲇ ᲈᛵᲇᛶ = new ᛷᛷᛶᲇ(false);
    public static final StackTraceElement[] ᲇᛲᛲᛳ = new StackTraceElement[0];
    public static final ᛸᛲᲈᛴ ᛸᛲᛵᲁ = new ᛸᛲᲈᛴ("NO_THREAD_ELEMENTS", 1);
    public static final ᛵᛳᲇᛴ ᲇᛸᛵᛶ = new ᛵᛳᲇᛴ((byte) 3);
    public static final ᛵᛳᲇᛴ ᛴᛱᛲᛵ = new ᛵᛳᲇᛴ((byte) 4);
    public static final ᛵᛳᲇᛴ ᛲᛲᛸᲈ = new ᛵᛳᲇᛴ((byte) 5);

    public static int ᛲᛲᛸᲈ(ᲈᛱᲁᛵ r3, ᛵᛴᛸᛴ r4, View view, View view2, ᛵᛷᲇᛶ r7, boolean z, boolean z2) {
        if (r7.ᛸᛴᲈᛳ() == 0 || r3.ᲈᛵᲇᛶ() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z2 ? Math.max(0, (r3.ᲈᛵᲇᛶ() - Math.max(ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view), ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view2))) - 1) : Math.max(0, Math.min(ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view), ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view2)));
        if (z) {
            return Math.round((iMax * (Math.abs(r4.ᛸᛲᛵᲁ(view2) - r4.ᛲᛲᛸᲈ(view)) / (Math.abs(ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view) - ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view2)) + 1))) + (r4.ᛶᛲᲁᲀ() - r4.ᛲᛲᛸᲈ(view)));
        }
        return iMax;
    }

    public static int ᛴᛱᛲᛵ(ᲈᛱᲁᛵ r0, ᛵᛴᛸᛴ r1, View view, View view2, ᛵᛷᲇᛶ r4, boolean z) {
        if (r4.ᛸᛴᲈᛳ() == 0 || r0.ᲈᛵᲇᛶ() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view) - ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view2)) + 1;
        }
        return Math.min(r1.ᲁᛱᲇᛳ(), r1.ᛸᛲᛵᲁ(view2) - r1.ᛲᛲᛸᲈ(view));
    }

    public static int ᛵᛷᛶ(ᲁᛴᛲᲇ r3) {
        ᛳᛵᛶᲁ r0 = ᛵᲈᲈᛵ.ᛴᛱᛲᛵ;
        try {
            if (r3.isEmpty()) {
                throw new IllegalArgumentException("Cannot get random in empty range: " + r3);
            }
            int i = r3.ᛲᛲᛸᲈ;
            int i2 = r3.ᛴᛱᛲᛵ;
            if (i < Integer.MAX_VALUE) {
                return ᛵᲈᲈᛵ.ᛲᛲᛸᲈ.ᲇᛲᛲᛳ(i2, i + 1);
            }
            if (i2 <= Integer.MIN_VALUE) {
                return ᛵᲈᲈᛵ.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ();
            }
            return ᛵᲈᲈᛵ.ᛲᛲᛸᲈ.ᲇᛲᛲᛳ(i2 - 1, i) + 1;
        } catch (IllegalArgumentException e) {
            ᛶᲀᲁᛲ.ᲁᛵᲀᛵ(e.getMessage());
            return 0;
        }
    }

    public static ᲇᛳᲇᛸ ᛵᲇᛴᲇ(ᲁᛴᛲᲇ r2, int i) {
        boolean z = i > 0;
        Integer numValueOf = Integer.valueOf(i);
        if (!z) {
            throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
        }
        int i2 = r2.ᛴᛱᛲᛵ;
        int i3 = r2.ᛲᛲᛸᲈ;
        if (r2.ᲁᲈᲁᛶ <= 0) {
            i = -i;
        }
        return new ᲇᛳᲇᛸ(i2, i3, i);
    }

    public static final void ᛶᛱᛳᛸ(List list, ArrayList arrayList) {
        if (arrayList == null) {
            if (list.size() < 2) {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("colors must have length of at least 2 if colorStops is omitted.");
            }
        } else {
            if (list.size() == arrayList.size()) {
                return;
            }
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("colors and colorStops arguments must have equal length.");
        }
    }

    public static View ᛶᛲᲁᲀ(View view, int i) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewFindViewById = viewGroup.getChildAt(i2).findViewById(i);
            if (viewFindViewById != null) {
                return viewFindViewById;
            }
        }
        return null;
    }

    public static void ᛶᛴᛵᲁ(long j, ᲀᛷᛴᛴ r22, int i, ArrayList arrayList, int i2, int i3, ArrayList arrayList2) {
        int i4;
        int i5;
        ArrayList arrayList3;
        long j2;
        int i6;
        int i7 = i;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i2 >= i3) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Failed requirement.");
            return;
        }
        for (int i8 = i2; i8 < i3; i8++) {
            if (((ᲈᲇᛱᲈ) arrayList4.get(i8)).ᲈᛵᲇᛶ() < i7) {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Failed requirement.");
                return;
            }
        }
        ᲈᲇᛱᲈ r3 = (ᲈᲇᛱᲈ) arrayList.get(i2);
        ᲈᲇᛱᲈ r4 = (ᲈᲇᛱᲈ) arrayList4.get(i3 - 1);
        if (i7 == r3.ᲈᛵᲇᛶ()) {
            int iIntValue = ((Number) arrayList5.get(i2)).intValue();
            int i9 = i2 + 1;
            ᲈᲇᛱᲈ r6 = (ᲈᲇᛱᲈ) arrayList4.get(i9);
            i4 = i9;
            i5 = iIntValue;
            r3 = r6;
        } else {
            i4 = i2;
            i5 = -1;
        }
        if (r3.ᲇᛸᛵᛶ(i7) == r4.ᲇᛸᛵᛶ(i7)) {
            int iMin = Math.min(r3.ᲈᛵᲇᛶ(), r4.ᲈᛵᲇᛶ());
            int i10 = 0;
            for (int i11 = i7; i11 < iMin && r3.ᲇᛸᛵᛶ(i11) == r4.ᲇᛸᛵᛶ(i11); i11++) {
                i10++;
            }
            long j3 = (r22.ᛲᛲᛸᲈ / 4) + j + 2 + ((long) i10) + 1;
            r22.ᲁᛱᲀᲈ(-i10);
            r22.ᲁᛱᲀᲈ(i5);
            int i12 = i7 + i10;
            while (i7 < i12) {
                r22.ᲁᛱᲀᲈ(r3.ᲇᛸᛵᛶ(i7) & 255);
                i7++;
            }
            if (i4 + 1 == i3) {
                if (i12 == ((ᲈᲇᛱᲈ) arrayList4.get(i4)).ᲈᛵᲇᛶ()) {
                    r22.ᲁᛱᲀᲈ(((Number) arrayList5.get(i4)).intValue());
                    return;
                } else {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Check failed.");
                    return;
                }
            }
            ᲀᛷᛴᛴ r5 = new ᲀᛷᛴᛴ();
            r22.ᲁᛱᲀᲈ(((int) ((r5.ᛲᛲᛸᲈ / 4) + j3)) * (-1));
            ᛶᛴᛵᲁ(j3, r5, i12, arrayList4, i4, i3, arrayList5);
            r22.ᲇᛵᲀᛷ(r5);
            return;
        }
        int i13 = 1;
        for (int i14 = i4 + 1; i14 < i3; i14++) {
            if (((ᲈᲇᛱᲈ) arrayList4.get(i14 - 1)).ᲇᛸᛵᛶ(i7) != ((ᲈᲇᛱᲈ) arrayList4.get(i14)).ᲇᛸᛵᛶ(i7)) {
                i13++;
            }
        }
        long j4 = (r22.ᛲᛲᛸᲈ / 4) + j + 2 + ((long) (i13 << 1));
        r22.ᲁᛱᲀᲈ(i13);
        r22.ᲁᛱᲀᲈ(i5);
        for (int i15 = i4; i15 < i3; i15++) {
            int i16 = ((ᲈᲇᛱᲈ) arrayList4.get(i15)).ᲇᛸᛵᛶ(i7);
            if (i15 == i4 || i16 != ((ᲈᲇᛱᲈ) arrayList4.get(i15 - 1)).ᲇᛸᛵᛶ(i7)) {
                r22.ᲁᛱᲀᲈ(i16 & 255);
            }
        }
        ᲀᛷᛴᛴ r7 = new ᲀᛷᛴᛴ();
        int i17 = i4;
        while (i17 < i3) {
            byte b = ((ᲈᲇᛱᲈ) arrayList4.get(i17)).ᲇᛸᛵᛶ(i7);
            int i18 = i17 + 1;
            int i19 = i18;
            while (true) {
                if (i19 >= i3) {
                    i19 = i3;
                    break;
                } else if (b != ((ᲈᲇᛱᲈ) arrayList4.get(i19)).ᲇᛸᛵᛶ(i7)) {
                    break;
                } else {
                    i19++;
                }
            }
            if (i18 == i19 && i7 + 1 == ((ᲈᲇᛱᲈ) arrayList4.get(i17)).ᲈᛵᲇᛶ()) {
                r22.ᲁᛱᲀᲈ(((Number) arrayList5.get(i17)).intValue());
                arrayList3 = arrayList5;
                j2 = j4;
                i6 = i19;
            } else {
                r22.ᲁᛱᲀᲈ(((int) ((r7.ᛲᛲᛸᲈ / 4) + j4)) * (-1));
                arrayList3 = arrayList5;
                j2 = j4;
                i6 = i19;
                ᛶᛴᛵᲁ(j2, r7, i7 + 1, arrayList, i17, i6, arrayList3);
                arrayList4 = arrayList;
            }
            j4 = j2;
            i17 = i6;
            arrayList5 = arrayList3;
        }
        r22.ᲇᛵᲀᛷ(r7);
    }

    public static ᛲᲁᲁᲁ ᛷᲈᛸᲀ(Context context) {
        ProviderInfo providerInfo;
        ᲈᛵᛱᛷ r5;
        ApplicationInfo applicationInfo;
        PackageManager packageManager = context.getPackageManager();
        ᛶᛱᛱᛸ.ᲇᛸᛵᛶ(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            r5 = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArr = packageManager.getPackageInfo(str2, 64).signatures;
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArr) {
                    arrayList.add(signature.toByteArray());
                }
                r5 = new ᲈᛵᛱᛷ(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList), null, null);
            } catch (PackageManager.NameNotFoundException e) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e);
                r5 = null;
            }
        }
        if (r5 != null) {
            return new ᛲᲁᲁᲁ(new ᛶᛶᛱᛶ(context, r5));
        }
        return null;
    }

    public static int ᛸᛲᛵᲁ(int i, int i2, int i3) {
        if (i2 <= i3) {
            if (i < i2) {
                return i2;
            }
            return i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static final long ᛸᛳᛱᛷ(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = inputStream.read(bArr);
        long j = 0;
        while (i2 >= 0) {
            outputStream.write(bArr, 0, i2);
            j += (long) i2;
            i2 = inputStream.read(bArr);
        }
        return j;
    }

    public static final Object ᛸᛳᛶᲁ(Object obj) {
        return obj instanceof ᲈᛸᛷᛶ ? new ᛴᲇᛴᛶ(((ᲈᛸᛷᛶ) obj).ᛶᛴᛵᲁ) : obj;
    }

    public static ᲁᛴᛲᲇ ᛸᛴᲈᛳ(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new ᲁᛴᛲᲇ(i, i2 - 1, 1);
        }
        ᲁᛴᛲᲇ r2 = ᲁᛴᛲᲇ.ᛸᛳᛱᛷ;
        return ᲁᛴᛲᲇ.ᛸᛳᛱᛷ;
    }

    public static StaticLayout ᲀᛵᛵᲁ(CharSequence charSequence, TextPaint textPaint, int i, int i2, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i3, TextUtils.TruncateAt truncateAt, int i4, int i5, boolean z, int i6, int i7, int i8, int i9) {
        if (i2 < 0) {
            ᛲᛶᲈᛳ.ᛶᛴᛵᲁ("invalid start value");
        }
        int length = charSequence.length();
        if (i2 < 0 || i2 > length) {
            ᛲᛶᲈᛳ.ᛶᛴᛵᲁ("invalid end value");
        }
        if (i3 < 0) {
            ᛲᛶᲈᛳ.ᛶᛴᛵᲁ("invalid maxLines value");
        }
        if (i < 0) {
            ᛲᛶᲈᛳ.ᛶᛴᛵᲁ("invalid width value");
        }
        if (i4 < 0) {
            ᛲᛶᲈᛳ.ᛶᛴᛵᲁ("invalid ellipsizedWidth value");
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, i2, textPaint, i);
        builderObtain.setTextDirection(textDirectionHeuristic);
        builderObtain.setAlignment(alignment);
        builderObtain.setMaxLines(i3);
        builderObtain.setEllipsize(truncateAt);
        builderObtain.setEllipsizedWidth(i4);
        builderObtain.setLineSpacing(0.0f, 1.0f);
        builderObtain.setIncludePad(z);
        builderObtain.setBreakStrategy(i6);
        builderObtain.setHyphenationFrequency(i9);
        builderObtain.setIndents(null, null);
        builderObtain.setJustificationMode(i5);
        builderObtain.setUseLineSpacingFromFallbacks(true);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            ᛶᛴᛵᛷ.ᛸᛲᛵᲁ(builderObtain, i7, i8);
        }
        if (i10 >= 35) {
            builderObtain.setUseBoundsForWidth(false);
        }
        return builderObtain.build();
    }

    public static final boolean ᲁᛱᲇᛳ(float[] fArr) {
        return fArr.length >= 16 && fArr[0] == 1.0f && fArr[1] == 0.0f && fArr[2] == 0.0f && fArr[3] == 0.0f && fArr[4] == 0.0f && fArr[5] == 1.0f && fArr[6] == 0.0f && fArr[7] == 0.0f && fArr[8] == 0.0f && fArr[9] == 0.0f && fArr[10] == 1.0f && fArr[11] == 0.0f && fArr[12] == 0.0f && fArr[13] == 0.0f && fArr[14] == 0.0f && fArr[15] == 1.0f;
    }

    public static final void ᲁᛵᲀᛵ(ᲁᲇᛷᛱ r4, Object obj) {
        if (obj == ᛸᛲᛵᲁ) {
            return;
        }
        if (!(obj instanceof ᲇᲈᛱ)) {
            ((ᛷᲈᲇᛷ) r4.ᲇᛸᛵᛶ(null, ᛴᛱᛲᛵ)).ᛶᛴᛵᲁ(obj);
            return;
        }
        ᲇᲈᛱ r5 = (ᲇᲈᛱ) obj;
        ᛷᲈᲇᛷ[] r6 = r5.ᲇᛲᛲᛳ;
        int length = r6.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i = length - 1;
            r6[length].ᛶᛴᛵᲁ(r5.ᲈᛵᲇᛶ[length]);
            if (i < 0) {
                return;
            } else {
                length = i;
            }
        }
    }

    public static final Object ᲁᲈᛳᛸ(ᛲᛲᛶᛱ r2, String str, ᲀᛶᛲᲀ r4) {
        Object obj = r2.ᲈᛵᲇᛶ(str, new ᛳᛵᲀᛸ((byte) 9), r4);
        return obj == ᛱᲇᛶ.ᛴᛱᛲᛵ ? obj : ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    public static int ᲁᲈᲁᛶ(ᲈᛱᲁᛵ r0, ᛵᛴᛸᛴ r1, View view, View view2, ᛵᛷᲇᛶ r4, boolean z) {
        if (r4.ᛸᛴᲈᛳ() == 0 || r0.ᲈᛵᲇᛶ() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return r0.ᲈᛵᲇᛶ();
        }
        return (int) (((r1.ᛸᛲᛵᲁ(view2) - r1.ᛲᛲᛸᲈ(view)) / (Math.abs(ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view) - ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view2)) + 1)) * r0.ᲈᛵᲇᛶ());
    }

    public static float ᲇᛲᛲᛳ(float f, float f2, float f3) {
        if (f2 <= f3) {
            if (f < f2) {
                return f2;
            }
            return f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    public static long ᲇᛸᛵᛶ(long j, long j2, long j3) {
        if (j2 <= j3) {
            if (j < j2) {
                return j2;
            }
            return j > j3 ? j3 : j;
        }
        StringBuilder sb = new StringBuilder("Cannot coerce value to an empty range: maximum ");
        sb.append(j3);
        sb.append(" is less than minimum ");
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛸᛵᛴ.ᛸᛳᛱᛷ(sb, j2, '.'));
        return 0L;
    }

    public static final int ᲇᲈᛷᲈ(double d, int i, int i2, int i3, boolean z) {
        double d2;
        if (i2 > 0) {
            boolean z2 = z && ((double) i3) > (((double) i2) + 0.5d) * d;
            if (i3 > 0 && !z2) {
                d2 = i3;
            } else if (d > 0.0d) {
                d2 = d * ((double) i2);
            }
            int i4 = ᛶᛵᲈ.ᛱᛸᛷᛸ((d2 * 160.0d) / ((double) i));
            if (i4 < 1) {
                return 1;
            }
            return i4;
        }
        return i2;
    }

    public static final Object ᲈᛴᛱᲇ(ᲁᲇᛷᛱ r1, Object obj) {
        if (obj == null) {
            obj = r1.ᲇᛸᛵᛶ(0, ᲇᛸᛵᛶ);
        }
        if (obj == 0) {
            return ᛸᛲᛵᲁ;
        }
        return obj instanceof Integer ? r1.ᲇᛸᛵᛶ(new ᲇᲈᛱ(((Number) obj).intValue(), r1), ᛲᛲᛸᲈ) : ((ᛷᲈᲇᛷ) obj).ᛲᛲᛸᲈ();
    }

    public static double ᲈᛵᲇᛶ(double d, double d2, double d3) {
        if (d2 <= d3) {
            if (d < d2) {
                return d2;
            }
            return d > d3 ? d3 : d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d3 + " is less than minimum " + d2 + '.');
    }

    public static void ᲈᛶᛱᛳ(Context context, ᲈᛶᛶᛱ r20, ᛷᛲᲁᛶ r21) {
        Object next;
        String str;
        String str2;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-403194894618624L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-403229254356992L);
        View viewInflate = LayoutInflater.from(context).inflate(1712062548, (ViewGroup) new RelativeLayout(context), false);
        int i = 1711866093;
        Button button = (Button) ᛶᛲᲁᲀ(viewInflate, 1711866093);
        if (button != null) {
            i = 1711866138;
            Button button2 = (Button) ᛶᛲᲁᲀ(viewInflate, 1711866138);
            if (button2 != null) {
                i = 1711866566;
                ImageView imageView = (ImageView) ᛶᛲᲁᲀ(viewInflate, 1711866566);
                if (imageView != null) {
                    i = 1711867214;
                    TextView textView = (TextView) ᛶᛲᲁᲀ(viewInflate, 1711867214);
                    if (textView != null) {
                        i = 1711867234;
                        TextView textView2 = (TextView) ᛶᛲᲁᲀ(viewInflate, 1711867234);
                        if (textView2 != null) {
                            i = 1711867273;
                            TextView textView3 = (TextView) ᛶᛲᲁᲀ(viewInflate, 1711867273);
                            if (textView3 != null) {
                                i = 1711867289;
                                TextView textView4 = (TextView) ᛶᛲᲁᲀ(viewInflate, 1711867289);
                                if (textView4 != null) {
                                    i = 1711867303;
                                    TextView textView5 = (TextView) ᛶᛲᲁᲀ(viewInflate, 1711867303);
                                    if (textView5 != null) {
                                        i = 1711867334;
                                        TextView textView6 = (TextView) ᛶᛲᲁᲀ(viewInflate, 1711867334);
                                        if (textView6 != null) {
                                            i = 1711867335;
                                            TextView textView7 = (TextView) ᛶᛲᲁᲀ(viewInflate, 1711867335);
                                            if (textView7 != null) {
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-403267909062656L);
                                                AlertDialog alertDialogCreate = new AlertDialog.Builder(context, 1712259276).setView((LinearLayout) viewInflate).create();
                                                alertDialogCreate.setCancelable(true);
                                                Window window = alertDialogCreate.getWindow();
                                                if (window != null) {
                                                    window.setBackgroundDrawableResource(R.color.transparent);
                                                }
                                                textView5.setText(r20.ᛸᛳᛱᛷ());
                                                textView7.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-403323743637504L) + r20.ᛷᲈᛸᲀ());
                                                textView6.setText(r20.ᲀᛵᛵᲁ().ᛴᛱᛲᛵ);
                                                try {
                                                    ((ᛱᲁᛸᲇ) ((ᛱᲁᛸᲇ) ((ᛱᲁᛸᲇ) ((ᛱᲁᛸᲇ) com.bumptech.glide.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(context).ᲈᛵᲇᛶ(context).ᲇᛲᛲᛳ(r20.ᲇᛲᛲᛳ()).ᲈᛵᲇᛶ()).ᛷᲈᛸᲀ()).ᲇᛸᛵᛶ(ᲇᛲᛲᛵ.ᲈᛵᲇᛶ)).ᛴᛱᛲᛵ()).ᛳᲈᲁᛲ(imageView);
                                                } catch (Exception e) {
                                                    String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-403349513441280L);
                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, e);
                                                    imageView.setImageResource(1711800775);
                                                }
                                                Iterator it = ᛵᛷᛳᛵ.ᲇᛲᛲᛳ().iterator();
                                                do {
                                                    if (!it.hasNext()) {
                                                        next = null;
                                                        break;
                                                    }
                                                    next = it.next();
                                                } while (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᲀᛷᛶᛳ) next).ᲀᛵᛵᲁ(), r20.ᲇᛸᛵᛶ()));
                                                ᲀᛷᛶᛳ r4 = (ᲀᛷᛶᛳ) next;
                                                if (r4 == null || (str = r4.ᲁᲈᛳᛸ()) == null) {
                                                    str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-403426822852608L);
                                                }
                                                textView3.setText(str);
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(r20.ᛸᛲᛵᲁ());
                                                sb.append((char) 22825);
                                                textView2.setText(sb.toString());
                                                if (r20.ᛲᛲᛸᲈ() > 0) {
                                                    long j = r20.ᛲᛲᛸᲈ();
                                                    long jCurrentTimeMillis = System.currentTimeMillis() - j;
                                                    if (jCurrentTimeMillis < 60000) {
                                                        str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-403521312133120L);
                                                    } else if (jCurrentTimeMillis < 3600000) {
                                                        str2 = (jCurrentTimeMillis / 60000) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-403534197035008L);
                                                    } else if (jCurrentTimeMillis < 86400000) {
                                                        StringBuilder sb2 = new StringBuilder();
                                                        sb2.append(jCurrentTimeMillis / 3600000);
                                                        str2 = ᲁᛴᛸᛱ.ᛶᛲᲁᲀ(-403551376904192L, sb2);
                                                    } else if (jCurrentTimeMillis < 172800000) {
                                                        str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-403568556773376L);
                                                    } else if (jCurrentTimeMillis < 604800000) {
                                                        str2 = (jCurrentTimeMillis / 86400000) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-403581441675264L);
                                                    } else {
                                                        str2 = new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-403594326577152L), Locale.getDefault()).format(new Date(j));
                                                    }
                                                } else {
                                                    str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-403448297689088L);
                                                }
                                                textView4.setText(str2);
                                                textView.setText(r20.ᲈᛵᲇᛶ() > 0 ? new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-403461182590976L), Locale.getDefault()).format(new Date(r20.ᲈᛵᲇᛶ())) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-403508427231232L));
                                                button.setOnClickListener(new ᲈᲁᲀᛶ(alertDialogCreate, (byte) 6));
                                                button2.setOnClickListener(new ᛲᲈᲁᛷ(context, (Object) r20, (Object) alertDialogCreate, (Object) r21, (byte) 8));
                                                textView7.setOnLongClickListener(new ᛷᛳᛸᛲ(r20, context, (byte) 3));
                                                byte b = 2;
                                                alertDialogCreate.setOnShowListener(new ᛴᛸᛳᛵ(alertDialogCreate, b));
                                                alertDialogCreate.setOnDismissListener(new ᛴᛶᛱᲁ(alertDialogCreate, b));
                                                alertDialogCreate.show();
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
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1433879671476224L).concat(viewInflate.getResources().getResourceName(i)));
    }

    public abstract void ᛲᛴᲁᛷ(Throwable th);

    public abstract void ᲇᲈᛱᛵ(ᛶᛴᛲᲀ r1);
}
