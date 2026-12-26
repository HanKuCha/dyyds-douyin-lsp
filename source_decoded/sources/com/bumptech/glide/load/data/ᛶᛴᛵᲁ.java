package com.bumptech.glide.load.data;

import android.os.ParcelFileDescriptor;
import yyds.ᛷᛵᛳᲀ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛴᛵᲁ implements ᛷᛵᛳᲀ {
    public final ParcelFileDescriptorRewinder$InternalRewinder ᛴᛱᛲᛵ;

    public ᛶᛴᛵᲁ(ParcelFileDescriptor parcelFileDescriptor) {
        this.ᛴᛱᛲᛵ = new ParcelFileDescriptorRewinder$InternalRewinder(parcelFileDescriptor);
    }

    public final ParcelFileDescriptor ᛶᛴᛵᲁ() {
        return this.ᛴᛱᛲᛵ.rewind();
    }

    @Override // yyds.ᛷᛵᛳᲀ
    public final Object ᲇᛸᛵᛶ() {
        return this.ᛴᛱᛲᛵ.rewind();
    }

    @Override // yyds.ᛷᛵᛳᲀ
    public final void ᲈᛵᲇᛶ() {
    }
}
