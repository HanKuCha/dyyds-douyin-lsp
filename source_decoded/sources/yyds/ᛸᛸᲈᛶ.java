package yyds;

import android.os.Handler;
import android.widget.EditText;
import android.widget.TextView;
import com.android.app.CustomRecyclerView;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛸᲈᛶ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛶᲀᛳᛲ ᛲᛴᲁᛷ;
    public final /* synthetic */ Handler ᛲᲀᛳᛶ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛳᲈᲁᛲ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛵᛷᛶ;
    public final /* synthetic */ CustomRecyclerView ᛵᲇᛴᲇ;
    public final /* synthetic */ TextView ᛶᛱᛳᛸ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᛶᛲᲁᲀ;
    public final /* synthetic */ ArrayList ᛷᲈᛸᲀ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛸᛳᛶᲁ;
    public final /* synthetic */ TextView ᛸᛴᲈᛳ;
    public boolean ᲀᛵᛵᲁ;
    public final /* synthetic */ LinkedHashSet ᲁᛱᲇᛳ;
    public final /* synthetic */ ᛳᲇᲁᛱ ᲁᛵᲀᛵ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᲁᲈᛳᛸ;
    public final /* synthetic */ ᛷᲈᛱᲈ ᲇᲈᛱᛵ;
    public final /* synthetic */ TextView ᲇᲈᛷᲈ;
    public final /* synthetic */ EditText ᲈᛴᛱᲇ;
    public final /* synthetic */ TextView ᲈᛶᛱᛳ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛸᛸᲈᛶ(ArrayList arrayList, ᲇᲇᛱᛱ r2, ᲇᲇᛱᛱ r3, LinkedHashSet linkedHashSet, ᛶᲀᛳᛲ r5, ᛷᲈᛱᲈ r6, ᛶᲀᛳᛲ r7, ᛶᲀᛳᛲ r8, ᛳᲇᲁᛱ r9, TextView textView, CustomRecyclerView customRecyclerView, TextView textView2, EditText editText, TextView textView3, TextView textView4, ᛶᲀᛳᛲ r16, Handler handler, ᛲᛲᛷ r18) {
        super(2, r18);
        this.ᛷᲈᛸᲀ = arrayList;
        this.ᲁᲈᛳᛸ = r2;
        this.ᛶᛲᲁᲀ = r3;
        this.ᲁᛱᲇᛳ = linkedHashSet;
        this.ᛲᛴᲁᛷ = r5;
        this.ᲇᲈᛱᛵ = r6;
        this.ᛵᛷᛶ = r7;
        this.ᛸᛳᛶᲁ = r8;
        this.ᲁᛵᲀᛵ = r9;
        this.ᲈᛶᛱᛳ = textView;
        this.ᛵᲇᛴᲇ = customRecyclerView;
        this.ᛸᛴᲈᛳ = textView2;
        this.ᲈᛴᛱᲇ = editText;
        this.ᛶᛱᛳᛸ = textView3;
        this.ᲇᲈᛷᲈ = textView4;
        this.ᛳᲈᲁᛲ = r16;
        this.ᛲᲀᛳᛶ = handler;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x01ae A[RETURN] */
    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        ᲇᲀᛶᛲ r2;
        ᲇᲀᛶᛲ r8;
        Object obj2;
        ᲇᲀᛶᛲ r0;
        Object obj3;
        ᛱᲇᛶ r1;
        boolean z = this.ᲀᛵᛵᲁ;
        if (!z) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
            Method method = ᲈᛵᛵᲇ.ᛳᲈᲁᛲ;
            if (method == null) {
                r0 = new ᲇᲀᛶᛲ(Boolean.FALSE, "删除失败: 抖音删除接口不可用");
            } else {
                ArrayList arrayList = this.ᛷᲈᛸᲀ;
                if (arrayList.isEmpty()) {
                    r0 = new ᲇᲀᛶᛲ(Boolean.FALSE, "请先选择要删除的表情");
                } else {
                    try {
                        method.setAccessible(true);
                        Class cls = (Class) ᲁᲇᲁᲈ.ᛸᛲᛱᲀ(method.getParameterTypes());
                        if (cls == null) {
                            r0 = new ᲇᲀᛶᛲ(Boolean.FALSE, "删除失败: 参数结构异常");
                        } else {
                            Class<?> componentType = cls.getComponentType();
                            if (componentType == null) {
                                r0 = new ᲇᲀᛶᛲ(Boolean.FALSE, "删除失败: 参数不是表情数组");
                            } else {
                                ArrayList arrayList2 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(arrayList, 10));
                                Iterator it = arrayList.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        ᛳᛵᛳ r9 = (ᛳᛵᛳ) it.next();
                                        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(r9.ᲈᛵᲇᛶ())) {
                                            r0 = new ᲇᲀᛶᛲ(Boolean.FALSE, "删除失败: 表情数据为空");
                                        } else {
                                            ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
                                            Object obj4 = ((ᛷᛷᛶᛶ) ᛵᛸᛶᛳ.ᲈᛵᲇᛶ.getValue()).ᛶᛴᛵᲁ(componentType, r9.ᲈᛵᲇᛶ());
                                            if (obj4 == null) {
                                                r0 = new ᲇᲀᛶᛲ(Boolean.FALSE, "删除失败: 表情数据无法恢复");
                                            } else {
                                                arrayList2.add(obj4);
                                            }
                                        }
                                    } else {
                                        Object objNewInstance = Array.newInstance(componentType, arrayList2.size());
                                        int i = 0;
                                        for (Object obj5 : arrayList2) {
                                            int i2 = i + 1;
                                            if (i < 0) {
                                                ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                                                throw null;
                                            }
                                            Array.set(objNewInstance, i, obj5);
                                            i = i2;
                                        }
                                        if (Modifier.isStatic(method.getModifiers())) {
                                            obj2 = null;
                                        } else {
                                            obj2 = ᛵᛸᛶᛳ.ᛲᛲᛸᲈ(method.getDeclaringClass());
                                            if (obj2 == null) {
                                                r0 = new ᲇᲀᛶᛲ(Boolean.FALSE, "删除失败: 抖音表情服务未初始化");
                                            }
                                        }
                                        Object objInvoke = method.invoke(obj2, objNewInstance);
                                        Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
                                        Boolean bool2 = Boolean.TRUE;
                                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool, bool2)) {
                                            r2 = new ᲇᲀᛶᛲ(bool2, "删除请求已提交");
                                            r8 = r2;
                                            ᛳᛶᲈᲇ r3 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                            ᛶᛴᛴᲇ r4 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                                            ᛶᲇᛷᲁ r5 = new ᛶᲇᛷᲁ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, r8, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, this.ᛵᲇᛴᲇ, this.ᛸᛴᲈᛳ, this.ᲈᛴᛱᲇ, this.ᛶᛱᛳᛸ, this.ᲇᲈᛷᲈ, this.ᛳᲈᲁᛲ, this.ᛲᲀᛳᛶ, null);
                                            this.ᲀᛵᛵᲁ = true;
                                            obj3 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r4, r5, this);
                                            r1 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                                            if (obj3 == r1) {
                                                return r1;
                                            }
                                        } else {
                                            r0 = new ᲇᲀᛶᛲ(Boolean.FALSE, "删除失败，请检查网络");
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        Throwable cause = th.getCause();
                        if (cause != null) {
                            th = cause;
                        }
                        String str = "批量删除收藏表情失败, count=" + arrayList.size();
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th);
                        r2 = new ᲇᲀᛶᛲ(Boolean.FALSE, "删除失败: " + th.getMessage());
                    }
                }
            }
            r8 = r0;
            ᛳᛶᲈᲇ r6 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛶᛴᛴᲇ r7 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
            ᛶᲇᛷᲁ r10 = new ᛶᲇᛷᲁ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, r8, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, this.ᛵᲇᛴᲇ, this.ᛸᛴᲈᛳ, this.ᲈᛴᛱᲇ, this.ᛶᛱᛳᛸ, this.ᲇᲈᛷᲈ, this.ᛳᲈᲁᛲ, this.ᛲᲀᛳᛶ, null);
            this.ᲀᛵᛵᲁ = true;
            obj3 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r7, r10, this);
            r1 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj3 == r1) {
                return r1;
            }
        } else {
            if (!z) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛸᛸᲈᛶ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r21) {
        return new ᛸᛸᲈᛶ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, this.ᛵᲇᛴᲇ, this.ᛸᛴᲈᛳ, this.ᲈᛴᛱᲇ, this.ᛶᛱᛳᛸ, this.ᲇᲈᛷᲈ, this.ᛳᲈᲁᛲ, this.ᛲᲀᛳᛶ, r21);
    }
}
