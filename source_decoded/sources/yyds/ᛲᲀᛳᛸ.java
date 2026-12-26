package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
final class ᛲᲀᛳᛸ extends ᛳᛳᲀᛵ {
    public final long ᛴᛱᛲᛵ;
    public final float ᛶᛴᛵᲁ;
    public final boolean ᛸᛲᛵᲁ;
    public final ᛸᛴᲇᲈ ᲇᛲᛲᛳ;
    public final long ᲇᛸᛵᛶ;
    public final long ᲈᛵᲇᛶ;

    public ᛲᲀᛳᛸ(float f, long j, ᛸᛴᲇᲈ r4, boolean z, long j2, long j3) {
        this.ᛶᛴᛵᲁ = f;
        this.ᲈᛵᲇᛶ = j;
        this.ᲇᛲᛲᛳ = r4;
        this.ᛸᛲᛵᲁ = z;
        this.ᲇᛸᛵᛶ = j2;
        this.ᛴᛱᛲᛵ = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛲᲀᛳᛸ)) {
            return false;
        }
        ᛲᲀᛳᛸ r5 = (ᛲᲀᛳᛸ) obj;
        if (Float.compare(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) != 0 || !ᛲᛵᛳᛸ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ) || this.ᛸᛲᛵᲁ != r5.ᛸᛲᛵᲁ) {
            return false;
        }
        long j = r5.ᲇᛸᛵᛶ;
        int i = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        return ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(this.ᲇᛸᛵᛶ, j) && ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, r5.ᛴᛱᛲᛵ);
    }

    public final int hashCode() {
        int i = ᲁᛲᲀᛸ.ᲇᛲᛲᛳ((this.ᲇᛲᛲᛳ.hashCode() + ᲁᛴᛸᛱ.ᛸᛳᛱᛷ((((Float.hashCode(this.ᛶᛴᛵᲁ) - 2139095040) * 923521) + 1090519040) * 31, 31, this.ᲈᛵᲇᛶ)) * 31, 961, this.ᛸᛲᛵᲁ);
        int i2 = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        return (((Long.hashCode(this.ᛴᛱᛲᛵ) + ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(i, 31, this.ᲇᛸᛵᛶ)) * 961) + 3) * 31;
    }

    public final String toString() {
        return "GraphicsLayerElement(scaleX=1.0, scaleY=1.0, alpha=1.0, translationX=0.0, translationY=0.0, shadowElevation=" + this.ᛶᛴᛵᲁ + ", rotationX=0.0, rotationY=0.0, rotationZ=0.0, cameraDistance=8.0, transformOrigin=" + ((Object) ᛲᛵᛳᛸ.ᲈᛵᲇᛶ(this.ᲈᛵᲇᛶ)) + ", shape=" + this.ᲇᛲᛲᛳ + ", clip=" + this.ᛸᛲᛵᲁ + ", renderEffect=null, ambientShadowColor=" + ((Object) ᲀᛷᛳᲇ.ᛲᛲᛸᲈ(this.ᲇᛸᛵᛶ)) + ", spotShadowColor=" + ((Object) ᲀᛷᛳᲇ.ᛲᛲᛸᲈ(this.ᛴᛱᛲᛵ)) + ", compositingStrategy=CompositingStrategy(value=0), blendMode=" + ((Object) ᛴᛸᛳᛶ.ᛳᲈᲁᛲ(3)) + ", colorFilter=null)";
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final ᲁᛱᛵᲁ ᛸᛲᛵᲁ() {
        ᛳᛸᛵᲈ r0 = new ᛳᛸᛵᲈ();
        r0.ᲈᛶᛱᛳ = 1.0f;
        r0.ᛵᲇᛴᲇ = 1.0f;
        r0.ᛸᛴᲈᛳ = 1.0f;
        r0.ᲈᛴᛱᲇ = this.ᛶᛴᛵᲁ;
        r0.ᛶᛱᛳᛸ = 8.0f;
        r0.ᲇᲈᛷᲈ = this.ᲈᛵᲇᛶ;
        r0.ᛳᲈᲁᛲ = this.ᲇᛲᛲᛳ;
        r0.ᛲᲀᛳᛶ = this.ᛸᛲᛵᲁ;
        r0.ᲁᛵᛵᛶ = this.ᲇᛸᛵᛶ;
        r0.ᲇᲀᛴᛸ = this.ᛴᛱᛲᛵ;
        r0.ᛱᛸᛷᛸ = (byte) 3;
        r0.ᲇᛵᲀᛷ = new ᲁᛷᛸᲇ(r0, (byte) 15);
        return r0;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final void ᲇᛸᛵᛶ(ᲁᛱᛵᲁ r3) {
        ᛴᛶᛴᲀ r4;
        ᛳᛸᛵᲈ r5 = (ᛳᛸᛵᲈ) r3;
        r5.ᲈᛶᛱᛳ = 1.0f;
        r5.ᛵᲇᛴᲇ = 1.0f;
        r5.ᛸᛴᲈᛳ = 1.0f;
        r5.ᲈᛴᛱᲇ = this.ᛶᛴᛵᲁ;
        r5.ᛶᛱᛳᛸ = 8.0f;
        r5.ᲇᲈᛷᲈ = this.ᲈᛵᲇᛶ;
        r5.ᛳᲈᲁᛲ = this.ᲇᛲᛲᛳ;
        r5.ᛲᲀᛳᛶ = this.ᛸᛲᛵᲁ;
        r5.ᲁᛵᛵᛶ = this.ᲇᛸᛵᛶ;
        r5.ᲇᲀᛴᛸ = this.ᛴᛱᛲᛵ;
        r5.ᛱᛸᛷᛸ = (byte) 3;
        ᲁᛷᛸᲇ r2 = r5.ᲇᛵᲀᛷ;
        if (!r5.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ || (r4 = ᛴᛵᲈᛷ.ᛶᛲᲁᲀ(r5, 2).ᲈᛶᛱᛳ) == null) {
            return;
        }
        r4.ᛶᲈᛴ(r2, true);
    }
}
