package yyds;

import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛷᛳᛸ implements ᲁᲁᲀ {
    public final /* synthetic */ ᛶᲇᛸᛵ ᛴᛱᛲᛵ;

    public /* synthetic */ ᛳᛷᛳᛸ(ᛶᲇᛸᛵ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    public final void ᛴᛱᛲᛵ(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        ᛶᲇᛸᛵ r13 = this.ᛴᛱᛲᛵ;
        int i10 = r13.ᛷᲈᛸᲀ.ᲁᲈᲁᛶ();
        int i11 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            ᛳᛵᲁᲈ r10 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(r13.ᛷᲈᛸᲀ.ᛲᛲᛸᲈ(i12));
            if (r10 != null && (i9 = r10.ᲇᛲᛲᛳ) >= i4 && i9 <= i3) {
                if (ᛶᲇᛸᛵ.ᲈᛳᲇᛸ) {
                    Log.d("RecyclerView", "offsetPositionRecordsForMove attached child " + i12 + " holder " + r10);
                }
                if (r10.ᲇᛲᛲᛳ == i) {
                    r10.ᛶᛲᲁᲀ(i2 - i, false);
                } else {
                    r10.ᛶᛲᲁᲀ(i5, false);
                }
                r13.ᛱᲀᛲᲀ.ᛴᛱᛲᛵ = true;
            }
        }
        ArrayList arrayList = r13.ᲁᲈᲁᛶ.ᲇᛲᛲᛳ;
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i11 = 1;
        }
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            ᛳᛵᲁᲈ r11 = (ᛳᛵᲁᲈ) arrayList.get(i13);
            if (r11 != null && (i8 = r11.ᲇᛲᛲᛳ) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    r11.ᛶᛲᲁᲀ(i2 - i, false);
                } else {
                    r11.ᛶᛲᲁᲀ(i11, false);
                }
                if (ᛶᲇᛸᛵ.ᲈᛳᲇᛸ) {
                    Log.d("RecyclerView", "offsetPositionRecordsForMove cached child " + i13 + " holder " + r11);
                }
            }
        }
        r13.requestLayout();
        r13.ᛶᛱᲇᛶ = true;
    }

    @Override // yyds.ᲁᲁᲀ
    public final void ᛶᛲᲁᲀ() {
        this.ᛴᛱᛲᛵ.ᛸᛸᛶᲈ();
    }

    public final void ᛶᛴᛵᲁ(ᲀᛴᛴᛷ r3) {
        byte b = r3.ᛶᛴᛵᲁ;
        ᛶᲇᛸᛵ r2 = this.ᛴᛱᛲᛵ;
        if (b == 1) {
            r2.ᲁᛵᲀᛵ.ᛲᲁᛷᛶ(r3.ᲈᛵᲇᛶ, r3.ᛸᛲᛵᲁ);
            return;
        }
        if (b == 2) {
            r2.ᲁᛵᲀᛵ.ᲈᛴᛸᲀ(r3.ᲈᛵᲇᛶ, r3.ᛸᛲᛵᲁ);
        } else if (b == 4) {
            r2.ᲁᛵᲀᛵ.ᛸᛲᛱᲀ(r3.ᲈᛵᲇᛶ, r3.ᛸᛲᛵᲁ);
        } else {
            if (b != 8) {
                return;
            }
            r2.ᲁᛵᲀᛵ.ᛸᲁᲈᲀ(r3.ᲈᛵᲇᛶ, r3.ᛸᛲᛵᲁ);
        }
    }

    public final void ᛸᛲᛵᲁ(int i, int i2, Object obj) {
        int i3;
        int i4;
        ᛶᲇᛸᛵ r7 = this.ᛴᛱᛲᛵ;
        int i5 = r7.ᛷᲈᛸᲀ.ᲁᲈᲁᛶ();
        int i6 = i2 + i;
        for (int i7 = 0; i7 < i5; i7++) {
            View view = r7.ᛷᲈᛸᲀ.ᛲᛲᛸᲈ(i7);
            ᛳᛵᲁᲈ r5 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(view);
            if (r5 != null && !r5.ᲇᲈᛱᛵ() && (i4 = r5.ᲇᛲᛲᛳ) >= i && i4 < i6) {
                r5.ᛶᛴᛵᲁ(2);
                if (obj == null) {
                    r5.ᛶᛴᛵᲁ(1024);
                } else if ((r5.ᛸᛳᛱᛷ & 1024) == 0) {
                    if (r5.ᲀᛵᛵᲁ == null) {
                        ArrayList arrayList = new ArrayList();
                        r5.ᲀᛵᛵᲁ = arrayList;
                        r5.ᛷᲈᛸᲀ = Collections.unmodifiableList(arrayList);
                    }
                    r5.ᲀᛵᛵᲁ.add(obj);
                }
                ((ᲈᲁᲀᲀ) view.getLayoutParams()).ᲇᛲᛲᛳ = true;
            }
        }
        ᛴᲁᛲᛱ r10 = r7.ᲁᲈᲁᛶ;
        ArrayList arrayList2 = r10.ᲇᛲᛲᛳ;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            ᛳᛵᲁᲈ r4 = (ᛳᛵᲁᲈ) arrayList2.get(size);
            if (r4 != null && (i3 = r4.ᲇᛲᛲᛳ) >= i && i3 < i6) {
                r4.ᛶᛴᛵᲁ(2);
                r10.ᛲᛲᛸᲈ(size);
            }
        }
        r7.ᛸᛷᛶᛳ = true;
    }

    @Override // yyds.ᲁᲁᲀ
    public final float ᲀᛵᛵᲁ() {
        float f;
        ᛶᲇᛸᛵ r1 = this.ᛴᛱᛲᛵ;
        if (r1.ᲁᛵᲀᛵ.ᲇᛸᛵᛶ()) {
            f = r1.ᛸᲀᲇᛲ;
        } else {
            if (!r1.ᲁᛵᲀᛵ.ᛸᛲᛵᲁ()) {
                return 0.0f;
            }
            f = r1.ᛸᛲᛱᲀ;
        }
        return -f;
    }

    @Override // yyds.ᲁᲁᲀ
    public final boolean ᲇᛲᛲᛳ(float f) {
        int i;
        int i2;
        ᛶᲇᛸᛵ r3 = this.ᛴᛱᛲᛵ;
        if (r3.ᲁᛵᲀᛵ.ᲇᛸᛵᛶ()) {
            i2 = (int) f;
            i = 0;
        } else if (r3.ᲁᛵᲀᛵ.ᛸᛲᛵᲁ()) {
            i = (int) f;
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return false;
        }
        r3.ᛸᛸᛶᲈ();
        return r3.ᲁᛱᲀᲈ(i, i2, 0, Integer.MAX_VALUE);
    }

    public final void ᲇᛸᛵᛶ(int i, int i2) {
        ᛶᲇᛸᛵ r11 = this.ᛴᛱᛲᛵ;
        int i3 = r11.ᛷᲈᛸᲀ.ᲁᲈᲁᛶ();
        for (int i4 = 0; i4 < i3; i4++) {
            ᛳᛵᲁᲈ r7 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(r11.ᛷᲈᛸᲀ.ᛲᛲᛸᲈ(i4));
            if (r7 != null && !r7.ᲇᲈᛱᛵ() && r7.ᲇᛲᛲᛳ >= i) {
                if (ᛶᲇᛸᛵ.ᲈᛳᲇᛸ) {
                    Log.d("RecyclerView", "offsetPositionRecordsForInsert attached child " + i4 + " holder " + r7 + " now at position " + (r7.ᲇᛲᛲᛳ + i2));
                }
                r7.ᛶᛲᲁᲀ(i2, false);
                r11.ᛱᲀᛲᲀ.ᛴᛱᛲᛵ = true;
            }
        }
        ArrayList arrayList = r11.ᲁᲈᲁᛶ.ᲇᛲᛲᛳ;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            ᛳᛵᲁᲈ r8 = (ᛳᛵᲁᲈ) arrayList.get(i5);
            if (r8 != null && r8.ᲇᛲᛲᛳ >= i) {
                if (ᛶᲇᛸᛵ.ᲈᛳᲇᛸ) {
                    Log.d("RecyclerView", "offsetPositionRecordsForInsert cached " + i5 + " holder " + r8 + " now at position " + (r8.ᲇᛲᛲᛳ + i2));
                }
                r8.ᛶᛲᲁᲀ(i2, false);
            }
        }
        r11.requestLayout();
        r11.ᛶᛱᲇᛶ = true;
    }

    public final ᛳᛵᲁᲈ ᲈᛵᲇᛶ(int i) {
        ᛶᲇᛸᛵ r6 = this.ᛴᛱᛲᛵ;
        int i2 = r6.ᛷᲈᛸᲀ.ᲁᲈᲁᛶ();
        ᛳᛵᲁᲈ r3 = null;
        for (int i3 = 0; i3 < i2; i3++) {
            ᛳᛵᲁᲈ r4 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(r6.ᛷᲈᛸᲀ.ᛲᛲᛸᲈ(i3));
            if (r4 != null && !r4.ᛸᛳᛱᛷ() && r4.ᲇᛲᛲᛳ == i) {
                if (!r6.ᛷᲈᛸᲀ.ᲇᛲᛲᛳ.contains(r4.ᛶᛴᛵᲁ)) {
                    r3 = r4;
                    break;
                }
                r3 = r4;
            }
        }
        if (r3 != null) {
            if (!r6.ᛷᲈᛸᲀ.ᲇᛲᛲᛳ.contains(r3.ᛶᛴᛵᲁ)) {
                return r3;
            }
            if (ᛶᲇᛸᛵ.ᲈᛳᲇᛸ) {
                Log.d("RecyclerView", "assuming view holder cannot be find because it is hidden");
            }
        }
        return null;
    }
}
