package yyds;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛵᲈᛵ implements Runnable {
    public final /* synthetic */ ᛶᲇᛸᛵ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛸᛵᲈᛵ(ᛶᲇᛸᛵ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0114  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        byte b = this.ᛴᛱᛲᛵ;
        ᛶᲇᛸᛵ r0 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (r0.ᛳᲈᲁᛲ && !r0.isLayoutRequested()) {
                    if (!r0.ᛶᛱᛳᛸ) {
                        r0.requestLayout();
                    } else if (r0.ᲇᲀᛴᛸ) {
                        r0.ᲁᛵᛵᛶ = true;
                    } else {
                        r0.ᛲᛴᲁᛷ();
                    }
                    break;
                }
                break;
            default:
                ᛸᛲᛸᲈ r1 = r0.ᛶᛱᛸᛲ;
                if (r1 != null) {
                    ᛸᲇᲀᛲ r2 = (ᛸᲇᲀᛲ) r1;
                    long j = r2.ᛸᛲᛵᲁ;
                    ArrayList<ᛳᛵᲁᲈ> arrayList = r2.ᲁᲈᲁᛶ;
                    boolean zIsEmpty = arrayList.isEmpty();
                    ArrayList arrayList2 = r2.ᲀᛵᛵᲁ;
                    boolean zIsEmpty2 = arrayList2.isEmpty();
                    ArrayList arrayList3 = r2.ᛷᲈᛸᲀ;
                    boolean zIsEmpty3 = arrayList3.isEmpty();
                    ArrayList arrayList4 = r2.ᛸᛳᛱᛷ;
                    boolean zIsEmpty4 = arrayList4.isEmpty();
                    if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
                        z = false;
                    } else {
                        for (ᛳᛵᲁᲈ r15 : arrayList) {
                            View view = r15.ᛶᛴᛵᲁ;
                            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                            r2.ᛵᛷᛶ.add(r15);
                            viewPropertyAnimatorAnimate.setDuration(j).alpha(0.0f).setListener(new ᛴᲈᛸᲈ(r2, r15, viewPropertyAnimatorAnimate, view)).start();
                            arrayList = arrayList;
                            zIsEmpty = zIsEmpty;
                        }
                        boolean z2 = zIsEmpty;
                        arrayList.clear();
                        if (!zIsEmpty2) {
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.addAll(arrayList2);
                            r2.ᛶᛲᲁᲀ.add(arrayList5);
                            arrayList2.clear();
                            ᛴᲀᛵᛸ r3 = new ᛴᲀᛵᛸ(r2, arrayList5, (byte) 0);
                            if (z2) {
                                r3.run();
                            } else {
                                View view2 = ((ᛵᛴᛲᛱ) arrayList5.get(0)).ᛶᛴᛵᲁ.ᛶᛴᛵᲁ;
                                WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                                view2.postOnAnimationDelayed(r3, j);
                            }
                        }
                        if (!zIsEmpty3) {
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.addAll(arrayList3);
                            r2.ᲁᛱᲇᛳ.add(arrayList6);
                            arrayList3.clear();
                            ᛴᲀᛵᛸ r4 = new ᛴᲀᛵᛸ(r2, arrayList6, (byte) 1);
                            if (z2) {
                                r4.run();
                            } else {
                                View view3 = ((ᲀᛶᛲᛶ) arrayList6.get(0)).ᛶᛴᛵᲁ.ᛶᛴᛵᲁ;
                                WeakHashMap weakHashMap2 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                                view3.postOnAnimationDelayed(r4, j);
                            }
                        }
                        if (zIsEmpty4) {
                            z = false;
                        } else {
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.addAll(arrayList4);
                            r2.ᲁᲈᛳᛸ.add(arrayList7);
                            arrayList4.clear();
                            ᛴᲀᛵᛸ r5 = new ᛴᲀᛵᛸ(r2, arrayList7, (byte) 2);
                            if (z2 && zIsEmpty2 && zIsEmpty3) {
                                r5.run();
                                z = false;
                            } else {
                                if (z2) {
                                    j = 0;
                                }
                                long jMax = Math.max(!zIsEmpty2 ? r2.ᲇᛸᛵᛶ : 0L, zIsEmpty3 ? 0L : r2.ᛴᛱᛲᛵ) + j;
                                z = false;
                                View view4 = ((ᛳᛵᲁᲈ) arrayList7.get(0)).ᛶᛴᛵᲁ;
                                WeakHashMap weakHashMap3 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                                view4.postOnAnimationDelayed(r5, jMax);
                            }
                        }
                    }
                } else {
                    z = false;
                }
                r0.ᛸᛸᛶᲈ = z;
                break;
        }
    }
}
