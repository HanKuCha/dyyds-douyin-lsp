package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛱᲁᛵ {
    public boolean ᛲᛲᛸᲈ;
    public boolean ᛴᛱᛲᛵ;
    public long ᛶᛲᲁᲀ;
    public int ᛶᛴᛵᲁ;
    public boolean ᛷᲈᛸᲀ;
    public byte ᛸᛲᛵᲁ;
    public boolean ᛸᛳᛱᛷ;
    public boolean ᲀᛵᛵᲁ;
    public int ᲁᛱᲇᛳ;
    public int ᲁᲈᛳᛸ;
    public boolean ᲁᲈᲁᛶ;
    public int ᲇᛲᛲᛳ;
    public int ᲇᛸᛵᛶ;
    public int ᲈᛵᲇᛶ;

    public final String toString() {
        StringBuilder sb = new StringBuilder("State{mTargetPosition=");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(", mData=null, mItemCount=");
        sb.append(this.ᲇᛸᛵᛶ);
        sb.append(", mIsMeasuring=");
        sb.append(this.ᛸᛳᛱᛷ);
        sb.append(", mPreviousLayoutItemCount=");
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(", mDeletedInvisibleItemCountSincePreviousLayout=");
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append(", mStructureChanged=");
        sb.append(this.ᛴᛱᛲᛵ);
        sb.append(", mInPreLayout=");
        sb.append(this.ᛲᛲᛸᲈ);
        sb.append(", mRunSimpleAnimations=");
        sb.append(this.ᲀᛵᛵᲁ);
        sb.append(", mRunPredictiveAnimations=");
        return ᲁᛸᛵᛴ.ᛷᲈᛸᲀ(sb, this.ᛷᲈᛸᲀ, '}');
    }

    public final void ᛶᛴᛵᲁ(int i) {
        if ((this.ᛸᛲᛵᲁ & i) != 0) {
            return;
        }
        throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.ᛸᛲᛵᲁ));
    }

    public final int ᲈᛵᲇᛶ() {
        return this.ᛲᛲᛸᲈ ? this.ᲈᛵᲇᛶ - this.ᲇᛲᛲᛳ : this.ᲇᛸᛵᛶ;
    }
}
