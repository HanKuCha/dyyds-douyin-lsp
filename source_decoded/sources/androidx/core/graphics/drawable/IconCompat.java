package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.os.Parcelable;
import androidx.versionedparcelable.CustomVersionedParcelable;
import yyds.ᛱᛶᲁᛸ;
import yyds.ᛶᲀᲁᛲ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class IconCompat extends CustomVersionedParcelable {
    public static final PorterDuff.Mode ᛷᲈᛸᲀ = PorterDuff.Mode.SRC_IN;
    public ColorStateList ᛲᛲᛸᲈ;
    public int ᛴᛱᛲᛵ;
    public int ᛶᛴᛵᲁ;
    public Parcelable ᛸᛲᛵᲁ;
    public String ᛸᛳᛱᛷ;
    public String ᲀᛵᛵᲁ;
    public PorterDuff.Mode ᲁᲈᲁᛶ;
    public byte[] ᲇᛲᛲᛳ;
    public int ᲇᛸᛵᛶ;
    public Object ᲈᛵᲇᛶ;

    public static IconCompat ᛶᛴᛵᲁ(int i) {
        if (i == 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Drawable resource ID must not be 0");
            return null;
        }
        IconCompat iconCompat = new IconCompat();
        iconCompat.ᲇᛲᛲᛳ = null;
        iconCompat.ᛸᛲᛵᲁ = null;
        iconCompat.ᛴᛱᛲᛵ = 0;
        iconCompat.ᛲᛲᛸᲈ = null;
        iconCompat.ᲁᲈᲁᛶ = ᛷᲈᛸᲀ;
        iconCompat.ᛸᛳᛱᛷ = null;
        iconCompat.ᛶᛴᛵᲁ = 2;
        iconCompat.ᲇᛸᛵᛶ = i;
        iconCompat.ᲈᛵᲇᛶ = "";
        iconCompat.ᲀᛵᛵᲁ = "";
        return iconCompat;
    }

    public final String toString() {
        String str;
        if (this.ᛶᛴᛵᲁ == -1) {
            return String.valueOf(this.ᲈᛵᲇᛶ);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.ᛶᛴᛵᲁ) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.ᛶᛴᛵᲁ) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.ᲈᛵᲇᛶ).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.ᲈᛵᲇᛶ).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.ᲀᛵᛵᲁ);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(ᲈᛵᲇᛶ())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.ᲇᛸᛵᛶ);
                if (this.ᛴᛱᛲᛵ != 0) {
                    sb.append(" off=");
                    sb.append(this.ᛴᛱᛲᛵ);
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.ᲈᛵᲇᛶ);
                break;
        }
        if (this.ᛲᛲᛸᲈ != null) {
            sb.append(" tint=");
            sb.append(this.ᛲᛲᛸᲈ);
        }
        if (this.ᲁᲈᲁᛶ != ᛷᲈᛸᲀ) {
            sb.append(" mode=");
            sb.append(this.ᲁᲈᲁᛶ);
        }
        sb.append(")");
        return sb.toString();
    }

    public final int ᲈᛵᲇᛶ() {
        int i = this.ᛶᛴᛵᲁ;
        if (i == -1) {
            return ((Icon) this.ᲈᛵᲇᛶ).getResId();
        }
        if (i == 2) {
            return this.ᲇᛸᛵᛶ;
        }
        ᛶᲀᲁᛲ.ᛵᲇᛴᲇ(this, "called getResId() on ");
        return 0;
    }
}
