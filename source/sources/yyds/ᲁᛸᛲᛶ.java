package yyds;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲁᛸᛲᛶ {
    public MediaPlayer ᛱᛸᛷᛸ;
    public final TextView ᛲᛲᛸᲈ;
    public final TextView ᛲᛴᲁᛷ;
    public final TextView ᛲᲀᛳᛶ;
    public boolean ᛲᲁᛷᛶ;
    public boolean ᛳᛱᲈᛳ;
    public final ConcurrentHashMap ᛳᲁᲇ;
    public final TextView ᛳᲈᲁᛲ;
    public final TextView ᛴᛱᛲᛵ;
    public boolean ᛴᛸᲁᛷ;
    public long ᛵᛱᛲᛴ;
    public final LinearLayout ᛵᛷᛶ;
    public final ᛲᲁᲇᛱ ᛵᛸᛵᛴ;
    public final LinearLayout ᛵᲇᛴᲇ;
    public final ImageView ᛶᛱᛳᛸ;
    public ᛶᛱᛷᛱ ᛶᛱᛸᛲ;
    public final ImageView ᛶᛲᲁᲀ;
    public long ᛶᛲᲈᲈ;
    public final Context ᛶᛴᛵᲁ;
    public String ᛶᛵ;
    public File ᛶᛷᛷᛶ;
    public ᲈᛱᲇᛲ ᛶᲈᛸ;
    public ᛲᛶᛵᛴ ᛷᲀᛴᛱ;
    public boolean ᛷᲀᛸᛶ;
    public boolean ᛷᲇᛲᛷ;
    public final EditText ᛷᲈᛸᲀ;
    public final LinearLayout ᛸᛲᛵᲁ;
    public List ᛸᛲᲁᲀ;
    public final ImageView ᛸᛳᛱᛷ;
    public final Spinner ᛸᛳᛶᲁ;
    public final LinearLayout ᛸᛴᲈᛳ;
    public Long ᲀᛱᛶ;
    public final LinearLayout ᲀᛵᛵᲁ;
    public ᛶᲀᲇᲁ ᲀᲈᛳᲁ;
    public ᛲᛶᛵᛴ ᲁᛱᲀᲈ;
    public final TextView ᲁᛱᲇᛳ;
    public List ᲁᛳᛵᲀ;
    public final TextView ᲁᛵᛵᛶ;
    public final EditText ᲁᛵᲀᛵ;
    public final ImageView ᲁᲈᛳᛸ;
    public final TextView ᲁᲈᲁᛶ;
    public boolean ᲇᛱᲈᛵ;
    public final ᛶᲇᛸᛵ ᲇᛲᛲᛳ;
    public ᛲᛶᛵᛴ ᲇᛳᛸᛱ;
    public int ᲇᛵᲀᛷ = -1;
    public final TextView ᲇᛸᛵᛶ;
    public final Long ᲇᲀᛴᛸ;
    public final LinearLayout ᲇᲈᛱᛵ;
    public final SeekBar ᲇᲈᛷᲈ;
    public final LinearLayout ᲈᛴᛱᲇ;
    public final Dialog ᲈᛵᲇᛶ;
    public final TextView ᲈᛶᛱᛳ;

    public ᲁᛸᛲᛶ(Context context, Dialog dialog, ᛶᲇᛸᛵ r22, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, ImageView imageView, LinearLayout linearLayout2, TextView textView5, EditText editText, ImageView imageView2, ImageView imageView3, ImageView imageView4, TextView textView6, TextView textView7, LinearLayout linearLayout3, LinearLayout linearLayout4, ImageView imageView5, ImageView imageView6, Spinner spinner, EditText editText2, TextView textView8, LinearLayout linearLayout5, TextView textView9, LinearLayout linearLayout6, LinearLayout linearLayout7, ImageView imageView7, SeekBar seekBar, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, Long l) {
        byte b;
        this.ᛶᛴᛵᲁ = context;
        this.ᲈᛵᲇᛶ = dialog;
        this.ᲇᛲᛲᛳ = r22;
        this.ᛸᛲᛵᲁ = linearLayout;
        this.ᲇᛸᛵᛶ = textView;
        this.ᛴᛱᛲᛵ = textView2;
        this.ᛲᛲᛸᲈ = textView3;
        this.ᲁᲈᲁᛶ = textView4;
        this.ᛸᛳᛱᛷ = imageView;
        this.ᲀᛵᛵᲁ = linearLayout2;
        this.ᛷᲈᛸᲀ = editText;
        this.ᲁᲈᛳᛸ = imageView2;
        this.ᛶᛲᲁᲀ = imageView3;
        this.ᲁᛱᲇᛳ = textView6;
        this.ᛲᛴᲁᛷ = textView7;
        this.ᲇᲈᛱᛵ = linearLayout3;
        this.ᛵᛷᛶ = linearLayout4;
        this.ᛸᛳᛶᲁ = spinner;
        this.ᲁᛵᲀᛵ = editText2;
        this.ᲈᛶᛱᛳ = textView8;
        this.ᛵᲇᛴᲇ = linearLayout5;
        this.ᛸᛴᲈᛳ = linearLayout6;
        this.ᲈᛴᛱᲇ = linearLayout7;
        this.ᛶᛱᛳᛸ = imageView7;
        this.ᲇᲈᛷᲈ = seekBar;
        this.ᛳᲈᲁᛲ = textView10;
        this.ᛲᲀᛳᛶ = textView11;
        this.ᲁᛵᛵᛶ = textView13;
        this.ᲇᲀᛴᛸ = l;
        ᛸᛶᲇᲇ r14 = ᲈᛳᛷᛷ.ᛸᛲᛵᲁ();
        ᛳᛶᲈᲇ r15 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
        ᛲᲁᲇᛱ r16 = ᲀᛷᛷᛱ.ᛶᛴᛵᲁ(ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(r14, ᛲᲀᛷᛲ.ᛶᛴᛵᲁ.ᲀᛵᛵᲁ));
        this.ᛵᛸᛵᛴ = r16;
        ᛶᛳᛲᲇ r17 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        this.ᲁᛳᛵᲀ = r17;
        this.ᛴᛸᲁᛷ = true;
        this.ᛳᲁᲇ = new ConcurrentHashMap();
        this.ᛶᛱᛸᛲ = ᛶᛱᛷᛱ.ᛴᛱᛲᛵ;
        this.ᛸᛲᲁᲀ = r17;
        if (l == null) {
            textView14.setVisibility(8);
            b = 0;
        } else {
            textView14.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-104286645653504L) + (l.longValue() / 1000) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-104321005391872L));
            b = 0;
            textView14.setVisibility(0);
        }
        textView6.setOnClickListener(new ᛳᛵᛶᛴ(this, (byte) 1));
        textView7.setOnClickListener(new ᛳᛵᛶᛴ(this, (byte) 2));
        if (editText != null) {
            editText.addTextChangedListener(new ᛶᛲᲁᛵ(this, b));
        }
        if (imageView2 != null) {
            imageView2.setOnClickListener(new ᛳᛵᛶᛴ(this, (byte) 11));
        }
        ᲁᛵᲀᛵ();
        byte b2 = 3;
        if (textView5 != null) {
            textView5.setOnClickListener(new ᛳᛵᛶᛴ(this, b2));
        }
        if (imageView4 != null) {
            imageView4.setOnClickListener(new ᛳᛵᛶᛴ(this, (byte) 4));
        }
        if (imageView3 != null) {
            imageView3.setOnClickListener(new ᛳᛵᛶᛴ(this, (byte) 5));
        }
        imageView5.setOnClickListener(new ᛳᛵᛶᛴ(this, (byte) 6));
        imageView5.setOnLongClickListener(new ᛴᲀᲈᲀ(this, (byte) 0));
        imageView6.setOnClickListener(new ᛳᛵᛶᛴ(this, (byte) 7));
        editText2.addTextChangedListener(new ᛶᛲᲁᛵ(this, (byte) 1));
        textView9.setOnClickListener(new ᛳᛵᛶᛴ(this, (byte) 8));
        imageView7.setOnClickListener(new ᛳᛵᛶᛴ(this, (byte) 9));
        byte b3 = 0;
        seekBar.setOnSeekBarChangeListener(new ᛲᛱᲀᛱ(this, b3));
        textView12.setOnClickListener(new ᛳᛵᛶᛴ(this, (byte) 10));
        ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, r16, new ᲈᛲᛷᛵ(this, null, b3));
        ᛸᛳᛶᲁ();
    }

    public static ArrayList ᛲᛲᛸᲈ(String str) {
        List<String> list = ᛷᛶᲈᛳ.ᛵᛵᛴ(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString(), new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-105231538458624L)}, 6);
        ArrayList arrayList = new ArrayList();
        for (String str2 : list) {
            Pattern patternCompile = Pattern.compile(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-105240128393216L));
            String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str2).toString();
            ᲀᲈᲈᛴ r1 = ᛶᛵᲈ.ᛷᲈᛸᲀ(patternCompile.matcher(string), 0, string);
            ᲇᲈᛳᛲ r3 = r1 != null ? new ᲇᲈᛳᛲ((String) ((ᛱᛳᛷᛱ) r1.ᛶᛴᛵᲁ()).get(1), (String) ((ᛱᛳᛷᛱ) r1.ᛶᛴᛵᲁ()).get(2)) : null;
            if (r3 != null) {
                arrayList.add(r3);
            }
        }
        return arrayList;
    }

    public static String ᛸᛲᛵᲁ(int i) {
        int i2 = i / 1000;
        int i3 = i2 / 60;
        return ᲁᛸᛵᛴ.ᲁᲈᛳᛸ(new Object[]{Integer.valueOf(i3), Integer.valueOf(i2 % 60)}, 2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106575863222272L), -106618812895232L);
    }

    public final void ᛲᛴᲁᛷ() {
        ᛲᛶᛵᛴ r0 = this.ᲇᛳᛸᛱ;
        if (r0 != null) {
            r0.ᲇᛲᛲᛳ(null);
        }
        this.ᲇᛳᛸᛱ = null;
    }

    public final boolean ᛴᛱᛲᛵ(long j) {
        Long l = this.ᲇᲀᛴᛸ;
        return l == null || j <= l.longValue();
    }

    public final void ᛵᛷᛶ(File file, long j) {
        if (this.ᛷᲀᛸᛶ || this.ᲇᛱᲈᛵ) {
            return;
        }
        ᲀᛵᛵᲁ(true);
        ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, this.ᛵᛸᛵᛴ, new ᛵᛲᛷᛴ(j, file, this, null));
    }

    public final void ᛶᛲᲁᲀ(final File file, final long j) {
        if (this.ᲇᛱᲈᛵ || this.ᲇᲀᛴᛸ == null || j <= 0) {
            return;
        }
        final ᛸᛲᲁᲀ r1 = new ᛸᛲᲁᲀ((Object) this, (byte) 2);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356147822858240L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356182182596608L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356229427236864L);
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        final Context context = this.ᛶᛴᛵᲁ;
        ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(1711800492);
        linearLayout.setPadding(ᛱᲇᛵ.ᲀᛵᛵᲁ(context, 20), ᛱᲇᛵ.ᲀᛵᛵᲁ(context, 14), ᛱᲇᛵ.ᲀᛵᛵᲁ(context, 20), ᛱᲇᛵ.ᲀᛵᛵᲁ(context, 20));
        View view = ᛱᲇᛵ.ᛸᛳᛶᲁ(context, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356276671877120L), 18.0f, 1711669495, true);
        TextView textView = ᛱᲇᛵ.ᛸᛳᛶᲁ(context, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356298146713600L) + 30 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356328211484672L), 13.0f, 1711669520, false);
        textView.setBackgroundResource(1711800415);
        textView.setPadding(ᛱᲇᛵ.ᲀᛵᛵᲁ(context, 10), ᛱᲇᛵ.ᲀᛵᛵᲁ(context, 8), ᛱᲇᛵ.ᲀᛵᛵᲁ(context, 10), ᛱᲇᛵ.ᲀᛵᛵᲁ(context, 8));
        final TextView textView2 = ᛱᲇᛵ.ᛸᛳᛶᲁ(context, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356405520896000L), 15.0f, 1711669495, true);
        final TextView textView3 = ᛱᲇᛵ.ᛸᛳᛶᲁ(context, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356409815863296L), 13.0f, 1711669509, false);
        final SeekBar seekBar = new SeekBar(context);
        final TextView textView4 = ᛱᲇᛵ.ᛸᛳᛶᲁ(context, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356431290699776L), 13.0f, 1711669509, false);
        final SeekBar seekBar2 = new SeekBar(context);
        final TextView textView5 = ᛱᲇᛵ.ᛸᛳᛶᲁ(context, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356452765536256L), 14.0f, 1711669495, true);
        textView5.setGravity(17);
        textView5.setBackgroundResource(1711800592);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        final TextView textView6 = ᛱᲇᛵ.ᛸᛳᛶᲁ(context, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356474240372736L), 15.0f, 1711669495, true);
        textView6.setGravity(17);
        textView6.setBackgroundResource(1711800592);
        final TextView textView7 = ᛱᲇᛵ.ᛸᛳᛶᲁ(context, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356487125274624L), 15.0f, R.color.white, true);
        textView7.setGravity(17);
        textView7.setBackgroundResource(1711800586);
        linearLayout.addView(view);
        linearLayout.addView(textView, ᛱᲇᛵ.ᲁᛵᲀᛵ(context, 10, null));
        linearLayout.addView(textView2, ᛱᲇᛵ.ᲁᛵᲀᛵ(context, 18, null));
        linearLayout.addView(textView3, ᛱᲇᛵ.ᲁᛵᲀᛵ(context, 14, null));
        linearLayout.addView(seekBar, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(textView4, ᛱᲇᛵ.ᲁᛵᲀᛵ(context, 12, null));
        linearLayout.addView(seekBar2, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(textView5, ᛱᲇᛵ.ᲁᛵᲀᛵ(context, 16, 38));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, ᛱᲇᛵ.ᲀᛵᛵᲁ(context, 44), 1.0f);
        layoutParams.setMarginStart(ᛱᲇᛵ.ᲀᛵᛵᲁ(context, 0));
        linearLayout2.addView(textView6, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, ᛱᲇᛵ.ᲀᛵᛵᲁ(context, 44), 1.0f);
        layoutParams2.setMarginStart(ᛱᲇᛵ.ᲀᛵᛵᲁ(context, 10));
        linearLayout2.addView(textView7, layoutParams2);
        linearLayout.addView(linearLayout2, ᛱᲇᛵ.ᲁᛵᲀᛵ(context, 14, 44));
        final Dialog dialog = new Dialog(context, R.style.Theme.Translucent.NoTitleBar);
        dialog.setContentView(linearLayout);
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        ᛸᛶᲇᲇ r0 = ᲈᛳᛷᛷ.ᛸᛲᛵᲁ();
        ᛳᛶᲈᲇ r5 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
        final ᛲᲁᲇᛱ r2 = ᲀᛷᛷᛱ.ᛶᛴᛵᲁ(ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(r0, ᛲᲀᛷᛲ.ᛶᛴᛵᲁ.ᲀᛵᛵᲁ));
        final Handler handler = new Handler(Looper.getMainLooper());
        final ᛶᲀᛳᛲ r10 = new ᛶᲀᛳᛲ();
        final ᛶᲀᛳᛲ r12 = new ᛶᲀᛳᛲ();
        final ᲇᲇᛱᛱ r3 = new ᲇᲇᛱᛱ();
        int i = (int) ((j - 30000) / 1000);
        if (i < 0) {
            i = 0;
        }
        seekBar.setMax(i);
        seekBar2.setMax(29);
        seekBar2.setProgress(29);
        ᛱᲇᛵ.ᛵᛷᛶ(j, seekBar, textView2, textView3, textView4, seekBar2);
        final byte b = 0;
        ᛷᛲᲁᛶ r16 = new ᛷᛲᲁᛶ() { // from class: yyds.ᛶᲁᛸᲀ
            @Override // yyds.ᛷᛲᲁᛶ
            public final Object ᲈᛵᲇᛶ() {
                byte b2 = b;
                ᛲᛱᛴᲀ r4 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                TextView textView8 = textView5;
                ᛶᲀᛳᛲ r6 = r10;
                Handler handler2 = handler;
                ᛶᲀᛳᛲ r7 = r12;
                switch (b2) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ᛱᲇᛵ.ᲇᲈᛱᛵ(r7, handler2, r6, textView8);
                        ᛱᲇᛵ.ᛵᛷᛶ(j, seekBar, textView2, textView3, textView4, seekBar2);
                        break;
                    default:
                        ᛱᲇᛵ.ᲇᲈᛱᛵ(r7, handler2, r6, textView8);
                        ᛱᲇᛵ.ᛵᛷᛶ(j, seekBar, textView2, textView3, textView4, seekBar2);
                        break;
                }
                return r4;
            }
        };
        byte b2 = 1;
        seekBar.setOnSeekBarChangeListener(new ᛲᛱᲀᛱ(r16, b2));
        final byte b3 = 1;
        seekBar2.setOnSeekBarChangeListener(new ᛲᛱᲀᛱ(new ᛷᛲᲁᛶ() { // from class: yyds.ᛶᲁᛸᲀ
            @Override // yyds.ᛷᛲᲁᛶ
            public final Object ᲈᛵᲇᛶ() {
                byte b4 = b3;
                ᛲᛱᛴᲀ r4 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                TextView textView8 = textView5;
                ᛶᲀᛳᛲ r6 = r10;
                Handler handler2 = handler;
                ᛶᲀᛳᛲ r7 = r12;
                switch (b4) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ᛱᲇᛵ.ᲇᲈᛱᛵ(r7, handler2, r6, textView8);
                        ᛱᲇᛵ.ᛵᛷᛶ(j, seekBar, textView2, textView3, textView4, seekBar2);
                        break;
                    default:
                        ᛱᲇᛵ.ᲇᲈᛱᛵ(r7, handler2, r6, textView8);
                        ᛱᲇᛵ.ᛵᛷᛶ(j, seekBar, textView2, textView3, textView4, seekBar2);
                        break;
                }
                return r4;
            }
        }, b2));
        textView5.setOnClickListener(new ᲁᛴᛷᛴ(r10, r12, handler, textView5, seekBar, seekBar2, file, dialog, (byte) 0));
        textView6.setOnClickListener(new ᛶᛱᛳᛸ(dialog, (byte) 2));
        textView7.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛵᲇᛴᛴ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ᲇᲇᛱᛱ r9 = r3;
                if (r9.ᛴᛱᛲᛵ) {
                    return;
                }
                r9.ᛴᛱᛲᛵ = true;
                ᛱᲇᛵ.ᲇᲈᛱᛵ(r12, handler, r10, textView5);
                Dialog dialog2 = dialog;
                dialog2.setCancelable(false);
                dialog2.setCanceledOnTouchOutside(false);
                TextView textView8 = textView6;
                textView8.setEnabled(false);
                TextView textView9 = textView7;
                textView9.setEnabled(false);
                textView9.setAlpha(0.6f);
                textView9.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356796362919936L));
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, r2, new ᛵᛴᛳᛶ(dialog2, file, context, ((long) seekBar.getProgress()) * 1000, (((long) seekBar2.getProgress()) + 1) * 1000, r1, r9, textView8, textView9, null));
            }
        });
        dialog.setOnDismissListener(new ᛳᲀᲇ(r2, r12, handler, r10, textView5));
        dialog.show();
        Window window2 = dialog.getWindow();
        if (window2 != null) {
            window2.setGravity(80);
            window2.setLayout(-1, -2);
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            attributes.gravity = 80;
            attributes.dimAmount = 0.32f;
            window2.setAttributes(attributes);
            window2.addFlags(2);
        }
    }

    public final void ᛶᛴᛵᲁ() {
        ᲈᛶᲇᛷ.ᛶᛴᛵᲁ().remove(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-104471329247232L));
        ᲈᛶᲇᛷ.ᛶᛴᛵᲁ().remove(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-104570113495040L));
        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-104668897742848L));
        ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, this.ᛵᛸᛵᛴ, new ᲈᛲᛷᛵ(this, null, (byte) 0));
    }

    public final void ᛷᲈᛸᲀ(String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107091259297792L);
        if (this.ᲇᛱᲈᛵ) {
            return;
        }
        long j = this.ᛵᛱᛲᛴ + 1;
        this.ᛵᛱᛲᛴ = j;
        this.ᛶᛲᲈᲈ++;
        ᲁᛱᲇᛳ();
        ᲈᛱᲇᛲ r0 = this.ᛶᲈᛸ;
        if (r0 != null) {
            r0.ᲀᛵᛵᲁ(-1);
        }
        this.ᛶᛵ = str;
        TextView textView = this.ᲇᛸᛵᛶ;
        textView.setText(str);
        byte b = 0;
        textView.setOnClickListener(new ᛳᛵᛶᛴ(this, b));
        textView.setOnLongClickListener(new ᛷᛳᛸᛲ(str, this, b));
        LinearLayout linearLayout = this.ᲀᛵᛵᲁ;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        this.ᲇᛲᛲᛳ.setVisibility(8);
        this.ᛸᛲᛵᲁ.setVisibility(8);
        this.ᛴᛱᛲᛵ.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107134208970752L));
        ᛲᛶᛵᛴ r1 = this.ᲁᛱᲀᲈ;
        if (r1 != null) {
            r1.ᲇᛲᛲᛳ(null);
        }
        this.ᲁᛱᲀᲈ = ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, this.ᛵᛸᛵᛴ, new ᛵᛲᛷᛴ(this, j, str, null, (byte) 4));
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0077 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final long ᛸᛳᛱᛷ(File file) throws Throwable {
        MediaMetadataRetriever mediaMetadataRetriever;
        Exception e;
        Long l;
        String absolutePath = file.getAbsolutePath();
        ConcurrentHashMap concurrentHashMap = this.ᛳᲁᲇ;
        Long l2 = (Long) concurrentHashMap.get(absolutePath);
        if (l2 != null) {
            return l2.longValue();
        }
        long jLongValue = 0;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        try {
            try {
                mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                    String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                    if (strExtractMetadata != null && (l = ᲇᛱᛴᛱ.ᛶᛵ(10, strExtractMetadata)) != null) {
                        jLongValue = l.longValue();
                    }
                } catch (Exception e2) {
                    e = e2;
                    String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106335345053696L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, e);
                    if (mediaMetadataRetriever != null) {
                    }
                    concurrentHashMap.putIfAbsent(file.getAbsolutePath(), Long.valueOf(jLongValue));
                    return jLongValue;
                }
            } catch (Throwable th) {
                th = th;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                if (mediaMetadataRetriever2 != null) {
                    try {
                        mediaMetadataRetriever2.release();
                    } catch (Throwable unused) {
                    }
                }
                throw th;
            }
        } catch (Exception e3) {
            mediaMetadataRetriever = null;
            e = e3;
        } catch (Throwable th2) {
            th = th2;
            if (mediaMetadataRetriever2 != null) {
                mediaMetadataRetriever2.release();
            }
            throw th;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable unused2) {
        }
        concurrentHashMap.putIfAbsent(file.getAbsolutePath(), Long.valueOf(jLongValue));
        return jLongValue;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0067  */
    public final void ᛸᛳᛶᲁ() {
        File file;
        Long l;
        Long l2;
        int iOrdinal = this.ᛶᛱᛸᛲ.ordinal();
        boolean z = false;
        if (iOrdinal == 0) {
            ᲈᛱᲇᛲ r0 = this.ᛶᲈᛸ;
            if (r0 != null && (file = r0.ᛷᲈᛸᲀ) != null && file.exists() && file.isFile() && (this.ᲇᲀᛴᛸ == null || ((l = (Long) this.ᛳᲁᲇ.get(file.getAbsolutePath())) != null && ᛴᛱᛲᛵ(l.longValue())))) {
                z = true;
            }
        } else {
            if (iOrdinal != 1) {
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return;
            }
            File file2 = this.ᛶᛷᛷᛶ;
            if (file2 != null && file2.exists() && file2.isFile() && file2.length() > 0 && (l2 = this.ᲀᛱᛶ) != null && l2.longValue() > 0) {
                z = true;
            }
        }
        TextView textView = this.ᲁᲈᲁᛶ;
        textView.setEnabled(z);
        textView.setAlpha(z ? 1.0f : 0.45f);
    }

    public final void ᲀᛵᛵᲁ(boolean z) {
        this.ᛷᲀᛸᛶ = z;
        boolean z2 = !z;
        Dialog dialog = this.ᲈᛵᲇᛶ;
        dialog.setCancelable(z2);
        dialog.setCanceledOnTouchOutside(z2);
        TextView textView = this.ᛲᛲᛸᲈ;
        textView.setEnabled(z2);
        textView.setAlpha(z ? 0.45f : 1.0f);
        ImageView imageView = this.ᛸᛳᛱᛷ;
        imageView.setEnabled(z2);
        imageView.setAlpha(z ? 0.45f : 1.0f);
        TextView textView2 = this.ᲁᲈᲁᛶ;
        if (!z) {
            textView2.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107379022106624L));
            ᛸᛳᛶᲁ();
        } else {
            textView2.setEnabled(false);
            textView2.setAlpha(0.6f);
            textView2.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107344662368256L));
        }
    }

    public final void ᲁᛱᲇᛳ() {
        ᛲᛴᲁᛷ();
        this.ᛷᲇᛲᛷ = false;
        this.ᛲᲁᛷᛶ = false;
        MediaPlayer mediaPlayer = this.ᛱᛸᛷᛸ;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.setOnPreparedListener(null);
                mediaPlayer.setOnCompletionListener(null);
                mediaPlayer.setOnErrorListener(null);
                mediaPlayer.reset();
            } catch (Throwable unused) {
            }
            try {
                mediaPlayer.release();
            } catch (Throwable unused2) {
            }
        }
        this.ᛱᛸᛷᛸ = null;
        this.ᲇᛵᲀᛷ = -1;
        ᲈᛱᲇᛲ r2 = this.ᛶᲈᛸ;
        if (r2 != null) {
            r2.ᛸᛳᛱᛷ(-1);
        }
    }

    public final void ᲁᛵᲀᛵ() {
        ImageView imageView = this.ᛶᛲᲁᲀ;
        if (imageView != null) {
            imageView.setContentDescription(this.ᛴᛸᲁᛷ ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106670352502784L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106704712241152L));
        }
        if (imageView != null) {
            imageView.setImageResource(this.ᛴᛸᲁᛷ ? 1711800646 : 1711800645);
        }
    }

    public final void ᲁᲈᛳᛸ() {
        Long l = this.ᲇᲀᛴᛸ;
        if (l != null) {
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-104381134934016L) + (l.longValue() / 1000) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-104415494672384L));
        }
    }

    public final void ᲁᲈᲁᛶ() {
        if (this.ᲇᛱᲈᛵ) {
            return;
        }
        this.ᲇᛱᲈᛵ = true;
        ᛲᛶᛵᛴ r0 = this.ᛷᲀᛴᛱ;
        if (r0 != null) {
            r0.ᲇᛲᛲᛳ(null);
        }
        ᛲᛶᛵᛴ r1 = this.ᲁᛱᲀᲈ;
        if (r1 != null) {
            r1.ᲇᛲᛲᛳ(null);
        }
        ᛲᛶᛵᛴ r2 = this.ᲇᛳᛸᛱ;
        if (r2 != null) {
            r2.ᲇᛲᛲᛳ(null);
        }
        ᲁᛱᲇᛳ();
        ᲈᛱᲇᛲ r3 = this.ᛶᲈᛸ;
        if (r3 != null) {
            ᲀᛷᛷᛱ.ᛷᲈᛸᲀ(r3.ᲁᲈᛳᛸ, null);
        }
        this.ᛶᲈᛸ = null;
        ᲀᛷᛷᛱ.ᛷᲈᛸᲀ(this.ᛵᛸᛵᛴ, null);
    }

    public final void ᲇᛲᛲᛳ(String str) {
        List<ᛵᛶᛷᲁ> list;
        int i;
        int i2;
        LinearLayout linearLayout = this.ᲀᛵᛵᲁ;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            int i3 = 0;
            if (str.length() == 0) {
                list = this.ᲁᛳᛵᲀ;
            } else {
                Locale locale = Locale.ROOT;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106743366946816L);
                String lowerCase = str.toLowerCase(locale);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106764841783296L);
                List list2 = this.ᲁᛳᛵᲀ;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list2) {
                    String name = ((ᛵᛶᛷᲁ) obj).ᛶᛴᛵᲁ.getName();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106837856227328L);
                    Locale locale2 = Locale.ROOT;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106893690802176L);
                    String lowerCase2 = name.toLowerCase(locale2);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106915165638656L);
                    if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(lowerCase2, lowerCase, false)) {
                        arrayList.add(obj);
                    }
                }
                list = arrayList;
            }
            String str2 = this.ᛶᛵ;
            if (str2 == null) {
                str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106988180082688L);
            }
            File file = new File(str2);
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (!((ᛵᛶᛷᲁ) it.next()).ᲈᛵᲇᛶ && (i = i + 1) < 0) {
                        ᛸᲁᛴᛵ.ᛷᲀᛴᛱ();
                        throw null;
                    }
                }
            } else {
                i = 0;
            }
            if (list == null || !list.isEmpty()) {
                i2 = 0;
                for (ᛵᛶᛷᲁ r6 : list) {
                    if (r6.ᲈᛵᲇᛶ) {
                        String absolutePath = r6.ᛶᛴᛵᲁ.getAbsolutePath();
                        File parentFile = file.getParentFile();
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(absolutePath, parentFile != null ? parentFile.getAbsolutePath() : null) && (i2 = i2 + 1) < 0) {
                            ᛸᲁᛴᛵ.ᛷᲀᛴᛱ();
                            throw null;
                        }
                    }
                }
            } else {
                i2 = 0;
            }
            boolean zIsEmpty = list.isEmpty();
            TextView textView = this.ᛴᛱᛲᛵ;
            LinearLayout linearLayout2 = this.ᛸᛲᛵᲁ;
            ᛶᲇᛸᛵ r7 = this.ᲇᛲᛲᛳ;
            if (zIsEmpty) {
                r7.setVisibility(8);
                linearLayout2.setVisibility(0);
                textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106992475049984L));
            } else {
                r7.setVisibility(0);
                linearLayout2.setVisibility(8);
                StringBuilder sb = new StringBuilder();
                if (i2 > 0) {
                    sb.append(i2 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107013949886464L));
                }
                if (i > 0) {
                    if (i2 > 0) {
                        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107035424722944L));
                    }
                    sb.append(i + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107052604592128L));
                }
                if (i2 == 0 && i == 0) {
                    sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107069784461312L));
                }
                textView.setText(sb.toString());
            }
            ᲈᛱᲇᛲ r0 = this.ᛶᲈᛸ;
            if (r0 != null) {
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-351921575038976L);
                File file2 = r0.ᛷᲈᛸᲀ;
                ArrayList arrayList2 = r0.ᲈᛵᲇᛶ;
                arrayList2.clear();
                arrayList2.addAll(list);
                if (file2 == null) {
                    i3 = -1;
                    break;
                }
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        i3 = -1;
                        break;
                    }
                    ᛵᛶᛷᲁ r4 = (ᛵᛶᛷᲁ) it2.next();
                    if (!r4.ᲈᛵᲇᛶ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r4.ᛶᛴᛵᲁ.getAbsolutePath(), file2.getAbsolutePath())) {
                        break;
                    } else {
                        i3++;
                    }
                }
                r0.ᲀᛵᛵᲁ = i3;
                r0.ᛸᛳᛱᛷ = -1;
                r0.ᲇᛲᛲᛳ();
            }
            ᛸᛳᛶᲁ();
        }
    }

    public final void ᲇᛸᛵᛶ(File file) {
        ᲁᛱᲇᛳ();
        byte b = 0;
        this.ᛲᲁᛷᛶ = false;
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.ᛱᛸᛷᛸ = mediaPlayer;
        try {
            mediaPlayer.setOnPreparedListener(new ᛵᛷᛲᛸ(this, b));
            byte b2 = 1;
            mediaPlayer.setOnCompletionListener(new ᛲᛴᛱ(this, mediaPlayer, b2));
            mediaPlayer.setOnErrorListener(new ᛷᲁᲁᲁ(this, b2));
            mediaPlayer.setDataSource(file.getAbsolutePath());
            mediaPlayer.prepareAsync();
            this.ᛶᛱᛳᛸ.setImageResource(1711800700);
            this.ᛷᲇᛲᛷ = false;
            this.ᛳᲈᲁᛲ.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106373999759360L));
            this.ᛲᲀᛳᛶ.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106399769563136L));
            this.ᲇᲈᛷᲈ.setProgress(0);
        } catch (Exception e) {
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106425539366912L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, e);
            this.ᛲᲁᛷᛶ = false;
            try {
                mediaPlayer.release();
            } catch (Throwable unused) {
            }
            if (this.ᛱᛸᛷᛸ == mediaPlayer) {
                this.ᛱᛸᛷᛸ = null;
            }
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106464194072576L));
        }
    }

    public final void ᲇᲈᛱᛵ(ᛶᛱᛷᛱ r14) {
        if (this.ᛷᲀᛸᛶ) {
            return;
        }
        this.ᛶᛱᛸᛲ = r14;
        int iOrdinal = r14.ordinal();
        LinearLayout linearLayout = this.ᛵᛷᛶ;
        LinearLayout linearLayout2 = this.ᲇᲈᛱᛵ;
        TextView textView = this.ᛲᛴᲁᛷ;
        Context context = this.ᛶᛴᛵᲁ;
        TextView textView2 = this.ᲁᛱᲇᛳ;
        if (iOrdinal == 0) {
            linearLayout2.setVisibility(0);
            linearLayout.setVisibility(8);
            textView2.setBackgroundResource(1711800445);
            textView2.setTextColor(context.getResources().getColor(R.color.white, null));
            textView.setBackgroundResource(1711800446);
            textView.setTextColor(context.getResources().getColor(1711669351, null));
        } else {
            if (iOrdinal != 1) {
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return;
            }
            linearLayout2.setVisibility(8);
            linearLayout.setVisibility(0);
            textView2.setBackgroundResource(1711800446);
            textView2.setTextColor(context.getResources().getColor(1711669351, null));
            textView.setBackgroundResource(1711800445);
            textView.setTextColor(context.getResources().getColor(R.color.white, null));
        }
        ᛸᛳᛶᲁ();
    }

    public final void ᲈᛵᲇᛶ(File file) {
        Object obj;
        Dialog dialog = this.ᲈᛵᲇᛶ;
        if (this.ᲇᛱᲈᛵ) {
            file.delete();
            return;
        }
        try {
            ᛶᲀᲇᲁ r1 = this.ᲀᲈᛳᲁ;
            if (r1 != null) {
                r1.ᛴᛱᛲᛵ(file, dialog);
                obj = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            } else {
                obj = null;
            }
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        if (!(obj instanceof ᛴᲇᛴᛶ)) {
            if (dialog.isShowing()) {
                dialog.dismiss();
            } else {
                ᲁᲈᲁᛶ();
            }
        }
        Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
        if (th2 != null) {
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107258763022336L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th2);
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107297417728000L));
            ᲀᛵᛵᲁ(false);
        }
    }
}
