package yyds;

import android.R;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛵᲁ extends ᛷᛲᛴᛵ {
    public final /* synthetic */ ᛵᲇᛷᲁ ᛸᛳᛱᛷ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲁᛵᲁ(ᛵᲇᛷᲁ r1) {
        super((byte) 1);
        this.ᛸᛳᛱᛷ = r1;
    }

    @Override // yyds.ᛷᛲᛴᛵ
    public final void ᛲᛴᲁᛷ(int i, ᛴᛲᲈᲇ r2, String str, Bundle bundle) {
        this.ᛸᛳᛱᛷ.ᲀᛵᛵᲁ(i, r2, str, bundle);
    }

    @Override // yyds.ᛷᛲᛴᛵ
    public final ᛴᛲᲈᲇ ᛸᛴᲈᛳ(int i) {
        ᛵᲇᛷᲁ r2 = this.ᛸᛳᛱᛷ;
        if (i != 1) {
            if (i == 2) {
                return ᲁᛵᲀᛵ(r2.ᲇᲈᛱᛵ);
            }
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "Unknown focus type: "));
            return null;
        }
        int i2 = r2.ᛵᛷᛶ;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return ᲁᛵᲀᛵ(i2);
    }

    /* JADX WARN: Code duplicated, block: B:147:0x0239  */
    /* JADX WARN: Code duplicated, block: B:406:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:427:0x066f  */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x0192, code lost:
    
        r1 = null;
     */
    @Override // yyds.ᛷᛲᛴᛵ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean ᲁᛵᛵᛶ(int i, int i2, Bundle bundle) {
        ᛵᛲᛸ r9;
        int i3;
        ᛱᛸᛷᲁ r13;
        int i4;
        int i5;
        ᲇᲁᛴᲇ r10;
        ᛷᛲᲁᛶ r0;
        int i6;
        ᛷᛲᲁᛶ r1;
        ᛷᛲᲁᛶ r2;
        ᛷᛲᲁᛶ r3;
        ᲀᛸᲁᛱ r4;
        ᛷᛲᲁᛶ r5;
        ᛷᛲᲁᛶ r6;
        ᛷᛲᲁᛶ r7;
        ᛷᛲᲁᛶ r8;
        ᛷᛲᲁᛶ r11;
        ᲀᛸᲁᛱ r12;
        ᛵᲈᛲᛴ r14;
        long j;
        char c;
        long jFloatToRawIntBits;
        ᲀᛸᲁᛱ r15;
        ᛷᛲᲁᛶ r16;
        ᛷᛲᲁᛶ r17;
        ᛷᛲᲁᛶ r18;
        ᛷᛲᲁᛶ r19;
        ᛷᛲᲁᛶ r20;
        ᛵᲇᛷᲁ r21 = this.ᛸᛳᛱᛷ;
        AccessibilityManager accessibilityManager = r21.ᲁᲈᛳᛸ;
        ᲈᛲᛵᛷ r22 = r21.ᛸᛳᛱᛷ;
        ᛶᲈᛲᲇ r23 = (ᛶᲈᛲᲇ) r21.ᛸᛳᛶᲁ().ᲈᛵᲇᛶ(i);
        if (r23 == null || (r9 = r23.ᛶᛴᛵᲁ) == null) {
            return false;
        }
        ᲀᛷᲈᲁ r24 = r9.ᲇᛲᛲᛳ;
        int i7 = r9.ᛴᛱᛲᛵ;
        ᛵᲁᛲᲇ r110 = r9.ᛸᛲᛵᲁ;
        ᛴᲀᛶᛷ r111 = r110.ᛴᛱᛲᛵ;
        Object obj = r111.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᲁᛱᲇᛳ);
        if (obj == null) {
            obj = null;
        }
        Boolean bool = Boolean.TRUE;
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, bool)) {
            if (!(Build.VERSION.SDK_INT >= 34 ? ᲈᛷᛵᛱ.ᲁᲈᲁᛶ(accessibilityManager) : true)) {
                return false;
            }
        }
        if (i2 == 64) {
            if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i3 = r21.ᲇᲈᛱᛵ) == i) {
                return false;
            }
            if (i3 != Integer.MIN_VALUE) {
                ᛵᲇᛷᲁ.ᛲᲀᛳᛶ(r21, i3, 65536, null, 12);
            }
            r21.ᲇᲈᛱᛵ = i;
            r22.invalidate();
            ᛵᲇᛷᲁ.ᛲᲀᛳᛶ(r21, i, 32768, null, 12);
            return true;
        }
        if (i2 == 128) {
            if (r21.ᲇᲈᛱᛵ != i) {
                return false;
            }
            r21.ᲇᲈᛱᛵ = Integer.MIN_VALUE;
            r22.invalidate();
            ᛵᲇᛷᲁ.ᛲᲀᛳᛶ(r21, i, 65536, null, 12);
            return true;
        }
        int i8 = -1;
        if (i2 == 256 || i2 == 512) {
            if (bundle == null) {
                return false;
            }
            int i9 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
            boolean z = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
            boolean z2 = i2 == 256;
            Integer num = r21.ᲈᛴᛱᲇ;
            if (num == null || i7 != num.intValue()) {
                r21.ᛸᛴᲈᛳ = -1;
                r21.ᲈᛴᛱᲇ = Integer.valueOf(i7);
            }
            String str = ᛵᲇᛷᲁ.ᲁᛵᲀᛵ(r9);
            if (str == null || str.length() == 0) {
                return false;
            }
            String str2 = ᛵᲇᛷᲁ.ᲁᛵᲀᛵ(r9);
            if (str2 == null || str2.length() == 0) {
                r13 = null;
            } else if (i9 == 1) {
                Locale locale = r22.getContext().getResources().getConfiguration().locale;
                ᛲᲈᛳᲀ r112 = ᛲᲈᛳᲀ.ᲀᛵᛵᲁ;
                if (r112 == null) {
                    r112 = new ᛲᲈᛳᲀ((byte) 0);
                    r112.ᛸᛳᛱᛷ = BreakIterator.getCharacterInstance(locale);
                    ᛲᲈᛳᲀ.ᲀᛵᛵᲁ = r112;
                }
                ᛲᲈᛳᲀ r113 = r112;
                r113.ᛶᛲᲁᲀ(str2);
                r13 = r113;
            } else if (i9 == 2) {
                Locale locale2 = r22.getContext().getResources().getConfiguration().locale;
                ᛲᲈᛳᲀ r114 = ᛲᲈᛳᲀ.ᛷᲈᛸᲀ;
                if (r114 == null) {
                    r114 = new ᛲᲈᛳᲀ((byte) 1);
                    r114.ᛸᛳᛱᛷ = BreakIterator.getWordInstance(locale2);
                    ᛲᲈᛳᲀ.ᛷᲈᛸᲀ = r114;
                }
                ᛲᲈᛳᲀ r115 = r114;
                r115.ᛶᛲᲁᲀ(str2);
                r13 = r115;
            } else if (i9 == 4) {
                if (r111.ᲇᛲᛲᛳ(ᲈᛸᲇᲈ.ᛶᛴᛵᲁ) || (r10 = ᛳᛴᛱᛸ.ᛶᛲᲁᲀ(r110)) == null) {
                    r13 = null;
                } else if (i9 == 4) {
                    ᛲᲈᛳᲀ r25 = ᛲᲈᛳᲀ.ᲁᲈᛳᛸ;
                    if (r25 == null) {
                        r25 = new ᛲᲈᛳᲀ((byte) 2);
                        ᛲᲈᛳᲀ.ᲁᲈᛳᛸ = r25;
                    }
                    ᛲᲈᛳᲀ r116 = r25;
                    r116.ᛴᛱᛲᛵ = str2;
                    r116.ᛸᛳᛱᛷ = r10;
                    r13 = r116;
                } else {
                    ᛵᛳᛲᛴ r26 = ᛵᛳᛲᛴ.ᲀᛵᛵᲁ;
                    if (r26 == null) {
                        r26 = new ᛵᛳᛲᛴ();
                        ᛵᛳᛲᛴ.ᲀᛵᛵᲁ = r26;
                    }
                    ᛵᛳᛲᛴ r117 = r26;
                    r117.ᛴᛱᛲᛵ = str2;
                    r117.ᲁᲈᲁᛶ = r10;
                    r117.ᛸᛳᛱᛷ = r9;
                    r13 = r117;
                }
            } else if (i9 == 8) {
                ᛴᲀᛵᲈ r27 = ᛴᲀᛵᲈ.ᲁᲈᲁᛶ;
                if (r27 == null) {
                    r27 = new ᛴᲀᛵᲈ();
                    ᛴᲀᛵᲈ.ᲁᲈᲁᛶ = r27;
                }
                ᛴᲀᛵᲈ r118 = r27;
                r118.ᛴᛱᛲᛵ = str2;
                r13 = r118;
            } else if (i9 != 16) {
                r13 = null;
            } else if (r111.ᲇᛲᛲᛳ(ᲈᛸᲇᲈ.ᛶᛴᛵᲁ)) {
                r13 = null;
            } else {
                r13 = null;
            }
            if (r13 == null) {
                return false;
            }
            int length = r21.ᲇᲈᛱᛵ(r9);
            if (length == -1) {
                length = z2 ? 0 : str.length();
            }
            int[] iArr = z2 ? r13.ᲇᛸᛵᛶ(length) : r13.ᲀᛵᛵᲁ(length);
            if (iArr == null) {
                return false;
            }
            int i10 = iArr[0];
            int i11 = iArr[1];
            if (z && !r111.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᛶᛴᛵᲁ) && r111.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᲇᛵᲀᛷ)) {
                i4 = r21.ᛵᛷᛶ(r9);
                if (i4 == -1) {
                    i4 = z2 ? i10 : i11;
                }
                i5 = z2 ? i11 : i10;
            } else {
                i4 = z2 ? i11 : i10;
                i5 = i4;
            }
            r21.ᛲᲀᛳᛶ = new ᲁᛵᛷᛱ(r9, z2 ? 256 : 512, i9, i10, i11, SystemClock.uptimeMillis());
            r21.ᲀᲈᛳᲁ(r9, i4, i5, true);
            return true;
        }
        if (i2 == 16384) {
            Object obj2 = r111.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᛲᛴᲁᛷ);
            ᛵᲈᛲᛴ r119 = (ᛵᲈᛲᛴ) (obj2 == null ? null : obj2);
            if (r119 == null || (r0 = (ᛷᛲᲁᛶ) r119.ᲈᛵᲇᛶ) == null) {
                return false;
            }
            return ((Boolean) r0.ᲈᛵᲇᛶ()).booleanValue();
        }
        if (i2 == 131072) {
            if (bundle != null) {
                i6 = bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT", -1);
                i8 = bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT", -1);
            } else {
                i6 = -1;
            }
            boolean z3 = r21.ᲀᲈᛳᲁ(r9, i6, i8, false);
            if (z3) {
                ᛵᲇᛷᲁ.ᛲᲀᛳᛶ(r21, r21.ᲈᛴᛱᲇ(i7), 0, null, 12);
            }
            return z3;
        }
        if (!ᛳᛲᛵᲁ.ᲇᛸᛵᛶ(r9)) {
            return false;
        }
        if (i2 == 1) {
            if (r22.isInTouchMode()) {
                r22.requestFocusFromTouch();
            }
            Object obj3 = r111.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᛵᲇᛴᲇ);
            ᛵᲈᛲᛴ r120 = (ᛵᲈᛲᛴ) (obj3 == null ? null : obj3);
            if (r120 == null || (r1 = (ᛷᛲᲁᛶ) r120.ᲈᛵᲇᛶ) == null) {
                return false;
            }
            return ((Boolean) r1.ᲈᛵᲇᛶ()).booleanValue();
        }
        if (i2 == 2) {
            Object obj4 = r111.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᲁᲈᛳᛸ);
            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj4 == null ? null : obj4, bool)) {
                return false;
            }
            ((ᲇᛴᲀᲈ) r22.getFocusOwner()).ᲈᛵᲇᛶ(8, false, true);
            return true;
        }
        switch (i2) {
            case 16:
                Object obj5 = r111.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᲈᛵᲇᛶ);
                if (obj5 == null) {
                    obj5 = null;
                }
                ᛵᲈᛲᛴ r28 = (ᛵᲈᛲᛴ) obj5;
                Boolean bool2 = (r28 == null || (r2 = (ᛷᛲᲁᛶ) r28.ᲈᛵᲇᛶ) == null) ? null : (Boolean) r2.ᲈᛵᲇᛶ();
                ᛵᲇᛷᲁ.ᛲᲀᛳᛶ(r21, i, 1, null, 12);
                if (bool2 != null) {
                    return bool2.booleanValue();
                }
                return false;
            case 32:
                Object obj6 = r111.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᲇᛲᛲᛳ);
                ᛵᲈᛲᛴ r121 = (ᛵᲈᛲᛴ) (obj6 == null ? null : obj6);
                if (r121 == null || (r3 = (ᛷᛲᲁᛶ) r121.ᲈᛵᲇᛶ) == null) {
                    return false;
                }
                return ((Boolean) r3.ᲈᛵᲇᛶ()).booleanValue();
            case 4096:
            case 8192:
                break;
            case 32768:
                Object obj7 = r111.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᛵᛷᛶ);
                ᛵᲈᛲᛴ r122 = (ᛵᲈᛲᛴ) (obj7 == null ? null : obj7);
                if (r122 == null || (r5 = (ᛷᛲᲁᛶ) r122.ᲈᛵᲇᛶ) == null) {
                    return false;
                }
                return ((Boolean) r5.ᲈᛵᲇᛶ()).booleanValue();
            case 65536:
                Object obj8 = r111.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᲇᲈᛱᛵ);
                ᛵᲈᛲᛴ r123 = (ᛵᲈᛲᛴ) (obj8 == null ? null : obj8);
                if (r123 == null || (r6 = (ᛷᛲᲁᛶ) r123.ᲈᛵᲇᛶ) == null) {
                    return false;
                }
                return ((Boolean) r6.ᲈᛵᲇᛶ()).booleanValue();
            case 262144:
                Object obj9 = r111.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᛸᛳᛶᲁ);
                ᛵᲈᛲᛴ r124 = (ᛵᲈᛲᛴ) (obj9 == null ? null : obj9);
                if (r124 == null || (r7 = (ᛷᛲᲁᛶ) r124.ᲈᛵᲇᛶ) == null) {
                    return false;
                }
                return ((Boolean) r7.ᲈᛵᲇᛶ()).booleanValue();
            case 524288:
                Object obj10 = r111.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᲁᛵᲀᛵ);
                ᛵᲈᛲᛴ r125 = (ᛵᲈᛲᛴ) (obj10 == null ? null : obj10);
                if (r125 == null || (r8 = (ᛷᛲᲁᛶ) r125.ᲈᛵᲇᛶ) == null) {
                    return false;
                }
                return ((Boolean) r8.ᲈᛵᲇᛶ()).booleanValue();
            case 1048576:
                Object obj11 = r111.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᲈᛶᛱᛳ);
                ᛵᲈᛲᛴ r126 = (ᛵᲈᛲᛴ) (obj11 == null ? null : obj11);
                if (r126 == null || (r11 = (ᛷᛲᲁᛶ) r126.ᲈᛵᲇᛶ) == null) {
                    return false;
                }
                return ((Boolean) r11.ᲈᛵᲇᛶ()).booleanValue();
            case 2097152:
                String string = bundle != null ? bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE") : null;
                Object obj12 = r111.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᲀᛵᛵᲁ);
                ᛵᲈᛲᛴ r127 = (ᛵᲈᛲᛴ) (obj12 == null ? null : obj12);
                if (r127 == null || (r12 = (ᲀᛸᲁᛱ) r127.ᲈᛵᲇᛶ) == null) {
                    return false;
                }
                if (string == null) {
                    string = "";
                }
                return ((Boolean) r12.ᲁᲈᲁᛶ(new ᲇᛶᛷᛵ(string))).booleanValue();
            case R.id.accessibilityActionShowOnScreen:
                ᛵᛲᛸ r29 = r9.ᲁᲈᛳᛸ();
                if (r29 != null) {
                    Object obj13 = r29.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᛸᛲᛵᲁ);
                    if (obj13 == null) {
                        obj13 = null;
                    }
                    r14 = (ᛵᲈᛲᛴ) obj13;
                    while (r14 == null && r29 != null) {
                        r29 = r29.ᲁᲈᛳᛸ();
                        if (r29 != null) {
                            Object obj14 = r29.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᛸᛲᛵᲁ);
                            if (obj14 == null) {
                                obj14 = null;
                            }
                            r14 = (ᛵᲈᛲᛴ) obj14;
                        } else {
                            r14 = null;
                        }
                    }
                    if (r29 == null) {
                        ᲀᛸᛱᲇ r30 = r9.ᛲᛲᛸᲈ();
                        return r22.requestRectangleOnScreen(new Rect((int) Math.floor(r30.ᛶᛴᛵᲁ), (int) Math.floor(r30.ᲈᛵᲇᛶ), ᛶᛵᲈ.ᲇᛵᲀᛷ((float) Math.ceil(r30.ᲇᛲᛲᛳ)), ᛶᛵᲈ.ᲇᛵᲀᛷ((float) Math.ceil(r30.ᛸᛲᛵᲁ))));
                    }
                    long j2 = 0;
                    long j3 = 0;
                    boolean z4 = false;
                    while (r29 != null) {
                        ᲀᛷᲈᲁ r31 = r29.ᲇᛲᛲᛳ;
                        ᛴᲀᛶᛷ r128 = r29.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ;
                        Object obj15 = r128.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᛸᛲᛵᲁ);
                        if (obj15 == null) {
                            obj15 = null;
                        }
                        ᛵᲈᛲᛴ r129 = (ᛵᲈᛲᛴ) obj15;
                        if (r129 != null) {
                            ᲀᛸᛱᲇ r130 = ᛳᛱᛶᛸ.ᛴᛱᛲᛵ((ᛲᲁᲇᛲ) r31.ᛶᲈᛸ.ᲁᲈᲁᛶ);
                            ᲇᲁᛴᛷ r32 = ((ᛲᲁᲇᛲ) r31.ᛶᲈᛸ.ᲁᲈᲁᛶ).ᛸᛳᛱᛷ();
                            ᲀᛸᛱᲇ r33 = r130.ᛸᛲᛵᲁ(r32 != null ? ((ᛴᛶᛴᲀ) r32).ᛶᛶᛴᛶ(j2) : j2);
                            ᛴᛶᛴᲀ r131 = r9.ᛸᛲᛵᲁ();
                            if (r131 == null) {
                                j = j2;
                            } else {
                                if (!r131.ᛲᲈᛳᲀ().ᲁᛵᲀᛵ) {
                                    r131 = null;
                                }
                                if (r131 != null) {
                                    j = r131.ᛶᛶᛴᛶ(j2);
                                } else {
                                    j = j2;
                                }
                            }
                            long j4 = ᛳᛵᛸᛲ.ᛸᛲᛵᲁ(j, j3);
                            ᛴᛶᛴᲀ r132 = r9.ᛸᛲᛵᲁ();
                            ᲀᛸᛱᲇ r34 = ᛳᛱᛶᛸ.ᛸᛲᛵᲁ(j4, ᛶᛱᛱᛸ.ᛸᛴᲈᛳ(r132 != null ? r132.ᲁᲈᲁᛶ : 0L));
                            float f = r34.ᛶᛴᛵᲁ - r33.ᛶᛴᛵᲁ;
                            float f2 = r34.ᲇᛲᛲᛳ - r33.ᲇᛲᛲᛳ;
                            if (Math.signum(f) != Math.signum(f2)) {
                                f = 0.0f;
                            } else if (Math.abs(f) >= Math.abs(f2)) {
                                f = f2;
                            }
                            float f3 = r34.ᲈᛵᲇᛶ - r33.ᲈᛵᲇᛶ;
                            float f4 = r34.ᛸᛲᛵᲁ - r33.ᛸᛲᛵᲁ;
                            if (Math.signum(f3) != Math.signum(f4)) {
                                f3 = 0.0f;
                            } else if (Math.abs(f3) >= Math.abs(f4)) {
                                f3 = f4;
                            }
                            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L);
                            if (ᛳᛵᛸᛲ.ᛶᛴᛵᲁ(jFloatToRawIntBits2, 0L)) {
                                jFloatToRawIntBits = jFloatToRawIntBits2;
                                c = ' ';
                            } else {
                                c = ' ';
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32));
                                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L));
                                Object obj16 = r128.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛵᲇᛴᲇ);
                                if (obj16 == null) {
                                    obj16 = null;
                                }
                                if (obj16 != null) {
                                    ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                                    return false;
                                }
                                if (r24.ᲇᲀᛴᛸ == ᲀᲈᲈᲁ.ᛲᛲᛸᲈ) {
                                    fIntBitsToFloat = -fIntBitsToFloat;
                                }
                                Object obj17 = r128.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛸᛴᲈᛳ);
                                if (obj17 == null) {
                                    obj17 = null;
                                }
                                if (obj17 != null) {
                                    ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                                    return false;
                                }
                                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
                            }
                            ᛶᲀᲇᲁ r35 = (ᛶᲀᲇᲁ) r129.ᲈᛵᲇᛶ;
                            z4 = (r35 != null && ((Boolean) r35.ᛴᛱᛲᛵ(Float.valueOf(Float.intBitsToFloat((int) (jFloatToRawIntBits >> c))), Float.valueOf(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L))))).booleanValue()) || z4;
                            j3 = ᛳᛵᛸᛲ.ᲇᛲᛲᛳ(j3, jFloatToRawIntBits2);
                        }
                        r29 = r29.ᲁᲈᛳᛸ();
                        j2 = 0;
                    }
                    return z4;
                }
                r14 = null;
                break;
            case R.id.accessibilityActionSetProgress:
                if (bundle == null || !bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                    return false;
                }
                Object obj18 = r111.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᲁᲈᲁᛶ);
                ᛵᲈᛲᛴ r133 = (ᛵᲈᛲᛴ) (obj18 == null ? null : obj18);
                if (r133 == null || (r15 = (ᲀᛸᲁᛱ) r133.ᲈᛵᲇᛶ) == null) {
                    return false;
                }
                return ((Boolean) r15.ᲁᲈᲁᛶ(Float.valueOf(bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")))).booleanValue();
            case R.id.accessibilityActionImeEnter:
                Object obj19 = r111.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᲁᛱᲇᛳ);
                ᛵᲈᛲᛴ r134 = (ᛵᲈᛲᛴ) (obj19 == null ? null : obj19);
                if (r134 == null || (r16 = (ᛷᛲᲁᛶ) r134.ᲈᛵᲇᛶ) == null) {
                    return false;
                }
                return ((Boolean) r16.ᲈᛵᲇᛶ()).booleanValue();
            default:
                switch (i2) {
                    case R.id.accessibilityActionScrollUp:
                    case R.id.accessibilityActionScrollLeft:
                    case R.id.accessibilityActionScrollDown:
                    case R.id.accessibilityActionScrollRight:
                        break;
                    default:
                        switch (i2) {
                            case R.id.accessibilityActionPageUp:
                                Object obj20 = r111.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᲈᛴᛱᲇ);
                                ᛵᲈᛲᛴ r135 = (ᛵᲈᛲᛴ) (obj20 == null ? null : obj20);
                                if (r135 == null || (r17 = (ᛷᛲᲁᛶ) r135.ᲈᛵᲇᛶ) == null) {
                                    return false;
                                }
                                return ((Boolean) r17.ᲈᛵᲇᛶ()).booleanValue();
                            case R.id.accessibilityActionPageDown:
                                Object obj21 = r111.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᲇᲈᛷᲈ);
                                ᛵᲈᛲᛴ r136 = (ᛵᲈᛲᛴ) (obj21 == null ? null : obj21);
                                if (r136 == null || (r18 = (ᛷᛲᲁᛶ) r136.ᲈᛵᲇᛶ) == null) {
                                    return false;
                                }
                                return ((Boolean) r18.ᲈᛵᲇᛶ()).booleanValue();
                            case R.id.accessibilityActionPageLeft:
                                Object obj22 = r111.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᛶᛱᛳᛸ);
                                ᛵᲈᛲᛴ r137 = (ᛵᲈᛲᛴ) (obj22 == null ? null : obj22);
                                if (r137 == null || (r19 = (ᛷᛲᲁᛶ) r137.ᲈᛵᲇᛶ) == null) {
                                    return false;
                                }
                                return ((Boolean) r19.ᲈᛵᲇᛶ()).booleanValue();
                            case R.id.accessibilityActionPageRight:
                                Object obj23 = r111.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᛳᲈᲁᛲ);
                                ᛵᲈᛲᛴ r138 = (ᛵᲈᛲᛴ) (obj23 == null ? null : obj23);
                                if (r138 == null || (r20 = (ᛷᛲᲁᛶ) r138.ᲈᛵᲇᛶ) == null) {
                                    return false;
                                }
                                return ((Boolean) r20.ᲈᛵᲇᛶ()).booleanValue();
                            default:
                                ᛶᛸᛷᲈ r36 = r21.ᲈᛶᛱᛳ;
                                r36.getClass();
                                ᛶᛸᛷᲈ r37 = (ᛶᛸᛷᲈ) ᛲᲈᛴᛵ.ᛴᛱᛲᛵ(r36, i);
                                if (r37 == null || ((CharSequence) ᛲᲈᛴᛵ.ᛴᛱᛲᛵ(r37, i2)) == null) {
                                    return false;
                                }
                                Object obj24 = r111.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᛸᛴᲈᛳ);
                                List list = (List) (obj24 == null ? null : obj24);
                                if (list == null || list.size() <= 0) {
                                    return false;
                                }
                                list.get(0).getClass();
                                ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                                return false;
                        }
                }
                break;
        }
        boolean z5 = i2 == 4096;
        boolean z6 = i2 == 8192;
        if (z5 || z6) {
            Object obj25 = r111.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᲇᛲᛲᛳ);
            if (obj25 == null) {
                obj25 = null;
            }
            ᲀᛳᛷᲈ r38 = (ᲀᛳᛷᲈ) obj25;
            Object obj26 = r111.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᲁᲈᲁᛶ);
            if (obj26 == null) {
                obj26 = null;
            }
            ᛵᲈᛲᛴ r39 = (ᛵᲈᛲᛴ) obj26;
            if (r38 != null && r39 != null) {
                float f5 = z6 ? -0.0f : 0.0f;
                ᲀᛸᲁᛱ r40 = (ᲀᛸᲁᛱ) r39.ᲈᛵᲇᛶ;
                if (r40 != null) {
                    return ((Boolean) r40.ᲁᲈᲁᛶ(Float.valueOf(0.0f + f5))).booleanValue();
                }
                return false;
            }
        }
        ᛳᛱᛶᛸ.ᛴᛱᛲᛵ((ᛲᲁᲇᛲ) r24.ᛶᲈᛸ.ᲁᲈᲁᛶ);
        ArrayList arrayList = new ArrayList();
        Object obj27 = r111.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᛲᲀᛳᛶ);
        if (obj27 == null) {
            obj27 = null;
        }
        ᛵᲈᛲᛴ r41 = (ᛵᲈᛲᛴ) obj27;
        if (r41 != null && (r4 = (ᲀᛸᲁᛱ) r41.ᲈᛵᲇᛶ) != null && ((Boolean) r4.ᲁᲈᲁᛶ(arrayList)).booleanValue()) {
        }
        Object obj28 = r111.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᛸᛲᛵᲁ);
        if (obj28 == null) {
            obj28 = null;
        }
        if (((ᛵᲈᛲᛴ) obj28) == null) {
            return false;
        }
        Object obj29 = r111.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛵᲇᛴᲇ);
        if (obj29 == null) {
            obj29 = null;
        }
        if (obj29 != null) {
            ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
            return false;
        }
        Object obj30 = r111.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛸᛴᲈᛳ);
        if ((obj30 == null ? null : obj30) == null) {
            return false;
        }
        ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:140:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:142:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:145:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:147:0x0304  */
    /* JADX WARN: Code duplicated, block: B:150:0x0315  */
    /* JADX WARN: Code duplicated, block: B:303:0x0644  */
    /* JADX WARN: Code duplicated, block: B:304:0x0649  */
    /* JADX WARN: Code duplicated, block: B:307:0x0656  */
    /* JADX WARN: Code duplicated, block: B:308:0x0658  */
    /* JADX WARN: Code duplicated, block: B:311:0x0661  */
    /* JADX WARN: Code duplicated, block: B:312:0x0663  */
    /* JADX WARN: Code duplicated, block: B:315:0x0668  */
    /* JADX WARN: Code duplicated, block: B:318:0x0673  */
    /* JADX WARN: Code duplicated, block: B:320:0x0677  */
    /* JADX WARN: Code duplicated, block: B:322:0x0682  */
    /* JADX WARN: Code duplicated, block: B:325:0x068a  */
    /* JADX WARN: Code duplicated, block: B:327:0x0692  */
    /* JADX WARN: Code duplicated, block: B:335:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:338:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:340:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:343:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:346:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:349:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:351:0x0703  */
    /* JADX WARN: Code duplicated, block: B:354:0x0708  */
    /* JADX WARN: Code duplicated, block: B:357:0x071f  */
    /* JADX WARN: Code duplicated, block: B:360:0x0736  */
    /* JADX WARN: Code duplicated, block: B:367:0x075a  */
    /* JADX WARN: Code duplicated, block: B:370:0x076c  */
    /* JADX WARN: Code duplicated, block: B:371:0x0773  */
    /* JADX WARN: Code duplicated, block: B:373:0x0776  */
    /* JADX WARN: Code duplicated, block: B:380:0x07a6  */
    /* JADX WARN: Code duplicated, block: B:381:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:394:0x07f3  */
    /* JADX WARN: Code duplicated, block: B:396:0x07f9  */
    /* JADX WARN: Code duplicated, block: B:403:0x0810  */
    /* JADX WARN: Code duplicated, block: B:405:0x0816  */
    /* JADX WARN: Code duplicated, block: B:407:0x081e  */
    /* JADX WARN: Code duplicated, block: B:409:0x0824  */
    /* JADX WARN: Code duplicated, block: B:411:0x0827  */
    /* JADX WARN: Code duplicated, block: B:421:0x085b  */
    /* JADX WARN: Code duplicated, block: B:424:0x0868  */
    /* JADX WARN: Code duplicated, block: B:427:0x0889  */
    /* JADX WARN: Code duplicated, block: B:429:0x0891  */
    /* JADX WARN: Code duplicated, block: B:430:0x0897  */
    /* JADX WARN: Code duplicated, block: B:433:0x08a0  */
    /* JADX WARN: Code duplicated, block: B:436:0x08af  */
    /* JADX WARN: Code duplicated, block: B:444:0x08ed  */
    /* JADX WARN: Code duplicated, block: B:446:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:448:0x090d  */
    /* JADX WARN: Code duplicated, block: B:452:0x0919  */
    /* JADX WARN: Code duplicated, block: B:454:0x091f  */
    /* JADX WARN: Code duplicated, block: B:456:0x0926  */
    /* JADX WARN: Code duplicated, block: B:460:0x0965  */
    /* JADX WARN: Code duplicated, block: B:462:0x096f  */
    /* JADX WARN: Code duplicated, block: B:465:0x0985  */
    /* JADX WARN: Code duplicated, block: B:468:0x099b  */
    /* JADX WARN: Code duplicated, block: B:471:0x09af  */
    /* JADX WARN: Code duplicated, block: B:473:0x09bf  */
    /* JADX WARN: Code duplicated, block: B:475:0x09d8  */
    /* JADX WARN: Code duplicated, block: B:477:0x09e9  */
    /* JADX WARN: Code duplicated, block: B:479:0x09f4  */
    /* JADX WARN: Code duplicated, block: B:483:0x0a17  */
    /* JADX WARN: Code duplicated, block: B:485:0x0a1d  */
    /* JADX WARN: Code duplicated, block: B:487:0x0a27  */
    /* JADX WARN: Code duplicated, block: B:489:0x0a2b  */
    /* JADX WARN: Code duplicated, block: B:491:0x0a32  */
    /* JADX WARN: Code duplicated, block: B:493:0x0a3c  */
    /* JADX WARN: Code duplicated, block: B:496:0x0a4d  */
    /* JADX WARN: Code duplicated, block: B:498:0x0a58  */
    /* JADX WARN: Code duplicated, block: B:502:0x0a83  */
    /* JADX WARN: Code duplicated, block: B:503:0x0a96  */
    /* JADX WARN: Code duplicated, block: B:506:0x0aa0  */
    /* JADX WARN: Code duplicated, block: B:509:0x0ab1  */
    /* JADX WARN: Code duplicated, block: B:511:0x0ab5  */
    /* JADX WARN: Code duplicated, block: B:522:0x0321 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:546:0x080d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:548:0x0808 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:553:0x0910 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:556:0x0a04 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:560:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
    
        if ((android.os.Build.VERSION.SDK_INT >= 34 ? yyds.ᲈᛷᛵᛱ.ᲁᲈᲁᛶ(r2) : true) == false) goto L22;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:498:0x0a58, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v25, types: [yyds.ᛶᛳᛲᲇ] */
    /* JADX WARN: Type inference failed for: r2v26, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v27, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v100 */
    /* JADX WARN: Type inference failed for: r4v101, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v109, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v110, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v98 */
    /* JADX WARN: Type inference failed for: r4v99, types: [java.util.Collection, java.util.List] */
    @Override // yyds.ᛷᛲᛴᛵ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ᛴᛲᲈᲇ ᲁᛵᲀᛵ(int i) {
        ᛵᲇᛷᲁ r33;
        ᛸᲁᲁᲁ r35;
        ᛵᛲᛸ r34;
        ᛴᛲᲈᲇ r37;
        Resources resources;
        ᛵᲁᛲᲇ r39;
        SpannableString spannableString;
        AccessibilityNodeInfo accessibilityNodeInfo;
        ᛵᲇᛷᲁ r7;
        ᛴᛲᲈᲇ r6;
        boolean z;
        ᛵᛲᛸ r8;
        ᲀᛸᛱᲇ r9;
        boolean z2;
        boolean z3;
        Object obj;
        Object obj2;
        ᛵᲈᛲᛴ r10;
        Object obj3;
        ᛵᲈᛲᛴ r11;
        Object obj4;
        ᛵᲈᛲᛴ r12;
        String str;
        ArrayList arrayList;
        CharSequence charSequence;
        ᲀᛳᛷᲈ r4;
        ArrayList arrayList2;
        int i2;
        ᲈᛲᛵᛷ r1;
        int i3;
        String str2;
        ᛵᲈᛲᛴ r5;
        ᛵᲈᛲᛴ r13;
        ᛵᲈᛲᛴ r14;
        ᲀᛳᛱᲇ r15;
        List list;
        int size;
        ᛱᛲᛲᛱ r16;
        ᛶᛸᛷᲈ r17;
        int[] iArr;
        int i4;
        int[] iArrCopyOf;
        int i5;
        int i6;
        ArrayList arrayList3;
        int i7;
        int size2;
        int size3;
        List list2;
        int size4;
        int i8;
        ᛵᛲᛸ r18;
        ᛵᲈᛲᛴ r19;
        ᲀᛳᛱᲇ r20;
        ᛵᲈᛲᛴ r21;
        String str3;
        List list3;
        ᲀᛷᲈᲁ r22;
        ᛵᲁᛲᲇ r23;
        boolean z4;
        Object obj5;
        ᛵᲁᛲᲇ r110;
        Object obj6;
        ᛵᲈᛲᛴ r24;
        ᛵᲈᛲᛴ r25;
        ᛵᲈᛲᛴ r26;
        ᛵᲈᛲᛴ r27;
        ᲁᛸᛱᲇ clipboardManager;
        ClipboardManager clipboardManager2;
        ClipDescription primaryClipDescription;
        boolean zHasMimeType;
        Object obj7;
        boolean zBooleanValue;
        ?? arrayList4;
        ?? arrayList5;
        ᛷᛲᲀᛸ r28;
        int i9;
        int i10;
        int i11;
        boolean z5;
        ᛵᛲᛸ r2;
        ᛵᲇᛷᲁ r0 = this.ᛸᛳᛱᛷ;
        AccessibilityManager accessibilityManager = r0.ᲁᲈᛳᛸ;
        ᲈᛲᛵᛷ r3 = r0.ᛸᛳᛱᛷ;
        if (r3.getComposeViewContext().ᲇᛲᛲᛳ.ᲇᛸᛵᛶ().ᛲᛲᛸᲈ != ᲀᲈᛳᛸ.ᛴᛱᛲᛵ) {
            ᛶᲈᛲᲇ r29 = (ᛶᲈᛲᲇ) r0.ᛸᛳᛶᲁ().ᲈᛵᲇᛶ(i);
            if (r29 != null) {
                ᛵᛲᛸ r30 = r29.ᛶᛴᛵᲁ;
                Object obj8 = r30.ᛷᲈᛸᲀ().ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᲁᛱᲇᛳ);
                if (obj8 == null) {
                    obj8 = null;
                }
                boolean z6 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj8, Boolean.TRUE);
                if (z6) {
                }
                AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
                ᛴᛲᲈᲇ r111 = new ᛴᛲᲈᲇ(accessibilityNodeInfoObtain);
                int i12 = Build.VERSION.SDK_INT;
                if (i12 >= 34) {
                    ᲈᛷᛵᛱ.ᲀᛵᛵᲁ(accessibilityNodeInfoObtain, z6);
                } else {
                    Bundle extras = accessibilityNodeInfoObtain.getExtras();
                    if (extras != null) {
                        extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-65)) | (z6 ? 64 : 0));
                    }
                }
                if (i == -1) {
                    Object parentForAccessibility = r3.getParentForAccessibility();
                    View view = parentForAccessibility instanceof View ? (View) parentForAccessibility : null;
                    r111.ᲈᛵᲇᛶ = -1;
                    accessibilityNodeInfoObtain.setParent(view);
                } else {
                    ᛵᛲᛸ r112 = r30.ᲁᲈᛳᛸ();
                    Integer numValueOf = r112 != null ? Integer.valueOf(r112.ᛴᛱᛲᛵ) : null;
                    if (numValueOf == null) {
                        ᛶᛵᲈᛵ.ᲇᛲᛲᛳ("semanticsNode " + i + " has null parent");
                        throw new ᲀᛸᛳᲀ();
                    }
                    int iIntValue = numValueOf.intValue();
                    if (iIntValue == r3.getSemanticsOwner().ᛶᛴᛵᲁ().ᛴᛱᛲᛵ) {
                        iIntValue = -1;
                    }
                    r111.ᲈᛵᲇᛶ = iIntValue;
                    accessibilityNodeInfoObtain.setParent(r3, iIntValue);
                }
                r111.ᲇᛲᛲᛳ = i;
                accessibilityNodeInfoObtain.setSource(r3, i);
                ᛱᲈᲇᲁ r31 = r29.ᲈᛵᲇᛶ;
                accessibilityNodeInfoObtain.setBoundsInScreen(r0.ᛵᛸᛵᛴ(r31.ᛶᛴᛵᲁ, r31.ᲈᛵᲇᛶ, r31.ᲇᛲᛲᛳ, r31.ᛸᛲᛵᲁ));
                ᛸᲁᲁᲁ r32 = r0.ᛶᛲᲈᲈ;
                ᛶᛸᛷᲈ r36 = r0.ᛵᲇᛴᲇ;
                Resources resources2 = r3.getContext().getResources();
                r111.ᛲᛲᛸᲈ("android.view.View");
                ᛵᲁᛲᲇ r113 = r30.ᛸᛲᛵᲁ;
                ᛴᲀᛶᛷ r114 = r113.ᛴᛱᛲᛵ;
                if (r114.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᲇᛵᲀᛷ)) {
                    r111.ᛲᛲᛸᲈ("android.widget.EditText");
                }
                if (r114.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᛲᲀᛳᛶ)) {
                    r111.ᛲᛲᛸᲈ("android.widget.TextView");
                }
                Object obj9 = r114.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛶᛱᛳᛸ);
                if (obj9 == null) {
                    obj9 = null;
                }
                if (((ᛶᛱᛶᛸ) obj9) != null && (r30.ᲁᛱᲇᛳ() || r30.ᛸᛳᛱᛷ((4 & 1) != 0 ? !r30.ᲈᛵᲇᛶ : false, (4 & 2) == 0).isEmpty())) {
                    r111.ᛲᛲᛸᲈ("android.widget.Button");
                }
                accessibilityNodeInfoObtain.setPackageName(r3.getContext().getPackageName());
                accessibilityNodeInfoObtain.setImportantForAccessibility(ᲁᛱᛶᛷ.ᲈᛴᛱᲇ(r30));
                boolean z7 = i12 >= 34 ? ᲈᛷᛵᛱ.ᲁᲈᲁᛶ(accessibilityManager) : true;
                List list4 = r30.ᛸᛳᛱᛷ((4 & 1) != 0 ? !r30.ᲈᛵᲇᛶ : false, (4 & 2) == 0);
                int size5 = list4.size();
                int i13 = 0;
                int i14 = 0;
                while (i14 < size5) {
                    boolean z8 = z7;
                    ᛵᛲᛸ r38 = (ᛵᛲᛸ) list4.get(i14);
                    List list5 = list4;
                    ᛲᲁᛸᛳ r40 = r0.ᛸᛳᛶᲁ();
                    int i15 = size5;
                    int i16 = r38.ᛴᛱᛲᛵ;
                    if (r40.ᛶᛴᛵᲁ(i16)) {
                        if (r3.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(r38.ᲇᛲᛲᛳ) != null) {
                            ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                            return null;
                        }
                        if (i16 != -1) {
                            ᛶᲈᛲᲇ r41 = (ᛶᲈᛲᲇ) r0.ᛸᛳᛶᲁ().ᲈᛵᲇᛶ(i16);
                            if (r41 == null || (r2 = r41.ᛶᛴᛵᲁ) == null) {
                                z5 = false;
                            } else {
                                Object obj10 = r2.ᛷᲈᛸᲀ().ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᲁᛱᲇᛳ);
                                if (obj10 == null) {
                                    obj10 = null;
                                }
                                z5 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj10, Boolean.TRUE);
                            }
                            if (z8 || !z5) {
                                accessibilityNodeInfoObtain.addChild(r3, i16);
                            }
                            r32.ᛴᛱᛲᛵ(i16, i13);
                            i13++;
                        }
                    }
                    i14++;
                    list4 = list5;
                    z7 = z8;
                    size5 = i15;
                }
                int i17 = r0.ᲇᲈᛱᛵ;
                AccessibilityNodeInfo accessibilityNodeInfo2 = r111.ᛶᛴᛵᲁ;
                if (i == i17) {
                    accessibilityNodeInfo2.setAccessibilityFocused(true);
                    r111.ᲈᛵᲇᛶ(ᛵᛸᲈᲀ.ᛸᛲᛵᲁ);
                } else {
                    accessibilityNodeInfo2.setAccessibilityFocused(false);
                    r111.ᲈᛵᲇᛶ(ᛵᛸᲈᲀ.ᲇᛲᛲᛳ);
                }
                ᲇᛶᛷᛵ r42 = ᛳᛲᛵᲁ.ᲁᛱᲇᛳ(r30);
                if (r42 != null) {
                    r3.getFontFamilyResolver();
                    ᛵᲇᛳᲀ density = r3.getDensity();
                    ᲁᛴᛱᛵ r115 = r0.ᛵᛸᛵᛴ;
                    String str4 = r42.ᛲᛲᛸᲈ;
                    List list6 = r42.ᛴᛱᛲᛵ;
                    SpannableString spannableString2 = new SpannableString(str4);
                    ArrayList arrayList6 = r42.ᲁᲈᲁᛶ;
                    if (arrayList6 != null) {
                        int size6 = arrayList6.size();
                        int i18 = 0;
                        while (i18 < size6) {
                            ArrayList arrayList7 = arrayList6;
                            ᛵᛸᛳᛵ r43 = (ᛵᛸᛳᛵ) arrayList6.get(i18);
                            int i19 = i18;
                            ᛳᛸᛶᛶ r44 = (ᛳᛸᛶᛶ) r43.ᛶᛴᛵᲁ;
                            int i20 = size6;
                            int i21 = r43.ᲈᛵᲇᛶ;
                            int i22 = r43.ᲇᛲᛲᛳ;
                            ᛵᲇᛷᲁ r310 = r0;
                            long j = r44.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ();
                            ᛸᲁᲁᲁ r311 = r32;
                            ᛵᛲᛸ r312 = r30;
                            long j2 = r44.ᲈᛵᲇᛶ;
                            ᛷᛲᲀᛸ r45 = r44.ᲇᛲᛲᛳ;
                            ᲇᛶᛶᛳ r46 = r44.ᛸᛲᛵᲁ;
                            ᲁᛳᛱ r47 = r44.ᲀᛵᛵᲁ;
                            ᛴᛲᲈᲇ r313 = r111;
                            ᲁᛵᛵᲇ r116 = r44.ᛷᲈᛸᲀ;
                            Resources resources3 = resources2;
                            ᛵᲁᛲᲇ r314 = r113;
                            long j3 = r44.ᲁᲈᛳᛸ;
                            ᛳᛲᛶᲈ r117 = r44.ᛶᛲᲁᲀ;
                            ᛳᛳᛶᛸ r48 = r44.ᛶᛴᛵᲁ;
                            AccessibilityNodeInfo accessibilityNodeInfo3 = accessibilityNodeInfo2;
                            long j4 = r48.ᛸᛲᛵᲁ();
                            int i23 = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
                            long j5 = (ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(j, j4) ? r48 : j != 16 ? new ᛲᛲᛴᛶ(j) : ᛴᛳᛳᛵ.ᛵᛷᛶ).ᛸᛲᛵᲁ();
                            if (j5 != 16) {
                                spannableString2.setSpan(new ForegroundColorSpan(ᛴᛸᛳᛶ.ᲈᛴᛱᲇ(j5)), i21, i22, 33);
                            }
                            SpannableString spannableString3 = spannableString2;
                            ᛸᛴᛷᛷ.ᲈᛴᛱᲇ(spannableString3, j2, density, i21, i22);
                            if (r45 == null) {
                                if (r46 != null) {
                                    r28 = ᛷᛲᲀᛸ.ᲁᲈᲁᛶ;
                                } else {
                                    i9 = 33;
                                }
                                if (r117 != null) {
                                    i10 = r117.ᛶᛴᛵᲁ;
                                    if ((i10 | 1) == i10) {
                                        spannableString3.setSpan(new UnderlineSpan(), i21, i22, i9);
                                    }
                                    if ((i10 | 2) == i10) {
                                        spannableString3.setSpan(new StrikethroughSpan(), i21, i22, i9);
                                    }
                                }
                                if (r47 != null) {
                                    spannableString3.setSpan(new ScaleXSpan(r47.ᛶᛴᛵᲁ), i21, i22, i9);
                                }
                                ᛸᛴᛷᛷ.ᛶᛱᛳᛸ(spannableString3, r116, i21, i22);
                                if (j3 != 16) {
                                    spannableString3.setSpan(new BackgroundColorSpan(ᛴᛸᛳᛶ.ᲈᛴᛱᲇ(j3)), i21, i22, i9);
                                }
                                i18 = i19 + 1;
                                spannableString2 = spannableString3;
                                accessibilityNodeInfo2 = accessibilityNodeInfo3;
                                arrayList6 = arrayList7;
                                size6 = i20;
                                r0 = r310;
                                r30 = r312;
                                r32 = r311;
                                r111 = r313;
                                resources2 = resources3;
                                r113 = r314;
                            } else {
                                r28 = r45;
                            }
                            int i24 = r46 != null ? r46.ᛶᛴᛵᲁ : 0;
                            boolean z9 = ᛸᲁᛴᛵ.ᲀᛵᛵᲁ(r28.ᛴᛱᛲᛵ, ᛷᛲᲀᛸ.ᛲᛲᛸᲈ.ᛴᛱᛲᛵ) >= 0;
                            boolean z10 = i24 == 1;
                            if (z10 && z9) {
                                i11 = 3;
                            } else if (z9) {
                                i11 = 1;
                            } else {
                                i11 = z10 ? 2 : 0;
                            }
                            StyleSpan styleSpan = new StyleSpan(i11);
                            i9 = 33;
                            spannableString3.setSpan(styleSpan, i21, i22, 33);
                            if (r117 != null) {
                                i10 = r117.ᛶᛴᛵᲁ;
                                if ((i10 | 1) == i10) {
                                    spannableString3.setSpan(new UnderlineSpan(), i21, i22, i9);
                                }
                                if ((i10 | 2) == i10) {
                                    spannableString3.setSpan(new StrikethroughSpan(), i21, i22, i9);
                                }
                            }
                            if (r47 != null) {
                                spannableString3.setSpan(new ScaleXSpan(r47.ᛶᛴᛵᲁ), i21, i22, i9);
                            }
                            ᛸᛴᛷᛷ.ᛶᛱᛳᛸ(spannableString3, r116, i21, i22);
                            if (j3 != 16) {
                                spannableString3.setSpan(new BackgroundColorSpan(ᛴᛸᛳᛶ.ᲈᛴᛱᲇ(j3)), i21, i22, i9);
                            }
                            i18 = i19 + 1;
                            spannableString2 = spannableString3;
                            accessibilityNodeInfo2 = accessibilityNodeInfo3;
                            arrayList6 = arrayList7;
                            size6 = i20;
                            r0 = r310;
                            r30 = r312;
                            r32 = r311;
                            r111 = r313;
                            resources2 = resources3;
                            r113 = r314;
                        }
                    }
                    r33 = r0;
                    r35 = r32;
                    r34 = r30;
                    SpannableString spannableString4 = spannableString2;
                    r37 = r111;
                    resources = resources2;
                    r39 = r113;
                    accessibilityNodeInfo = accessibilityNodeInfo2;
                    int length = str4.length();
                    ?? arrayList8 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                    if (list6 != null) {
                        arrayList4 = new ArrayList(list6.size());
                        int size7 = list6.size();
                        for (int i25 = 0; i25 < size7; i25++) {
                            Object obj11 = list6.get(i25);
                            ᛵᛸᛳᛵ r49 = (ᛵᛸᛳᛵ) obj11;
                            if ((r49.ᛶᛴᛵᲁ instanceof ᲀᛳᛲᛱ) && ᛶᛶᛳᛳ.ᛶᛴᛵᲁ(0, length, r49.ᲈᛵᲇᛶ, r49.ᲇᛲᛲᛳ)) {
                                arrayList4.add(obj11);
                            }
                        }
                    } else {
                        arrayList4 = arrayList8;
                    }
                    int size8 = arrayList4.size();
                    for (int i26 = 0; i26 < size8; i26++) {
                        ᛵᛸᛳᛵ r50 = (ᛵᛸᛳᛵ) arrayList4.get(i26);
                        ᲀᛳᛲᛱ r51 = (ᲀᛳᛲᛱ) r50.ᛶᛴᛵᲁ;
                        int i27 = r50.ᲈᛵᲇᛶ;
                        int i28 = r50.ᲇᛲᛲᛳ;
                        if (!(r51 instanceof ᲀᛳᛲᛱ)) {
                            ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                            return null;
                        }
                        spannableString4.setSpan(new TtsSpan.VerbatimBuilder(r51.ᛶᛴᛵᲁ).build(), i27, i28, 33);
                    }
                    int length2 = str4.length();
                    if (list6 != null) {
                        arrayList5 = new ArrayList(list6.size());
                        int size9 = list6.size();
                        for (int i29 = 0; i29 < size9; i29++) {
                            Object obj12 = list6.get(i29);
                            ᛵᛸᛳᛵ r52 = (ᛵᛸᛳᛵ) obj12;
                            if ((r52.ᛶᛴᛵᲁ instanceof ᛵᲈᛱ) && ᛶᛶᛳᛳ.ᛶᛴᛵᲁ(0, length2, r52.ᲈᛵᲇᛶ, r52.ᲇᛲᛲᛳ)) {
                                arrayList5.add(obj12);
                            }
                        }
                    } else {
                        arrayList5 = arrayList8;
                    }
                    int size10 = arrayList5.size();
                    for (int i30 = 0; i30 < size10; i30++) {
                        ᛵᛸᛳᛵ r53 = (ᛵᛸᛳᛵ) arrayList5.get(i30);
                        ᛵᲈᛱ r54 = (ᛵᲈᛱ) r53.ᛶᛴᛵᲁ;
                        int i31 = r53.ᲈᛵᲇᛶ;
                        int i32 = r53.ᲇᛲᛲᛳ;
                        WeakHashMap weakHashMap = (WeakHashMap) r115.ᛴᛱᛲᛵ;
                        Object uRLSpan = weakHashMap.get(r54);
                        if (uRLSpan == null) {
                            uRLSpan = new URLSpan(r54.ᛶᛴᛵᲁ);
                            weakHashMap.put(r54, uRLSpan);
                        }
                        spannableString4.setSpan((URLSpan) uRLSpan, i31, i32, 33);
                    }
                    int length3 = str4.length();
                    if (list6 != null) {
                        arrayList8 = new ArrayList(list6.size());
                        int size11 = list6.size();
                        for (int i33 = 0; i33 < size11; i33++) {
                            Object obj13 = list6.get(i33);
                            ᛵᛸᛳᛵ r55 = (ᛵᛸᛳᛵ) obj13;
                            if ((r55.ᛶᛴᛵᲁ instanceof ᲀᛲᛳᲈ) && ᛶᛶᛳᛳ.ᛶᛴᛵᲁ(0, length3, r55.ᲈᛵᲇᛶ, r55.ᲇᛲᛲᛳ)) {
                                arrayList8.add(obj13);
                            }
                        }
                    }
                    int size12 = arrayList8.size();
                    for (int i34 = 0; i34 < size12; i34++) {
                        ᛵᛸᛳᛵ r56 = (ᛵᛸᛳᛵ) arrayList8.get(i34);
                        int i35 = r56.ᲈᛵᲇᛶ;
                        Object obj14 = r56.ᛶᛴᛵᲁ;
                        int i36 = r56.ᲇᛲᛲᛳ;
                        if (i35 != i36) {
                            ᲀᛲᛳᲈ r57 = (ᲀᛲᛳᲈ) obj14;
                            if (r57 instanceof ᲇᛷᲈᛸ) {
                                ᲇᛷᲈᛸ r58 = (ᲇᛷᲈᛸ) obj14;
                                ᛵᛸᛳᛵ r59 = new ᛵᛸᛳᛵ(i35, i36, r58);
                                WeakHashMap weakHashMap2 = (WeakHashMap) r115.ᛲᛲᛸᲈ;
                                Object uRLSpan2 = weakHashMap2.get(r59);
                                if (uRLSpan2 == null) {
                                    uRLSpan2 = new URLSpan(r58.ᛶᛴᛵᲁ);
                                    weakHashMap2.put(r59, uRLSpan2);
                                }
                                spannableString4.setSpan((URLSpan) uRLSpan2, i35, i36, 33);
                            } else {
                                WeakHashMap weakHashMap3 = (WeakHashMap) r115.ᲁᲈᲁᛶ;
                                Object obj15 = weakHashMap3.get(r56);
                                if (obj15 == null) {
                                    obj15 = new ᲈᛶᛴᛲ(r57);
                                    weakHashMap3.put(r56, obj15);
                                }
                                spannableString4.setSpan((ClickableSpan) obj15, i35, i36, 33);
                            }
                        }
                    }
                    spannableString = (SpannableString) ᛵᲇᛷᲁ.ᛵᛱᛲᛴ(spannableString4);
                } else {
                    r33 = r0;
                    r35 = r32;
                    r34 = r30;
                    r36 = r36;
                    r37 = r111;
                    resources = resources2;
                    r39 = r113;
                    spannableString = null;
                    accessibilityNodeInfo = accessibilityNodeInfo2;
                }
                accessibilityNodeInfo.setText(spannableString);
                ᲀᛳᛱᲇ r60 = ᛲᛵᲁᛷ.ᛷᲀᛴᛱ;
                if (r114.ᲇᛲᛲᛳ(r60)) {
                    accessibilityNodeInfoObtain.setContentInvalid(true);
                    Object obj16 = r114.ᛲᛲᛸᲈ(r60);
                    if (obj16 == null) {
                        obj16 = null;
                    }
                    accessibilityNodeInfoObtain.setError((CharSequence) obj16);
                }
                ᛵᛲᛸ r61 = r34;
                Resources resources4 = resources;
                accessibilityNodeInfo.setStateDescription(ᛳᛲᛵᲁ.ᛶᛲᲁᲀ(r61, resources4));
                accessibilityNodeInfoObtain.setCheckable(ᛳᛲᛵᲁ.ᲁᲈᛳᛸ(r61));
                Object obj17 = r114.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛵᛸᛵᛴ);
                if (obj17 == null) {
                    obj17 = null;
                }
                ᛱᛳᛵᛸ r62 = (ᛱᛳᛵᛸ) obj17;
                if (r62 != null) {
                    if (r62 == ᛱᛳᛵᛸ.ᛴᛱᛲᛵ) {
                        accessibilityNodeInfo.setChecked(true);
                    } else if (r62 == ᛱᛳᛵᛸ.ᛲᛲᛸᲈ) {
                        accessibilityNodeInfo.setChecked(false);
                    }
                }
                Object obj18 = r114.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛶᲈᛸ);
                if (obj18 == null) {
                    obj18 = null;
                }
                Boolean bool = (Boolean) obj18;
                if (bool != null) {
                    accessibilityNodeInfo.setChecked(bool.booleanValue());
                }
                ᛵᲁᛲᲇ r63 = r39;
                if (!r63.ᲁᲈᲁᛶ || r61.ᛸᛳᛱᛷ((4 & 1) != 0 ? !r61.ᲈᛵᲇᛶ : false, (4 & 2) == 0).isEmpty()) {
                    Object obj19 = r114.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛶᛴᛵᲁ);
                    if (obj19 == null) {
                        obj19 = null;
                    }
                    List list7 = (List) obj19;
                    accessibilityNodeInfoObtain.setContentDescription(list7 != null ? (String) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(list7) : null);
                }
                Object obj20 = r114.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᲇᲈᛷᲈ);
                if (obj20 == null) {
                    obj20 = null;
                }
                String str5 = (String) obj20;
                if (str5 != null) {
                    ᛵᛲᛸ r64 = r61;
                    while (true) {
                        if (r64 == null) {
                            zBooleanValue = false;
                            break;
                        }
                        ᛵᲁᛲᲇ r65 = r64.ᛸᛲᛵᲁ;
                        ᲀᛳᛱᲇ r66 = ᲀᲁᲁᛲ.ᛶᛴᛵᲁ;
                        if (r65.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(r66)) {
                            zBooleanValue = ((Boolean) r65.ᲇᛲᛲᛳ(r66)).booleanValue();
                            break;
                        }
                        r64 = r64.ᲁᲈᛳᛸ();
                    }
                    if (zBooleanValue) {
                        accessibilityNodeInfoObtain.setViewIdResourceName(str5);
                    }
                }
                Object obj21 = r114.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᲁᲈᲁᛶ);
                if (obj21 == null) {
                    obj21 = null;
                }
                if (((ᛲᛱᛴᲀ) obj21) != null) {
                    accessibilityNodeInfo.setHeading(true);
                }
                Object obj22 = r114.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛸᛳᛱᛷ);
                if (obj22 == null) {
                    obj22 = null;
                }
                if (((ᛲᛱᛴᲀ) obj22) != null) {
                    accessibilityNodeInfoObtain.setTextEntryKey(true);
                }
                if (i != -1) {
                    int i37 = r35.ᛸᛲᛵᲁ(r61.ᛴᛱᛲᛵ);
                    if (i37 != -1) {
                        accessibilityNodeInfoObtain.setDrawingOrder(i37);
                    } else {
                        Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                    }
                }
                accessibilityNodeInfoObtain.setPassword(r114.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᲁᛱᲀᲈ));
                Object obj23 = r114.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛵᛱᛲᛴ);
                if (obj23 == null) {
                    obj23 = null;
                }
                Boolean bool2 = Boolean.TRUE;
                accessibilityNodeInfoObtain.setEditable(ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj23, bool2));
                Object obj24 = r114.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛶᛲᲈᲈ);
                if (obj24 == null) {
                    obj24 = null;
                }
                Integer num = (Integer) obj24;
                accessibilityNodeInfoObtain.setMaxTextLength(num != null ? num.intValue() : -1);
                accessibilityNodeInfoObtain.setEnabled(ᛳᛲᛵᲁ.ᲇᛸᛵᛶ(r61));
                ᲀᛳᛱᲇ r67 = ᛲᛵᲁᛷ.ᲁᲈᛳᛸ;
                accessibilityNodeInfoObtain.setFocusable(r114.ᲇᛲᛲᛳ(r67));
                if (accessibilityNodeInfoObtain.isFocusable()) {
                    accessibilityNodeInfoObtain.setFocused(((Boolean) r63.ᲇᛲᛲᛳ(r67)).booleanValue());
                    if (accessibilityNodeInfoObtain.isFocused()) {
                        r6 = r37;
                        r6.ᛶᛴᛵᲁ(2);
                        r7 = r33;
                        r7.ᛵᛷᛶ = i;
                    } else {
                        r7 = r33;
                        r6 = r37;
                        z = true;
                        r6.ᛶᛴᛵᲁ(1);
                    }
                    accessibilityNodeInfo.setVisibleToUser(ᲁᛱᛶᛷ.ᛸᛴᲈᛳ(r61) ^ z);
                    if (r61.ᲁᛱᲇᛳ()) {
                        r8 = r61.ᲁᲈᛳᛸ();
                    } else {
                        r8 = r61;
                    }
                    r9 = r8.ᛶᛲᲁᲀ();
                    if (r9.ᛶᛴᛵᲁ >= r9.ᲇᛲᛲᛳ) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (r9.ᲈᛵᲇᛶ >= r9.ᛸᛲᛵᲁ) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z2 | z3) {
                        accessibilityNodeInfo.setVisibleToUser(false);
                    }
                    obj = r114.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛷᲈᛸᲀ);
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                        return null;
                    }
                    accessibilityNodeInfo.setClickable(false);
                    obj2 = r114.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᲈᛵᲇᛶ);
                    if (obj2 == null) {
                        obj2 = null;
                    }
                    r10 = (ᛵᲈᛲᛴ) obj2;
                    if (r10 != null) {
                        obj7 = r114.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛶᲈᛸ);
                        if (obj7 == null) {
                            obj7 = null;
                        }
                        ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj7, bool2);
                        accessibilityNodeInfo.setClickable(true);
                        if (ᛳᛲᛵᲁ.ᲇᛸᛵᛶ(r61) && accessibilityNodeInfoObtain.isClickable()) {
                            r6.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(null, 16, r10.ᛶᛴᛵᲁ, null));
                        }
                    }
                    accessibilityNodeInfo.setLongClickable(false);
                    obj3 = r114.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᲇᛲᛲᛳ);
                    if (obj3 == null) {
                        obj3 = null;
                    }
                    r11 = (ᛵᲈᛲᛴ) obj3;
                    if (r11 != null) {
                        accessibilityNodeInfo.setLongClickable(true);
                        if (ᛳᛲᛵᲁ.ᲇᛸᛵᛶ(r61)) {
                            r6.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(null, 32, r11.ᛶᛴᛵᲁ, null));
                        }
                    }
                    obj4 = r114.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᛲᛴᲁᛷ);
                    if (obj4 == null) {
                        obj4 = null;
                    }
                    r12 = (ᛵᲈᛲᛴ) obj4;
                    if (r12 != null) {
                        r6.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(null, 16384, r12.ᛶᛴᛵᲁ, null));
                    }
                    if (ᛳᛲᛵᲁ.ᲇᛸᛵᛶ(r61)) {
                        obj6 = r114.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᲀᛵᛵᲁ);
                        if (obj6 == null) {
                            obj6 = null;
                        }
                        r24 = (ᛵᲈᛲᛴ) obj6;
                        if (r24 != null) {
                            r6.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(null, 2097152, r24.ᛶᛴᛵᲁ, null));
                        }
                        r25 = (ᛵᲈᛲᛴ) ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᲈᛸᲇᲈ.ᲁᛱᲇᛳ);
                        if (r25 != null) {
                            r6.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(R.id.accessibilityActionImeEnter, r25.ᛶᛴᛵᲁ));
                        }
                        r26 = (ᛵᲈᛲᛴ) ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᲈᛸᲇᲈ.ᲇᲈᛱᛵ);
                        if (r26 != null) {
                            r6.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(65536, r26.ᛶᛴᛵᲁ));
                        }
                        r27 = (ᛵᲈᛲᛴ) ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᲈᛸᲇᲈ.ᛵᛷᛶ);
                        if (r27 != null && accessibilityNodeInfoObtain.isFocused()) {
                            clipboardManager = r3.getClipboardManager();
                            clipboardManager2 = clipboardManager.ᲈᛵᲇᛶ;
                            if (clipboardManager2 == null) {
                                clipboardManager2 = (ClipboardManager) clipboardManager.ᛶᛴᛵᲁ.getSystemService("clipboard");
                                clipboardManager.ᲈᛵᲇᛶ = clipboardManager2;
                            }
                            primaryClipDescription = clipboardManager2.getPrimaryClipDescription();
                            if (primaryClipDescription != null) {
                                zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                            } else {
                                zHasMimeType = false;
                            }
                            if (zHasMimeType) {
                                r6.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(32768, r27.ᛶᛴᛵᲁ));
                            }
                        }
                    }
                    str = ᛵᲇᛷᲁ.ᲁᛵᲀᛵ(r61);
                    if (str != null && str.length() != 0) {
                        accessibilityNodeInfoObtain.setTextSelection(r7.ᛵᛷᛶ(r61), r7.ᲇᲈᛱᛵ(r61));
                        r21 = (ᛵᲈᛲᛴ) ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᲈᛸᲇᲈ.ᛸᛳᛱᛷ);
                        if (r21 != null) {
                            str3 = r21.ᛶᛴᛵᲁ;
                        } else {
                            str3 = null;
                        }
                        r6.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(131072, str3));
                        r6.ᛶᛴᛵᲁ(256);
                        r6.ᛶᛴᛵᲁ(512);
                        accessibilityNodeInfo.setMovementGranularities(11);
                        list3 = (List) ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᛲᛵᲁᛷ.ᛶᛴᛵᲁ);
                        if ((list3 != null || list3.isEmpty()) && r114.ᲇᛲᛲᛳ(ᲈᛸᲇᲈ.ᛶᛴᛵᲁ) && (!r114.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᲇᛵᲀᛷ) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, r67), bool2))) {
                            r22 = r61.ᲇᛲᛲᛳ.ᛸᛳᛶᲁ();
                            while (true) {
                                if (r22 == null) {
                                    r22 = null;
                                    break;
                                }
                                r110 = r22.ᛵᲇᛴᲇ();
                                if (r110 == null && r110.ᲁᲈᲁᛶ) {
                                    if (r110.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᲇᛵᲀᛷ)) {
                                        break;
                                    }
                                }
                                r22 = r22.ᛸᛳᛶᲁ();
                            }
                            if (r22 == null) {
                                accessibilityNodeInfo.setMovementGranularities(accessibilityNodeInfoObtain.getMovementGranularities() | 20);
                            } else {
                                r23 = r22.ᛵᲇᛴᲇ();
                                if (r23 != null) {
                                    obj5 = r23.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(r67);
                                    if (obj5 == null) {
                                        obj5 = null;
                                    }
                                    z4 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj5, bool2);
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    accessibilityNodeInfo.setMovementGranularities(accessibilityNodeInfoObtain.getMovementGranularities() | 20);
                                }
                            }
                        }
                    }
                    arrayList = new ArrayList();
                    arrayList.add("androidx.compose.ui.semantics.id");
                    charSequence = r6.ᛴᛱᛲᛵ();
                    if (charSequence != null && charSequence.length() != 0 && r114.ᲇᛲᛲᛳ(ᲈᛸᲇᲈ.ᛶᛴᛵᲁ)) {
                        arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                    if (r114.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᲇᲈᛷᲈ)) {
                        arrayList.add("androidx.compose.ui.semantics.testTag");
                    }
                    if (r114.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᲇᛱᲈᛵ)) {
                        arrayList.add("androidx.compose.ui.semantics.shapeType");
                        arrayList.add("androidx.compose.ui.semantics.shapeRect");
                        arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                        arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                    }
                    accessibilityNodeInfoObtain.setAvailableExtraData(arrayList);
                    r4 = (ᲀᛳᛷᲈ) ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᛲᛵᲁᛷ.ᲇᛲᛲᛳ);
                    if (r4 != null) {
                        r20 = ᲈᛸᲇᲈ.ᲁᲈᲁᛶ;
                        if (r114.ᲇᛲᛲᛳ(r20)) {
                            r6.ᛲᛲᛸᲈ("android.widget.SeekBar");
                        } else {
                            r6.ᛲᛲᛸᲈ("android.widget.ProgressBar");
                        }
                        if (r4 != ᲀᛳᛷᲈ.ᲈᛵᲇᛶ) {
                            accessibilityNodeInfoObtain.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, 0.0f, 0.0f, 0.0f));
                        }
                        if (r114.ᲇᛲᛲᛳ(r20)) {
                            ᛳᛲᛵᲁ.ᲇᛸᛵᛶ(r61);
                        }
                    }
                    if (ᛳᛲᛵᲁ.ᲇᛸᛵᛶ(r61) && (r19 = (ᛵᲈᛲᛴ) ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᲈᛸᲇᲈ.ᲁᲈᲁᛶ)) != null) {
                        r6.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(R.id.accessibilityActionSetProgress, r19.ᛶᛴᛵᲁ));
                    }
                    ᲁᛸᛵᛴ.ᲇᲈᛱᛵ(ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r61.ᛷᲈᛸᲀ(), ᛲᛵᲁᛷ.ᛴᛱᛲᛵ));
                    arrayList2 = new ArrayList();
                    if (ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r61.ᛷᲈᛸᲀ(), ᛲᛵᲁᛷ.ᲇᛸᛵᛶ) != null) {
                        list2 = r61.ᛸᛳᛱᛷ((4 & 1) != 0 ? !r61.ᲈᛵᲇᛶ : false, (4 & 2) == 0);
                        size4 = list2.size();
                        for (i8 = 0; i8 < size4; i8++) {
                            r18 = (ᛵᛲᛸ) list2.get(i8);
                            if (r18.ᛷᲈᛸᲀ().ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᛶᲈᛸ)) {
                                arrayList2.add(r18);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        if (ᛶᛱᛱᛸ.ᛸᛲᛵᲁ(arrayList2)) {
                            size3 = arrayList2.size();
                            size2 = 1;
                        } else {
                            size2 = arrayList2.size();
                            size3 = 1;
                        }
                        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size2, size3, false, 0));
                    }
                    ᛶᛱᛱᛸ.ᲁᛵᲀᛵ(r6, r61);
                    ᲁᛸᛵᛴ.ᲇᲈᛱᛵ(ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᛲᛵᲁᛷ.ᛵᲇᛴᲇ));
                    ᲁᛸᛵᛴ.ᲇᲈᛱᛵ(ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᛲᛵᲁᛷ.ᛸᛴᲈᛳ));
                    ᛴᛸᛳᛶ.ᲇᛸᛵᛶ(r6, r61);
                    accessibilityNodeInfo.setPaneTitle((CharSequence) ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᛲᛵᲁᛷ.ᛸᛲᛵᲁ));
                    if (ᛳᛲᛵᲁ.ᲇᛸᛵᛶ(r61)) {
                        r5 = (ᛵᲈᛲᛴ) ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᲈᛸᲇᲈ.ᛸᛳᛶᲁ);
                        if (r5 != null) {
                            r6.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(262144, r5.ᛶᛴᛵᲁ));
                        }
                        r13 = (ᛵᲈᛲᛴ) ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᲈᛸᲇᲈ.ᲁᛵᲀᛵ);
                        if (r13 != null) {
                            r6.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(524288, r13.ᛶᛴᛵᲁ));
                        }
                        r14 = (ᛵᲈᛲᛴ) ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᲈᛸᲇᲈ.ᲈᛶᛱᛳ);
                        if (r14 != null) {
                            r6.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(1048576, r14.ᛶᛴᛵᲁ));
                        }
                        r15 = ᲈᛸᲇᲈ.ᛸᛴᲈᛳ;
                        if (r114.ᲇᛲᛲᛳ(r15)) {
                            list = (List) r63.ᲇᛲᛲᛳ(r15);
                            size = list.size();
                            r16 = ᛵᲇᛷᲁ.ᛴᛸᲁᛷ;
                            if (size < r16.ᲈᛵᲇᛶ) {
                                throw new IllegalStateException("Can't have more than " + r16.ᲈᛵᲇᛶ + " custom actions for one widget");
                            }
                            ᛶᛸᛷᲈ r68 = new ᛶᛸᛷᲈ(0);
                            ᲇᛷᛵᛴ r118 = ᲁᲀᲇᲀ.ᛶᛴᛵᲁ;
                            ᲇᛷᛵᛴ r119 = new ᲇᛷᛵᛴ();
                            r17 = r36;
                            if (ᛵᛳᲁᲈ.ᛶᛴᛵᲁ(r17.ᲁᲈᲁᛶ, i, r17.ᛴᛱᛲᛵ) >= 0) {
                                iArr = r16.ᛶᛴᛵᲁ;
                                i4 = r16.ᲈᛵᲇᛶ;
                                iArrCopyOf = new int[16];
                                i5 = 0;
                                i6 = 0;
                                while (i5 < i4) {
                                    int i38 = iArr[i5];
                                    int i39 = i4;
                                    i7 = i6 + 1;
                                    int i40 = i5;
                                    if (iArrCopyOf.length < i7) {
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, Math.max(i7, (iArrCopyOf.length * 3) / 2));
                                    }
                                    iArrCopyOf[i6] = i38;
                                    i5 = i40 + 1;
                                    i6 = i7;
                                    i4 = i39;
                                }
                                arrayList3 = new ArrayList();
                                if (list.size() <= 0) {
                                    ᲁᛸᛵᛴ.ᲇᲈᛱᛵ(list.get(0));
                                    throw null;
                                }
                                if (arrayList3.size() > 0) {
                                    ᲁᛸᛵᛴ.ᲇᲈᛱᛵ(arrayList3.get(0));
                                    if (i6 > 0) {
                                        int i41 = iArrCopyOf[0];
                                        throw null;
                                    }
                                    ᲀᛵᛴᛶ.ᛶᲈᛸ("Index must be between 0 and size");
                                    throw null;
                                }
                            } else if (list.size() > 0) {
                                ᲁᛸᛵᛴ.ᲇᲈᛱᛵ(list.get(0));
                                r16.ᲈᛵᲇᛶ(0);
                                throw null;
                            }
                            r7.ᲈᛶᛱᛳ.ᲈᛵᲇᛶ(i, r68);
                            r17.ᲈᛵᲇᛶ(i, r119);
                        }
                    }
                    accessibilityNodeInfo.setScreenReaderFocusable(ᛳᛲᛵᲁ.ᛸᛳᛶᲁ(r61, resources4));
                    i2 = r7.ᛱᛸᛷᛸ.ᛸᛲᛵᲁ(i);
                    if (i2 != -1) {
                        ᛳᛴᛱᛸ.ᛱᛸᛷᛸ(r3.getAndroidViewsHandler$ui(), i2);
                        r1 = r3;
                        accessibilityNodeInfo.setTraversalBefore(r1, i2);
                        r7.ᲀᛵᛵᲁ(i, r6, r7.ᲀᲈᛳᲁ, null);
                    } else {
                        r1 = r3;
                    }
                    i3 = r7.ᲇᛵᲀᛷ.ᛸᛲᛵᲁ(i);
                    if (i3 != -1) {
                        ᛳᛴᛱᛸ.ᛱᛸᛷᛸ(r1.getAndroidViewsHandler$ui(), i3);
                    }
                    str2 = (String) ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᲀᲁᲁᛲ.ᲈᛵᲇᛶ);
                    if (str2 != null) {
                        return r6;
                    }
                    r6.ᛲᛲᛸᲈ(str2);
                    return r6;
                }
                r7 = r33;
                r6 = r37;
                z = true;
                accessibilityNodeInfo.setVisibleToUser(ᲁᛱᛶᛷ.ᛸᛴᲈᛳ(r61) ^ z);
                if (r61.ᲁᛱᲇᛳ()) {
                    r8 = r61.ᲁᲈᛳᛸ();
                } else {
                    r8 = r61;
                }
                r9 = r8.ᛶᛲᲁᲀ();
                if (r9.ᛶᛴᛵᲁ >= r9.ᲇᛲᛲᛳ) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (r9.ᲈᛵᲇᛶ >= r9.ᛸᛲᛵᲁ) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z2 | z3) {
                    accessibilityNodeInfo.setVisibleToUser(false);
                }
                obj = r114.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛷᲈᛸᲀ);
                if (obj == null) {
                    obj = null;
                }
                if (obj == null) {
                    ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                    return null;
                }
                accessibilityNodeInfo.setClickable(false);
                obj2 = r114.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᲈᛵᲇᛶ);
                if (obj2 == null) {
                    obj2 = null;
                }
                r10 = (ᛵᲈᛲᛴ) obj2;
                if (r10 != null) {
                    obj7 = r114.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛶᲈᛸ);
                    if (obj7 == null) {
                        obj7 = null;
                    }
                    ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj7, bool2);
                    accessibilityNodeInfo.setClickable(true);
                    if (ᛳᛲᛵᲁ.ᲇᛸᛵᛶ(r61)) {
                        r6.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(null, 16, r10.ᛶᛴᛵᲁ, null));
                    }
                }
                accessibilityNodeInfo.setLongClickable(false);
                obj3 = r114.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᲇᛲᛲᛳ);
                if (obj3 == null) {
                    obj3 = null;
                }
                r11 = (ᛵᲈᛲᛴ) obj3;
                if (r11 != null) {
                    accessibilityNodeInfo.setLongClickable(true);
                    if (ᛳᛲᛵᲁ.ᲇᛸᛵᛶ(r61)) {
                        r6.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(null, 32, r11.ᛶᛴᛵᲁ, null));
                    }
                }
                obj4 = r114.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᛲᛴᲁᛷ);
                if (obj4 == null) {
                    obj4 = null;
                }
                r12 = (ᛵᲈᛲᛴ) obj4;
                if (r12 != null) {
                    r6.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(null, 16384, r12.ᛶᛴᛵᲁ, null));
                }
                if (ᛳᛲᛵᲁ.ᲇᛸᛵᛶ(r61)) {
                    obj6 = r114.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᲀᛵᛵᲁ);
                    if (obj6 == null) {
                        obj6 = null;
                    }
                    r24 = (ᛵᲈᛲᛴ) obj6;
                    if (r24 != null) {
                        r6.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(null, 2097152, r24.ᛶᛴᛵᲁ, null));
                    }
                    r25 = (ᛵᲈᛲᛴ) ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᲈᛸᲇᲈ.ᲁᛱᲇᛳ);
                    if (r25 != null) {
                        r6.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(R.id.accessibilityActionImeEnter, r25.ᛶᛴᛵᲁ));
                    }
                    r26 = (ᛵᲈᛲᛴ) ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᲈᛸᲇᲈ.ᲇᲈᛱᛵ);
                    if (r26 != null) {
                        r6.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(65536, r26.ᛶᛴᛵᲁ));
                    }
                    r27 = (ᛵᲈᛲᛴ) ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᲈᛸᲇᲈ.ᛵᛷᛶ);
                    if (r27 != null) {
                        clipboardManager = r3.getClipboardManager();
                        clipboardManager2 = clipboardManager.ᲈᛵᲇᛶ;
                        if (clipboardManager2 == null) {
                            clipboardManager2 = (ClipboardManager) clipboardManager.ᛶᛴᛵᲁ.getSystemService("clipboard");
                            clipboardManager.ᲈᛵᲇᛶ = clipboardManager2;
                        }
                        primaryClipDescription = clipboardManager2.getPrimaryClipDescription();
                        if (primaryClipDescription != null) {
                            zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                        } else {
                            zHasMimeType = false;
                        }
                        if (zHasMimeType) {
                            r6.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(32768, r27.ᛶᛴᛵᲁ));
                        }
                    }
                }
                str = ᛵᲇᛷᲁ.ᲁᛵᲀᛵ(r61);
                if (str != null) {
                    accessibilityNodeInfoObtain.setTextSelection(r7.ᛵᛷᛶ(r61), r7.ᲇᲈᛱᛵ(r61));
                    r21 = (ᛵᲈᛲᛴ) ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᲈᛸᲇᲈ.ᛸᛳᛱᛷ);
                    if (r21 != null) {
                        str3 = r21.ᛶᛴᛵᲁ;
                    } else {
                        str3 = null;
                    }
                    r6.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(131072, str3));
                    r6.ᛶᛴᛵᲁ(256);
                    r6.ᛶᛴᛵᲁ(512);
                    accessibilityNodeInfo.setMovementGranularities(11);
                    list3 = (List) ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᛲᛵᲁᛷ.ᛶᛴᛵᲁ);
                    if (list3 != null) {
                        r22 = r61.ᲇᛲᛲᛳ.ᛸᛳᛶᲁ();
                        while (true) {
                            if (r22 == null) {
                                r22 = null;
                                break;
                            }
                            r110 = r22.ᛵᲇᛴᲇ();
                            if (r110 == null) {
                            }
                            r22 = r22.ᛸᛳᛶᲁ();
                        }
                        if (r22 == null) {
                            accessibilityNodeInfo.setMovementGranularities(accessibilityNodeInfoObtain.getMovementGranularities() | 20);
                        } else {
                            r23 = r22.ᛵᲇᛴᲇ();
                            if (r23 != null) {
                                obj5 = r23.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(r67);
                                if (obj5 == null) {
                                    obj5 = null;
                                }
                                z4 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj5, bool2);
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                accessibilityNodeInfo.setMovementGranularities(accessibilityNodeInfoObtain.getMovementGranularities() | 20);
                            }
                        }
                    } else {
                        r22 = r61.ᲇᛲᛲᛳ.ᛸᛳᛶᲁ();
                        while (true) {
                            if (r22 == null) {
                                r22 = null;
                                break;
                            }
                            r110 = r22.ᛵᲇᛴᲇ();
                            if (r110 == null) {
                            }
                            r22 = r22.ᛸᛳᛶᲁ();
                        }
                        if (r22 == null) {
                            accessibilityNodeInfo.setMovementGranularities(accessibilityNodeInfoObtain.getMovementGranularities() | 20);
                        } else {
                            r23 = r22.ᛵᲇᛴᲇ();
                            if (r23 != null) {
                                obj5 = r23.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(r67);
                                if (obj5 == null) {
                                    obj5 = null;
                                }
                                z4 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj5, bool2);
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                accessibilityNodeInfo.setMovementGranularities(accessibilityNodeInfoObtain.getMovementGranularities() | 20);
                            }
                        }
                    }
                }
                arrayList = new ArrayList();
                arrayList.add("androidx.compose.ui.semantics.id");
                charSequence = r6.ᛴᛱᛲᛵ();
                if (charSequence != null) {
                    arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                }
                if (r114.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᲇᲈᛷᲈ)) {
                    arrayList.add("androidx.compose.ui.semantics.testTag");
                }
                if (r114.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᲇᛱᲈᛵ)) {
                    arrayList.add("androidx.compose.ui.semantics.shapeType");
                    arrayList.add("androidx.compose.ui.semantics.shapeRect");
                    arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                    arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                }
                accessibilityNodeInfoObtain.setAvailableExtraData(arrayList);
                r4 = (ᲀᛳᛷᲈ) ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᛲᛵᲁᛷ.ᲇᛲᛲᛳ);
                if (r4 != null) {
                    r20 = ᲈᛸᲇᲈ.ᲁᲈᲁᛶ;
                    if (r114.ᲇᛲᛲᛳ(r20)) {
                        r6.ᛲᛲᛸᲈ("android.widget.SeekBar");
                    } else {
                        r6.ᛲᛲᛸᲈ("android.widget.ProgressBar");
                    }
                    if (r4 != ᲀᛳᛷᲈ.ᲈᛵᲇᛶ) {
                        accessibilityNodeInfoObtain.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, 0.0f, 0.0f, 0.0f));
                    }
                    if (r114.ᲇᛲᛲᛳ(r20)) {
                        ᛳᛲᛵᲁ.ᲇᛸᛵᛶ(r61);
                    }
                }
                if (ᛳᛲᛵᲁ.ᲇᛸᛵᛶ(r61)) {
                    r6.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(R.id.accessibilityActionSetProgress, r19.ᛶᛴᛵᲁ));
                }
                ᲁᛸᛵᛴ.ᲇᲈᛱᛵ(ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r61.ᛷᲈᛸᲀ(), ᛲᛵᲁᛷ.ᛴᛱᛲᛵ));
                arrayList2 = new ArrayList();
                if (ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r61.ᛷᲈᛸᲀ(), ᛲᛵᲁᛷ.ᲇᛸᛵᛶ) != null) {
                    list2 = r61.ᛸᛳᛱᛷ((4 & 1) != 0 ? !r61.ᲈᛵᲇᛶ : false, (4 & 2) == 0);
                    size4 = list2.size();
                    while (i8 < size4) {
                        r18 = (ᛵᛲᛸ) list2.get(i8);
                        if (r18.ᛷᲈᛸᲀ().ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᛶᲈᛸ)) {
                            arrayList2.add(r18);
                        }
                    }
                }
                if (!arrayList2.isEmpty()) {
                    if (ᛶᛱᛱᛸ.ᛸᛲᛵᲁ(arrayList2)) {
                        size3 = arrayList2.size();
                        size2 = 1;
                    } else {
                        size2 = arrayList2.size();
                        size3 = 1;
                    }
                    accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size2, size3, false, 0));
                }
                ᛶᛱᛱᛸ.ᲁᛵᲀᛵ(r6, r61);
                ᲁᛸᛵᛴ.ᲇᲈᛱᛵ(ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᛲᛵᲁᛷ.ᛵᲇᛴᲇ));
                ᲁᛸᛵᛴ.ᲇᲈᛱᛵ(ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᛲᛵᲁᛷ.ᛸᛴᲈᛳ));
                ᛴᛸᛳᛶ.ᲇᛸᛵᛶ(r6, r61);
                accessibilityNodeInfo.setPaneTitle((CharSequence) ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᛲᛵᲁᛷ.ᛸᛲᛵᲁ));
                if (ᛳᛲᛵᲁ.ᲇᛸᛵᛶ(r61)) {
                    r5 = (ᛵᲈᛲᛴ) ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᲈᛸᲇᲈ.ᛸᛳᛶᲁ);
                    if (r5 != null) {
                        r6.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(262144, r5.ᛶᛴᛵᲁ));
                    }
                    r13 = (ᛵᲈᛲᛴ) ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᲈᛸᲇᲈ.ᲁᛵᲀᛵ);
                    if (r13 != null) {
                        r6.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(524288, r13.ᛶᛴᛵᲁ));
                    }
                    r14 = (ᛵᲈᛲᛴ) ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᲈᛸᲇᲈ.ᲈᛶᛱᛳ);
                    if (r14 != null) {
                        r6.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(1048576, r14.ᛶᛴᛵᲁ));
                    }
                    r15 = ᲈᛸᲇᲈ.ᛸᛴᲈᛳ;
                    if (r114.ᲇᛲᛲᛳ(r15)) {
                        list = (List) r63.ᲇᛲᛲᛳ(r15);
                        size = list.size();
                        r16 = ᛵᲇᛷᲁ.ᛴᛸᲁᛷ;
                        if (size < r16.ᲈᛵᲇᛶ) {
                            throw new IllegalStateException("Can't have more than " + r16.ᲈᛵᲇᛶ + " custom actions for one widget");
                        }
                        ᛶᛸᛷᲈ r69 = new ᛶᛸᛷᲈ(0);
                        ᲇᛷᛵᛴ r1110 = ᲁᲀᲇᲀ.ᛶᛴᛵᲁ;
                        ᲇᛷᛵᛴ r1111 = new ᲇᛷᛵᛴ();
                        r17 = r36;
                        if (ᛵᛳᲁᲈ.ᛶᛴᛵᲁ(r17.ᲁᲈᲁᛶ, i, r17.ᛴᛱᛲᛵ) >= 0) {
                            iArr = r16.ᛶᛴᛵᲁ;
                            i4 = r16.ᲈᛵᲇᛶ;
                            iArrCopyOf = new int[16];
                            i5 = 0;
                            i6 = 0;
                            while (i5 < i4) {
                                int i310 = iArr[i5];
                                int i311 = i4;
                                i7 = i6 + 1;
                                int i42 = i5;
                                if (iArrCopyOf.length < i7) {
                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, Math.max(i7, (iArrCopyOf.length * 3) / 2));
                                }
                                iArrCopyOf[i6] = i310;
                                i5 = i42 + 1;
                                i6 = i7;
                                i4 = i311;
                            }
                            arrayList3 = new ArrayList();
                            if (list.size() <= 0) {
                                ᲁᛸᛵᛴ.ᲇᲈᛱᛵ(list.get(0));
                                throw null;
                            }
                            if (arrayList3.size() > 0) {
                                ᲁᛸᛵᛴ.ᲇᲈᛱᛵ(arrayList3.get(0));
                                if (i6 > 0) {
                                    int i43 = iArrCopyOf[0];
                                    throw null;
                                }
                                ᲀᛵᛴᛶ.ᛶᲈᛸ("Index must be between 0 and size");
                                throw null;
                            }
                        } else if (list.size() > 0) {
                            ᲁᛸᛵᛴ.ᲇᲈᛱᛵ(list.get(0));
                            r16.ᲈᛵᲇᛶ(0);
                            throw null;
                        }
                        r7.ᲈᛶᛱᛳ.ᲈᛵᲇᛶ(i, r69);
                        r17.ᲈᛵᲇᛶ(i, r1111);
                    }
                }
                accessibilityNodeInfo.setScreenReaderFocusable(ᛳᛲᛵᲁ.ᛸᛳᛶᲁ(r61, resources4));
                i2 = r7.ᛱᛸᛷᛸ.ᛸᛲᛵᲁ(i);
                if (i2 != -1) {
                    ᛳᛴᛱᛸ.ᛱᛸᛷᛸ(r3.getAndroidViewsHandler$ui(), i2);
                    r1 = r3;
                    accessibilityNodeInfo.setTraversalBefore(r1, i2);
                    r7.ᲀᛵᛵᲁ(i, r6, r7.ᲀᲈᛳᲁ, null);
                } else {
                    r1 = r3;
                }
                i3 = r7.ᲇᛵᲀᛷ.ᛸᛲᛵᲁ(i);
                if (i3 != -1) {
                    ᛳᛴᛱᛸ.ᛱᛸᛷᛸ(r1.getAndroidViewsHandler$ui(), i3);
                }
                str2 = (String) ᛳᲁᛲᲁ.ᛲᛴᲁᛷ(r63, ᲀᲁᲁᛲ.ᲈᛵᲇᛶ);
                if (str2 != null) {
                    return r6;
                }
                r6.ᛲᛲᛸᲈ(str2);
                return r6;
            }
            if (!accessibilityManager.isEnabled()) {
                return new ᛴᛲᲈᲇ(AccessibilityNodeInfo.obtain());
            }
        } else if (!accessibilityManager.isEnabled()) {
            return new ᛴᛲᲈᲇ(AccessibilityNodeInfo.obtain());
        }
        return null;
    }
}
