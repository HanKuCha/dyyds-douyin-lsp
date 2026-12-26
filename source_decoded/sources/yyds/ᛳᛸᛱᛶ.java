package yyds;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import com.kongzue.dialogx.util.views.MaxRelativeLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛸᛱᛶ implements Runnable {
    public final /* synthetic */ ᛵᲀᛲᲀ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛳᛸᛱᛶ(ᛵᲀᛲᲀ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛵᲀᛲᲀ r9 = this.ᛲᛲᛸᲈ;
                ᲁᛳᲀᛸ r0 = r9.ᲇᲈᛱᛵ;
                r0.getClass();
                r0.getClass();
                r9.ᛲᲀᛳᛶ();
                r0.getClass();
                r9.ᛲᲀᛳᛶ();
                r9.dialogImpl = new WeakReference<>(new ᛳᲁᛶᛳ(r9));
                if (r9.ᛳᲁᲇ() != null) {
                    ᛳᲁᛶᛳ r1 = r9.ᛳᲁᲇ();
                    ᛵᲀᛲᲀ r2 = r1.ᛸᛳᛱᛷ;
                    View view = r2.ᛸᛲᛵᲁ(r1.ᛲᛲᛸᲈ);
                    ᲁᛳᲀᛸ r4 = r2.ᲇᲈᛱᛵ;
                    if (view != null) {
                        r2.ᛵᛱᛲᛴ = new WeakReference(view);
                        r2.ᛲᛲᛸᲈ = new WeakReference(view);
                        r1.ᲈᛵᲇᛶ = (DialogXBaseRelativeLayout) view.findViewById(1711866044);
                        r1.bkg = (MaxRelativeLayout) view.findViewById(1711866006);
                        r1.ᲇᛲᛲᛳ = (RelativeLayout) view.findViewById(1711866043);
                        r4.getClass();
                        Activity activity = r2.ᛵᛷᛶ();
                        r2.ᛲᲀᛳᛶ();
                        ᛸᛸᛶᲀ r5 = new ᛸᛸᛶᲀ(activity);
                        byte b = 0;
                        r5.ᛴᛱᛲᛵ = (byte) 0;
                        r5.ᛲᛲᛸᲈ = (int) ((2.0f * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
                        r5.ᲁᲈᲁᛶ = -1;
                        r5.ᛶᛲᲁᲀ = 180.0f;
                        r5.ᲁᛱᲇᛳ = 80.0f;
                        r5.ᲇᲈᛱᛵ = new Paint();
                        r5.ᛵᛷᛶ = false;
                        r5.ᲈᛶᛱᛳ = 100.0f;
                        r5.ᛸᛴᲈᛳ = (byte) 0;
                        r5.ᛳᲈᲁᛲ = 0;
                        r5.ᛲᲀᛳᛶ = 0;
                        r5.ᲈᛵᲇᛶ();
                        r1.ᛸᛲᛵᲁ = r5;
                        r1.ᲇᛲᛲᛳ.addView(r5, new RelativeLayout.LayoutParams(-1, -1));
                        r1.ᲇᛸᛵᛶ = (RelativeLayout) view.findViewById(1711866040);
                        r1.ᛴᛱᛲᛵ = (TextView) view.findViewById(1711867349);
                        r1.ᛶᛴᛵᲁ = ᛱᛴᲀᲁ.ᛷᲈᛸᲀ(view);
                        if (r2.ᛲᛴᲁᛷ() != null) {
                            r2.ᛲᛴᲁᛷ().setTranslationZ(0.0f);
                        }
                        WeakReference weakReference = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ;
                        r1.ᛶᛴᛵᲁ = ᛱᛴᲀᲁ.ᛷᲈᛸᲀ((View) r2.ᛵᛱᛲᛴ.get());
                        r2.ᲁᲈᛳᛸ(r2.ᛲᲀᛳᛶ() ? 1711669359 : 1711669360);
                        float f = r2.ᲁᲈᲁᛶ(15.0f);
                        r2.ᛲᲀᛳᛶ();
                        int i = r2.ᲁᲈᛳᛸ(r2.ᛲᲀᛳᛶ() ? 1711669359 : 1711669360);
                        ArrayList arrayList = r1.ᛶᛴᛵᲁ;
                        if (arrayList != null) {
                            Iterator it = arrayList.iterator();
                            if (it.hasNext()) {
                                ((View) it.next()).getClass();
                                ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                            }
                        } else {
                            GradientDrawable gradientDrawable = (GradientDrawable) r2.ᲁᛵᲀᛵ().getDrawable(1711800727);
                            gradientDrawable.setColor(i);
                            gradientDrawable.setCornerRadius(f);
                            r1.bkg.setBackground(gradientDrawable);
                        }
                        r1.ᲈᛵᲇᛶ.setClickable(true);
                        r1.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ(r2);
                        r1.ᲈᛵᲇᛶ.ᲁᲈᛳᛸ = new ᲇᛶᛶᛱ(r1, (byte) 2);
                        int i2 = r2.ᛶᛲᲈᲈ;
                        if (i2 != 0 && i2 != 1) {
                            ᛸᛸᛶᲀ r3 = r1.ᛸᛲᛵᲁ;
                            r3.ᛶᲈᛸ = true;
                            r3.postDelayed(new ᛷᛴᲀᛴ(r1, b), 100L);
                        }
                        r1.ᲈᛵᲇᛶ.ᛶᛲᲁᲀ = new ᛸᛴᲀᲈ((Object) r1, (byte) 18);
                        WeakReference<ᛳᲁᛶᛳ> weakReference2 = r2.dialogImpl;
                        if (weakReference2 != null && weakReference2.get() != r1) {
                            r2.dialogImpl = new WeakReference<>(r1);
                        }
                        r1.ᲇᛲᛲᛳ();
                    }
                    WeakReference weakReference3 = r9.ᛵᛱᛲᛴ;
                    if ((weakReference3 == null ? null : (View) weakReference3.get()) != null) {
                        WeakReference weakReference4 = r9.ᛵᛱᛲᛴ;
                        (weakReference4 == null ? null : (View) weakReference4.get()).setTag(r9);
                        WeakReference weakReference5 = r9.ᛵᛱᛲᛴ;
                        ᛱᛴᲀᲁ.ᛵᛱᛲᛴ(weakReference5 != null ? (View) weakReference5.get() : null);
                    }
                }
                break;
            case 1:
                ᛵᲀᛲᲀ r10 = this.ᛲᛲᛸᲈ;
                if (r10.ᛳᲁᲇ() != null) {
                    r10.ᛳᲁᲇ().ᲇᛲᛲᛳ();
                }
                break;
            default:
                ᛵᲀᛲᲀ r11 = this.ᛲᛲᛸᲈ;
                if (r11.ᛳᲁᲇ() != null) {
                    r11.ᛳᲁᲇ().ᛶᛴᛵᲁ(null);
                }
                break;
        }
    }
}
