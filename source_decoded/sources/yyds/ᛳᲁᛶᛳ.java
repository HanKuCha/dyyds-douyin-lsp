package yyds;

import android.graphics.Paint;
import android.view.View;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import com.kongzue.dialogx.util.views.MaxRelativeLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲁᛶᛳ {
    public MaxRelativeLayout bkg;
    public final int ᛲᛲᛸᲈ;
    public TextView ᛴᛱᛲᛵ;
    public ArrayList ᛶᛴᛵᲁ;
    public ᛸᛸᛶᲀ ᛸᛲᛵᲁ;
    public final /* synthetic */ ᛵᲀᛲᲀ ᛸᛳᛱᛷ;
    public float ᲁᲈᲁᛶ = -1.0f;
    public RelativeLayout ᲇᛲᛲᛳ;
    public RelativeLayout ᲇᛸᛵᛶ;
    public DialogXBaseRelativeLayout ᲈᛵᲇᛶ;

    public ᛳᲁᛶᛳ(ᛵᲀᛲᲀ r2) {
        this.ᛸᛳᛱᛷ = r2;
        this.ᛲᛲᛸᲈ = r2.ᛶᛲᲁᲀ(r2.ᛲᲀᛳᛶ()) != 0 ? r2.ᛶᛲᲁᲀ(r2.ᛲᲀᛳᛶ()) : 1712062614;
    }

    public final void ᛶᛴᛵᲁ(View view) {
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout;
        if (this.ᲈᛵᲇᛶ != null) {
            ᛵᲀᛲᲀ r3 = this.ᛸᛳᛱᛷ;
            if (r3.ᛵᛷᛶ() == null || r3.ᛵᲇᛴᲇ || (dialogXBaseRelativeLayout = this.ᲈᛵᲇᛶ) == null) {
                return;
            }
            r3.ᛵᲇᛴᲇ = true;
            dialogXBaseRelativeLayout.post(new ᛷᛴᲀᛴ(this, (byte) 1));
        }
    }

    public final void ᲇᛲᛲᛳ() {
        ᛵᲀᛲᲀ r0 = this.ᛸᛳᛱᛷ;
        ᲁᛳᲀᛸ r1 = r0.ᲇᲈᛱᛵ;
        if (this.ᲈᛵᲇᛶ == null || r0.ᛵᛷᛶ() == null) {
            return;
        }
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout = this.ᲈᛵᲇᛶ;
        dialogXBaseRelativeLayout.ᛲᛲᛸᲈ = r0.ᛷᲈᛸᲀ;
        int[] iArr = r0.ᲈᛶᛱᛳ;
        int i = iArr[0];
        int i2 = iArr[1];
        byte b = 2;
        int i3 = iArr[2];
        int i4 = iArr[3];
        int[] iArr2 = dialogXBaseRelativeLayout.ᛶᛱᛳᛸ;
        iArr2[0] = i;
        iArr2[1] = i2;
        iArr2[2] = i3;
        iArr2[3] = i4;
        MaxRelativeLayout maxRelativeLayout = this.bkg;
        WeakReference weakReference = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ;
        maxRelativeLayout.getClass();
        this.bkg.getClass();
        this.bkg.setMinWidth(0);
        this.bkg.setMinHeight(0);
        r1.getClass();
        r1.getClass();
        Integer numValueOf = Integer.valueOf(r0.ᛲᲀᛳᛶ() ? 1711669547 : 1711669291);
        r0.ᛲᲀᛳᛶ();
        int iIntValue = numValueOf.intValue();
        this.ᛴᛱᛲᛵ.setTextColor(r0.ᲁᛵᲀᛵ().getColor(iIntValue));
        ᛸᛸᛶᲀ r2 = this.ᛸᛲᛵᲁ;
        int color = r0.ᲁᛵᲀᛵ().getColor(iIntValue);
        r2.ᲁᲈᲁᛶ = color;
        Paint paint = r2.ᲇᲈᛱᛵ;
        if (paint != null) {
            paint.setColor(color);
        }
        float f = r0.ᲁᛱᲀᲈ;
        if (f >= 0.0f && f <= 1.0f && this.ᲁᲈᲁᛶ != f) {
            this.ᛸᛲᛵᲁ.ᛸᛲᛵᲁ(f);
            this.ᲁᲈᲁᛶ = r0.ᲁᛱᲀᲈ;
        }
        if (r0.ᛱᛸᛷᛸ > -1.0f) {
            this.bkg.setOutlineProvider(new ᛸᛴᛵᛵ(this, b));
            this.bkg.setClipToOutline(true);
            ArrayList arrayList = this.ᛶᛴᛵᲁ;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    ((View) it.next()).getClass();
                    ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                    return;
                }
            }
        }
        TextView textView = this.ᛴᛱᛲᛵ;
        CharSequence charSequence = r0.ᛶᲈᛸ;
        if (charSequence == null) {
            ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(r0.ᛶᛲᲈᲈ);
            charSequence = null;
        }
        ᛱᛴᲀᲁ.ᛶᛲᲈᲈ(textView, charSequence);
        ᛱᛴᲀᲁ.ᲇᛱᲈᛵ(this.ᛴᛱᛲᛵ, null);
        this.ᲇᛸᛵᛶ.setVisibility(8);
        this.ᲇᛲᛲᛳ.setVisibility(0);
        boolean z = r0.ᲇᲀᛴᛸ;
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout2 = this.ᲈᛵᲇᛶ;
        if (z) {
            dialogXBaseRelativeLayout2.setOnClickListener(null);
        } else {
            dialogXBaseRelativeLayout2.setClickable(false);
        }
    }

    public final long ᲈᛵᲇᛶ(Animation animation) {
        if (animation == null && this.bkg.getAnimation() != null) {
            animation = this.bkg.getAnimation();
        }
        long duration = (animation == null || animation.getDuration() == 0) ? 300L : animation.getDuration();
        long j = this.ᛸᛳᛱᛷ.ᲁᛵᲀᛵ;
        return j != -1 ? j : duration;
    }
}
