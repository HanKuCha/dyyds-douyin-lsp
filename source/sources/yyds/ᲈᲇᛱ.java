package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲈᲇᛱ {
    public final int ᛶᛴᛵᲁ;

    public /* synthetic */ ᲈᲇᛱ(int i) {
        this.ᛶᛴᛵᲁ = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᲈᲇᛱ) {
            return this.ᛶᛴᛵᲁ == ((ᲈᲇᛱ) obj).ᛶᛴᛵᲁ;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.ᛶᛴᛵᲁ);
    }

    public final String toString() {
        int i = this.ᛶᛴᛵᲁ;
        if (i == 0) {
            return "LineHeightStyle.Mode.Fixed";
        }
        if (i == 1) {
            return "LineHeightStyle.Mode.Minimum";
        }
        return i == 2 ? "LineHeightStyle.Mode.Tight" : "Invalid";
    }
}
