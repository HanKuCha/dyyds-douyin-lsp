package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛴᛸᛴᛸ {
    public final Object[] ᛶᛴᛵᲁ;
    public int ᲈᛵᲇᛶ;

    public ᛴᛸᛴᛸ(int i) {
        if (i > 0) {
            this.ᛶᛴᛵᲁ = new Object[i];
        } else {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("The max pool size must be > 0");
            throw null;
        }
    }

    public Object ᛶᛴᛵᲁ() {
        int i = this.ᲈᛵᲇᛶ;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.ᛶᛴᛵᲁ;
        Object obj = objArr[i2];
        objArr[i2] = null;
        this.ᲈᛵᲇᛶ = i - 1;
        return obj;
    }

    public boolean ᲇᛲᛲᛳ(Object obj) {
        int i = this.ᲈᛵᲇᛶ;
        int i2 = 0;
        while (true) {
            Object[] objArr = this.ᛶᛴᛵᲁ;
            if (i2 >= i) {
                int i3 = this.ᲈᛵᲇᛶ;
                if (i3 >= objArr.length) {
                    return false;
                }
                objArr[i3] = obj;
                this.ᲈᛵᲇᛶ = i3 + 1;
                return true;
            }
            if (objArr[i2] == obj) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Already in the pool!");
                return false;
            }
            i2++;
        }
    }

    public final void ᲈᛵᲇᛶ(Object obj) {
        int i = this.ᲈᛵᲇᛶ;
        Object[] objArr = this.ᛶᛴᛵᲁ;
        if (i < objArr.length) {
            objArr[i] = obj;
            this.ᲈᛵᲇᛶ = i + 1;
        }
    }

    public ᛴᛸᛴᛸ() {
        this.ᛶᛴᛵᲁ = new Object[256];
    }
}
