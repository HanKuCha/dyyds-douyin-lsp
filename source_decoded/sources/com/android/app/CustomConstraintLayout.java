package com.android.app;

import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import yyds.ᛱᛳᲁᲇ;
import yyds.ᛳᛶᛳᛶ;
import yyds.ᲀᛳᛲᲈ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class CustomConstraintLayout extends ᲀᛳᛲᲈ {
    public CustomConstraintLayout(Context context) {
        super(context);
        this.ᛴᛱᛲᛵ = new SparseArray();
        this.ᛲᛲᛸᲈ = new ArrayList(4);
        this.ᲁᲈᲁᛶ = new ᛱᛳᲁᲇ();
        this.ᛸᛳᛱᛷ = 0;
        this.ᲀᛵᛵᲁ = 0;
        this.ᛷᲈᛸᲀ = Integer.MAX_VALUE;
        this.ᲁᲈᛳᛸ = Integer.MAX_VALUE;
        this.ᛶᛲᲁᲀ = true;
        this.ᲁᛱᲇᛳ = 257;
        this.ᛲᛴᲁᛷ = null;
        this.ᲇᲈᛱᛵ = null;
        this.ᛵᛷᛶ = -1;
        this.ᛸᛳᛶᲁ = new HashMap();
        this.ᲁᛵᲀᛵ = new SparseArray();
        this.ᲈᛶᛱᛳ = new ᛳᛶᛳᛶ(this, this);
        ᛸᛳᛱᛷ(null);
    }

    public CustomConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ᛴᛱᛲᛵ = new SparseArray();
        this.ᛲᛲᛸᲈ = new ArrayList(4);
        this.ᲁᲈᲁᛶ = new ᛱᛳᲁᲇ();
        this.ᛸᛳᛱᛷ = 0;
        this.ᲀᛵᛵᲁ = 0;
        this.ᛷᲈᛸᲀ = Integer.MAX_VALUE;
        this.ᲁᲈᛳᛸ = Integer.MAX_VALUE;
        this.ᛶᛲᲁᲀ = true;
        this.ᲁᛱᲇᛳ = 257;
        this.ᛲᛴᲁᛷ = null;
        this.ᲇᲈᛱᛵ = null;
        this.ᛵᛷᛶ = -1;
        this.ᛸᛳᛶᲁ = new HashMap();
        this.ᲁᛵᲀᛵ = new SparseArray();
        this.ᲈᛶᛱᛳ = new ᛳᛶᛳᛶ(this, this);
        ᛸᛳᛱᛷ(attributeSet);
    }
}
