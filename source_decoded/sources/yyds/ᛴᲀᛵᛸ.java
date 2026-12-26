package yyds;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲀᛵᛸ implements Runnable {
    public final /* synthetic */ ArrayList ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛸᲇᲀᛲ ᲁᲈᲁᛶ;

    public /* synthetic */ ᛴᲀᛵᛸ(ᛸᲇᲀᛲ r1, ArrayList arrayList, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᲁᲈᲁᛶ = r1;
        this.ᛲᛲᛸᲈ = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.ᛴᛱᛲᛵ;
        ArrayList arrayList = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    ᛸᲇᲀᛲ r5 = this.ᲁᲈᲁᛶ;
                    if (!zHasNext) {
                        arrayList.clear();
                        r5.ᛶᛲᲁᲀ.remove(arrayList);
                    } else {
                        ᛵᛴᛲᛱ r2 = (ᛵᛴᛲᛱ) it.next();
                        ᛳᛵᲁᲈ r6 = r2.ᛶᛴᛵᲁ;
                        int i = r2.ᲈᛵᲇᛶ;
                        int i2 = r2.ᲇᛲᛲᛳ;
                        int i3 = r2.ᛸᛲᛵᲁ;
                        int i4 = r2.ᲇᛸᛵᛶ;
                        r5.getClass();
                        View view = r6.ᛶᛴᛵᲁ;
                        int i5 = i3 - i;
                        int i6 = i4 - i2;
                        if (i5 != 0) {
                            view.animate().translationX(0.0f);
                        }
                        if (i6 != 0) {
                            view.animate().translationY(0.0f);
                        }
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                        r5.ᲇᲈᛱᛵ.add(r6);
                        viewPropertyAnimatorAnimate.setDuration(r5.ᲇᛸᛵᛶ).setListener(new ᛶᛷᛸᲈ(r5, r6, i5, view, i6, viewPropertyAnimatorAnimate)).start();
                    }
                    break;
                }
                break;
            case 1:
                Iterator it2 = arrayList.iterator();
                while (true) {
                    boolean zHasNext2 = it2.hasNext();
                    ᛸᲇᲀᛲ r7 = this.ᲁᲈᲁᛶ;
                    if (!zHasNext2) {
                        arrayList.clear();
                        r7.ᲁᛱᲇᛳ.remove(arrayList);
                        break;
                    } else {
                        ᲀᛶᛲᛶ r8 = (ᲀᛶᛲᛶ) it2.next();
                        ArrayList arrayList2 = r7.ᛸᛳᛶᲁ;
                        long j = r7.ᛴᛱᛲᛵ;
                        ᛳᛵᲁᲈ r9 = r8.ᛶᛴᛵᲁ;
                        View view2 = r9 == null ? null : r9.ᛶᛴᛵᲁ;
                        ᛳᛵᲁᲈ r10 = r8.ᲈᛵᲇᛶ;
                        View view3 = r10 != null ? r10.ᛶᛴᛵᲁ : null;
                        if (view2 != null) {
                            ViewPropertyAnimator duration = view2.animate().setDuration(j);
                            arrayList2.add(r8.ᛶᛴᛵᲁ);
                            duration.translationX(r8.ᲇᛸᛵᛶ - r8.ᲇᛲᛲᛳ);
                            duration.translationY(r8.ᛴᛱᛲᛵ - r8.ᛸᛲᛵᲁ);
                            duration.alpha(0.0f).setListener(new ᛵᛸᛸᲁ(r7, r8, duration, view2, (byte) 0)).start();
                        }
                        if (view3 != null) {
                            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view3.animate();
                            arrayList2.add(r8.ᲈᛵᲇᛶ);
                            viewPropertyAnimatorAnimate2.translationX(0.0f).translationY(0.0f).setDuration(j).alpha(1.0f).setListener(new ᛵᛸᛸᲁ(r7, r8, viewPropertyAnimatorAnimate2, view3, (byte) 1)).start();
                        }
                    }
                }
                break;
            default:
                Iterator it3 = arrayList.iterator();
                while (true) {
                    boolean zHasNext3 = it3.hasNext();
                    ᛸᲇᲀᛲ r4 = this.ᲁᲈᲁᛶ;
                    if (!zHasNext3) {
                        arrayList.clear();
                        r4.ᲁᲈᛳᛸ.remove(arrayList);
                    } else {
                        ᛳᛵᲁᲈ r1 = (ᛳᛵᲁᲈ) it3.next();
                        r4.getClass();
                        View view4 = r1.ᛶᛴᛵᲁ;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate3 = view4.animate();
                        r4.ᛲᛴᲁᛷ.add(r1);
                        viewPropertyAnimatorAnimate3.alpha(1.0f).setDuration(r4.ᲇᛲᛲᛳ).setListener(new ᛴᲈᛸᲈ(r4, r1, view4, viewPropertyAnimatorAnimate3)).start();
                    }
                    break;
                }
                break;
        }
    }
}
