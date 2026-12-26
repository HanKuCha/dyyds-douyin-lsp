package yyds;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛱᛸᛶ {
    public boolean ᛲᛲᛸᲈ;
    public int ᛲᛴᲁᛷ;
    public boolean ᛴᛱᛲᛵ;
    public ᛳᛳᛶᲈ ᛶᛲᲁᲀ;
    public final ᲁᛸᛸᛶ ᛶᛴᛵᲁ;
    public ᛳᛳᛶᲈ ᛷᲈᛸᲀ;
    public final ᛵᛵᛱᲈ ᛸᛲᛵᲁ;
    public ᛳᛳᛶᲈ ᛸᛳᛱᛷ;
    public boolean ᲀᛵᛵᲁ;
    public int ᲁᛱᲇᛳ;
    public Bitmap ᲁᲈᛳᛸ;
    public ᛱᲁᛸᲇ ᲁᲈᲁᛶ;
    public final ArrayList ᲇᛲᛲᛳ;
    public final ᲇᛷᛴᛴ ᲇᛸᛵᛶ;
    public int ᲇᲈᛱᛵ;
    public final Handler ᲈᛵᲇᛶ;

    public ᛸᛱᛸᛶ(com.bumptech.glide.ᛶᛴᛵᲁ r7, ᲁᛸᛸᛶ r8, int i, int i2, Bitmap bitmap) {
        ᲇᛷᛴᛴ r0 = r7.ᛴᛱᛲᛵ;
        ᛱᲁᲀᲈ r9 = r7.ᲁᲈᲁᛶ;
        ᛵᛵᛱᲈ r1 = com.bumptech.glide.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ(r9.getBaseContext());
        ᛵᛵᛱᲈ r10 = com.bumptech.glide.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ(r9.getBaseContext());
        r10.getClass();
        ᛱᲁᛸᲇ r11 = new ᛱᲁᛸᲇ(r10.ᛴᛱᛲᛵ, r10, Bitmap.class, r10.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ(ᛵᛵᛱᲈ.ᲁᛱᲇᛳ).ᛶᛴᛵᲁ(((ᲁᛸᲁᛳ) ((ᲁᛸᲁᛳ) ((ᲁᛸᲁᛳ) new ᲁᛸᲁᛳ().ᲇᛸᛵᛶ(ᲇᛲᛲᛵ.ᲇᛲᛲᛳ)).ᲈᛶᛱᛳ()).ᲇᲈᛱᛵ()).ᲀᛵᛵᲁ(i, i2));
        this.ᲇᛲᛲᛳ = new ArrayList();
        this.ᛸᛲᛵᲁ = r1;
        Handler handler = new Handler(Looper.getMainLooper(), new ᛳᛳᛲ(this));
        this.ᲇᛸᛵᛶ = r0;
        this.ᲈᛵᲇᛶ = handler;
        this.ᲁᲈᲁᛶ = r11;
        this.ᛶᛴᛵᲁ = r8;
        ᲇᛲᛲᛳ(ᲇᛴᛷᛳ.ᲈᛵᲇᛶ, bitmap);
    }

    public final void ᛶᛴᛵᲁ() {
        int i;
        int i2;
        if (!this.ᛴᛱᛲᛵ || this.ᛲᛲᛸᲈ) {
            return;
        }
        ᛳᛳᛶᲈ r0 = this.ᛶᛲᲁᲀ;
        if (r0 != null) {
            this.ᛶᛲᲁᲀ = null;
            ᲈᛵᲇᛶ(r0);
            return;
        }
        this.ᛲᛲᛸᲈ = true;
        ᲁᛸᛸᛶ r1 = this.ᛶᛴᛵᲁ;
        ᛸᲁᛴᲈ r2 = r1.ᲁᲈᛳᛸ;
        int i3 = r2.ᲇᛲᛲᛳ;
        if (i3 <= 0 || (i2 = r1.ᛷᲈᛸᲀ) < 0) {
            i = 0;
        } else {
            i = (i2 < 0 || i2 >= i3) ? -1 : ((ᛶᛷᛸᛲ) r2.ᲇᛸᛵᛶ.get(i2)).ᛸᛳᛱᛷ;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) i);
        int i4 = (r1.ᛷᲈᛸᲀ + 1) % r1.ᲁᲈᛳᛸ.ᲇᛲᛲᛳ;
        r1.ᛷᲈᛸᲀ = i4;
        this.ᛷᲈᛸᲀ = new ᛳᛳᛶᲈ(this.ᲈᛵᲇᛶ, i4, jUptimeMillis);
        ᛱᲁᛸᲇ r3 = this.ᲁᲈᲁᛶ.ᛶᛴᛵᲁ((ᲁᛸᲁᛳ) new ᲁᛸᲁᛳ().ᛲᛴᲁᛷ(new ᲇᛸᛷᛳ(Double.valueOf(Math.random())))).ᲇᲀᛴᛸ(r1);
        r3.ᛲᲀᛳᛶ(this.ᛷᲈᛸᲀ, r3);
    }

    public final void ᲇᛲᛲᛳ(ᛵᛷᛱᛲ r4, Bitmap bitmap) {
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(r4, "Argument must not be null");
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(bitmap, "Argument must not be null");
        this.ᲁᲈᛳᛸ = bitmap;
        this.ᲁᲈᲁᛶ = this.ᲁᲈᲁᛶ.ᛶᛴᛵᲁ(new ᲁᛸᲁᛳ().ᲁᛵᲀᛵ(r4, true));
        this.ᲁᛱᲇᛳ = ᲀᛵᛴᛶ.ᛲᛴᲁᛷ(bitmap);
        this.ᛲᛴᲁᛷ = bitmap.getWidth();
        this.ᲇᲈᛱᛵ = bitmap.getHeight();
    }

    public final void ᲈᛵᲇᛶ(ᛳᛳᛶᲈ r9) {
        this.ᛲᛲᛸᲈ = false;
        boolean z = this.ᲀᛵᛵᲁ;
        Handler handler = this.ᲈᛵᲇᛶ;
        if (z) {
            handler.obtainMessage(2, r9).sendToTarget();
            return;
        }
        if (!this.ᛴᛱᛲᛵ) {
            this.ᛶᛲᲁᲀ = r9;
            return;
        }
        if (r9.ᲁᲈᛳᛸ != null) {
            Bitmap bitmap = this.ᲁᲈᛳᛸ;
            if (bitmap != null) {
                this.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ(bitmap);
                this.ᲁᲈᛳᛸ = null;
            }
            ᛳᛳᛶᲈ r0 = this.ᛸᛳᛱᛷ;
            this.ᛸᛳᛱᛷ = r9;
            ArrayList arrayList = this.ᲇᛲᛲᛳ;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ᛵᲁᲈᛴ r4 = (ᛵᲁᲈᛴ) arrayList.get(size);
                Object callback = r4.getCallback();
                while (callback instanceof Drawable) {
                    callback = ((Drawable) callback).getCallback();
                }
                if (callback == null) {
                    r4.stop();
                    r4.invalidateSelf();
                } else {
                    r4.invalidateSelf();
                    ᛸᛱᛸᛶ r5 = r4.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ;
                    ᛳᛳᛶᲈ r6 = r5.ᛸᛳᛱᛷ;
                    if ((r6 != null ? r6.ᲀᛵᛵᲁ : -1) == r5.ᛶᛴᛵᲁ.ᲁᲈᛳᛸ.ᲇᛲᛲᛳ - 1) {
                        r4.ᛷᲈᛸᲀ++;
                    }
                    int i = r4.ᲁᲈᛳᛸ;
                    if (i != -1 && r4.ᛷᲈᛸᲀ >= i) {
                        r4.stop();
                    }
                }
            }
            if (r0 != null) {
                handler.obtainMessage(2, r0).sendToTarget();
            }
        }
        ᛶᛴᛵᲁ();
    }
}
