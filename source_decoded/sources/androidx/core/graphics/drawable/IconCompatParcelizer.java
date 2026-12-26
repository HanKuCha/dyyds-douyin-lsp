package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;
import yyds.ᛱᛵᛲᲈ;
import yyds.ᛱᛶᲁᛸ;
import yyds.ᛶᲇᛱᛷ;
import yyds.ᲀᛱᲇ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(ᛱᛵᛲᲈ r8) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.ᛶᛴᛵᲁ = -1;
        iconCompat.ᲇᛲᛲᛳ = null;
        iconCompat.ᛸᛲᛵᲁ = null;
        iconCompat.ᲇᛸᛵᛶ = 0;
        iconCompat.ᛴᛱᛲᛵ = 0;
        iconCompat.ᛲᛲᛸᲈ = null;
        iconCompat.ᲁᲈᲁᛶ = IconCompat.ᛷᲈᛸᲀ;
        iconCompat.ᛸᛳᛱᛷ = null;
        iconCompat.ᛶᛴᛵᲁ = !r8.ᲇᛸᛵᛶ(1) ? -1 : ((ᛶᲇᛱᛷ) r8).ᲇᛸᛵᛶ.readInt();
        byte[] bArr = iconCompat.ᲇᛲᛲᛳ;
        if (r8.ᲇᛸᛵᛶ(2)) {
            Parcel parcel = ((ᛶᲇᛱᛷ) r8).ᲇᛸᛵᛶ;
            int i = parcel.readInt();
            if (i < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.ᲇᛲᛲᛳ = bArr;
        iconCompat.ᛸᛲᛵᲁ = r8.ᛴᛱᛲᛵ(iconCompat.ᛸᛲᛵᲁ, 3);
        int i2 = iconCompat.ᲇᛸᛵᛶ;
        if (r8.ᲇᛸᛵᛶ(4)) {
            i2 = ((ᛶᲇᛱᛷ) r8).ᲇᛸᛵᛶ.readInt();
        }
        iconCompat.ᲇᛸᛵᛶ = i2;
        int i3 = iconCompat.ᛴᛱᛲᛵ;
        if (r8.ᲇᛸᛵᛶ(5)) {
            i3 = ((ᛶᲇᛱᛷ) r8).ᲇᛸᛵᛶ.readInt();
        }
        iconCompat.ᛴᛱᛲᛵ = i3;
        iconCompat.ᛲᛲᛸᲈ = (ColorStateList) r8.ᛴᛱᛲᛵ(iconCompat.ᛲᛲᛸᲈ, 6);
        String string = iconCompat.ᛸᛳᛱᛷ;
        if (r8.ᲇᛸᛵᛶ(7)) {
            string = ((ᛶᲇᛱᛷ) r8).ᲇᛸᛵᛶ.readString();
        }
        iconCompat.ᛸᛳᛱᛷ = string;
        String string2 = iconCompat.ᲀᛵᛵᲁ;
        if (r8.ᲇᛸᛵᛶ(8)) {
            string2 = ((ᛶᲇᛱᛷ) r8).ᲇᛸᛵᛶ.readString();
        }
        iconCompat.ᲀᛵᛵᲁ = string2;
        iconCompat.ᲁᲈᲁᛶ = PorterDuff.Mode.valueOf(iconCompat.ᛸᛳᛱᛷ);
        switch (iconCompat.ᛶᛴᛵᲁ) {
            case -1:
                Parcelable parcelable = iconCompat.ᛸᛲᛵᲁ;
                if (parcelable != null) {
                    iconCompat.ᲈᛵᲇᛶ = parcelable;
                    return iconCompat;
                }
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Invalid icon");
                return null;
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.ᛸᛲᛵᲁ;
                if (parcelable2 != null) {
                    iconCompat.ᲈᛵᲇᛶ = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.ᲇᛲᛲᛳ;
                iconCompat.ᲈᛵᲇᛶ = bArr3;
                iconCompat.ᛶᛴᛵᲁ = 3;
                iconCompat.ᲇᛸᛵᛶ = 0;
                iconCompat.ᛴᛱᛲᛵ = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.ᲇᛲᛲᛳ, Charset.forName("UTF-16"));
                iconCompat.ᲈᛵᲇᛶ = str;
                if (iconCompat.ᛶᛴᛵᲁ == 2 && iconCompat.ᲀᛵᛵᲁ == null) {
                    iconCompat.ᲀᛵᛵᲁ = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.ᲈᛵᲇᛶ = iconCompat.ᲇᛲᛲᛳ;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, ᛱᛵᛲᲈ r4) {
        r4.getClass();
        iconCompat.ᛸᛳᛱᛷ = iconCompat.ᲁᲈᲁᛶ.name();
        switch (iconCompat.ᛶᛴᛵᲁ) {
            case -1:
                iconCompat.ᛸᛲᛵᲁ = (Parcelable) iconCompat.ᲈᛵᲇᛶ;
                break;
            case 1:
            case 5:
                iconCompat.ᛸᛲᛵᲁ = (Parcelable) iconCompat.ᲈᛵᲇᛶ;
                break;
            case 2:
                iconCompat.ᲇᛲᛲᛳ = ((String) iconCompat.ᲈᛵᲇᛶ).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.ᲇᛲᛲᛳ = (byte[]) iconCompat.ᲈᛵᲇᛶ;
                break;
            case 4:
            case 6:
                iconCompat.ᲇᛲᛲᛳ = iconCompat.ᲈᛵᲇᛶ.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.ᛶᛴᛵᲁ;
        if (-1 != i) {
            r4.ᲁᲈᲁᛶ(1);
            ((ᛶᲇᛱᛷ) r4).ᲇᛸᛵᛶ.writeInt(i);
        }
        byte[] bArr = iconCompat.ᲇᛲᛲᛳ;
        if (bArr != null) {
            r4.ᲁᲈᲁᛶ(2);
            Parcel parcel = ((ᛶᲇᛱᛷ) r4).ᲇᛸᛵᛶ;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.ᛸᛲᛵᲁ;
        if (parcelable != null) {
            r4.ᲁᲈᲁᛶ(3);
            ((ᛶᲇᛱᛷ) r4).ᲇᛸᛵᛶ.writeParcelable(parcelable, 0);
        }
        int i2 = iconCompat.ᲇᛸᛵᛶ;
        if (i2 != 0) {
            r4.ᲁᲈᲁᛶ(4);
            ((ᛶᲇᛱᛷ) r4).ᲇᛸᛵᛶ.writeInt(i2);
        }
        int i3 = iconCompat.ᛴᛱᛲᛵ;
        if (i3 != 0) {
            r4.ᲁᲈᲁᛶ(5);
            ((ᛶᲇᛱᛷ) r4).ᲇᛸᛵᛶ.writeInt(i3);
        }
        ColorStateList colorStateList = iconCompat.ᛲᛲᛸᲈ;
        if (colorStateList != null) {
            r4.ᲁᲈᲁᛶ(6);
            ((ᛶᲇᛱᛷ) r4).ᲇᛸᛵᛶ.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.ᛸᛳᛱᛷ;
        if (str != null) {
            r4.ᲁᲈᲁᛶ(7);
            ((ᛶᲇᛱᛷ) r4).ᲇᛸᛵᛶ.writeString(str);
        }
        String str2 = iconCompat.ᲀᛵᛵᲁ;
        if (str2 != null) {
            r4.ᲁᲈᲁᛶ(8);
            ((ᛶᲇᛱᛷ) r4).ᲇᛸᛵᛶ.writeString(str2);
        }
    }
}
