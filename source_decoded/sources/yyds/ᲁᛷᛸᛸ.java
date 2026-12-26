package yyds;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛷᛸᛸ implements ᛸᛴᛶᲀ {
    public int ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final Object ᛸᛳᛱᛷ;
    public int ᲁᲈᲁᛶ;

    public ᲁᛷᛸᛸ(Context context, XmlResourceParser xmlResourceParser) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        this.ᛸᛳᛱᛷ = new ArrayList();
        this.ᲁᲈᲁᛶ = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), ᛴᲇᲇᲀ.ᲁᲈᲁᛶ);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 0) {
                this.ᛲᛲᛸᲈ = typedArrayObtainStyledAttributes.getResourceId(index, this.ᛲᛲᛸᲈ);
            } else if (index == 1) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.ᲁᲈᲁᛶ);
                this.ᲁᲈᲁᛶ = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new ᛲᲀᛷᲈ().ᛶᛴᛵᲁ(context, resourceId);
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final String toString() {
        switch (this.ᛴᛱᛲᛵ) {
            case 1:
                return ((String) this.ᛸᛳᛱᛷ).toString();
            default:
                return super.toString();
        }
    }

    public final boolean ᛲᛴᲁᛷ(int i) {
        return i >= 0 && i <= this.ᲁᲈᲁᛶ;
    }

    public final void ᛲᲀᛳᛶ() {
        ᛳᲈᲁᛲ();
        while (ᛲᛴᲁᛷ(this.ᛲᛲᛸᲈ) && this.ᛲᛲᛸᲈ < this.ᲁᲈᲁᛶ && ᛵᲇᛴᲇ(' ')) {
            this.ᲁᲈᲁᛶ--;
        }
    }

    public final void ᛳᲈᲁᛲ() {
        while (ᛲᛴᲁᛷ(this.ᛲᛲᛸᲈ) && this.ᛲᛲᛸᲈ < this.ᲁᲈᲁᛶ && ᲇᛸᛵᛶ() == ' ') {
            ᲇᲈᛱᛵ(1);
        }
    }

    @Override // yyds.ᛸᛴᛶᲀ
    public final void ᛴᛱᛲᛵ(int i, Object obj) {
        ((ᛸᛴᛶᲀ) this.ᛸᛳᛱᛷ).ᛴᛱᛲᛵ(i + (this.ᲁᲈᲁᛶ == 0 ? this.ᛲᛲᛸᲈ : 0), obj);
    }

    public final int ᛵᛷᛶ(int i, char c, char c2, boolean z) {
        String str = (String) this.ᛸᛳᛱᛷ;
        if (str.charAt(i) != c) {
            throw new ᲁᛸᲇᛶ("Expected " + c + " but found " + str.charAt(i));
        }
        int i2 = 1;
        int i3 = i + 1;
        while (ᛲᛴᲁᛷ(i3)) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '\'' || cCharAt == '\"') {
                int i4 = ᛸᛴᲈᛳ(cCharAt, i3);
                if (i4 == -1) {
                    throw new ᲁᛸᲇᛶ("Could not find matching close quote for " + cCharAt + " when parsing : " + ((Object) str));
                }
                i3 = i4 + 1;
            }
            if (z && str.charAt(i3) == '/') {
                int i5 = ᛸᛴᲈᛳ('/', i3);
                if (i5 == -1) {
                    ᛱᛶᲁᛸ.ᲁᲈᲁᛶ(str, "Could not find matching close for / when parsing regex in : ");
                    return 0;
                }
                i3 = i5 + 1;
            }
            if (str.charAt(i3) == c) {
                i2++;
            }
            if (str.charAt(i3) == c2 && (i2 = i2 - 1) == 0) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    public final boolean ᛵᲇᛴᲇ(char c) {
        return ((String) this.ᛸᛳᛱᛷ).charAt(this.ᲁᲈᲁᛶ) == c;
    }

    public final boolean ᛶᛱᛳᛸ(char c, int i) {
        String str = (String) this.ᛸᛳᛱᛷ;
        int i2 = i + 1;
        while (!ᲈᛶᛱᛳ(i2) && str.charAt(i2) == ' ') {
            i2++;
        }
        return !ᲈᛶᛱᛳ(i2) && str.charAt(i2) == c;
    }

    @Override // yyds.ᛸᛴᛶᲀ
    public final void ᛶᛲᲁᲀ() {
        if (this.ᲁᲈᲁᛶ <= 0) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("OffsetApplier up called with no corresponding down");
        }
        this.ᲁᲈᲁᛶ--;
        ((ᛸᛴᛶᲀ) this.ᛸᛳᛱᛷ).ᛶᛲᲁᲀ();
    }

    @Override // yyds.ᛸᛴᛶᲀ
    public final void ᛶᛴᛵᲁ(int i, Object obj) {
        ((ᛸᛴᛶᲀ) this.ᛸᛳᛱᛷ).ᛶᛴᛵᲁ(i + (this.ᲁᲈᲁᛶ == 0 ? this.ᛲᛲᛸᲈ : 0), obj);
    }

    public final boolean ᛷᲈᛸᲀ(char c) {
        return ((String) this.ᛸᛳᛱᛷ).charAt(this.ᛲᛲᛸᲈ) == c;
    }

    @Override // yyds.ᛸᛴᛶᲀ
    public final void ᛸᛲᛵᲁ(Object obj, ᛶᲀᲇᲁ r2) {
        ((ᛸᛴᛶᲀ) this.ᛸᛳᛱᛷ).ᛸᛲᛵᲁ(obj, r2);
    }

    @Override // yyds.ᛸᛴᛶᲀ
    public final Object ᛸᛳᛱᛷ() {
        return ((ᛸᛴᛶᲀ) this.ᛸᛳᛱᛷ).ᛸᛳᛱᛷ();
    }

    public final int ᛸᛳᛶᲁ(char c, int i) {
        String str = (String) this.ᛸᛳᛱᛷ;
        do {
            i++;
            if (ᲈᛶᛱᛳ(i)) {
                break;
            }
        } while (str.charAt(i) == ' ');
        if (str.charAt(i) == c) {
            return i;
        }
        return -1;
    }

    public final int ᛸᛴᲈᛳ(char c, int i) {
        String str = (String) this.ᛸᛳᛱᛷ;
        boolean z = false;
        for (int i2 = i + 1; !ᲈᛶᛱᛳ(i2); i2++) {
            if (z) {
                z = false;
            } else if ('\\' == str.charAt(i2)) {
                z = true;
            } else if (c == str.charAt(i2)) {
                return i2;
            }
        }
        return -1;
    }

    @Override // yyds.ᛸᛴᛶᲀ
    public final void ᲀᛵᛵᲁ(int i, int i2) {
        ((ᛸᛴᛶᲀ) this.ᛸᛳᛱᛷ).ᲀᛵᛵᲁ(i + (this.ᲁᲈᲁᛶ == 0 ? this.ᛲᛲᛸᲈ : 0), i2);
    }

    public final boolean ᲁᛱᲇᛳ(String str) {
        ᛳᲈᲁᛲ();
        if (!ᛲᛴᲁᛷ((str.length() + this.ᛲᛲᛸᲈ) - 1)) {
            return false;
        }
        int i = this.ᛲᛲᛸᲈ;
        if (!((String) this.ᛸᛳᛱᛷ).subSequence(i, str.length() + i).equals(str)) {
            return false;
        }
        ᲇᲈᛱᛵ(str.length());
        return true;
    }

    public final int ᲁᛵᲀᛵ(int i) {
        do {
            i--;
            if (ᲈᛶᛱᛳ(i)) {
                break;
            }
        } while (((String) this.ᛸᛳᛱᛷ).charAt(i) == ' ');
        if (ᲈᛶᛱᛳ(i)) {
            return -1;
        }
        return i;
    }

    public final boolean ᲁᲈᛳᛸ() {
        return this.ᛲᛲᛸᲈ >= this.ᲁᲈᲁᛶ;
    }

    @Override // yyds.ᛸᛴᛶᲀ
    public final void ᲁᲈᲁᛶ(int i, int i2, int i3) {
        int i4 = this.ᲁᲈᲁᛶ == 0 ? this.ᛲᛲᛸᲈ : 0;
        ((ᛸᛴᛶᲀ) this.ᛸᛳᛱᛷ).ᲁᲈᲁᛶ(i + i4, i2 + i4, i3);
    }

    @Override // yyds.ᛸᛴᛶᲀ
    public final void ᲇᛲᛲᛳ() {
        ((ᛸᛴᛶᲀ) this.ᛸᛳᛱᛷ).ᲇᛲᛲᛳ();
    }

    public final char ᲇᛸᛵᛶ() {
        return ((String) this.ᛸᛳᛱᛷ).charAt(this.ᛲᛲᛸᲈ);
    }

    public final void ᲇᲈᛱᛵ(int i) {
        this.ᛲᛲᛸᲈ += i;
    }

    public final void ᲇᲈᛷᲈ(char c) {
        ᛳᲈᲁᛲ();
        if (ᲇᛸᛵᛶ() != c) {
            throw new ᲁᛸᲇᛶ(String.format("Expected character: %c", Character.valueOf(c)));
        }
        ᲇᲈᛱᛵ(1);
    }

    public final char ᲈᛴᛱᲇ(int i) {
        String str = (String) this.ᛸᛳᛱᛷ;
        do {
            i++;
            if (ᲈᛶᛱᛳ(i)) {
                break;
            }
        } while (str.charAt(i) == ' ');
        if (ᲈᛶᛱᛳ(i)) {
            return ' ';
        }
        return str.charAt(i);
    }

    @Override // yyds.ᛸᛴᛶᲀ
    public final void ᲈᛵᲇᛶ(Object obj) {
        this.ᲁᲈᲁᛶ++;
        ((ᛸᛴᛶᲀ) this.ᛸᛳᛱᛷ).ᲈᛵᲇᛶ(obj);
    }

    public final boolean ᲈᛶᛱᛳ(int i) {
        return !ᛲᛴᲁᛷ(i);
    }

    public ᲁᛷᛸᛸ(String str) {
        this.ᛴᛱᛲᛵ = (byte) 1;
        this.ᛸᛳᛱᛷ = str;
        this.ᛲᛲᛸᲈ = 0;
        this.ᲁᲈᲁᛶ = str.length() - 1;
    }

    public ᲁᛷᛸᛸ(ᛸᛴᛶᲀ r2, int i) {
        this.ᛴᛱᛲᛵ = (byte) 4;
        this.ᛸᛳᛱᛷ = r2;
        this.ᛲᛲᛸᲈ = i;
    }

    public ᲁᛷᛸᛸ(byte[] bArr, int i, int i2) {
        this.ᛴᛱᛲᛵ = (byte) 0;
        this.ᛸᛳᛱᛷ = bArr;
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = i2;
    }

    public ᲁᛷᛸᛸ() {
        this.ᛴᛱᛲᛵ = (byte) 3;
        this.ᛸᛳᛱᛷ = new ᲁᛷᛸᛸ[256];
        this.ᛲᛲᛸᲈ = 0;
        this.ᲁᲈᲁᛶ = 0;
    }

    public ᲁᛷᛸᛸ(int i, int i2) {
        this.ᛴᛱᛲᛵ = (byte) 3;
        this.ᛸᛳᛱᛷ = null;
        this.ᛲᛲᛸᲈ = i;
        int i3 = i2 & 7;
        this.ᲁᲈᲁᛶ = i3 == 0 ? 8 : i3;
    }
}
