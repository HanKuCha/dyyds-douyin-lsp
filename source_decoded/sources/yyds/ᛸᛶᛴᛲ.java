package yyds;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛶᛴᛲ implements ᲇᛸᛳᛶ {
    public final ᲈᲁᲈᲀ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final ContextWrapper ᛶᛴᛵᲁ;
    public byte ᛸᛲᛵᲁ;
    public TextView ᲇᛲᛲᛳ;
    public int ᲇᛸᛵᛶ;
    public View ᲈᛵᲇᛶ;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ᛸᛶᛴᛲ(Activity activity) {
        this((ContextWrapper) activity);
        this.ᛴᛱᛲᛵ = (byte) 0;
        this.ᛲᛲᛸᲈ = new ᲈᲁᲈᲀ(activity, this);
    }

    @Override // yyds.ᲇᛸᛳᛶ
    public final void cancel() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ();
                break;
            default:
                this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ();
                break;
        }
    }

    @Override // yyds.ᲇᛸᛳᛶ
    public final void setDuration(int i) {
        this.ᲇᛸᛵᛶ = i;
    }

    @Override // yyds.ᲇᛸᛳᛶ
    public final void setGravity(int i, int i2, int i3) {
        this.ᛸᛲᛵᲁ = (byte) 17;
    }

    @Override // yyds.ᲇᛸᛳᛶ
    public final void setMargin(float f, float f2) {
    }

    @Override // yyds.ᲇᛸᛳᛶ
    public final void setText(CharSequence charSequence) {
        TextView textView = this.ᲇᛲᛲᛳ;
        if (textView == null) {
            return;
        }
        textView.setText(charSequence);
    }

    @Override // yyds.ᲇᛸᛳᛶ
    public final void setView(View view) {
        this.ᲈᛵᲇᛶ = view;
        if (view == null) {
            this.ᲇᛲᛲᛳ = null;
        } else {
            this.ᲇᛲᛲᛳ = ᲇᛸᛳᛶ.ᲈᛵᲇᛶ(view);
        }
    }

    @Override // yyds.ᲇᛸᛳᛶ
    public final void show() {
        byte b = this.ᛴᛱᛲᛵ;
        ᲈᲁᲈᲀ r2 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲀᲁᲇᲀ r0 = r2.ᛴᛱᛲᛵ;
                if (!r2.ᛸᛲᛵᲁ) {
                    if (Looper.myLooper() != Looper.getMainLooper()) {
                        Handler handler = ᲈᲁᲈᲀ.ᲁᲈᲁᛶ;
                        handler.removeCallbacks(r0);
                        handler.post(r0);
                    } else {
                        r0.run();
                    }
                }
                break;
            default:
                ᲀᲁᲇᲀ r1 = r2.ᛴᛱᛲᛵ;
                if (!r2.ᛸᛲᛵᲁ) {
                    if (Looper.myLooper() != Looper.getMainLooper()) {
                        Handler handler2 = ᲈᲁᲈᲀ.ᲁᲈᲁᛶ;
                        handler2.removeCallbacks(r1);
                        handler2.post(r1);
                    } else {
                        r1.run();
                    }
                }
                break;
        }
    }

    @Override // yyds.ᲇᛸᛳᛶ
    public final Context ᛶᛴᛵᲁ() {
        return this.ᛶᛴᛵᲁ;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ᛸᛶᛴᛲ(Application application) {
        this((ContextWrapper) application);
        this.ᛴᛱᛲᛵ = (byte) 1;
        this.ᛲᛲᛸᲈ = new ᲈᲁᲈᲀ(application, this);
    }

    public ᛸᛶᛴᛲ(ContextWrapper contextWrapper) {
        this.ᛶᛴᛵᲁ = contextWrapper;
    }
}
