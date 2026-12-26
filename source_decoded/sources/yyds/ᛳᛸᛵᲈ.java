package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛸᛵᲈ extends ᲁᛱᛵᲁ implements ᛶᲀᛲᛶ, ᲇᛲᛳᛷ {
    public byte ᛱᛸᛷᛸ;
    public boolean ᛲᲀᛳᛶ;
    public ᛸᛴᲇᲈ ᛳᲈᲁᛲ;
    public float ᛵᲇᛴᲇ;
    public float ᛶᛱᛳᛸ;
    public float ᛸᛴᲈᛳ;
    public long ᲁᛵᛵᛶ;
    public ᲁᛷᛸᲇ ᲇᛵᲀᛷ;
    public long ᲇᲀᛴᛸ;
    public long ᲇᲈᛷᲈ;
    public float ᲈᛴᛱᲇ;
    public float ᲈᛶᛱᛳ;

    public final String toString() {
        return "SimpleGraphicsLayerModifier(scaleX=" + this.ᲈᛶᛱᛳ + ", scaleY=" + this.ᛵᲇᛴᲇ + ", alpha = " + this.ᛸᛴᲈᛳ + ", translationX=0.0, translationY=0.0, shadowElevation=" + this.ᲈᛴᛱᲇ + ", rotationX=0.0, rotationY=0.0, rotationZ=0.0, cameraDistance=" + this.ᛶᛱᛳᛸ + ", transformOrigin=" + ((Object) ᛲᛵᛳᛸ.ᲈᛵᲇᛶ(this.ᲇᲈᛷᲈ)) + ", shape=" + this.ᛳᲈᲁᛲ + ", clip=" + this.ᛲᲀᛳᛶ + ", renderEffect=null, ambientShadowColor=" + ((Object) ᲀᛷᛳᲇ.ᛲᛲᛸᲈ(this.ᲁᛵᛵᛶ)) + ", spotShadowColor=" + ((Object) ᲀᛷᛳᲇ.ᛲᛲᛸᲈ(this.ᲇᲀᛴᛸ)) + ", compositingStrategy=CompositingStrategy(value=0), blendMode=" + ((Object) ᛴᛸᛳᛶ.ᛳᲈᲁᛲ(this.ᛱᛸᛷᛸ)) + ", colorFilter=null)";
    }

    @Override // yyds.ᲇᛲᛳᛷ
    public final boolean ᛴᛱᛲᛵ() {
        return false;
    }

    @Override // yyds.ᲇᛲᛳᛷ
    public final void ᛶᲈᛸ(ᛳᛷᛴᛱ r2) {
        if (this.ᛲᲀᛳᛶ) {
            ᛸᛷᲀᲈ.ᲈᛵᲇᛶ(r2, this.ᛳᲈᲁᛲ);
        }
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final boolean ᛸᲀᲇᛲ() {
        return false;
    }

    @Override // yyds.ᛶᲀᛲᛶ
    public final ᛸᛳᛸᛷ ᲇᛸᛵᛶ(ᛶᛷᛶᲁ r3, ᛲᲈᲀᲇ r4, long j) {
        ᛳᛱ r5 = r4.ᲇᛸᛵᛶ(j);
        return r3.ᲀᛱᛶ(r5.ᛴᛱᛲᛵ, r5.ᛲᛲᛸᲈ, ᛶᲇᛵᲈ.ᛴᛱᛲᛵ, new ᛳᛱᛴᛱ(r5, this, (byte) 3));
    }
}
