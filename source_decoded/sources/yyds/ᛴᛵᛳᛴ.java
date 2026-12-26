package yyds;

import java.io.IOException;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛴᛵᛳᛴ extends ᛲᲁᛵᲈ {
    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r4, Object obj) throws IOException {
        BitSet bitSet = (BitSet) obj;
        r4.ᲇᛲᛲᛳ();
        int length = bitSet.length();
        for (int i = 0; i < length; i++) {
            r4.ᛶᛱᛳᛸ(bitSet.get(i) ? 1L : 0L);
        }
        r4.ᛴᛱᛲᛵ();
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r6) throws IOException {
        boolean z;
        BitSet bitSet = new BitSet();
        r6.ᲈᛵᲇᛶ();
        int i = r6.ᛷᲀᛴᛱ();
        int i2 = 0;
        while (i != 2) {
            int i3 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i);
            if (i3 == 5 || i3 == 6) {
                int i4 = r6.ᛳᲈᲁᛲ();
                if (i4 == 0) {
                    z = false;
                } else {
                    if (i4 != 1) {
                        StringBuilder sb = ᲁᛴᛸᛱ.ᛵᛷᛶ("Invalid bitset value ", i4, ", expected 0 or 1; at path ");
                        sb.append(r6.ᛲᛴᲁᛷ(true));
                        throw new ᲁᛶᲇᛲ(sb.toString());
                    }
                    z = true;
                }
            } else {
                if (i3 != 7) {
                    throw new ᲁᛶᲇᛲ("Invalid bitset value type: " + ᲁᛴᛸᛱ.ᛳᲈᲁᛲ(i) + "; at path " + r6.ᛲᛴᲁᛷ(false));
                }
                z = r6.ᛸᛴᲈᛳ();
            }
            if (z) {
                bitSet.set(i2);
            }
            i2++;
            i = r6.ᛷᲀᛴᛱ();
        }
        r6.ᛴᛱᛲᛵ();
        return bitSet;
    }
}
