package yyds;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲇᲀᛲ extends ᛸᛲᛸᲈ {
    public static TimeInterpolator ᲁᛵᲀᛵ;
    public boolean ᛲᛲᛸᲈ;
    public ArrayList ᛲᛴᲁᛷ;
    public ArrayList ᛵᛷᛶ;
    public ArrayList ᛶᛲᲁᲀ;
    public ArrayList ᛷᲈᛸᲀ;
    public ArrayList ᛸᛳᛱᛷ;
    public ArrayList ᛸᛳᛶᲁ;
    public ArrayList ᲀᛵᛵᲁ;
    public ArrayList ᲁᛱᲇᛳ;
    public ArrayList ᲁᲈᛳᛸ;
    public ArrayList ᲁᲈᲁᛶ;
    public ArrayList ᲇᲈᛱᛵ;

    public static void ᲁᲈᲁᛶ(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((ᛳᛵᲁᲈ) arrayList.get(size)).ᛶᛴᛵᲁ.animate().cancel();
        }
    }

    public final boolean ᛲᛲᛸᲈ(ᛳᛵᲁᲈ r4, int i, int i2, int i3, int i4) {
        View view = r4.ᛶᛴᛵᲁ;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) r4.ᛶᛴᛵᲁ.getTranslationY());
        ᲁᲈᛳᛸ(r4);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 != 0) {
            view.setTranslationX(-i5);
        } else if (i6 == 0) {
            ᲇᛲᛲᛳ(r4);
            return false;
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        ArrayList arrayList = this.ᲀᛵᛵᲁ;
        ᛵᛴᛲᛱ r0 = new ᛵᛴᛲᛱ();
        r0.ᛶᛴᛵᲁ = r4;
        r0.ᲈᛵᲇᛶ = translationX;
        r0.ᲇᛲᛲᛳ = translationY;
        r0.ᛸᛲᛵᲁ = i3;
        r0.ᲇᛸᛵᛶ = i4;
        arrayList.add(r0);
        return true;
    }

    @Override // yyds.ᛸᛲᛸᲈ
    public final boolean ᛴᛱᛲᛵ() {
        return (this.ᛸᛳᛱᛷ.isEmpty() && this.ᛷᲈᛸᲀ.isEmpty() && this.ᲀᛵᛵᲁ.isEmpty() && this.ᲁᲈᲁᛶ.isEmpty() && this.ᲇᲈᛱᛵ.isEmpty() && this.ᛵᛷᛶ.isEmpty() && this.ᛲᛴᲁᛷ.isEmpty() && this.ᛸᛳᛶᲁ.isEmpty() && this.ᛶᛲᲁᲀ.isEmpty() && this.ᲁᲈᛳᛸ.isEmpty() && this.ᲁᛱᲇᛳ.isEmpty()) ? false : true;
    }

    @Override // yyds.ᛸᛲᛸᲈ
    public final boolean ᛶᛴᛵᲁ(ᛳᛵᲁᲈ r9, ᛳᛵᲁᲈ r10, ᛸᛸᛳᛶ r11, ᛸᛸᛳᛶ r12) {
        int i;
        int i2 = r11.ᛶᛴᛵᲁ;
        int i3 = r11.ᲈᛵᲇᛶ;
        if (r10.ᲇᲈᛱᛵ()) {
            i = r11.ᛶᛴᛵᲁ;
        } else {
            i = r12.ᛶᛴᛵᲁ;
            r11 = r12;
        }
        int i4 = r11.ᲈᛵᲇᛶ;
        if (r9 == r10) {
            return ᛲᛲᛸᲈ(r9, i2, i3, i, i4);
        }
        View view = r9.ᛶᛴᛵᲁ;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        ᲁᲈᛳᛸ(r9);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = r10.ᛶᛴᛵᲁ;
        ᲁᲈᛳᛸ(r10);
        view2.setTranslationX(-((int) ((i - i2) - translationX)));
        view2.setTranslationY(-((int) ((i4 - i3) - translationY)));
        view2.setAlpha(0.0f);
        ArrayList arrayList = this.ᛷᲈᛸᲀ;
        ᲀᛶᛲᛶ r13 = new ᲀᛶᛲᛶ();
        r13.ᛶᛴᛵᲁ = r9;
        r13.ᲈᛵᲇᛶ = r10;
        r13.ᲇᛲᛲᛳ = i2;
        r13.ᛸᛲᛵᲁ = i3;
        r13.ᲇᛸᛵᛶ = i;
        r13.ᛴᛱᛲᛵ = i4;
        arrayList.add(r13);
        return true;
    }

    public final boolean ᛷᲈᛸᲀ(ᲀᛶᛲᛶ r3, ᛳᛵᲁᲈ r4) {
        if (r3.ᲈᛵᲇᛶ == r4) {
            r3.ᲈᛵᲇᛶ = null;
        } else {
            if (r3.ᛶᛴᛵᲁ != r4) {
                return false;
            }
            r3.ᛶᛴᛵᲁ = null;
        }
        View view = r4.ᛶᛴᛵᲁ;
        View view2 = r4.ᛶᛴᛵᲁ;
        view.setAlpha(1.0f);
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        ᲇᛲᛲᛳ(r4);
        return true;
    }

    @Override // yyds.ᛸᛲᛸᲈ
    public final void ᛸᛲᛵᲁ(ᛳᛵᲁᲈ r10) {
        ArrayList arrayList = this.ᲁᲈᛳᛸ;
        ArrayList arrayList2 = this.ᛶᛲᲁᲀ;
        ArrayList arrayList3 = this.ᲁᛱᲇᛳ;
        View view = r10.ᛶᛴᛵᲁ;
        view.animate().cancel();
        ArrayList arrayList4 = this.ᲀᛵᛵᲁ;
        int size = arrayList4.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((ᛵᛴᛲᛱ) arrayList4.get(size)).ᛶᛴᛵᲁ == r10) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                ᲇᛲᛲᛳ(r10);
                arrayList4.remove(size);
            }
        }
        ᲀᛵᛵᲁ(this.ᛷᲈᛸᲀ, r10);
        if (this.ᲁᲈᲁᛶ.remove(r10)) {
            view.setAlpha(1.0f);
            ᲇᛲᛲᛳ(r10);
        }
        if (this.ᛸᛳᛱᛷ.remove(r10)) {
            view.setAlpha(1.0f);
            ᲇᛲᛲᛳ(r10);
        }
        for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList5 = (ArrayList) arrayList3.get(size2);
            ᲀᛵᛵᲁ(arrayList5, r10);
            if (arrayList5.isEmpty()) {
                arrayList3.remove(size2);
            }
        }
        for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList6 = (ArrayList) arrayList2.get(size3);
            for (int size4 = arrayList6.size() - 1; size4 >= 0; size4--) {
                if (((ᛵᛴᛲᛱ) arrayList6.get(size4)).ᛶᛴᛵᲁ == r10) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    ᲇᛲᛲᛳ(r10);
                    arrayList6.remove(size4);
                    if (!arrayList6.isEmpty()) {
                        break;
                    }
                    arrayList2.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList.get(size5);
            if (arrayList7.remove(r10)) {
                view.setAlpha(1.0f);
                ᲇᛲᛲᛳ(r10);
                if (arrayList7.isEmpty()) {
                    arrayList.remove(size5);
                }
            }
        }
        this.ᛵᛷᛶ.remove(r10);
        this.ᛲᛴᲁᛷ.remove(r10);
        this.ᛸᛳᛶᲁ.remove(r10);
        this.ᲇᲈᛱᛵ.remove(r10);
        ᛸᛳᛱᛷ();
    }

    public final void ᛸᛳᛱᛷ() {
        if (ᛴᛱᛲᛵ()) {
            return;
        }
        ArrayList arrayList = this.ᲈᛵᲇᛶ;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            arrayList.get(0).getClass();
            ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
        }
    }

    public final void ᲀᛵᛵᲁ(ArrayList arrayList, ᛳᛵᲁᲈ r5) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ᲀᛶᛲᛶ r1 = (ᲀᛶᛲᛶ) arrayList.get(size);
            if (ᛷᲈᛸᲀ(r1, r5) && r1.ᛶᛴᛵᲁ == null && r1.ᲈᛵᲇᛶ == null) {
                arrayList.remove(r1);
            }
        }
    }

    public final void ᲁᲈᛳᛸ(ᛳᛵᲁᲈ r3) {
        if (ᲁᛵᲀᛵ == null) {
            ᲁᛵᲀᛵ = new ValueAnimator().getInterpolator();
        }
        r3.ᛶᛴᛵᲁ.animate().setInterpolator(ᲁᛵᲀᛵ);
        ᛸᛲᛵᲁ(r3);
    }

    @Override // yyds.ᛸᛲᛸᲈ
    public final void ᲇᛸᛵᛶ() {
        ArrayList arrayList = this.ᛷᲈᛸᲀ;
        ArrayList arrayList2 = this.ᲁᛱᲇᛳ;
        ArrayList arrayList3 = this.ᲁᲈᛳᛸ;
        ArrayList arrayList4 = this.ᛶᛲᲁᲀ;
        ArrayList arrayList5 = this.ᛸᛳᛱᛷ;
        ArrayList arrayList6 = this.ᲁᲈᲁᛶ;
        ArrayList arrayList7 = this.ᲀᛵᛵᲁ;
        int size = arrayList7.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            ᛵᛴᛲᛱ r9 = (ᛵᛴᛲᛱ) arrayList7.get(size);
            View view = r9.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            ᲇᛲᛲᛳ(r9.ᛶᛴᛵᲁ);
            arrayList7.remove(size);
        }
        for (int size2 = arrayList6.size() - 1; size2 >= 0; size2--) {
            ᲇᛲᛲᛳ((ᛳᛵᲁᲈ) arrayList6.get(size2));
            arrayList6.remove(size2);
        }
        int size3 = arrayList5.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            ᛳᛵᲁᲈ r7 = (ᛳᛵᲁᲈ) arrayList5.get(size3);
            r7.ᛶᛴᛵᲁ.setAlpha(1.0f);
            ᲇᛲᛲᛳ(r7);
            arrayList5.remove(size3);
        }
        for (int size4 = arrayList.size() - 1; size4 >= 0; size4--) {
            ᲀᛶᛲᛶ r5 = (ᲀᛶᛲᛶ) arrayList.get(size4);
            ᛳᛵᲁᲈ r8 = r5.ᛶᛴᛵᲁ;
            if (r8 != null) {
                ᛷᲈᛸᲀ(r5, r8);
            }
            ᛳᛵᲁᲈ r10 = r5.ᲈᛵᲇᛶ;
            if (r10 != null) {
                ᛷᲈᛸᲀ(r5, r10);
            }
        }
        arrayList.clear();
        if (ᛴᛱᛲᛵ()) {
            for (int size5 = arrayList4.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList8 = (ArrayList) arrayList4.get(size5);
                for (int size6 = arrayList8.size() - 1; size6 >= 0; size6--) {
                    ᛵᛴᛲᛱ r11 = (ᛵᛴᛲᛱ) arrayList8.get(size6);
                    View view2 = r11.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    ᲇᛲᛲᛳ(r11.ᛶᛴᛵᲁ);
                    arrayList8.remove(size6);
                    if (arrayList8.isEmpty()) {
                        arrayList4.remove(arrayList8);
                    }
                }
            }
            for (int size7 = arrayList3.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList9 = (ArrayList) arrayList3.get(size7);
                for (int size8 = arrayList9.size() - 1; size8 >= 0; size8--) {
                    ᛳᛵᲁᲈ r6 = (ᛳᛵᲁᲈ) arrayList9.get(size8);
                    r6.ᛶᛴᛵᲁ.setAlpha(1.0f);
                    ᲇᛲᛲᛳ(r6);
                    arrayList9.remove(size8);
                    if (arrayList9.isEmpty()) {
                        arrayList3.remove(arrayList9);
                    }
                }
            }
            for (int size9 = arrayList2.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList2.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    ᲀᛶᛲᛶ r4 = (ᲀᛶᛲᛶ) arrayList10.get(size10);
                    ᛳᛵᲁᲈ r12 = r4.ᛶᛴᛵᲁ;
                    if (r12 != null) {
                        ᛷᲈᛸᲀ(r4, r12);
                    }
                    ᛳᛵᲁᲈ r13 = r4.ᲈᛵᲇᛶ;
                    if (r13 != null) {
                        ᛷᲈᛸᲀ(r4, r13);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList2.remove(arrayList10);
                    }
                }
            }
            ᲁᲈᲁᛶ(this.ᛵᛷᛶ);
            ᲁᲈᲁᛶ(this.ᲇᲈᛱᛵ);
            ᲁᲈᲁᛶ(this.ᛲᛴᲁᛷ);
            ᲁᲈᲁᛶ(this.ᛸᛳᛶᲁ);
            ArrayList arrayList11 = this.ᲈᛵᲇᛶ;
            if (arrayList11.size() <= 0) {
                arrayList11.clear();
            } else {
                arrayList11.get(0).getClass();
                ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
            }
        }
    }
}
