package yyds;

import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import com.ss.android.ugc.awemes.MainActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛳᲈᛶᲀ implements Runnable {
    public final /* synthetic */ int ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᛳᲈᛶᲀ(int i, MainActivity mainActivity, List list, LinkedHashMap linkedHashMap) {
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = mainActivity;
        this.ᛸᛳᛱᛷ = list;
        this.ᲀᛵᛵᲁ = linkedHashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2 = 0;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                int i3 = this.ᛲᛲᛸᲈ;
                MainActivity mainActivity = (MainActivity) this.ᲁᲈᲁᛶ;
                List list = (List) this.ᛸᛳᛱᛷ;
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.ᲀᛵᛵᲁ;
                if (i3 != mainActivity.ᛵᛸᛵᛴ || mainActivity.isFinishing() || mainActivity.isDestroyed()) {
                    return;
                }
                ᛶᲇᛸᛵ r0 = null;
                mainActivity.ᛶᲈᛸ = null;
                ᲇᛴᛸᲇ r4 = mainActivity.ᛶᛲᲈᲈ;
                ᛴᛲᛱ r10 = linkedHashMap.isEmpty() ? new ᛴᛲᛱ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-415684659515392L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-415723314221056L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-415847868272640L), new ᛲᛴᲈᛱ(mainActivity, (byte) 3)) : new ᛴᛲᛱ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-415869343109120L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-415903702847488L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-416036846833664L), new ᛲᛴᲈᛱ(mainActivity, (byte) 4));
                MainActivity mainActivity2 = r4.ᛸᛲᛵᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1401474143227904L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1401495618064384L);
                ArrayList arrayList = r4.ᲈᛵᲇᛶ;
                arrayList.clear();
                arrayList.addAll(list);
                if (!list.isEmpty()) {
                    r10 = null;
                }
                r4.ᲇᛲᛲᛳ = r10;
                TextView textView = mainActivity2.ᛳᲈᲁᛲ;
                if (textView != null) {
                    StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1401598697279488L));
                    sb.append(list.size());
                    sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1401611582181376L));
                    if (list.isEmpty()) {
                        i = 0;
                    } else {
                        Iterator it = list.iterator();
                        i = 0;
                        while (it.hasNext()) {
                            if (((ᲈᛶᛴᛵ) it.next()).ᲁᲈᲁᛶ && (i = i + 1) < 0) {
                                ᛸᲁᛴᛵ.ᛷᲀᛴᛱ();
                                throw null;
                            }
                        }
                    }
                    sb.append(i);
                    sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1401680301658112L));
                    textView.setText(sb.toString());
                }
                r4.ᲇᛲᛲᛳ();
                mainActivity2.ᛶᛵ();
                if (mainActivity.ᛸᛳᛱᛷ != null) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            i2 = -1;
                        } else if (!((ᲈᛶᛴᛵ) it2.next()).ᲈᛵᲇᛶ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-410337425231872L))) {
                            i2++;
                        }
                    }
                    if (i2 != -1) {
                        ᛶᲇᛸᛵ r11 = mainActivity.ᛸᛳᛱᛷ;
                        if (r11 == null) {
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-410444799414272L);
                        } else {
                            r0 = r11;
                        }
                        r0.postDelayed(new ᲁᲁᛲᛵ(i2, mainActivity), 360L);
                    }
                }
                ᛶᲇᛸᛵ r12 = mainActivity.ᛸᛳᛱᛷ;
                if (r12 != null) {
                    r12.getViewTreeObserver().addOnPreDrawListener(new ᛶᛵᛴᛷ(mainActivity));
                    return;
                }
                return;
            default:
                ᛷᛷᛳᛸ r1 = (ᛷᛷᛳᛸ) this.ᲁᲈᲁᛶ;
                int i4 = this.ᛲᛲᛸᲈ;
                ImageView imageView = (ImageView) this.ᛸᛳᛱᛷ;
                Drawable drawable = (Drawable) this.ᲀᛵᛵᲁ;
                if (r1.ᛴᛱᛲᛵ == i4 && imageView.getDrawable() == drawable && drawable != null) {
                    i2 = i4 == 5 ? 1 : 0;
                    int width = (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
                    int height = (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
                    int intrinsicWidth = drawable.getIntrinsicWidth();
                    int intrinsicHeight = drawable.getIntrinsicHeight();
                    if (width <= 0 || height <= 0 || intrinsicWidth <= 0 || intrinsicHeight <= 0) {
                        return;
                    }
                    float f = width;
                    float f2 = intrinsicWidth;
                    float f3 = height;
                    float f4 = intrinsicHeight;
                    float fMax = Math.max(f / f2, f3 / f4);
                    float f5 = (f - (f2 * fMax)) / 2.0f;
                    float f6 = i2 != 0 ? f3 - (f4 * fMax) : 0.0f;
                    Matrix matrix = new Matrix();
                    matrix.setScale(fMax, fMax);
                    matrix.postTranslate(f5, f6);
                    imageView.setImageMatrix(matrix);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ᛳᲈᛶᲀ(ᛷᛷᛳᛸ r2, int i, ImageView imageView, Drawable drawable) {
        this.ᲁᲈᲁᛶ = r2;
        this.ᛲᛲᛸᲈ = i;
        this.ᛸᛳᛱᛷ = imageView;
        this.ᲀᛵᛵᲁ = drawable;
    }
}
