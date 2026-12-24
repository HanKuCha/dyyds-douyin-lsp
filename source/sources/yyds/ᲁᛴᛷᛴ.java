package yyds;

import android.app.Dialog;
import android.content.Context;
import android.media.MediaPlayer;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import com.android.app.CustomRecyclerView;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲁᛴᛷᛴ implements View.OnClickListener {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᛶᛲᲁᲀ;
    public final /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᛱᲇᛳ;
    public final /* synthetic */ Object ᲁᲈᛳᛸ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᲁᛴᛷᛴ(ᛶᲀᛳᛲ r2, String str, ᛶᲀᛳᛲ r4, LinearLayout linearLayout, ᛷᛷᛳᛸ r6, ᛶᲀᛳᛲ r7, Context context, ᛶᛸᲁᛴ r9) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        this.ᛲᛲᛸᲈ = r2;
        this.ᛸᛳᛱᛷ = str;
        this.ᲁᲈᲁᛶ = r4;
        this.ᲀᛵᛵᲁ = linearLayout;
        this.ᛷᲈᛸᲀ = r6;
        this.ᲁᲈᛳᛸ = r7;
        this.ᛶᛲᲁᲀ = context;
        this.ᲁᛱᲇᛳ = r9;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        final ᛶᲀᛳᛲ r6;
        Object obj;
        Object obj2;
        byte b = this.ᛴᛱᛲᛵ;
        Object obj3 = this.ᲁᛱᲇᛳ;
        Object obj4 = this.ᛶᛲᲁᲀ;
        Object obj5 = this.ᲁᲈᛳᛸ;
        Object obj6 = this.ᛷᲈᛸᲀ;
        Object obj7 = this.ᲀᛵᛵᲁ;
        Object obj8 = this.ᛸᛳᛱᛷ;
        Object obj9 = this.ᲁᲈᲁᛶ;
        Object obj10 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛶᲀᛳᛲ r1 = (ᛶᲀᛳᛲ) obj10;
                final ᛶᲀᛳᛲ r12 = (ᛶᲀᛳᛲ) obj9;
                final Handler handler = (Handler) obj8;
                final TextView textView = (TextView) obj7;
                SeekBar seekBar = (SeekBar) obj6;
                SeekBar seekBar2 = (SeekBar) obj5;
                File file = (File) obj4;
                final Dialog dialog = (Dialog) obj3;
                if (r1.ᛴᛱᛲᛵ == null) {
                    final long progress = ((long) seekBar.getProgress()) * 1000;
                    final long progress2 = ((((long) seekBar2.getProgress()) + 1) * 1000) + progress;
                    try {
                        final MediaPlayer mediaPlayer = new MediaPlayer();
                        r1.ᛴᛱᛲᛵ = mediaPlayer;
                        mediaPlayer.setDataSource(file.getAbsolutePath());
                        r6 = r1;
                        try {
                            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: yyds.ᛳᛵᲇᲈ
                                @Override // android.media.MediaPlayer.OnPreparedListener
                                public final void onPrepared(MediaPlayer mediaPlayer2) {
                                    ᛶᲀᛳᛲ r2 = r6;
                                    Object obj11 = r2.ᛴᛱᛲᛵ;
                                    MediaPlayer mediaPlayer3 = mediaPlayer;
                                    if (obj11 == mediaPlayer3 && dialog.isShowing()) {
                                        mediaPlayer3.seekTo((int) progress);
                                        ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
                                        ᛵᛸᛶᛳ.ᛸᛴᲈᛳ();
                                        mediaPlayer3.start();
                                        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356714758541312L);
                                        TextView textView2 = textView;
                                        textView2.setText(str);
                                        long j = progress2;
                                        Handler handler2 = handler;
                                        ᛶᲀᛳᛲ r7 = r12;
                                        ᛱᲁᛶᛸ r0 = new ᛱᲁᛶᛸ(r2, mediaPlayer3, j, handler2, r7, textView2);
                                        r7.ᛴᛱᛲᛵ = r0;
                                        handler2.post(r0);
                                    }
                                }
                            });
                            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: yyds.ᛱᲈᲈᛶ
                                @Override // android.media.MediaPlayer.OnCompletionListener
                                public final void onCompletion(MediaPlayer mediaPlayer2) {
                                    ᛱᲇᛵ.ᲇᲈᛱᛵ(r12, handler, r6, textView);
                                }
                            });
                            mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: yyds.ᛷᛵᛲᛶ
                                @Override // android.media.MediaPlayer.OnErrorListener
                                public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) {
                                    ᛱᲇᛵ.ᲇᲈᛱᛵ(r12, handler, r6, textView);
                                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356736233377792L));
                                    return true;
                                }
                            });
                            mediaPlayer.prepareAsync();
                            obj = mediaPlayer;
                        } catch (Throwable th) {
                            th = th;
                            obj = new ᛴᲇᛴᛶ(th);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r6 = r1;
                    }
                    if (ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj) != null) {
                        ᛱᲇᛵ.ᲇᲈᛱᛵ(r12, handler, r6, textView);
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356766298148864L));
                    }
                } else {
                    ᛱᲇᛵ.ᲇᲈᛱᛵ(r12, handler, r1, textView);
                }
                break;
            case 1:
                EditText editText = (EditText) obj9;
                EditText editText2 = (EditText) obj8;
                EditText editText3 = (EditText) obj7;
                ᛶᛴᛲᲀ r5 = (ᛶᛴᛲᲀ) obj6;
                Context context = (Context) obj5;
                ᛷᛷᲈᛸ r3 = (ᛷᛷᲈᛸ) obj4;
                ᛷᛲᲁᛶ r2 = (ᛷᛲᲁᛶ) obj3;
                try {
                    boolean zIsChecked = ((Switch) obj10).isChecked();
                    Float f = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText.getText().toString());
                    float fFloatValue = f != null ? f.floatValue() : 0.0f;
                    Float f2 = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText2.getText().toString());
                    float fFloatValue2 = f2 != null ? f2.floatValue() : 0.0f;
                    Float f3 = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText3.getText().toString());
                    float f4 = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(f3 != null ? f3.floatValue() : 1.0f, 0.1f, 3.0f);
                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                    ᲈᲀᲈᲀ r7 = ᛷᛸᛵᛴ.ᲀᛱᲈᛶ;
                    ᛳᛲᲇᲇ[] r9 = ᛷᛸᛵᛴ.ᲈᛵᲇᛶ;
                    r7.ᲇᛲᛲᛳ(r9[210], Boolean.valueOf(zIsChecked));
                    ᛷᛸᛵᛴ.ᲁᛸᲀᲁ.ᲇᛲᛲᛳ(r9[211], Float.valueOf(fFloatValue));
                    ᛷᛸᛵᛴ.ᛱᛳᲈᲀ.ᲇᛲᛲᛳ(r9[212], Float.valueOf(fFloatValue2));
                    ᛷᛸᛵᛴ.ᛶᛵᲁᛶ.ᲇᛲᛲᛳ(r9[213], Float.valueOf(f4));
                    try {
                        obj2 = ᲀᛷᛷᛱ.ᲇᲈᛱᛵ();
                    } catch (Throwable th3) {
                        obj2 = new ᛴᲇᛴᛶ(th3);
                    }
                    if (obj2 instanceof ᛴᲇᛴᛶ) {
                        obj2 = null;
                    }
                    ᲇᲀᛶᛲ r0 = (ᲇᲀᛶᛲ) obj2;
                    if (r0 != null) {
                        ((WeakHashMap) r5.ᛲᛲᛸᲈ).put((View) r0.ᛴᛱᛲᛵ, new WeakReference((ViewGroup) r0.ᛲᛲᛸᲈ));
                    }
                    ᛷᲀᛲᛶ r4 = ᛶᛶᛱᲇ.ᛶᛴᛵᲁ;
                    ᛶᛶᛱᲇ.ᛶᛴᛵᲁ(context, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-294888704315392L));
                    r3.ᛸᛲᛵᲁ();
                    r2.ᲈᛵᲇᛶ();
                } catch (Exception e) {
                    ᛷᲀᛲᛶ r8 = ᛶᛶᛱᲇ.ᛶᛴᛵᲁ;
                    ᛶᛶᛱᲇ.ᛶᛴᛵᲁ(context, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-294910179151872L) + e.getMessage());
                    return;
                }
                break;
            case 2:
                ᛶᲀᛳᛲ r10 = (ᛶᲀᛳᛲ) obj10;
                String str = (String) obj8;
                ᛶᲀᛳᛲ r11 = (ᛶᲀᛳᛲ) obj9;
                LinearLayout linearLayout = (LinearLayout) obj7;
                ᛷᛷᛳᛸ r13 = (ᛷᛷᛳᛸ) obj6;
                ᛶᲀᛳᛲ r14 = (ᛶᲀᛳᛲ) obj5;
                Context context2 = (Context) obj4;
                ᛶᛸᲁᛴ r15 = (ᛶᛸᲁᛴ) obj3;
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r10.ᛴᛱᛲᛵ, str)) {
                    r10.ᛴᛱᛲᛵ = str;
                    ᛶᲀᲇᛶ.ᲇᲀᛴᛸ(linearLayout, r13, r14, r10, context2, r15, r11);
                    ᛷᛲᲁᛶ r16 = (ᛷᛲᲁᛶ) r11.ᛴᛱᛲᛵ;
                    if (r16 != null) {
                        r16.ᲈᛵᲇᛶ();
                    }
                }
                break;
            default:
                EditText editText4 = (EditText) obj10;
                Context context3 = (Context) obj9;
                ᛷᛲᲁᛶ r17 = (ᛷᛲᲁᛶ) obj8;
                ᛸᛴᲇ r18 = (ᛸᛴᲇ) obj7;
                CustomRecyclerView customRecyclerView = (CustomRecyclerView) obj6;
                LinearLayout linearLayout2 = (LinearLayout) obj5;
                LinearLayout linearLayout3 = (LinearLayout) obj4;
                ᛶᲀᲇᲁ r19 = (ᛶᲀᲇᲁ) obj3;
                String str2 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(editText4);
                if (str2.length() != 0) {
                    ᲈᛶᛸᛱ.ᛶᛴᛵᲁ.getClass();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-417840733097984L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-417875092836352L);
                    if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
                        ArrayList arrayList = ᲈᛶᛸᛱ.ᲈᛵᲇᛶ(context3);
                        if (!arrayList.contains(str2)) {
                            arrayList.add(0, str2);
                            ᲈᛶᛸᛱ.ᛴᛱᛲᛵ(context3, arrayList);
                            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1177500188676096L));
                            ᲇᲈᲀᛸ r20 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                            ᲇᲈᲀᛸ.ᛶᛲᲁᲀ(context3);
                            editText4.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1177530253447168L));
                            ᛶᲀᲇᛶ.ᛳᲈᲁᛲ(context3, r17, r18, customRecyclerView, linearLayout2, linearLayout3, r19);
                            r17.ᲈᛵᲇᛶ();
                        }
                    }
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1177534548414464L));
                } else {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1177465828937728L));
                }
                break;
        }
    }

    public /* synthetic */ ᲁᛴᛷᛴ(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
        this.ᛸᛳᛱᛷ = obj3;
        this.ᲀᛵᛵᲁ = obj4;
        this.ᛷᲈᛸᲀ = obj5;
        this.ᲁᲈᛳᛸ = obj6;
        this.ᛶᛲᲁᲀ = obj7;
        this.ᲁᛱᲇᛳ = obj8;
    }
}
