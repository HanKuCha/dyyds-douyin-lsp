package yyds;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import java.lang.reflect.Array;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲇᲁᛷᲇ {
    public static final ThreadLocal ᛶᛴᛵᲁ = new ThreadLocal();

    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v5, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r36v0, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v7 */
    public static ColorStateList ᛶᛴᛵᲁ(Resources resources, XmlResourceParser xmlResourceParser, Resources.Theme theme) {
        int next;
        int depth;
        int color;
        float f;
        int i;
        int i2;
        int i3;
        TypedValue typedValue;
        resources = resources;
        theme = theme;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        do {
            next = xmlResourceParser.next();
            ?? r4 = 1;
            int i4 = 2;
            if (next == 2) {
                String name = xmlResourceParser.getName();
                if (!name.equals("selector")) {
                    throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid color state list tag " + name);
                }
                int depth2 = xmlResourceParser.getDepth() + 1;
                Object[] objArr = new int[20][];
                int[] iArr = new int[20];
                int i5 = 0;
                int i6 = 0;
                while (true) {
                    int next2 = xmlResourceParser.next();
                    if (next2 == r4 || ((depth = xmlResourceParser.getDepth()) < depth2 && next2 == 3)) {
                        break;
                    }
                    if (next2 == i4 && depth <= depth2 && xmlResourceParser.getName().equals("item")) {
                        int[] iArr2 = ᛲᛵᛸᛵ.ᛶᛴᛵᲁ;
                        ?? ObtainAttributes = theme == null ? resources.obtainAttributes(attributeSetAsAttributeSet, iArr2) : theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr2, i5, i5);
                        int resourceId = ObtainAttributes.getResourceId(i5, -1);
                        if (resourceId != -1) {
                            ThreadLocal threadLocal = ᛶᛴᛵᲁ;
                            TypedValue typedValue2 = (TypedValue) threadLocal.get();
                            if (typedValue2 == null) {
                                typedValue = new TypedValue();
                                threadLocal.set(typedValue);
                            } else {
                                typedValue = typedValue2;
                            }
                            resources.getValue(resourceId, typedValue, r4);
                            int i7 = typedValue.type;
                            if (i7 < 28 || i7 > 31) {
                                try {
                                    color = ᛶᛴᛵᲁ(resources, resources.getXml(resourceId), theme).getDefaultColor();
                                } catch (Exception unused) {
                                    color = ObtainAttributes.getColor(i5, -65281);
                                }
                            } else {
                                color = ObtainAttributes.getColor(i5, -65281);
                            }
                        } else {
                            color = ObtainAttributes.getColor(i5, -65281);
                        }
                        if (ObtainAttributes.hasValue(r4)) {
                            f = ObtainAttributes.getFloat(r4, 1.0f);
                        } else {
                            f = ObtainAttributes.hasValue(3) ? ObtainAttributes.getFloat(3, 1.0f) : 1.0f;
                        }
                        ?? r16 = r4;
                        float f2 = (Build.VERSION.SDK_INT < 31 || !ObtainAttributes.hasValue(2)) ? ObtainAttributes.getFloat(4, -1.0f) : ObtainAttributes.getFloat(2, -1.0f);
                        ObtainAttributes.recycle();
                        int attributeCount = attributeSetAsAttributeSet.getAttributeCount();
                        int[] iArr3 = new int[attributeCount];
                        int i8 = i5;
                        int i9 = i8;
                        while (i8 < attributeCount) {
                            int attributeNameResource = attributeSetAsAttributeSet.getAttributeNameResource(i8);
                            if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != 1711538221 && attributeNameResource != 1711538583) {
                                int i10 = i9 + 1;
                                if (!attributeSetAsAttributeSet.getAttributeBooleanValue(i8, false)) {
                                    attributeNameResource = -attributeNameResource;
                                }
                                iArr3[i9] = attributeNameResource;
                                i9 = i10;
                            }
                            i8++;
                        }
                        int[] iArrTrimStateSet = StateSet.trimStateSet(iArr3, i9);
                        float f3 = 100.0f;
                        boolean z = (f2 < 0.0f || f2 > 100.0f) ? false : r16 == true ? 1 : 0;
                        if (f != 1.0f || z) {
                            int iAlpha = (int) ((Color.alpha(color) * f) + 0.5f);
                            if (iAlpha < 0) {
                                i = 0;
                            } else {
                                i = 255;
                                if (iAlpha <= 255) {
                                    i = iAlpha;
                                }
                            }
                            if (z) {
                                ᛵᛵᲈᛸ r5 = ᛵᛵᲈᛸ.ᛶᛴᛵᲁ(color);
                                float f4 = r5.ᛶᛴᛵᲁ;
                                float f5 = r5.ᲈᛵᲇᛶ;
                                ᛱᛷᲇ r11 = ᛱᛷᲇ.ᛷᲈᛸᲀ;
                                if (f5 >= 1.0d && Math.round(f2) > 0.0d && Math.round(f2) < 100.0d) {
                                    float fMin = f4 < 0.0f ? 0.0f : Math.min(360.0f, f4);
                                    float f6 = f5;
                                    float f7 = 0.0f;
                                    boolean z2 = r16 == true ? 1 : 0;
                                    ᛵᛵᲈᛸ r8 = null;
                                    while (true) {
                                        if (Math.abs(f7 - f5) < 0.4f) {
                                            iArrTrimStateSet = iArrTrimStateSet;
                                            attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                                            depth2 = depth2;
                                            i2 = 2;
                                            if (r8 != null) {
                                                i3 = r8.ᲇᛲᛲᛳ(r11);
                                                break;
                                            }
                                            i3 = ᛸᛴᛷᛷ.ᛶᛲᲁᲀ(f2);
                                            break;
                                        }
                                        float f8 = 1000.0f;
                                        float f9 = f3;
                                        float f10 = 0.0f;
                                        float f11 = 1000.0f;
                                        ᛵᛵᲈᛸ r27 = null;
                                        while (true) {
                                            if (Math.abs(f10 - f9) <= 0.01f) {
                                                iArrTrimStateSet = iArrTrimStateSet;
                                                attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                                                depth2 = depth2;
                                                f3 = f3;
                                                i2 = 2;
                                                break;
                                            }
                                            f3 = f3;
                                            float f12 = ((f9 - f10) / 2.0f) + f10;
                                            iArrTrimStateSet = iArrTrimStateSet;
                                            int i11 = ᛵᛵᲈᛸ.ᲈᛵᲇᛶ(f12, f6, fMin).ᲇᛲᛲᛳ(ᛱᛷᲇ.ᛷᲈᛸᲀ);
                                            float f13 = ᛸᛴᛷᛷ.ᲁᛱᲇᛳ(Color.red(i11));
                                            float f14 = ᛸᛴᛷᛷ.ᲁᛱᲇᛳ(Color.green(i11));
                                            float f15 = ᛸᛴᛷᛷ.ᲁᛱᲇᛳ(Color.blue(i11));
                                            float[] fArr = ᛸᛴᛷᛷ.ᛸᛲᛵᲁ[r16 == true ? 1 : 0];
                                            i2 = 2;
                                            float f16 = ((f15 * fArr[2]) + ((f14 * fArr[r16 == true ? 1 : 0]) + (f13 * fArr[0]))) / f3;
                                            float fCbrt = f16 <= 0.008856452f ? f16 * 903.2963f : (((float) Math.cbrt(f16)) * 116.0f) - 16.0f;
                                            float fAbs = Math.abs(f2 - fCbrt);
                                            if (fAbs < 0.2f) {
                                                ᛵᛵᲈᛸ r1 = ᛵᛵᲈᛸ.ᛶᛴᛵᲁ(i11);
                                                attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                                                ᛵᛵᲈᛸ r0 = ᛵᛵᲈᛸ.ᲈᛵᲇᛶ(r1.ᲇᛲᛲᛳ, r1.ᲈᛵᲇᛶ, fMin);
                                                float f17 = r1.ᛸᛲᛵᲁ - r0.ᛸᛲᛵᲁ;
                                                float f18 = r1.ᲇᛸᛵᛶ - r0.ᲇᛸᛵᛶ;
                                                float f19 = r1.ᛴᛱᛲᛵ - r0.ᛴᛱᛲᛵ;
                                                depth2 = depth2;
                                                float fPow = (float) (Math.pow(Math.sqrt((f19 * f19) + (f18 * f18) + (f17 * f17)), 0.63d) * 1.41d);
                                                if (fPow <= 1.0f) {
                                                    f11 = fPow;
                                                    f8 = fAbs;
                                                    r27 = r1;
                                                }
                                            } else {
                                                attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                                                depth2 = depth2;
                                            }
                                            if (f8 == 0.0f && f11 == 0.0f) {
                                                break;
                                            }
                                            if (fCbrt < f2) {
                                                f10 = f12;
                                            } else {
                                                f9 = f12;
                                            }
                                            f3 = f3;
                                            iArrTrimStateSet = iArrTrimStateSet;
                                            attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                                            depth2 = depth2;
                                        }
                                        ᛵᛵᲈᛸ r2 = r27;
                                        if (!z2) {
                                            if (r2 == null) {
                                                f5 = f6;
                                            } else {
                                                r8 = r2;
                                                f7 = f6;
                                            }
                                            f6 = ((f5 - f7) / 2.0f) + f7;
                                        } else {
                                            if (r2 != null) {
                                                i3 = r2.ᲇᛲᛲᛳ(r11);
                                                break;
                                            }
                                            f6 = ((f5 - f7) / 2.0f) + f7;
                                            z2 = false;
                                        }
                                    }
                                } else {
                                    iArrTrimStateSet = iArrTrimStateSet;
                                    attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                                    depth2 = depth2;
                                    i2 = 2;
                                    i3 = ᛸᛴᛷᛷ.ᛶᛲᲁᲀ(f2);
                                }
                                color = i3;
                            } else {
                                iArrTrimStateSet = iArrTrimStateSet;
                                attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                                depth2 = depth2;
                                i2 = 2;
                            }
                            color = (color & 16777215) | (i << 24);
                        } else {
                            iArrTrimStateSet = iArrTrimStateSet;
                            attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                            depth2 = depth2;
                            i2 = 2;
                        }
                        int i12 = i6 + 1;
                        if (i12 > iArr.length) {
                            int[] iArr4 = new int[i6 <= 4 ? 8 : i6 << 1];
                            System.arraycopy(iArr, 0, iArr4, 0, i6);
                            iArr = iArr4;
                        }
                        iArr[i6] = color;
                        if (i12 > objArr.length) {
                            Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i6 > 4 ? i6 << 1 : 8);
                            System.arraycopy(objArr, 0, objArr2, 0, i6);
                            objArr = objArr2;
                        }
                        objArr[i6] = iArrTrimStateSet;
                        objArr = (int[][]) objArr;
                        i6 = i12;
                        r4 = r16 == true ? 1 : 0;
                        i4 = i2;
                        attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                        depth2 = depth2;
                        i5 = 0;
                    } else {
                        r4 = r4 == true ? 1 : 0;
                        i4 = i4;
                        attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                        depth2 = depth2;
                        i5 = 0;
                    }
                }
                int[] iArr5 = new int[i6];
                int[][] iArr6 = new int[i6][];
                System.arraycopy(iArr, 0, iArr5, 0, i6);
                System.arraycopy(objArr, 0, iArr6, 0, i6);
                return new ColorStateList(iArr6, iArr5);
            }
        } while (next != 1);
        throw new XmlPullParserException("No start tag found");
    }
}
