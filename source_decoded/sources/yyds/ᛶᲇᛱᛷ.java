package yyds;

import android.os.Parcel;
import android.util.SparseIntArray;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲇᛱᛷ extends ᛱᛵᛲᲈ {
    public final int ᛲᛲᛸᲈ;
    public final int ᛴᛱᛲᛵ;
    public int ᛷᲈᛸᲀ;
    public final SparseIntArray ᛸᛲᛵᲁ;
    public int ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public final String ᲁᲈᲁᛶ;
    public final Parcel ᲇᛸᛵᛶ;

    public ᛶᲇᛱᛷ(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new ᛷᛲᛴᛲ(0), new ᛷᛲᛴᛲ(0), new ᛷᛲᛴᛲ(0));
    }

    @Override // yyds.ᛱᛵᛲᲈ
    public final ᛶᲇᛱᛷ ᛶᛴᛵᲁ() {
        Parcel parcel = this.ᲇᛸᛵᛶ;
        int iDataPosition = parcel.dataPosition();
        int i = this.ᲀᛵᛵᲁ;
        if (i == this.ᛴᛱᛲᛵ) {
            i = this.ᛲᛲᛸᲈ;
        }
        return new ᛶᲇᛱᛷ(parcel, iDataPosition, i, ᲁᛸᛵᛴ.ᲀᛵᛵᲁ(new StringBuilder(), this.ᲁᲈᲁᛶ, "  "), this.ᛶᛴᛵᲁ, this.ᲈᛵᲇᛶ, this.ᲇᛲᛲᛳ);
    }

    @Override // yyds.ᛱᛵᛲᲈ
    public final void ᲁᲈᲁᛶ(int i) {
        int i2 = this.ᛸᛳᛱᛷ;
        SparseIntArray sparseIntArray = this.ᛸᛲᛵᲁ;
        Parcel parcel = this.ᲇᛸᛵᛶ;
        if (i2 >= 0) {
            int i3 = sparseIntArray.get(i2);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i3);
            parcel.writeInt(iDataPosition - i3);
            parcel.setDataPosition(iDataPosition);
        }
        this.ᛸᛳᛱᛷ = i;
        sparseIntArray.put(i, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i);
    }

    @Override // yyds.ᛱᛵᛲᲈ
    public final boolean ᲇᛸᛵᛶ(int i) {
        while (true) {
            int i2 = this.ᲀᛵᛵᲁ;
            int i3 = this.ᛷᲈᛸᲀ;
            if (i2 >= this.ᛲᛲᛸᲈ) {
                return i3 == i;
            }
            if (i3 == i) {
                return true;
            }
            if (String.valueOf(i3).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            int i4 = this.ᲀᛵᛵᲁ;
            Parcel parcel = this.ᲇᛸᛵᛶ;
            parcel.setDataPosition(i4);
            int i5 = parcel.readInt();
            this.ᛷᲈᛸᲀ = parcel.readInt();
            this.ᲀᛵᛵᲁ += i5;
        }
    }

    public ᛶᲇᛱᛷ(Parcel parcel, int i, int i2, String str, ᛷᛲᛴᛲ r5, ᛷᛲᛴᛲ r6, ᛷᛲᛴᛲ r7) {
        super(r5, r6, r7);
        this.ᛸᛲᛵᲁ = new SparseIntArray();
        this.ᛸᛳᛱᛷ = -1;
        this.ᛷᲈᛸᲀ = -1;
        this.ᲇᛸᛵᛶ = parcel;
        this.ᛴᛱᛲᛵ = i;
        this.ᛲᛲᛸᲈ = i2;
        this.ᲀᛵᛵᲁ = i;
        this.ᲁᲈᲁᛶ = str;
    }
}
