package yyds;

import java.util.AbstractList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛶᛵᛵᛷ extends AbstractList implements List, ᛵᛵᲈᲈ {
    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i) {
        return ᲈᛵᲇᛶ(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return ᛶᛴᛵᲁ();
    }

    public abstract int ᛶᛴᛵᲁ();

    public abstract Object ᲈᛵᲇᛶ(int i);
}
