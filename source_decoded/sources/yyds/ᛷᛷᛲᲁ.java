package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛷᛲᲁ {
    public final String ᛶᛴᛵᲁ;
    public final String ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛷᛷᛲᲁ)) {
            return false;
        }
        ᛷᛷᛲᲁ r3 = (ᛷᛷᛲᲁ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChatRecallKey(conversationId=");
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -1236169441939456L);
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, this.ᲈᛵᲇᛶ, ')');
    }

    public ᛷᛷᛲᲁ(String str, String str2) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = str2;
    }
}
