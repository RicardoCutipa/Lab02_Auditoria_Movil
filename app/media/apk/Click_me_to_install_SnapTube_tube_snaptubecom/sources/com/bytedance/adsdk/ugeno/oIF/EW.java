package com.bytedance.adsdk.ugeno.oIF;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.view.ViewCompat;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes.dex */
public class EW {

    /* renamed from: com.bytedance.adsdk.ugeno.oIF.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0096EW {
        public GradientDrawable.Orientation EW;
        public int[] NP;
        public float[] lc;
    }

    public static int EW(String str) {
        return EW(str, (int) ViewCompat.MEASURED_STATE_MASK);
    }

    public static C0096EW NP(String str) {
        int indexOf;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String substring = str.substring(str.indexOf("(") + 1, str.lastIndexOf(")"));
            if (TextUtils.isEmpty(substring)) {
                return null;
            }
            int EW = EW(substring, '%');
            int indexOf2 = substring.indexOf(RequestTimeModel.DELIMITER);
            String substring2 = substring.substring(0, indexOf2);
            C0096EW c0096ew = new C0096EW();
            c0096ew.EW = Zd(substring2);
            String substring3 = substring.substring(indexOf2 + 1);
            int[] iArr = new int[EW];
            float[] fArr = new float[EW];
            for (int i = 0; i < EW; i++) {
                int indexOf3 = substring3.indexOf("%");
                String trim = substring3.substring(0, indexOf3 + 1).trim();
                if (trim.contains("rgba")) {
                    indexOf = trim.indexOf(")");
                } else {
                    indexOf = trim.indexOf(" ");
                }
                int i2 = indexOf + 1;
                iArr[i] = EW(trim.substring(0, i2).trim());
                fArr[i] = lc.EW(trim.substring(i2, trim.indexOf("%")).trim(), 0.0f) / 100.0f;
                int i3 = indexOf3 + 2;
                if (substring3.length() <= i3) {
                    break;
                }
                substring3 = substring3.substring(i3);
            }
            if (EW < 2) {
                return null;
            }
            c0096ew.NP = iArr;
            c0096ew.lc = fArr;
            return c0096ew;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static GradientDrawable.Orientation Zd(String str) {
        int parseInt;
        try {
            if (str.contains("deg")) {
                parseInt = Integer.parseInt(str.substring(0, str.length() - 3).trim());
            } else {
                parseInt = Integer.parseInt(str);
            }
            if (parseInt == 90) {
                return GradientDrawable.Orientation.LEFT_RIGHT;
            }
            if (parseInt == 180) {
                return GradientDrawable.Orientation.TOP_BOTTOM;
            }
            if (parseInt == 270) {
                return GradientDrawable.Orientation.RIGHT_LEFT;
            }
            if (parseInt == 135) {
                return GradientDrawable.Orientation.TL_BR;
            }
            if (parseInt == 45) {
                return GradientDrawable.Orientation.BL_TR;
            }
            return GradientDrawable.Orientation.BOTTOM_TOP;
        } catch (Exception unused) {
            return GradientDrawable.Orientation.LEFT_RIGHT;
        }
    }

    public static boolean lc(String str) {
        if (TextUtils.isEmpty(str) || !str.startsWith("linear-gradient")) {
            return false;
        }
        return true;
    }

    public static int EW(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        if (str.equals("transparent")) {
            return 0;
        }
        if (str.charAt(0) == '#' && str.length() == 4) {
            StringBuilder sb = new StringBuilder("#");
            char[] charArray = str.toCharArray();
            for (int i2 = 1; i2 < charArray.length; i2++) {
                sb.append(charArray[i2]);
                sb.append(charArray[i2]);
            }
            return Color.parseColor(sb.toString());
        } else if (str.charAt(0) == '#' && str.length() == 7) {
            return Color.parseColor(str);
        } else {
            if (str.charAt(0) == '#' && str.length() == 9) {
                return Color.parseColor(str);
            }
            if (str.startsWith("rgba")) {
                String[] split = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(RequestTimeModel.DELIMITER);
                if (split == null || split.length != 4) {
                    return i;
                }
                return (((int) ((Float.parseFloat(split[3]) * 255.0f) + 0.5f)) << 24) | (((int) Float.parseFloat(split[0])) << 16) | (((int) Float.parseFloat(split[1])) << 8) | ((int) Float.parseFloat(split[2]));
            }
            return ViewCompat.MEASURED_STATE_MASK;
        }
    }

    public static int EW(String str, char c) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) == c) {
                i++;
            }
        }
        return i;
    }

    public static int EW(int i, int i2) {
        if (i2 < 0 || i2 > 255) {
            Log.e("ColorUtils", "alpha must be between 0 and 255. ");
            i2 = 255;
        }
        return (i & ViewCompat.MEASURED_SIZE_MASK) | (i2 << 24);
    }
}
