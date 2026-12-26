package yyds;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.util.Log;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛴᛳᛳ implements ImageDecoder.OnHeaderDecodedListener {
    public final ᛳᲁᛳᛱ ᛲᛲᛸᲈ;
    public final boolean ᛴᛱᛲᛵ;
    public final ᛱᛷᛷᲇ ᛶᛴᛵᲁ = ᛱᛷᛷᲇ.ᛶᛴᛵᲁ();
    public final ᛴᲈᛲᛳ ᛸᛲᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final ᲁᛲᛷᲇ ᲇᛸᛵᛶ;
    public final int ᲈᛵᲇᛶ;

    public ᛳᛴᛳᛳ(int i, int i2, ᛲᛷᛴᛶ r4) {
        this.ᲈᛵᲇᛶ = i;
        this.ᲇᛲᛲᛳ = i2;
        this.ᛸᛲᛵᲁ = (ᛴᲈᛲᛳ) r4.ᲇᛲᛲᛳ(ᛳᛴᲈᲇ.ᛴᛱᛲᛵ);
        this.ᲇᛸᛵᛶ = (ᲁᛲᛷᲇ) r4.ᲇᛲᛲᛳ(ᲁᛲᛷᲇ.ᛲᛲᛸᲈ);
        ᛸᲈᛴᛸ r2 = ᛳᛴᲈᲇ.ᛸᛳᛱᛷ;
        this.ᛴᛱᛲᛵ = r4.ᲇᛲᛲᛳ(r2) != null && ((Boolean) r4.ᲇᛲᛲᛳ(r2)).booleanValue();
        this.ᛲᛲᛸᲈ = (ᛳᲁᛳᛱ) r4.ᲇᛲᛲᛳ(ᛳᛴᲈᲇ.ᛲᛲᛸᲈ);
    }

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        ᛱᛷᛷᲇ r9 = this.ᛶᛴᛵᲁ;
        int width = this.ᲈᛵᲇᛶ;
        int height = this.ᲇᛲᛲᛳ;
        if (r9.ᲈᛵᲇᛶ(width, height, this.ᛴᛱᛲᛵ, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.ᛸᛲᛵᲁ == ᛴᲈᛲᛳ.ᛲᛲᛸᲈ) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new ᛴᲇᛳᛱ());
        Size size = imageInfo.getSize();
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float f = this.ᲇᛸᛵᛶ.ᲈᛵᲇᛶ(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * f);
        int iRound2 = Math.round(size.getHeight() * f);
        if (Log.isLoggable("ImageDecoder", 2)) {
            Log.v("ImageDecoder", "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + iRound + "x" + iRound2 + "] scaleFactor: " + f);
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        ᛳᲁᛳᛱ r6 = this.ᛲᛲᛸᲈ;
        if (r6 != null) {
            imageDecoder.setTargetColorSpace(ColorSpace.get((r6 == ᛳᲁᛳᛱ.ᛴᛱᛲᛵ && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
        }
    }
}
