package yyds;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲇᛷᲀ extends RuntimeException {
    public final ᲇᛳᛶᲈ ᛴᛱᛲᛵ;

    public ᛳᲇᛷᲀ(ᲇᛳᛶᲈ r12) {
        this.ᛴᛱᛲᛵ = r12;
        if (r12.ᲈᛵᲇᛶ) {
            return;
        }
        int[] iArr = {201, 202, 204, 206, 207, 125, -127, 126665345, 200};
        List list = r12.ᛶᛴᛵᲁ;
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            ᛳᛶᛳᛳ r7 = (ᛳᛶᛳᛳ) list.get(i);
            int i3 = r7.ᛶᛴᛵᲁ;
            int i4 = 0;
            while (true) {
                if (i4 >= 9) {
                    i4 = -1;
                    break;
                } else if (i3 == iArr[i4]) {
                    break;
                } else {
                    i4++;
                }
            }
            if (i4 < 0) {
                if (r7.ᛶᛴᛵᲁ == 100) {
                    int i5 = i + 2;
                    if (i5 < size && ((ᛳᛶᛳᛳ) list.get(i5)).ᛶᛴᛵᲁ == 1000) {
                        break;
                    } else {
                        ᲁᛱᛶᛶ.ᛶᛷᛷᛶ(arrayList);
                    }
                } else {
                    arrayList.add(r7);
                }
            }
            i = i2;
        }
        int size2 = arrayList.size();
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[size2];
        for (int i6 = 0; i6 < size2; i6++) {
            stackTraceElementArr[i6] = new StackTraceElement("$$compose", "m$" + ((ᛳᛶᛳᛳ) arrayList.get(i6)).ᛶᛴᛵᲁ, "SourceFile", 1);
        }
        setStackTrace(stackTraceElementArr);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        ᲇᛳᛶᲈ r7 = this.ᛴᛱᛲᛵ;
        if (!r7.ᲈᛵᲇᛶ) {
            return "Composition stack when thrown:";
        }
        StringBuilder sb = new StringBuilder("Composition stack when thrown:\n");
        ᛸᛴᛵᲈ r1 = ᛸᲁᛴᛵ.ᲁᲈᛳᛸ();
        ᛱᛳᛷᛱ r2 = new ᛱᛳᛷᛱ(r7.ᛶᛴᛵᲁ, (byte) 1);
        int i = r2.ᛶᛴᛵᲁ();
        for (int i2 = 0; i2 < i; i2++) {
            ((ᛳᛶᛳᛳ) r2.get(i2)).getClass();
        }
        ᛱᛳᛷᛱ r3 = new ᛱᛳᛷᛱ(ᛸᲁᛴᛵ.ᛸᛲᛵᲁ(r1), (byte) 1);
        int i3 = r3.ᛶᛴᛵᲁ();
        for (int i4 = 0; i4 < i3; i4++) {
            String str = (String) r3.get(i4);
            sb.append("\tat ");
            sb.append(str);
            sb.append('\n');
        }
        return sb.toString();
    }
}
