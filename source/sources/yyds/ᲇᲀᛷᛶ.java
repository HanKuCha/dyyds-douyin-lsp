package yyds;

import android.graphics.drawable.Drawable;
import com.ss.android.ugc.awemes.MainActivity;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲇᲀᛷᛶ implements Runnable {
    public final /* synthetic */ int ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᲇᲀᛷᛶ(int i, MainActivity mainActivity, Throwable th) {
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = mainActivity;
        this.ᛸᛳᛱᛷ = th;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007b  */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                int i = this.ᛲᛲᛸᲈ;
                MainActivity mainActivity = (MainActivity) this.ᲁᲈᲁᛶ;
                Throwable th = (Throwable) this.ᛸᛳᛱᛷ;
                if (i == mainActivity.ᛵᛸᛵᛴ && !mainActivity.isFinishing() && !mainActivity.isDestroyed()) {
                    mainActivity.ᛶᲈᛸ = null;
                    ᲇᛴᛸᲇ r0 = mainActivity.ᛶᛲᲈᲈ;
                    String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-416058321670144L);
                    String message = th.getMessage();
                    if (message == null) {
                        str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-416088386441216L);
                    } else {
                        str = ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(message) ? null : message;
                        if (str == null) {
                            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-416088386441216L);
                        }
                    }
                    r0.ᲁᲈᲁᛶ(new ᛴᛲᛱ(str2, str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-416157105917952L), new ᛲᛴᲈᛱ(mainActivity, (byte) 2)));
                    break;
                }
                break;
            default:
                ᛶᲇᛴᛸ r1 = (ᛶᲇᛴᛸ) this.ᲁᲈᲁᛶ;
                int i2 = this.ᛲᛲᛸᲈ;
                Drawable drawable = (Drawable) this.ᛸᛳᛱᛷ;
                Integer num = r1.ᛱᛸᛷᛸ;
                if (num != null && num.intValue() == i2) {
                    r1.ᛱᛸᛷᛸ = null;
                    r1.ᲇᛵᲀᛷ = null;
                }
                if (r1.ᛸᛳᛶᲁ && i2 == r1.ᲇᲀᛴᛸ && r1.ᛴᛱᛲᛵ.isAttachedToWindow() && r1.ᛸᛲᛵᲁ()) {
                    if (drawable != null) {
                        r1.ᲁᛵᛵᛶ = false;
                        r1.ᛵᲇᛴᲇ = drawable;
                        r1.ᛴᛱᛲᛵ.setBackground(drawable);
                    } else {
                        r1.ᛶᛲᲁᲀ();
                    }
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ᲇᲀᛷᛶ(ᛶᲇᛴᛸ r2, int i, Drawable drawable) {
        this.ᲁᲈᲁᛶ = r2;
        this.ᛲᛲᛸᲈ = i;
        this.ᛸᛳᛱᛷ = drawable;
    }
}
