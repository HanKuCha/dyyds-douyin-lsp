package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲁᛳᲇ extends ᛵᲈᛶᲈ {
    public int ᛶᛲᲁᲀ;
    public ᲈᛴᛷᛵ ᲁᛱᲇᛳ;

    public boolean getAllowsGoneWidget() {
        return this.ᲁᛱᲇᛳ.ᲇᲀᛵᛴ;
    }

    public int getMargin() {
        return this.ᲁᛱᲇᛳ.ᛷᛵᲈᛱ;
    }

    public int getType() {
        return this.ᛶᛲᲁᲀ;
    }

    public void setAllowsGoneWidget(boolean z) {
        this.ᲁᛱᲇᛳ.ᲇᲀᛵᛴ = z;
    }

    public void setDpMargin(int i) {
        this.ᲁᛱᲇᛳ.ᛷᛵᲈᛱ = (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i) {
        this.ᲁᛱᲇᛳ.ᛷᛵᲈᛱ = i;
    }

    public void setType(int i) {
        this.ᛶᛲᲁᲀ = i;
    }
}
