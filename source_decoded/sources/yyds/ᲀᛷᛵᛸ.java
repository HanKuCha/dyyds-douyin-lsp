package yyds;

import android.database.Observable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛷᛵᛸ extends Observable {
    public final void ᛶᛴᛵᲁ() {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ᛶᲇᛸᛵ r2 = ((ᲁᛵᲁᛶ) ((Observable) this).mObservers.get(size)).ᛶᛴᛵᲁ;
            r2.ᲀᛵᛵᲁ(null);
            r2.ᛱᲀᛲᲀ.ᛴᛱᛲᛵ = true;
            r2.ᛷᲇᛲᛷ(true);
            if (!r2.ᲀᛵᛵᲁ.ᲀᛵᛵᲁ()) {
                r2.requestLayout();
            }
        }
    }

    public final void ᛸᛲᛵᲁ(int i, int i2) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ᲁᛵᲁᛶ r2 = (ᲁᛵᲁᛶ) ((Observable) this).mObservers.get(size);
            ᛶᲇᛸᛵ r3 = r2.ᛶᛴᛵᲁ;
            r3.ᲀᛵᛵᲁ(null);
            ᛲᲁᛴᲁ r4 = r3.ᲀᛵᛵᲁ;
            ArrayList arrayList = (ArrayList) r4.ᲇᛲᛲᛳ;
            if (i2 >= 1) {
                arrayList.add(r4.ᲁᲈᛳᛸ(null, 1, i, i2));
                r4.ᛶᛴᛵᲁ |= 1;
                if (arrayList.size() == 1) {
                    r2.ᛶᛴᛵᲁ();
                }
            }
        }
    }

    public final void ᲇᛲᛲᛳ(int i, int i2) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ᲁᛵᲁᛶ r2 = (ᲁᛵᲁᛶ) ((Observable) this).mObservers.get(size);
            ᛶᲇᛸᛵ r3 = r2.ᛶᛴᛵᲁ;
            r3.ᲀᛵᛵᲁ(null);
            ᛲᲁᛴᲁ r4 = r3.ᲀᛵᛵᲁ;
            ArrayList arrayList = (ArrayList) r4.ᲇᛲᛲᛳ;
            if (i2 >= 1) {
                arrayList.add(r4.ᲁᲈᛳᛸ(null, 4, i, i2));
                r4.ᛶᛴᛵᲁ |= 4;
                if (arrayList.size() == 1) {
                    r2.ᛶᛴᛵᲁ();
                }
            }
        }
    }

    public final void ᲇᛸᛵᛶ(int i, int i2) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ᲁᛵᲁᛶ r2 = (ᲁᛵᲁᛶ) ((Observable) this).mObservers.get(size);
            ᛶᲇᛸᛵ r3 = r2.ᛶᛴᛵᲁ;
            r3.ᲀᛵᛵᲁ(null);
            ᛲᲁᛴᲁ r4 = r3.ᲀᛵᛵᲁ;
            ArrayList arrayList = (ArrayList) r4.ᲇᛲᛲᛳ;
            if (i2 >= 1) {
                arrayList.add(r4.ᲁᲈᛳᛸ(null, 2, i, i2));
                r4.ᛶᛴᛵᲁ |= 2;
                if (arrayList.size() == 1) {
                    r2.ᛶᛴᛵᲁ();
                }
            }
        }
    }

    public final void ᲈᛵᲇᛶ(int i, int i2) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ᲁᛵᲁᛶ r2 = (ᲁᛵᲁᛶ) ((Observable) this).mObservers.get(size);
            ᛶᲇᛸᛵ r3 = r2.ᛶᛴᛵᲁ;
            r3.ᲀᛵᛵᲁ(null);
            ᛲᲁᛴᲁ r4 = r3.ᲀᛵᛵᲁ;
            ArrayList arrayList = (ArrayList) r4.ᲇᛲᛲᛳ;
            if (i != i2) {
                arrayList.add(r4.ᲁᲈᛳᛸ(null, 8, i, i2));
                r4.ᛶᛴᛵᲁ |= 8;
                if (arrayList.size() == 1) {
                    r2.ᛶᛴᛵᲁ();
                }
            }
        }
    }
}
