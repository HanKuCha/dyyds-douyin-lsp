package yyds;

import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛸᲇᲈᲈ implements ᛱᲁᛱᛱ {
    public final byte[] ᛶᛴᛵᲁ;
    public final Drawable.ConstantState ᲈᛵᲇᛶ;

    public ᛸᲇᲈᲈ(byte[] bArr, Drawable.ConstantState constantState) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-925282529185792L);
        this.ᛶᛴᛵᲁ = bArr;
        this.ᲈᛵᲇᛶ = constantState;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛸᲇᲈᲈ)) {
            return false;
        }
        ᛸᲇᲈᲈ r3 = (ᛸᲇᲈᲈ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        int iHashCode = Arrays.hashCode(this.ᛶᛴᛵᲁ) * 31;
        Drawable.ConstantState constantState = this.ᲈᛵᲇᛶ;
        return iHashCode + (constantState == null ? 0 : constantState.hashCode());
    }

    public final String toString() {
        return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-925394198335488L) + Arrays.toString(this.ᛶᛴᛵᲁ) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-925492982583296L) + this.ᲈᛵᲇᛶ + ')';
    }
}
