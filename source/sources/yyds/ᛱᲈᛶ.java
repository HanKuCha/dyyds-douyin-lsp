package yyds;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.OvershootInterpolator;
import android.widget.LinearLayout;
import com.ss.android.ugc.awemes.MainActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛱᲈᛶ implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛱᲈᛶ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        View childAt;
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛱᛵᲈᛵ r2 = (ᛱᛵᲈᛵ) obj;
                if (!r2.getInternalPopup().ᛶᛴᛵᲁ()) {
                    r2.ᛷᲈᛸᲀ.ᲀᛵᛵᲁ(ᛷᛳᛵᛳ.ᲈᛵᲇᛶ(r2), ᛷᛳᛵᛳ.ᛶᛴᛵᲁ(r2));
                }
                ViewTreeObserver viewTreeObserver = r2.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    ᲁᲇᲁᛱ.ᛶᛴᛵᲁ(viewTreeObserver, this);
                }
                break;
            case 1:
                ᛲᛲᲀᛳ r3 = (ᛲᛲᲀᛳ) obj;
                ᛱᛵᲈᛵ r6 = r3.ᲁᛱᲀᲈ;
                WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                if (r6.isAttachedToWindow() && r6.getGlobalVisibleRect(r3.ᛶᲈᛸ)) {
                    r3.ᛸᛳᛶᲁ();
                    r3.show();
                } else {
                    r3.dismiss();
                }
                break;
            case 2:
                ᛲᛴᲇᛶ r4 = (ᛲᛴᲇᛶ) obj;
                ArrayList arrayList = r4.ᛶᛲᲁᲀ;
                if (r4.ᛶᛴᛵᲁ() && arrayList.size() > 0 && !((ᛱᛴᲀᲀ) arrayList.get(0)).ᛶᛴᛵᲁ.ᲇᲀᛴᛸ) {
                    View view = r4.ᲈᛶᛱᛳ;
                    if (view != null && view.isShown()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((ᛱᛴᲀᲀ) it.next()).ᛶᛴᛵᲁ.show();
                        }
                    } else {
                        r4.dismiss();
                    }
                    break;
                }
                break;
            case 3:
                MainActivity mainActivity = (MainActivity) obj;
                LinearLayout linearLayout = mainActivity.ᲁᲈᲁᛶ;
                LinearLayout linearLayout2 = null;
                if (linearLayout == null) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1409595926384640L);
                    linearLayout = null;
                }
                linearLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                LinearLayout linearLayout3 = mainActivity.ᲁᲈᲁᛶ;
                if (linearLayout3 != null && (childAt = linearLayout3.getChildAt(0)) != null) {
                    LinearLayout linearLayout4 = mainActivity.ᲁᲈᲁᛶ;
                    if (linearLayout4 == null) {
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-409040345108480L);
                    } else {
                        linearLayout2 = linearLayout4;
                    }
                    View childAt2 = linearLayout2.getChildAt(1);
                    childAt.setAlpha(0.0f);
                    childAt.setTranslationY(-mainActivity.ᛵᛷᛶ(40));
                    childAt.setScaleX(0.95f);
                    childAt.setScaleY(0.95f);
                    childAt.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(120L).setDuration(460L).setInterpolator(new OvershootInterpolator(0.8f)).start();
                    if (childAt2 != null) {
                        childAt2.setAlpha(0.0f);
                        childAt2.setTranslationY(mainActivity.ᛵᛷᛶ(24));
                        childAt2.animate().alpha(1.0f).translationY(0.0f).setStartDelay(320L).setDuration(360L).setInterpolator(new OvershootInterpolator(0.6f)).start();
                    }
                    break;
                }
                break;
            default:
                ᛲᛷᛲᛳ r5 = (ᛲᛷᛲᛳ) obj;
                ᛷᲈᲈᲀ r7 = r5.ᛶᛲᲁᲀ;
                if (r5.ᛶᛴᛵᲁ() && !r7.ᲇᲀᛴᛸ) {
                    View view2 = r5.ᛸᛳᛶᲁ;
                    if (view2 != null && view2.isShown()) {
                        r7.show();
                    } else {
                        r5.dismiss();
                    }
                    break;
                }
                break;
        }
    }
}
