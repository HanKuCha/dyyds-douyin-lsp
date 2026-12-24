package yyds;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.media.MediaPlayer;
import android.os.Handler;
import android.util.Base64;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛱᲇᛵ implements ᛱᛶᛸᲀ, ᛶᛵᛵᛶ, ᛳᛶᛸᛴ, ᛴᛲᛳᛷ, ᛳᲁᛶᛴ, ᛳᲁᛶᲁ, ᛱᲇᛷᛷ, ᛷᲇᛷᲈ, ᛲᛸᲁᛷ {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public static final ᛱᲇᛵ ᛲᛲᛸᲈ = new ᛱᲇᛵ((byte) 2);
    public static final /* synthetic */ ᛱᲇᛵ ᲁᲈᲁᛶ = new ᛱᲇᛵ((byte) 3);
    public static final ᛱᲇᛵ ᛸᛳᛱᛷ = new ᛱᲇᛵ((byte) 4);
    public static final ᛱᲇᛵ ᲀᛵᛵᲁ = new ᛱᲇᛵ((byte) 5);
    public static final ᛱᲇᛵ ᛷᲈᛸᲀ = new ᛱᲇᛵ((byte) 6);
    public static final /* synthetic */ ᛱᲇᛵ ᲁᲈᛳᛸ = new ᛱᲇᛵ((byte) 7);
    public static final ᛱᲇᛵ ᛶᛲᲁᲀ = new ᛱᲇᛵ((byte) 8);
    public static final ᛱᲇᛵ ᲁᛱᲇᛳ = new ᛱᲇᛵ((byte) 9);
    public static final ᛱᲇᛵ ᛲᛴᲁᛷ = new ᛱᲇᛵ((byte) 10);
    public static final ᛱᲇᛵ ᲇᲈᛱᛵ = new ᛱᲇᛵ((byte) 12);
    public static final ᛱᲇᛵ ᛵᛷᛶ = new ᛱᲇᛵ((byte) 13);
    public static final ᲁᛷᛷᛲ ᛸᛳᛶᲁ = new ᲁᛷᛷᛲ();

    public ᛱᲇᛵ(ᲈᛲᛵᛷ r1) {
        this.ᛴᛱᛲᛵ = (byte) 15;
        ᛵᛳᛸᲀ.ᛶᛴᛵᲁ.getClass();
    }

    public static GradientDrawable ᛲᛴᲁᛷ(int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(i2);
        return gradientDrawable;
    }

    public static final void ᛵᛷᛶ(long j, SeekBar seekBar, TextView textView, TextView textView2, TextView textView3, SeekBar seekBar2) {
        long progress = (((long) seekBar2.getProgress()) + 1) * 1000;
        int i = (int) ((j - progress) / 1000);
        if (i < 0) {
            i = 0;
        }
        if (seekBar.getMax() != i) {
            seekBar.setMax(i);
        }
        if (seekBar.getProgress() > i) {
            seekBar.setProgress(i);
        }
        long progress2 = ((long) seekBar.getProgress()) * 1000;
        textView.setText(ᲁᲈᛳᛸ(progress2) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356628859195392L) + ᲁᲈᛳᛸ(progress2 + progress) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356646039064576L) + ᲁᲈᛳᛸ(progress) + ')');
        textView2.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356663218933760L).concat(ᲁᲈᛳᛸ(progress2)));
        textView3.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356688988737536L).concat(ᲁᲈᛳᛸ(progress)));
    }

    public static ᲀᛴᲁ ᛶᛲᲁᲀ(ᲇᲀᛶᛲ[] r7, float f) {
        ArrayList arrayList = new ArrayList(r7.length);
        for (ᲇᲀᛶᛲ r0 : r7) {
            ᲀᛷᛳᲇ r4 = (ᲀᛷᛳᲇ) r0.ᛲᛲᛸᲈ;
            long j = r4.ᛶᛴᛵᲁ;
            arrayList.add(r4);
        }
        ArrayList arrayList2 = new ArrayList(r7.length);
        for (ᲇᲀᛶᛲ r1 : r7) {
            arrayList2.add(Float.valueOf(((Number) r1.ᛴᛱᛲᛵ).floatValue()));
        }
        return new ᲀᛴᲁ(arrayList, arrayList2, f);
    }

    public static String ᛷᲈᛸᲀ(long j) {
        if (j <= 0) {
            return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-386994277978112L);
        }
        String[] strArr = {ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-387011457847296L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-387020047781888L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-387032932683776L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-387045817585664L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-387058702487552L)};
        double d = j;
        int i = 0;
        while (d >= 1024.0d && i < 4) {
            d /= 1024.0d;
            i++;
        }
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            return ᲁᛴᛸᛱ.ᛶᛲᲁᲀ(-387071587389440L, sb);
        }
        String str = String.format(Locale.getDefault(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-387084472291328L), Arrays.copyOf(new Object[]{Double.valueOf(d), strArr[i]}, 2));
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-387118832029696L);
        return str;
    }

    public static ByteArrayInputStream ᛸᛳᛱᛷ(String str) {
        if (!str.startsWith("data:image")) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Not a valid image data URL.");
            return null;
        }
        int iIndexOf = str.indexOf(44);
        if (iIndexOf == -1) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Missing comma in data URL.");
            return null;
        }
        if (str.substring(0, iIndexOf).endsWith(";base64")) {
            return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Not a base64 image data URL.");
        return null;
    }

    public static TextView ᛸᛳᛶᲁ(Context context, String str, float f, int i, boolean z) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(f);
        textView.setTextColor(context.getColor(i));
        if (z) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
        return textView;
    }

    public static int ᲀᛵᛵᲁ(Context context, int i) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static LinearLayout.LayoutParams ᲁᛵᲀᛵ(Context context, int i, Integer num) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, num != null ? ᲀᛵᛵᲁ(context, num.intValue()) : -2);
        layoutParams.topMargin = ᲀᛵᛵᲁ(context, i);
        return layoutParams;
    }

    public static String ᲁᲈᛳᛸ(long j) {
        long j2 = j / 1000;
        if (j2 < 0) {
            j2 = 0;
        }
        return ᲁᛸᛵᛴ.ᲁᲈᛳᛸ(new Object[]{Long.valueOf(j2 / 60), Long.valueOf(j2 % 60)}, 2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356512895078400L), -356555844751360L);
    }

    public static void ᲁᲈᲁᛶ(ᛱᲇᛵ r2, Context context, String str, String str2, String str3, int i) {
        if ((i & 2) != 0) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-911435554623488L);
        }
        if ((i & 32) != 0) {
            str3 = null;
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-911220806258688L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-911255165997056L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-911280935800832L);
        Object systemService = context.getSystemService(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-911302410637312L));
        ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (clipboardManager == null) {
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-911379720048640L));
            return;
        }
        clipboardManager.setPrimaryClip(ClipData.newPlainText(str, str2));
        if (str3 == null) {
            str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-911345360310272L);
        }
        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(str3);
        ᲇᲈᲀᛸ r3 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
        ᲇᲈᲀᛸ.ᛶᛲᲁᲀ(context);
    }

    public static final void ᲇᲈᛱᛵ(ᛶᲀᛳᛲ r1, Handler handler, ᛶᲀᛳᛲ r3, TextView textView) {
        Runnable runnable = (Runnable) r1.ᛴᛱᛲᛵ;
        if (runnable != null) {
            handler.removeCallbacks(runnable);
        }
        r1.ᛴᛱᛲᛵ = null;
        MediaPlayer mediaPlayer = (MediaPlayer) r3.ᛴᛱᛲᛵ;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.stop();
            } catch (Throwable unused) {
            }
            try {
                mediaPlayer.release();
            } catch (Throwable unused2) {
            }
        }
        r3.ᛴᛱᛲᛵ = null;
        textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356607384358912L));
    }

    public final boolean equals(Object obj) {
        switch (this.ᛴᛱᛲᛵ) {
            case 8:
                return this == obj;
            default:
                return super.equals(obj);
        }
    }

    public final int hashCode() {
        switch (this.ᛴᛱᛲᛵ) {
            case 8:
                return 1;
            default:
                return super.hashCode();
        }
    }

    public final String toString() {
        switch (this.ᛴᛱᛲᛵ) {
            case 17:
                return "Arrangement#Center";
            default:
                return super.toString();
        }
    }

    public final void ᛲᛲᛸᲈ(Context context, String str, String str2) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-911186446520320L);
        if (str == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
            return;
        }
        ᲁᲈᲁᛶ(this, context, null, str, str2, 26);
    }

    @Override // yyds.ᛸᲇᛲᲀ
    public final void ᛴᛱᛲᛵ(int i, ᛱ r2, int[] iArr, int[] iArr2) {
        ᛳᛲᛵᲁ.ᛶᛱᛳᛸ(i, iArr, iArr2, false);
    }

    @Override // yyds.ᛴᛳᛷᛶ, yyds.ᛸᲇᛲᲀ
    public final float ᛶᛴᛵᲁ() {
        return 0.0f;
    }

    @Override // yyds.ᛴᛳᛷᛶ
    public final void ᛸᛲᛵᲁ(ᛱ r1, int i, int[] iArr, ᲀᲈᲈᲁ r4, int[] iArr2) {
        if (r4 == ᲀᲈᲈᲁ.ᛴᛱᛲᛵ) {
            ᛳᛲᛵᲁ.ᛶᛱᛳᛸ(i, iArr, iArr2, false);
        } else {
            ᛳᛲᛵᲁ.ᛶᛱᛳᛸ(i, iArr, iArr2, true);
        }
    }

    @Override // yyds.ᛱᲇᛷᛷ
    public final ᛲᲇᛶᛲ ᲁᛱᲇᛳ(ᛸᲀᲈᛷ r2) {
        return new ᲀᛵᛷᛴ(new ᛴᛳᛳᛵ((byte) 21), (byte) 0);
    }

    @Override // yyds.ᛶᛵᛵᛶ
    public final ᛷᛲᲁᛶ ᲇᛲᛲᛳ(ᛷᲀᛸᛶ r3) {
        ᛸᲈᛱᛸ r2 = new ᛸᲈᛱᛸ(r3, (byte) 0);
        r3.addOnAttachStateChangeListener(r2);
        return new ᲁᲁᛷᛶ(r3, r2, (byte) 7);
    }

    @Override // yyds.ᛳᲁᛶᲁ
    public final ᛵᛳᛴᛳ ᲇᛸᛵᛶ(ᲁᲈᲁᲈ r1, ᛸᲈᛸᛷ r2) {
        return null;
    }

    @Override // yyds.ᛲᛸᲁᛷ
    public final void ᲈᛵᲇᛶ(Object obj) {
        ((List) obj).clear();
    }

    public /* synthetic */ ᛱᲇᛵ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }
}
