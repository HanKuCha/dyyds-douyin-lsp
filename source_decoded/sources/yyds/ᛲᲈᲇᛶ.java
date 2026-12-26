package yyds;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.app.CustomRecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.IOException;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲈᲇᛶ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Object ᛲᛴᲁᛷ;
    public final /* synthetic */ Object ᛵᛷᛶ;
    public final /* synthetic */ Object ᛵᲇᛴᲇ;
    public final /* synthetic */ Object ᛶᛱᛳᛸ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public final /* synthetic */ Object ᛸᛳᛶᲁ;
    public final /* synthetic */ View ᛸᛴᲈᛳ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ = 1;
    public final /* synthetic */ TextView ᲁᛱᲇᛳ;
    public final /* synthetic */ Object ᲁᛵᲀᛵ;
    public final /* synthetic */ List ᲁᲈᛳᛸ;
    public final /* synthetic */ Serializable ᲇᲈᛱᛵ;
    public final /* synthetic */ Object ᲈᛴᛱᲇ;
    public final /* synthetic */ Object ᲈᛶᛱᛳ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛲᲈᲇᛶ(ᲇᲇᛱᛱ r2, ᲇᲇᛱᛱ r3, List list, boolean z, ᛶᲀᛳᛲ r6, LinkedHashSet linkedHashSet, ᛶᲀᛳᛲ r8, ᛳᲇᲁᛱ r9, TextView textView, CustomRecyclerView customRecyclerView, TextView textView2, EditText editText, TextView textView3, TextView textView4, ᛲᛲᛷ r16) {
        super(2, r16);
        this.ᛲᛴᲁᛷ = r2;
        this.ᲇᲈᛱᛵ = r3;
        this.ᲁᲈᛳᛸ = list;
        this.ᛷᲈᛸᲀ = z;
        this.ᛶᛲᲁᲀ = r6;
        this.ᛸᛳᛶᲁ = linkedHashSet;
        this.ᛵᛷᛶ = r8;
        this.ᲁᛵᲀᛵ = r9;
        this.ᲁᛱᲇᛳ = textView;
        this.ᲈᛴᛱᲇ = customRecyclerView;
        this.ᲈᛶᛱᛳ = textView2;
        this.ᛶᛱᛳᛸ = editText;
        this.ᛵᲇᛴᲇ = textView3;
        this.ᛸᛴᲈᛳ = textView4;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        ᛱᛵᛶᛱ r0;
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj2 = this.ᛶᛱᛳᛸ;
        Object obj3 = this.ᲈᛴᛱᲇ;
        View view = this.ᛸᛴᲈᛳ;
        Object obj4 = this.ᛵᲇᛴᲇ;
        Object obj5 = this.ᲈᛶᛱᛳ;
        Object obj6 = this.ᲁᛵᲀᛵ;
        Object obj7 = this.ᛸᛳᛶᲁ;
        Object obj8 = this.ᛵᛷᛶ;
        Serializable serializable = this.ᲇᲈᛱᛵ;
        Object obj9 = this.ᛲᛴᲁᛷ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                if (!((ᲇᲇᛱᛱ) obj9).ᛴᛱᛲᛵ) {
                    ᲇᲇᛱᛱ r11 = (ᲇᲇᛱᛱ) serializable;
                    if (!r11.ᛴᛱᛲᛵ) {
                        ᛴᛵᲈᛷ.ᛸᛳᛶᲁ(this.ᛶᛲᲁᲀ, (LinkedHashSet) obj7, (ᛶᲀᛳᛲ) obj8, (ᛳᲇᲁᛱ) obj6, this.ᲁᛱᲇᛳ, (CustomRecyclerView) obj3, (TextView) obj5, r11, (EditText) obj2, (TextView) obj4, (TextView) view, this.ᲁᲈᛳᛸ, this.ᛷᲈᛸᲀ);
                    }
                }
                return r2;
            default:
                ᛸᛸᲇᛴ r15 = (ᛸᛸᲇᛴ) obj9;
                boolean z = this.ᛷᲈᛸᲀ;
                if (z) {
                    if (z) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        return r2;
                    }
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                try {
                    ᛸᲈᛸᛷ r13 = r15.ᛸᛲᛵᲁ();
                    try {
                        r0 = ᛳᛴᛱᛸ.ᲁᛵᛵᛶ((ᛶᲁᛵᛱ) serializable, r13, this.ᲁᲈᛳᛸ);
                        r13.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(r13, th);
                            throw th2;
                        }
                    }
                } catch (IOException unused) {
                    r0 = new ᛱᛵᛶᛱ("网络请求失败，请重试或切换线路");
                } catch (IllegalArgumentException unused2) {
                    r0 = new ᛱᛵᛶᛱ("接口返回格式异常，请重试或切换线路");
                }
                ᛱᛵᛶᛱ r17 = r0;
                ᛳᛶᲈᲇ r1 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                ᛶᛴᛴᲇ r3 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                ᛵᲈᛵᛲ r14 = new ᛵᲈᛵᛲ(this.ᛶᛲᲁᲀ, r15, this.ᲁᛱᲇᛳ, r17, (ᛱᲀᲀᲇ) obj8, (Button) obj7, (Map) obj6, (LinkedHashMap) obj5, (Context) obj4, (LinearLayout) view, (ᛱᛷᲇᛸ) obj3, (Aweme) obj2, null);
                this.ᛷᲈᛸᲀ = true;
                Object obj10 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r3, r14, this);
                ᛱᲇᛶ r4 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                return obj10 == r4 ? r4 : r2;
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛷᲈᛱᲈ r3 = (ᛷᲈᛱᲈ) obj;
        ᛲᛲᛷ r4 = (ᛲᛲᛷ) obj2;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛲᲈᲇᛶ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
            default:
                return ((ᛲᲈᲇᛶ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
        }
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r31) {
        byte b = this.ᲀᛵᛵᲁ;
        Object obj2 = this.ᛶᛱᛳᛸ;
        Object obj3 = this.ᲈᛴᛱᲇ;
        View view = this.ᛸᛴᲈᛳ;
        Object obj4 = this.ᛵᲇᛴᲇ;
        Object obj5 = this.ᲈᛶᛱᛳ;
        Object obj6 = this.ᲁᛵᲀᛵ;
        Object obj7 = this.ᛸᛳᛶᲁ;
        Object obj8 = this.ᛵᛷᛶ;
        Serializable serializable = this.ᲇᲈᛱᛵ;
        Object obj9 = this.ᛲᛴᲁᛷ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛲᲈᲇᛶ((ᲇᲇᛱᛱ) obj9, (ᲇᲇᛱᛱ) serializable, this.ᲁᲈᛳᛸ, this.ᛷᲈᛸᲀ, this.ᛶᛲᲁᲀ, (LinkedHashSet) obj7, (ᛶᲀᛳᛲ) obj8, (ᛳᲇᲁᛱ) obj6, this.ᲁᛱᲇᛳ, (CustomRecyclerView) obj3, (TextView) obj5, (EditText) obj2, (TextView) obj4, (TextView) view, r31);
            default:
                return new ᛲᲈᲇᛶ((ᛸᛸᲇᛴ) obj9, (ᛶᲁᛵᛱ) serializable, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, (ᛱᲀᲀᲇ) obj8, (Button) obj7, (Map) obj6, (LinkedHashMap) obj5, (Context) obj4, (LinearLayout) view, (ᛱᛷᲇᛸ) obj3, (Aweme) obj2, r31);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛲᲈᲇᛶ(ᛸᛸᲇᛴ r2, ᛶᲁᛵᛱ r3, List list, ᛶᲀᛳᛲ r5, TextView textView, ᛱᲀᲀᲇ r7, Button button, Map map, LinkedHashMap linkedHashMap, Context context, LinearLayout linearLayout, ᛱᛷᲇᛸ r13, Aweme aweme, ᛲᛲᛷ r15) {
        super(2, r15);
        this.ᛲᛴᲁᛷ = r2;
        this.ᲇᲈᛱᛵ = r3;
        this.ᲁᲈᛳᛸ = list;
        this.ᛶᛲᲁᲀ = r5;
        this.ᲁᛱᲇᛳ = textView;
        this.ᛵᛷᛶ = r7;
        this.ᛸᛳᛶᲁ = button;
        this.ᲁᛵᲀᛵ = map;
        this.ᲈᛶᛱᛳ = linkedHashMap;
        this.ᛵᲇᛴᲇ = context;
        this.ᛸᛴᲈᛳ = linearLayout;
        this.ᲈᛴᛱᲇ = r13;
        this.ᛶᛱᛳᛸ = aweme;
    }
}
