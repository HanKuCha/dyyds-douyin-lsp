package yyds;

import java.util.ArrayList;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛸᲇᛳᲈ {
    public static final ArrayList ᛶᛴᛵᲁ = new ArrayList();
    public static final Random ᲈᛵᲇᛶ = new Random();

    public static synchronized int ᛶᛴᛵᲁ(int i) {
        int iNextInt;
        while (true) {
            int i2 = i > 20000 ? i - 10000 : i / 2;
            iNextInt = ᲈᛵᲇᛶ.nextInt(i - i2) + i2;
            if (iNextInt != 1025) {
                ArrayList arrayList = ᛶᛴᛵᲁ;
                if (!arrayList.contains(Integer.valueOf(iNextInt))) {
                    arrayList.add(Integer.valueOf(iNextInt));
                }
            }
        }
        return iNextInt;
    }
}
