package yyds;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RenderNode;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛱᛶᛶ {
    public boolean ᛲᛲᛸᲈ;
    public long ᛲᛴᲁᛷ;
    public Matrix ᛴᛱᛲᛵ;
    public boolean ᛵᛷᛶ;
    public float ᛶᛲᲁᲀ;
    public final ᛷᛲᛴᛵ ᛶᛴᛵᲁ;
    public float ᛷᲈᛸᲀ;
    public long ᛸᛲᛵᲁ;
    public byte ᛸᛳᛱᛷ;
    public boolean ᛸᛳᛶᲁ;
    public float ᲀᛵᛵᲁ;
    public long ᲁᛱᲇᛳ;
    public boolean ᲁᛵᲀᛵ;
    public float ᲁᲈᛳᛸ;
    public float ᲁᲈᲁᛶ;
    public final RenderNode ᲇᛲᛲᛳ;
    public Paint ᲇᛸᛵᛶ;
    public float ᲇᲈᛱᛵ;
    public final ᲀᛷᛶᛲ ᲈᛵᲇᛶ;
    public byte ᲈᛶᛱᛳ;

    public ᛲᛱᛶᛶ() {
        ᛷᛲᛴᛵ r0 = new ᛷᛲᛴᛵ((byte) 6);
        ᲀᛷᛶᛲ r1 = new ᲀᛷᛶᛲ();
        this.ᛶᛴᛵᲁ = r0;
        this.ᲈᛵᲇᛶ = r1;
        RenderNode renderNode = new RenderNode("graphicsLayer");
        this.ᲇᛲᛲᛳ = renderNode;
        this.ᛸᛲᛵᲁ = 0L;
        renderNode.setClipToBounds(false);
        ᲈᛵᲇᛶ(renderNode, 0);
        this.ᲁᲈᲁᛶ = 1.0f;
        this.ᛸᛳᛱᛷ = (byte) 3;
        this.ᲀᛵᛵᲁ = 1.0f;
        this.ᛷᲈᛸᲀ = 1.0f;
        long j = ᲀᛷᛳᲇ.ᲈᛵᲇᛶ;
        this.ᲁᛱᲇᛳ = j;
        this.ᛲᛴᲁᛷ = j;
        this.ᲇᲈᛱᛵ = 8.0f;
        this.ᲈᛶᛱᛳ = (byte) 0;
    }

    public final void ᛶᛴᛵᲁ() {
        boolean z = this.ᛵᛷᛶ;
        boolean z2 = false;
        boolean z3 = z && !this.ᛲᛲᛸᲈ;
        if (z && this.ᛲᛲᛸᲈ) {
            z2 = true;
        }
        boolean z4 = this.ᛸᛳᛶᲁ;
        RenderNode renderNode = this.ᲇᛲᛲᛳ;
        if (z3 != z4) {
            this.ᛸᛳᛶᲁ = z3;
            renderNode.setClipToBounds(z3);
        }
        if (z2 != this.ᲁᛵᲀᛵ) {
            this.ᲁᛵᲀᛵ = z2;
            renderNode.setClipToOutline(z2);
        }
    }

    public final void ᲇᛲᛲᛳ() {
        byte b = this.ᲈᛶᛱᛳ;
        RenderNode renderNode = this.ᲇᛲᛲᛳ;
        if (b == 1 || this.ᛸᛳᛱᛷ != 3) {
            ᲈᛵᲇᛶ(renderNode, 1);
        } else {
            ᲈᛵᲇᛶ(renderNode, b);
        }
    }

    public final void ᲈᛵᲇᛶ(RenderNode renderNode, int i) {
        Paint paint = this.ᲇᛸᛵᛶ;
        if (i == 1) {
            renderNode.setUseCompositingLayer(true, paint);
            renderNode.setHasOverlappingRendering(true);
        } else if (i == 2) {
            renderNode.setUseCompositingLayer(false, paint);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, paint);
            renderNode.setHasOverlappingRendering(true);
        }
    }
}
