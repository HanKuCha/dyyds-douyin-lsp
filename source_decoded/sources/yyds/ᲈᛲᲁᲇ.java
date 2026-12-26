package yyds;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛲᲁᲇ implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;

    public /* synthetic */ ᲈᛲᲁᲇ(byte b) {
        this.ᛶᛴᛵᲁ = b;
    }

    public static ᛳᛷᲀᛴ ᛶᛴᛵᲁ(Parcel parcel, ClassLoader classLoader) {
        ᛴᛶᛲᲀ r2;
        if (classLoader == null) {
            classLoader = ᲈᛲᲁᲇ.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i = parcel.readInt();
        if (i == 0) {
            r2 = ᛴᛶᛲᲀ.ᲇᲈᛱᛵ;
        } else if (i == 1) {
            r2 = ᛴᛶᛲᲀ.ᛸᛳᛶᲁ;
        } else {
            if (i != 2) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("Unsupported MutableState policy ", i, " was restored"));
                return null;
            }
            r2 = ᛴᛶᛲᲀ.ᛵᛷᛶ;
        }
        return new ᛳᛷᲀᛴ(value, r2);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ᛶᛴᛵᲁ(parcel, classLoader);
            case 1:
                if (parcel.readParcelable(classLoader) == null) {
                    return ᛵᛸᛵᛴ.ᛲᛲᛸᲈ;
                }
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("superState must be null");
                return null;
            default:
                return new ᲈᲁᲁᛵ(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛳᛷᲀᛴ[i];
            case 1:
                return new ᛵᛸᛵᛴ[i];
            default:
                return new ᲈᲁᲁᛵ[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ᛶᛴᛵᲁ(parcel, null);
            case 1:
                if (parcel.readParcelable(null) == null) {
                    return ᛵᛸᛵᛴ.ᛲᛲᛸᲈ;
                }
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("superState must be null");
                return null;
            default:
                return new ᲈᲁᲁᛵ(parcel, null);
        }
    }
}
