package yyds;

import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.awemes.MainActivity;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛸᛲᲁᲀ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛸᛲᲁᲀ(ᛴᛴᛱᛴ r1, Bundle bundle) {
        this.ᛴᛱᛲᛵ = (byte) 11;
        this.ᛲᛲᛸᲈ = bundle;
    }

    /* JADX WARN: Code duplicated, block: B:158:0x031b  */
    /* JADX WARN: Code duplicated, block: B:159:0x031c A[DONT_INVERT, PHI: r3
  0x031c: PHI (r3v3 int) = (r3v0 int), (r3v4 int), (r3v0 int), (r3v8 int) binds: [B:137:0x02c9, B:158:0x031b, B:141:0x02d0, B:157:0x030e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:160:0x031e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0325  */
    /* JADX WARN: Code duplicated, block: B:165:0x032b  */
    /* JADX WARN: Code duplicated, block: B:167:0x0331  */
    /* JADX WARN: Code duplicated, block: B:168:0x0334 A[PHI: r11
  0x0334: PHI (r11v54 java.lang.Object) = (r11v52 java.lang.Object), (r11v53 java.lang.Object), (r11v55 java.lang.Object) binds: [B:164:0x0329, B:167:0x0331, B:161:0x0322] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x015f  */
    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        Object next;
        Object obj2;
        Object obj3;
        Object objValueOf;
        Method method;
        Object obj4;
        View view;
        byte b = 4;
        int iIntValue = 0;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return obj == ((ᛶᛷᛷᛶ) this.ᛲᛲᛸᲈ) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                ᲇᲀᲀᲇ r11 = (ᲇᲀᲀᲇ) this.ᛲᛲᛸᲈ;
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                StringBuilder sb = new StringBuilder(key == r11 ? "(this Map)" : String.valueOf(key));
                sb.append('=');
                Object value = entry.getValue();
                sb.append(value != r11 ? String.valueOf(value) : "(this Map)");
                return sb.toString();
            case 2:
                ᲁᛸᛲᛶ r12 = (ᲁᛸᛲᛶ) this.ᛲᛲᛸᲈ;
                File file = (File) obj;
                ᛲᛱᛴᲀ r0 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                if (r12.ᲇᛱᲈᛵ) {
                    file.delete();
                } else {
                    r12.ᲈᛵᲇᛶ(file);
                }
                return r0;
            case 3:
                ᛸᛳᛱᛸ r13 = (ᛸᛳᛱᛸ) this.ᛲᛲᛸᲈ;
                ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                Object obj5 = ((ᲀᛶᲀᛶ) obj).ᛶᛴᛵᲁ;
                if (obj5 != null) {
                    boolean z = ᲈᛵᛵᲇ.ᛶᛴᛵᲁ;
                    ᲈᛵᛵᲇ.ᲇᛱᲈᛵ = new WeakReference(obj5);
                    r13.getClass();
                    ᛸᛳᛱᛸ.ᛶᛲᲈᲈ(obj5);
                }
                return r1;
            case 4:
                View view2 = (View) this.ᛲᛲᛸᲈ;
                ViewGroup viewGroup = (ViewGroup) obj;
                ᛸᛳᛱᛸ r2 = ᛸᛳᛱᛸ.ᛲᛲᛸᲈ;
                ᲁᛴᛲᲇ r14 = ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(0, viewGroup.getChildCount());
                ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(r14, 10));
                Iterator it = r14.iterator();
                while (true) {
                    ᲈᲈᛵᛱ r5 = (ᲈᲈᛵᛱ) it;
                    if (!r5.ᲁᲈᲁᛶ) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj6 : arrayList) {
                            r2.getClass();
                            if (ᛸᛳᛱᛸ.ᛵᛱᛲᛴ((View) obj6, view2)) {
                                arrayList2.add(obj6);
                            }
                        }
                        if (arrayList2.size() < 3) {
                            return null;
                        }
                        Iterator it2 = arrayList2.iterator();
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (it2.hasNext()) {
                                View view3 = (View) next;
                                int width = view3.getWidth() + view3.getLeft();
                                do {
                                    Object next2 = it2.next();
                                    View view4 = (View) next2;
                                    int width2 = view4.getWidth() + view4.getLeft();
                                    if (width < width2) {
                                        next = next2;
                                        width = width2;
                                    }
                                } while (it2.hasNext());
                            }
                        } else {
                            next = null;
                        }
                        View view5 = (View) next;
                        if (view5 == null) {
                            return null;
                        }
                        r2.getClass();
                        return new ᛳᛵᲁᛱ(view5, (arrayList2.size() * 10) + ᛸᛳᛱᛸ.ᛶᛵ(viewGroup, view2));
                    }
                    arrayList.add(viewGroup.getChildAt(r5.nextInt()));
                }
                break;
            case 5:
                ((ᛳᛵᛱᛷ) this.ᛲᛲᛸᲈ).ᲁᲈᲁᛶ((int) (((ᛸᲇᛵᛶ) obj).ᛶᛴᛵᲁ >> 32));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 6:
                ImageView imageView = (ImageView) this.ᛲᛲᛸᲈ;
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap != null) {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 85, byteArrayOutputStream);
                        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                        ᛷᛸᛵᛴ.ᲇᛸᛶᲈ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[82], strEncodeToString);
                        ᛴᛷᲇᲈ.ᛸᛲᛵᲁ(imageView);
                        ᛵᛲᛴᛵ.ᲈᛵᲇᛶ(ᛵᛲᛴᛵ.ᛶᛴᛵᲁ);
                    } catch (Exception e) {
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("保存背景图失败", e);
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("保存图片失败");
                    }
                    break;
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 7:
                ᛳᲀᲈᲀ r15 = (ᛳᲀᲈᲀ) this.ᛲᛲᛸᲈ;
                ᛴᛲᲁᛳ r3 = ᛴᛲᲁᛳ.ᛶᛴᛵᲁ;
                return Boolean.valueOf(ᛴᛲᲁᛳ.ᲀᛵᛵᲁ((Comment) obj, r15));
            case 8:
                ᲀᛶᲀᛶ r16 = (ᲀᛶᲀᛶ) obj;
                ((ᛳᛵᛵᛵ) this.ᛲᛲᛸᲈ).getClass();
                if (((Field) ᛳᛵᛵᛵ.ᲁᛱᲇᛳ.getValue()) == null && (obj2 = r16.ᛶᛴᛵᲁ) != null) {
                    boolean z2 = ᲈᛵᛵᲇ.ᛶᛴᛵᲁ;
                    ᲈᛵᛵᲇ.ᛵᛱᛲᛴ = new WeakReference(obj2);
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 9:
                ᛶᲇᲈᛴ r17 = (ᛶᲇᲈᛴ) this.ᛲᛲᛸᲈ;
                ᲀᛶᲀᛶ r18 = (ᲀᛶᲀᛶ) obj;
                ᛲᛱᛴᲀ r4 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᛵᛱᲀᲇ r6 = (ᛵᛱᲀᲇ) ((ArrayDeque) ᛶᲇᲈᛴ.ᛶᛱᛳᛸ.get()).peekLast();
                if (r6 != null) {
                    ConcurrentHashMap concurrentHashMap = r6.ᲇᛲᛲᛳ;
                    int i = r6.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ;
                    Object obj7 = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r18.ᲈᛵᲇᛶ);
                    Integer num = obj7 instanceof Integer ? (Integer) obj7 : null;
                    if (num != null) {
                        int iIntValue2 = num.intValue();
                        Object obj8 = r18.ᲇᛲᛲᛳ;
                        if (obj8 != null) {
                            r17.getClass();
                            if (obj8.getClass().getName().equals("androidx.compose.ui.graphics.Color")) {
                                if (iIntValue2 != 4) {
                                    if (iIntValue2 != 5) {
                                        if (iIntValue2 != 13) {
                                            if (iIntValue2 == 14) {
                                                try {
                                                    ᲈᲈᛱᛱ r7 = ᛶᲇᲈᛴ.ᛷᲀᛴᛱ(obj8.getClass());
                                                    objValueOf = (r7 != null && (method = r7.ᲇᛲᛲᛳ) != null) ? Integer.valueOf((int) ((((Long) method.invoke(null, obj8)).longValue() >>> 56) & 255)) : null;
                                                } catch (Throwable th) {
                                                    objValueOf = new ᛴᲇᛴᛶ(th);
                                                }
                                                Integer num2 = (Integer) (objValueOf instanceof ᛴᲇᛴᛶ ? null : objValueOf);
                                                if (num2 != null) {
                                                    iIntValue = (num2.intValue() << 24) | (i & 16777215);
                                                } else {
                                                    iIntValue = i;
                                                }
                                                if (iIntValue2 == 14) {
                                                    obj3 = ᛶᲇᲈᛴ.ᛵᛱᛲᛴ(iIntValue, obj8);
                                                    if (obj3 != null) {
                                                        r18.ᲇᛲᛲᛳ = obj3;
                                                    }
                                                } else {
                                                    obj3 = concurrentHashMap.get(num);
                                                    if (obj3 != null) {
                                                        r18.ᲇᛲᛲᛳ = obj3;
                                                    } else {
                                                        obj3 = ᛶᲇᲈᛴ.ᛵᛱᛲᛴ(iIntValue, obj8);
                                                        if (obj3 != null) {
                                                            concurrentHashMap.put(num, obj3);
                                                            r18.ᲇᛲᛲᛳ = obj3;
                                                        }
                                                    }
                                                }
                                            }
                                            break;
                                        } else if (iIntValue2 == 14) {
                                            obj3 = ᛶᲇᲈᛴ.ᛵᛱᛲᛴ(iIntValue, obj8);
                                            if (obj3 != null) {
                                                r18.ᲇᛲᛲᛳ = obj3;
                                            }
                                        } else {
                                            obj3 = concurrentHashMap.get(num);
                                            if (obj3 != null) {
                                                r18.ᲇᛲᛲᛳ = obj3;
                                            } else {
                                                obj3 = ᛶᲇᲈᛴ.ᛵᛱᛲᛴ(iIntValue, obj8);
                                                if (obj3 != null) {
                                                    concurrentHashMap.put(num, obj3);
                                                    r18.ᲇᛲᛲᛳ = obj3;
                                                }
                                            }
                                        }
                                    } else {
                                        iIntValue = i;
                                        if (iIntValue2 == 14) {
                                            obj3 = ᛶᲇᲈᛴ.ᛵᛱᛲᛴ(iIntValue, obj8);
                                            if (obj3 != null) {
                                                r18.ᲇᛲᛲᛳ = obj3;
                                            }
                                        } else {
                                            obj3 = concurrentHashMap.get(num);
                                            if (obj3 != null) {
                                                r18.ᲇᛲᛲᛳ = obj3;
                                            } else {
                                                obj3 = ᛶᲇᲈᛴ.ᛵᛱᛲᛴ(iIntValue, obj8);
                                                if (obj3 != null) {
                                                    concurrentHashMap.put(num, obj3);
                                                    r18.ᲇᛲᛲᛳ = obj3;
                                                }
                                            }
                                        }
                                    }
                                } else if (iIntValue2 == 14) {
                                    obj3 = ᛶᲇᲈᛴ.ᛵᛱᛲᛴ(iIntValue, obj8);
                                    if (obj3 != null) {
                                        r18.ᲇᛲᛲᛳ = obj3;
                                    }
                                } else {
                                    obj3 = concurrentHashMap.get(num);
                                    if (obj3 != null) {
                                        r18.ᲇᛲᛲᛳ = obj3;
                                    } else {
                                        obj3 = ᛶᲇᲈᛴ.ᛵᛱᛲᛴ(iIntValue, obj8);
                                        if (obj3 != null) {
                                            concurrentHashMap.put(num, obj3);
                                            r18.ᲇᛲᛲᛳ = obj3;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return r4;
            case 10:
                return ((ViewGroup) this.ᛲᛲᛸᲈ).getChildAt(((Integer) obj).intValue());
            case 11:
                try {
                    obj4 = ((Bundle) this.ᛲᛲᛸᲈ).get((String) obj);
                    break;
                } catch (Throwable th2) {
                    obj4 = new ᛴᲇᛴᛶ(th2);
                }
                if (obj4 instanceof ᛴᲇᛴᛶ) {
                    return null;
                }
                return obj4;
            case 12:
                ((ᛱᛳᛵᛴ) this.ᛲᛲᛸᲈ).ᲁᲈᲁᛶ((int) (((ᲇᲁᛴᛷ) obj).ᲀᲈᛳᲁ() & 4294967295L));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 13:
                ᛴᛶᛲᲀ.ᲁᛵᛵᛶ((EnumMap) this.ᛲᛲᛸᲈ, (ᲇᲈᲁᲈ) obj);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 14:
                ᛵᛳᛲᛱ r19 = (ᛵᛳᛲᛱ) obj;
                return ((ᛷᲇᲀᲈ) this.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ(new ᛵᛳᛲᛱ(null, r19.ᲈᛵᲇᛶ, r19.ᲇᛲᛲᛳ, r19.ᛸᛲᛵᲁ)).ᛴᛱᛲᛵ;
            case 15:
                ((ᛶᛳᲀᲁ) this.ᛲᛲᛸᲈ).ᲈᛶᛱᛳ = ((ᛶᛳᲀᲁ) ((ᛵᛵᛵ) obj)).ᛵᲇᛴᲇ;
                return Boolean.FALSE;
            case 16:
                return Boolean.valueOf(ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᲈᛶᛶᛱ) obj).ᛴᛱᛲᛵ(), ((ᲈᛶᛶᛱ) this.ᛲᛲᛸᲈ).ᛴᛱᛲᛵ()));
            case 17:
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.ᛲᛲᛸᲈ;
                List list = MainActivity.ᛴᛸᲁᛷ;
                return Boolean.valueOf(linkedHashMap.containsKey(((ApplicationInfo) obj).packageName));
            case 18:
                return ((ᛲᛴᛸᛴ) this.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ(((Integer) obj).intValue());
            case 19:
                ((ᲈᛶᛶᛳ) this.ᛲᛲᛸᲈ).ᲇᛸᛵᛶ(null);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 20:
                ((ᛶᲈᛸᛲ) this.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ.setValue((ᛴᛸᲈᛳ) obj);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 21:
                ᛲᛱᛴᲀ r8 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                WeakHashMap weakHashMap = (WeakHashMap) this.ᛲᛲᛸᲈ;
                ᲀᛶᲀᛶ r110 = (ᲀᛶᲀᛶ) obj;
                if (ᛷᛸᛵᛴ.ᛳᛴᛴᛴ(ᛷᛸᛵᛴ.ᛶᛴᛵᲁ).contains("intermediate.hot")) {
                    Object obj9 = r110.ᲇᛲᛲᛳ;
                    View view6 = obj9 instanceof View ? (View) obj9 : null;
                    if (view6 != null) {
                        synchronized (weakHashMap) {
                            WeakReference weakReference = (WeakReference) weakHashMap.get(view6);
                            if (weakReference == null || (view = (View) weakReference.get()) == null) {
                                view = new View(view6.getContext());
                                view.setLayoutParams(new ViewGroup.LayoutParams(0, 0));
                                view.setVisibility(8);
                                weakHashMap.put(view6, new WeakReference(view));
                            }
                            break;
                        }
                        r110.ᲇᛲᛲᛳ = view;
                    }
                }
                return r8;
            case 22:
                ᛶᲀᛸᲁ r111 = (ᛶᲀᛸᲁ) this.ᛲᛲᛸᲈ;
                ᲀᛲᲁᛸ r112 = (ᲀᛲᲁᛸ) obj;
                ᛲᛱᛴᲀ r9 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                Object obj10 = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r112.ᲈᛵᲇᛶ);
                MotionEvent motionEvent = obj10 instanceof MotionEvent ? (MotionEvent) obj10 : null;
                if (motionEvent != null && r112.ᛶᛴᛵᲁ == ᛶᲀᛸᲁ.ᛵᛷᛶ.get() && motionEvent.getActionMasked() == 0 && ᛶᲀᛸᲁ.ᲁᛵᲀᛵ) {
                    ᛱᛱᛵᛵ r113 = (ᛱᛱᛵᛵ) ᛶᲀᛸᲁ.ᲇᲈᛱᛵ.get();
                    if (r113 == null) {
                        ᛶᲀᛸᲁ.ᛸᛲᛱᲀ(r111, null, 2);
                    } else {
                        if (!r113.isShown() || !r113.isAttachedToWindow()) {
                            r113 = null;
                        }
                        if (r113 != null) {
                            int[] iArr = new int[2];
                            r113.getLocationOnScreen(iArr);
                            float rawX = motionEvent.getRawX();
                            float rawY = motionEvent.getRawY();
                            int i2 = iArr[0];
                            if (rawX < i2 || rawX >= r113.getWidth() + i2) {
                                ᛶᲀᛸᲁ.ᛸᛲᛱᲀ(r111, null, 2);
                            } else {
                                int i3 = iArr[1];
                                if (rawY < i3 || rawY >= r113.getHeight() + i3) {
                                    ᛶᲀᛸᲁ.ᛸᛲᛱᲀ(r111, null, 2);
                                }
                            }
                        } else {
                            ᛶᲀᛸᲁ.ᛸᛲᛱᲀ(r111, null, 2);
                        }
                    }
                }
                return r9;
            case 23:
                ((ᲇᛸᲇᛶ) this.ᛲᛲᛸᲈ).ᛶᛱᛳᛸ(obj);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 24:
                ᛴᛸᛸᛱ r114 = (ᛴᛸᛸᛱ) this.ᛲᛲᛸᲈ;
                Throwable th3 = (Throwable) obj;
                CancellationException cancellationException = new CancellationException("Recomposer effect job completed");
                cancellationException.initCause(th3);
                synchronized (r114.ᲇᛲᛲᛳ) {
                    ᛵᛳᛵᛶ r10 = r114.ᛸᛲᛵᲁ;
                    if (r10 != null) {
                        ᛶᛵᲇᛴ r20 = r114.ᛵᲇᛴᲇ;
                        ᛵᛱᲀᛱ r21 = ᛵᛱᲀᛱ.ᛲᛲᛸᲈ;
                        r20.getClass();
                        r20.ᛷᲈᛸᲀ(null, r21);
                        r10.ᲇᛲᛲᛳ(cancellationException);
                        r114.ᛸᛳᛶᲁ = null;
                        r10.ᲇᲈᛱᛵ(new ᛲᛳᛱ(r114, th3, b));
                    } else {
                        r114.ᲇᛸᛵᛶ = cancellationException;
                        ᛶᛵᲇᛴ r115 = r114.ᛵᲇᛴᲇ;
                        ᛵᛱᲀᛱ r116 = ᛵᛱᲀᛱ.ᛴᛱᛲᛵ;
                        r115.getClass();
                        r115.ᛷᲈᛸᲀ(null, r116);
                    }
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 25:
                ((ᲈᲇᛱᲁ) this.ᛲᛲᛸᲈ).ᲁᲈᛳᛸ = (ᛶᲁᲁᲁ) obj;
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 26:
                ((ᛷᲀᛴᛱ) this.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ();
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 27:
                ᛱᲁᛶᲀ r117 = (ᛱᲁᛶᲀ) this.ᛲᛲᛸᲈ;
                ᛴᛱᛳᛱ r22 = r117.ᛷᲈᛸᲀ;
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r22, r22)) {
                    ᛲᲇᛵᲇ.ᲈᛵᲇᛶ("Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions");
                }
                ᛷᛲᛱᲇ r23 = r117.ᲀᛵᛵᲁ;
                Object obj11 = r117.ᲁᲈᲁᛶ;
                if (r23 != null) {
                    if (obj11 != null) {
                        ᛲᲇᛵᲇ.ᲈᛵᲇᛶ("workingSoleWatchedObject must be null when workingWatchSet is non-null");
                    }
                    r23.ᛶᛴᛵᲁ(obj);
                } else if (obj11 == null) {
                    r117.ᲁᲈᲁᛶ = obj;
                } else {
                    int i4 = ᛲᛲᲈᛸ.ᛶᛴᛵᲁ;
                    ᛷᛲᛱᲇ r24 = new ᛷᛲᛱᲇ();
                    r24.ᛶᛴᛵᲁ(obj11);
                    r24.ᛶᛴᛵᲁ(obj);
                    r117.ᲀᛵᛵᲁ = r24;
                    r117.ᲁᲈᲁᛶ = null;
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 28:
                ᲁᛶᲁᲇ r118 = (ᲁᛶᲁᲇ) this.ᛲᛲᛸᲈ;
                synchronized (r118.ᛲᛲᛸᲈ) {
                    ᲁᛳᛳᛵ r119 = r118.ᛸᛳᛱᛷ;
                    Object obj12 = r119.ᲈᛵᲇᛶ;
                    int i5 = r119.ᛸᛲᛵᲁ;
                    ᲇᛷᛵᛴ r25 = r119.ᲇᛲᛲᛳ;
                    if (r25 == null) {
                        r25 = new ᲇᛷᛵᛴ();
                        r119.ᲇᛲᛲᛳ = r25;
                        r119.ᛴᛱᛲᛵ.ᲁᲈᛳᛸ(obj12, r25);
                    }
                    r119.ᲈᛵᲇᛶ(obj, i5, obj12, r25);
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            default:
                ᲇᛵᛵᛷ r120 = (ᲇᛵᛵᛷ) obj;
                ((ᲁᲈᛳᛸ) this.ᛲᛲᛸᲈ).ᛴᛱᛲᛵ(r120.ᛸᛲᛵᲁ.getValue(), ᛱᲈᛳᛲ.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(r120.ᲇᛸᛵᛶ));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
    }

    public /* synthetic */ ᛸᛲᲁᲀ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    public /* synthetic */ ᛸᛲᲁᲀ(ᲈᛶᛶᛳ r1, ᛷᲀᛸᛳ r2) {
        this.ᛴᛱᛲᛵ = (byte) 19;
        this.ᛲᛲᛸᲈ = r1;
    }
}
