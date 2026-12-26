package yyds;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛲᲁᛳ implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;

    public static ᛱᲀᲀᲈ ᛶᛴᛵᲁ(Parcel parcel, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = ᛵᛲᲁᛳ.class.getClassLoader();
        }
        int i = parcel.readInt();
        if (i == 0) {
            return new ᛱᲀᲀᲈ();
        }
        ᲁᛳᲈᛱ r1 = ᛴᛶᲀᛴ.ᛲᛲᛸᲈ.ᲇᛸᛵᛶ();
        for (int i2 = 0; i2 < i; i2++) {
            r1.add(parcel.readValue(classLoader));
        }
        return new ᛱᲀᲀᲈ(r1.ᲇᛲᛲᛳ());
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ᛶᛴᛵᲁ(parcel, null);
            case 1:
                return new ᛳᲀᛸᛲ(parcel, null);
            default:
                return new ᛱᛶᛳᛸ(parcel, null);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛱᲀᲀᲈ[i];
            case 1:
                return new ᛳᲀᛸᛲ[i];
            default:
                return new ᛱᛶᛳᛸ[i];
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ᛶᛴᛵᲁ(parcel, classLoader);
            case 1:
                return new ᛳᲀᛸᛲ(parcel, classLoader);
            default:
                return new ᛱᛶᛳᛸ(parcel, classLoader);
        }
    }
}
