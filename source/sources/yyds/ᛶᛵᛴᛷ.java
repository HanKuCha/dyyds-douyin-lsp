package yyds;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.ss.android.ugc.awemes.MainActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᛵᛴᛷ implements ViewTreeObserver.OnPreDrawListener {
    public final Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 2;

    public ᛶᛵᛴᛷ(ᲈᛶᛳ r2) {
        this.ᛲᛲᛸᲈ = new WeakReference(r2);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() throws Throwable {
        byte b = this.ᛴᛱᛲᛵ;
        int i = 0;
        Object obj = this.ᛲᛲᛸᲈ;
        ᛶᲇᛸᛵ r6 = null;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (Log.isLoggable("CustomViewTarget", 2)) {
                    Log.v("CustomViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                ᲈᛶᛳ r12 = (ᲈᛶᛳ) ((WeakReference) obj).get();
                if (r12 != null) {
                    ArrayList arrayList = r12.ᲈᛵᲇᛶ;
                    View view = r12.ᛶᛴᛵᲁ;
                    if (!arrayList.isEmpty()) {
                        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        int i2 = r12.ᛶᛴᛵᲁ(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
                        int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
                        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                        int i3 = r12.ᛶᛴᛵᲁ(view.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
                        if ((i2 > 0 || i2 == Integer.MIN_VALUE) && (i3 > 0 || i3 == Integer.MIN_VALUE)) {
                            Iterator it = new ArrayList(arrayList).iterator();
                            while (it.hasNext()) {
                                ((ᛲᛴᲈᛸ) it.next()).ᲁᲈᛳᛸ(i2, i3);
                            }
                            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                            if (viewTreeObserver.isAlive()) {
                                viewTreeObserver.removeOnPreDrawListener(r12.ᲇᛲᛲᛳ);
                            }
                            r12.ᲇᛲᛲᛳ = null;
                            arrayList.clear();
                        }
                    }
                }
                break;
            case 1:
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                ᲀᲇᛵᲀ r13 = (ᲀᲇᛵᲀ) ((WeakReference) obj).get();
                if (r13 != null) {
                    ArrayList arrayList2 = r13.ᲈᛵᲇᛶ;
                    ImageView imageView = r13.ᛶᛴᛵᲁ;
                    if (!arrayList2.isEmpty()) {
                        int paddingRight2 = imageView.getPaddingRight() + imageView.getPaddingLeft();
                        ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                        int i4 = r13.ᛶᛴᛵᲁ(imageView.getWidth(), layoutParams3 != null ? layoutParams3.width : 0, paddingRight2);
                        int paddingBottom2 = imageView.getPaddingBottom() + imageView.getPaddingTop();
                        ViewGroup.LayoutParams layoutParams4 = imageView.getLayoutParams();
                        int i5 = r13.ᛶᛴᛵᲁ(imageView.getHeight(), layoutParams4 != null ? layoutParams4.height : 0, paddingBottom2);
                        if ((i4 > 0 || i4 == Integer.MIN_VALUE) && (i5 > 0 || i5 == Integer.MIN_VALUE)) {
                            Iterator it2 = new ArrayList(arrayList2).iterator();
                            while (it2.hasNext()) {
                                ((ᛲᛴᲈᛸ) it2.next()).ᲁᲈᛳᛸ(i4, i5);
                            }
                            ViewTreeObserver viewTreeObserver2 = imageView.getViewTreeObserver();
                            if (viewTreeObserver2.isAlive()) {
                                viewTreeObserver2.removeOnPreDrawListener(r13.ᲇᛲᛲᛳ);
                            }
                            r13.ᲇᛲᛲᛳ = null;
                            arrayList2.clear();
                        }
                    }
                }
                break;
            default:
                MainActivity mainActivity = (MainActivity) obj;
                ᛶᲇᛸᛵ r0 = mainActivity.ᛸᛳᛱᛷ;
                if (r0 == null) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1385436735344640L);
                    r0 = null;
                }
                r0.getViewTreeObserver().removeOnPreDrawListener(this);
                ᛶᲇᛸᛵ r14 = mainActivity.ᛸᛳᛱᛷ;
                if (r14 == null) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1385492569919488L);
                    r14 = null;
                }
                int childCount = r14.getChildCount();
                if (childCount != 0) {
                    ᛶᲇᛸᛵ r1 = mainActivity.ᛸᛳᛱᛷ;
                    if (r1 == null) {
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1385548404494336L);
                        r1 = null;
                    }
                    r1.getWidth();
                    ᛶᲇᛸᛵ r2 = mainActivity.ᛸᛳᛱᛷ;
                    if (r2 == null) {
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1385604239069184L);
                        r2 = null;
                    }
                    r2.getHeight();
                    float f = mainActivity.ᛵᛷᛶ(180);
                    while (true) {
                        ᛶᲇᛸᛵ r3 = mainActivity.ᛸᛳᛱᛷ;
                        if (i >= childCount) {
                            if (r3 == null) {
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1385715908218880L);
                            } else {
                                r6 = r3;
                            }
                            r6.postDelayed(new ᛸᲈ(mainActivity, (byte) 7), 200L);
                        } else {
                            if (r3 == null) {
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1385660073644032L);
                                r3 = null;
                            }
                            View childAt = r3.getChildAt(i);
                            childAt.setAlpha(0.0f);
                            double d = (i / childCount) * 2.0f * 3.1415927f;
                            float fCos = ((float) Math.cos(d)) * f;
                            float fSin = ((float) Math.sin(d)) * f;
                            childAt.setPivotX(childAt.getWidth() / 2.0f);
                            childAt.setPivotY(childAt.getHeight() / 2.0f);
                            childAt.setCameraDistance(mainActivity.getResources().getDisplayMetrics().density * 8000.0f);
                            childAt.setRotationX(90.0f);
                            childAt.setTranslationX(fCos);
                            childAt.setTranslationZ(fSin);
                            childAt.setTranslationY(-mainActivity.ᛵᛷᛶ(200));
                            childAt.setScaleX(0.3f);
                            childAt.setScaleY(0.3f);
                            i++;
                        }
                    }
                }
                break;
        }
        return true;
    }

    public ᛶᛵᛴᛷ(ᲀᲇᛵᲀ r2) {
        this.ᛲᛲᛸᲈ = new WeakReference(r2);
    }

    public ᛶᛵᛴᛷ(MainActivity mainActivity) {
        this.ᛲᛲᛸᲈ = mainActivity;
    }
}
