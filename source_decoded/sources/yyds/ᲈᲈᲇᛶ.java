package yyds;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲈᲇᛶ extends ᛳᛳᲀᛵ {
    public final Object ᛶᛴᛵᲁ;
    public final PointerInputEventHandler ᛸᛲᛵᲁ;
    public final Object[] ᲇᛲᛲᛳ;
    public final Object ᲈᛵᲇᛶ;

    public ᲈᲈᲇᛶ(Object obj, ᛴᛵᲈᛷ r4, Object[] objArr, PointerInputEventHandler pointerInputEventHandler, int i) {
        obj = (i & 1) != 0 ? null : obj;
        r4 = (i & 2) != 0 ? null : r4;
        objArr = (i & 4) != 0 ? null : objArr;
        this.ᛶᛴᛵᲁ = obj;
        this.ᲈᛵᲇᛶ = r4;
        this.ᲇᛲᛲᛳ = objArr;
        this.ᛸᛲᛵᲁ = pointerInputEventHandler;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲈᲈᲇᛶ)) {
            return false;
        }
        ᲈᲈᲇᛶ r5 = (ᲈᲈᲇᛶ) obj;
        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ)) {
            return false;
        }
        Object[] objArr = r5.ᲇᛲᛲᛳ;
        Object[] objArr2 = this.ᲇᛲᛲᛳ;
        if (objArr2 != null) {
            if (objArr == null || !Arrays.equals(objArr2, objArr)) {
                return false;
            }
        } else if (objArr != null) {
            return false;
        }
        return this.ᛸᛲᛵᲁ == r5.ᛸᛲᛵᲁ;
    }

    public final int hashCode() {
        Object obj = this.ᛶᛴᛵᲁ;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.ᲈᛵᲇᛶ;
        int iHashCode2 = (iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object[] objArr = this.ᲇᛲᛲᛳ;
        return this.ᛸᛲᛵᲁ.hashCode() + ((iHashCode2 + (objArr != null ? Arrays.hashCode(objArr) : 0)) * 31);
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final ᲁᛱᛵᲁ ᛸᛲᛵᲁ() {
        return new ᛱᲇᛸᛱ(this.ᛶᛴᛵᲁ, this.ᲈᛵᲇᛶ, this.ᲇᛲᛲᛳ, this.ᛸᛲᛵᲁ);
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final void ᲇᛸᛵᛶ(ᲁᛱᛵᲁ r5) {
        ᛱᲇᛸᛱ r6 = (ᛱᲇᛸᛱ) r5;
        Object obj = r6.ᲈᛶᛱᛳ;
        Object obj2 = this.ᛶᛴᛵᲁ;
        boolean z = !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, obj2);
        r6.ᲈᛶᛱᛳ = obj2;
        Object obj3 = r6.ᛵᲇᛴᲇ;
        Object obj4 = this.ᲈᛵᲇᛶ;
        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj3, obj4)) {
            z = true;
        }
        r6.ᛵᲇᛴᲇ = obj4;
        Object[] objArr = r6.ᛸᛴᲈᛳ;
        Object[] objArr2 = this.ᲇᛲᛲᛳ;
        if (objArr != null && objArr2 == null) {
            z = true;
        }
        if (objArr == null && objArr2 != null) {
            z = true;
        }
        if (objArr != null && objArr2 != null && !Arrays.equals(objArr2, objArr)) {
            z = true;
        }
        r6.ᛸᛴᲈᛳ = objArr2;
        Class<?> cls = r6.ᲈᛴᛱᲇ.getClass();
        PointerInputEventHandler pointerInputEventHandler = this.ᛸᛲᛵᲁ;
        if (cls == pointerInputEventHandler.getClass() ? z : true) {
            r6.ᛲᛶᲀᲀ();
        }
        r6.ᲈᛴᛱᲇ = pointerInputEventHandler;
    }
}
