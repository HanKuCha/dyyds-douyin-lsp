package yyds;

import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛷᛴᲁᛸ extends ᛳᛸᛴᛱ {
    public final /* synthetic */ LinkedHashMap ᛱᛸᛷᛸ;
    public final /* synthetic */ EditText ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛲᛴᲁᛷ;
    public final /* synthetic */ Handler ᛲᲀᛳᛶ;
    public final /* synthetic */ TextView ᛳᲈᲁᛲ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛵᛷᛶ;
    public final /* synthetic */ View ᛵᲇᛴᲇ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛶᛱᛳᛸ;
    public final /* synthetic */ TextView ᛶᛲᲁᲀ;
    public float ᛶᛴᛵᲁ;
    public final /* synthetic */ TextView ᛶᲈᛸ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛷᲈᛸᲀ;
    public final /* synthetic */ int ᛸᛲᛵᲁ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᛸᛳᛱᛷ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᛸᛳᛶᲁ;
    public final /* synthetic */ TextView ᛸᛴᲈᛳ;
    public final /* synthetic */ ᛷᛷᛳᛸ ᲀᛵᛵᲁ;
    public final /* synthetic */ TextView ᲀᲈᛳᲁ;
    public final /* synthetic */ TextView ᲁᛱᲇᛳ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᲁᛵᛵᛶ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲁᛵᲀᛵ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲁᲈᛳᛸ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᲁᲈᲁᛶ;
    public boolean ᲇᛲᛲᛳ;
    public final /* synthetic */ ᛱᛴᛱᲇ ᲇᛵᲀᛷ;
    public final /* synthetic */ Context ᲇᛸᛵᛶ;
    public final /* synthetic */ Dialog ᲇᲀᛴᛸ;
    public final /* synthetic */ TextView ᲇᲈᛱᛵ;
    public final /* synthetic */ TextView ᲇᲈᛷᲈ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲈᛴᛱᲇ;
    public float ᲈᛵᲇᛶ;
    public final /* synthetic */ ᛶᲇᛸᛵ ᲈᛶᛱᛳ;

    public ᛷᛴᲁᛸ(int i, Context context, ᛶᲀᛳᛲ r3, EditText editText, ᲇᲇᛱᛱ r5, ᲇᲇᛱᛱ r6, ᛷᛷᛳᛸ r7, ᛶᲀᛳᛲ r8, ᛶᲀᛳᛲ r9, TextView textView, TextView textView2, ᛶᲀᛳᛲ r12, TextView textView3, ᛶᲀᛳᛲ r14, ᲇᲇᛱᛱ r15, ᛶᲀᛳᛲ r16, ᛶᲇᛸᛵ r17, View view, TextView textView4, ᛶᲀᛳᛲ r20, ᛶᲀᛳᛲ r21, TextView textView5, TextView textView6, Handler handler, ᲇᲇᛱᛱ r25, Dialog dialog, LinkedHashMap linkedHashMap, ᛱᛴᛱᲇ r28, TextView textView7, TextView textView8) {
        this.ᛸᛲᛵᲁ = i;
        this.ᲇᛸᛵᛶ = context;
        this.ᛴᛱᛲᛵ = r3;
        this.ᛲᛲᛸᲈ = editText;
        this.ᲁᲈᲁᛶ = r5;
        this.ᛸᛳᛱᛷ = r6;
        this.ᲀᛵᛵᲁ = r7;
        this.ᛷᲈᛸᲀ = r8;
        this.ᲁᲈᛳᛸ = r9;
        this.ᛶᛲᲁᲀ = textView;
        this.ᲁᛱᲇᛳ = textView2;
        this.ᛲᛴᲁᛷ = r12;
        this.ᲇᲈᛱᛵ = textView3;
        this.ᛵᛷᛶ = r14;
        this.ᛸᛳᛶᲁ = r15;
        this.ᲁᛵᲀᛵ = r16;
        this.ᲈᛶᛱᛳ = r17;
        this.ᛵᲇᛴᲇ = view;
        this.ᛸᛴᲈᛳ = textView4;
        this.ᲈᛴᛱᲇ = r20;
        this.ᛶᛱᛳᛸ = r21;
        this.ᲇᲈᛷᲈ = textView5;
        this.ᛳᲈᲁᛲ = textView6;
        this.ᛲᲀᛳᛶ = handler;
        this.ᲁᛵᛵᛶ = r25;
        this.ᲇᲀᛴᛸ = dialog;
        this.ᛱᛸᛷᛸ = linkedHashMap;
        this.ᲇᛵᲀᛷ = r28;
        this.ᲀᲈᛳᲁ = textView7;
        this.ᛶᲈᛸ = textView8;
    }

    @Override // yyds.ᲇᲁᛶᛴ
    public final void ᛶᛴᛵᲁ(MotionEvent motionEvent) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-351187135631360L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-351200020533248L);
        if (motionEvent.getActionMasked() == 1 && this.ᲇᛲᛲᛳ) {
            float x = motionEvent.getX() - this.ᛶᛴᛵᲁ;
            if (Math.abs(x) >= ((int) ((56.0f * this.ᲇᛸᛵᛶ.getResources().getDisplayMetrics().density) + 0.5f))) {
                ᛴᛳᛳᛵ.ᛷᲇᛲᛷ(this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ, this.ᲇᛸᛵᛶ, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, this.ᛵᲇᛴᲇ, this.ᛸᛴᲈᛳ, this.ᲈᛴᛱᲇ, this.ᛶᛱᛳᛸ, this.ᲇᲈᛷᲈ, this.ᛳᲈᲁᛲ, this.ᛲᲀᛳᛶ, this.ᲁᛵᛵᛶ, this.ᲇᲀᛴᛸ, this.ᛱᛸᛷᛸ, this.ᲇᛵᲀᛷ, this.ᲀᲈᛳᲁ, this.ᛶᲈᛸ, x < 0.0f);
            }
        }
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            this.ᲇᛲᛲᛳ = false;
        }
    }

    @Override // yyds.ᲇᲁᛶᛴ
    public final boolean ᲈᛵᲇᛶ(MotionEvent motionEvent) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-351165660794880L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-351178545696768L);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.ᛶᛴᛵᲁ = motionEvent.getX();
            this.ᲈᛵᲇᛶ = motionEvent.getY();
            this.ᲇᛲᛲᛳ = false;
        } else if (actionMasked == 2) {
            float x = motionEvent.getX() - this.ᛶᛴᛵᲁ;
            float y = motionEvent.getY() - this.ᲈᛵᲇᛶ;
            if (!this.ᲇᛲᛲᛳ && Math.abs(x) > (this.ᛸᛲᛵᲁ << 1) && Math.abs(x) > Math.abs(y) * 1.25f) {
                this.ᲇᛲᛲᛳ = true;
            }
        }
        return this.ᲇᛲᛲᛳ;
    }
}
