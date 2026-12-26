package yyds;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛳᲈᛵ implements Parcelable.Creator {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛷᲇᛷᛱ r3 = new ᛷᲇᛷᛱ(parcel);
                r3.ᛴᛱᛲᛵ = parcel.readByte() != 0;
                return r3;
            case 1:
                return new ᛲᛵᛲᲀ();
            case 2:
                ᛴᛵᛸᛲ r4 = new ᛴᛵᛸᛲ();
                r4.ᛴᛱᛲᛵ = parcel.readInt();
                r4.ᛲᛲᛸᲈ = parcel.readInt();
                r4.ᲁᲈᲁᛶ = parcel.readInt() == 1;
                return r4;
            case 3:
                ᲈᛵᛳᛴ r5 = new ᲈᛵᛳᛴ(parcel);
                r5.ᛴᛱᛲᛵ = parcel.readInt();
                return r5;
            case 4:
                return new ParcelImpl(parcel);
            case 5:
                return new ᛳᛵᛱᛷ(parcel.readFloat());
            case 6:
                return new ᛱᛳᛵᛴ(parcel.readInt());
            case 7:
                return new ᲁᛶᛴᲀ(parcel.readLong());
            case 8:
                return new ᲁᛳᛵᛳ();
            case 9:
                return new ᛱᛲᛷᛶ();
            case 10:
                return new ᲇᲀᲁᲇ();
            case 11:
                return new ᛳᲀᛷᛴ();
            case 12:
                return new ᲁᲀᛷᲁ();
            case 13:
                ᛱᲁᲁ r6 = new ᛱᲁᲁ();
                r6.ᛴᛱᛲᛵ = parcel.readInt();
                r6.ᛲᛲᛸᲈ = parcel.readInt();
                r6.ᛸᛳᛱᛷ = parcel.readInt() == 1;
                int i = parcel.readInt();
                if (i > 0) {
                    int[] iArr = new int[i];
                    r6.ᲁᲈᲁᛶ = iArr;
                    parcel.readIntArray(iArr);
                }
                return r6;
            default:
                ᛸᛳᲈᛶ r7 = new ᛸᛳᲈᛶ();
                r7.ᛴᛱᛲᛵ = parcel.readInt();
                r7.ᛲᛲᛸᲈ = parcel.readInt();
                int i2 = parcel.readInt();
                r7.ᲁᲈᲁᛶ = i2;
                if (i2 > 0) {
                    int[] iArr2 = new int[i2];
                    r7.ᛸᛳᛱᛷ = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int i3 = parcel.readInt();
                r7.ᲀᛵᛵᲁ = i3;
                if (i3 > 0) {
                    int[] iArr3 = new int[i3];
                    r7.ᛷᲈᛸᲀ = iArr3;
                    parcel.readIntArray(iArr3);
                }
                r7.ᛶᛲᲁᲀ = parcel.readInt() == 1;
                r7.ᲁᛱᲇᛳ = parcel.readInt() == 1;
                r7.ᛲᛴᲁᛷ = parcel.readInt() == 1;
                r7.ᲁᲈᛳᛸ = parcel.readArrayList(ᛱᲁᲁ.class.getClassLoader());
                return r7;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛷᲇᛷᛱ[i];
            case 1:
                return new ᛲᛵᛲᲀ[i];
            case 2:
                return new ᛴᛵᛸᛲ[i];
            case 3:
                return new ᲈᛵᛳᛴ[i];
            case 4:
                return new ParcelImpl[i];
            case 5:
                return new ᛳᛵᛱᛷ[i];
            case 6:
                return new ᛱᛳᛵᛴ[i];
            case 7:
                return new ᲁᛶᛴᲀ[i];
            case 8:
                return new ᲁᛳᛵᛳ[i];
            case 9:
                return new ᛱᛲᛷᛶ[i];
            case 10:
                return new ᲇᲀᲁᲇ[i];
            case 11:
                return new ᛳᲀᛷᛴ[i];
            case 12:
                return new ᲁᲀᛷᲁ[i];
            case 13:
                return new ᛱᲁᲁ[i];
            default:
                return new ᛸᛳᲈᛶ[i];
        }
    }
}
