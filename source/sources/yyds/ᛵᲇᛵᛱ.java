package yyds;

import android.content.Context;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛵᲇᛵᛱ extends ᲈᲇᛱᲀ {
    public final /* synthetic */ LinkedHashMap ᛲᛴᲁᛷ;
    public final /* synthetic */ ᛶᛵᛲᛱ ᛵᛷᛶ;
    public final /* synthetic */ ᲁᛱᲀᲈ ᛶᛲᲁᲀ;
    public final /* synthetic */ ᛳᲈᲁᛲ ᛷᲈᛸᲀ;
    public final /* synthetic */ Context ᛸᛳᛶᲁ;
    public final /* synthetic */ AtomicBoolean ᲀᛵᛵᲁ;
    public final /* synthetic */ LinkedHashSet ᲁᛱᲇᛳ;
    public final /* synthetic */ AtomicBoolean ᲁᲈᛳᛸ;
    public final /* synthetic */ LinkedHashMap ᲇᲈᛱᛵ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛵᲇᛵᛱ(ᛴᛲᛴᛸ r1, AtomicBoolean atomicBoolean, ᛳᲈᲁᛲ r3, AtomicBoolean atomicBoolean2, ᲁᛱᲀᲈ r5, LinkedHashSet linkedHashSet, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, ᛶᛵᛲᛱ r9, Context context) {
        super(r1);
        this.ᲀᛵᛵᲁ = atomicBoolean;
        this.ᛷᲈᛸᲀ = r3;
        this.ᲁᲈᛳᛸ = atomicBoolean2;
        this.ᛶᛲᲁᲀ = r5;
        this.ᲁᛱᲇᛳ = linkedHashSet;
        this.ᛲᛴᲁᛷ = linkedHashMap;
        this.ᲇᲈᛱᛵ = linkedHashMap2;
        this.ᛵᛷᛶ = r9;
        this.ᛸᛳᛶᲁ = context;
    }

    @Override // yyds.ᲈᲇᛱᲀ
    public final void ᛸᛳᛱᛷ(ᛱᛴᲀᲁ r3, View view, ᛷᛵᲇᛴ r5) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-110428448886784L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-110458513657856L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-110467103592448L);
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        ᛴᲁᲀᛱ.ᛵᲇᛴᲇ(view);
        if (this.ᲀᛵᛵᲁ.compareAndSet(false, true)) {
            ᲈᛱᛱᛱ r4 = ᲈᛱᛱᛱ.ᛶᛴᛵᲁ;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-433495888891904L);
            ᲈᛱᛱᛱ.ᲇᛸᛵᛶ.add(this.ᛷᲈᛸᲀ);
        }
        if (this.ᲁᲈᛳᛸ.compareAndSet(false, true)) {
            ᛷᛷᛵᛶ r6 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
            ᛷᛷᛵᛶ.ᛶᛴᛵᲁ(this.ᛶᛲᲁᲀ);
        }
        ᲇᲇᛶ.ᛲᛲᛸᲈ(this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ);
        ᲇᲇᛶ.ᲁᲈᲁᛶ(this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ);
    }
}
