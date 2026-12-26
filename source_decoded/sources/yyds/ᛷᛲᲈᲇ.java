package yyds;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛲᲈᲇ {
    public final TextView ᛲᛲᛸᲈ;
    public final Context ᲁᲈᲁᛶ;
    public int ᛶᛴᛵᲁ = 0;
    public float ᲈᛵᲇᛶ = -1.0f;
    public float ᲇᛲᛲᛳ = -1.0f;
    public float ᛸᛲᛵᲁ = -1.0f;
    public int[] ᲇᛸᛵᛶ = new int[0];
    public boolean ᛴᛱᛲᛵ = false;

    public ᛷᛲᲈᲇ(TextView textView) {
        this.ᛲᛲᛸᲈ = textView;
        this.ᲁᲈᲁᛶ = textView.getContext();
        new ᛴᛱᲇ();
    }

    public static int[] ᛶᛴᛵᲁ(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i : iArr) {
                if (i > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i)) < 0) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i2 = 0; i2 < size; i2++) {
                    iArr2[i2] = ((Integer) arrayList.get(i2)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    public final boolean ᲈᛵᲇᛶ() {
        return !(this.ᛲᛲᛸᲈ instanceof ᲇᛶᛵᛴ);
    }
}
