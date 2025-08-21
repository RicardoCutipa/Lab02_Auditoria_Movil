package com.bytedance.sdk.component.adexpress.dynamic.oA;

import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.oA.NP;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class YB {
    private static final Set<String> EW = Collections.unmodifiableSet(new HashSet(Arrays.asList("dislike", "close", "close-fill", "webview-close")));
    private static String NP;

    /* JADX WARN: Can't wrap try/catch for region: R(9:(3:179|(1:182)|183)(2:208|(1:210)(5:211|185|(5:195|196|197|(3:199|(1:205)(1:202)|203)|206)|193|194))|184|185|(3:187|189|191)|195|196|197|(0)|206) */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0485 A[Catch: Exception -> 0x0497, TryCatch #1 {Exception -> 0x0497, blocks: (B:218:0x047a, B:220:0x0485, B:225:0x048f), top: B:273:0x047a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.sdk.component.adexpress.dynamic.oA.NP.lc EW(java.lang.String r24, java.lang.String r25, java.lang.String r26, boolean r27, boolean r28, int r29, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO r30, double r31, int r33, double r34, java.lang.String r36, com.bytedance.sdk.component.adexpress.NP.dms r37) {
        /*
            Method dump skipped, instructions count: 1352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.oA.YB.EW(java.lang.String, java.lang.String, java.lang.String, boolean, boolean, int, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO, double, int, double, java.lang.String, com.bytedance.sdk.component.adexpress.NP.dms):com.bytedance.sdk.component.adexpress.dynamic.oA.NP$lc");
    }

    public static double NP(String str) {
        try {
            return Double.parseDouble(new JSONObject(str).optString(TtmlNode.ATTR_TTS_FONT_SIZE));
        } catch (Throwable unused) {
            return 0.0d;
        }
    }

    public static int[] NP(String str, float f, boolean z) {
        try {
            TextView textView = new TextView(com.bytedance.sdk.component.adexpress.Zd.EW());
            textView.setTextSize(f);
            textView.setText(str);
            textView.setIncludeFontPadding(false);
            if (z) {
                textView.setSingleLine();
            }
            textView.measure(-2, -2);
            return new int[]{textView.getMeasuredWidth() + 2, textView.getMeasuredHeight() + 2};
        } catch (Exception unused) {
            return new int[]{0, 0};
        }
    }

    public static boolean NP() {
        return !TextUtils.isEmpty(NP);
    }

    public static String EW(String str) {
        String[] split;
        return (TextUtils.isEmpty(str) || (split = str.split("adx:")) == null || split.length < 2) ? "" : split[1];
    }

    private static NP.lc EW(NP.lc lcVar, String str, String str2, String str3) {
        if (str.contains("union")) {
            lcVar.EW = 0.0f;
            lcVar.NP = 0.0f;
        } else {
            if (TextUtils.isEmpty(str3)) {
                str3 = EW(str);
            }
            if (TextUtils.isEmpty(str3)) {
                lcVar.EW = 0.0f;
                lcVar.NP = 0.0f;
            } else {
                return EW(str3, str2);
            }
        }
        return lcVar;
    }

    public static NP.lc EW(String str, String str2) {
        return EW(str, str2, false);
    }

    public static NP.lc EW(String str, String str2, boolean z) {
        NP.lc lcVar = new NP.lc();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            int[] EW2 = EW(str, (float) NP(str2), z);
            lcVar.EW = EW2[0];
            lcVar.NP = EW2[1];
            if (jSONObject.optDouble("lineHeight", 1.0d) == 0.0d) {
                lcVar.NP = 0.0f;
            }
        } catch (Exception unused) {
        }
        return lcVar;
    }

    public static int[] EW(String str, float f, boolean z) {
        int[] NP2 = NP(str, f, z);
        return new int[]{com.bytedance.sdk.component.adexpress.Zd.dZO.NP(com.bytedance.sdk.component.adexpress.Zd.EW(), NP2[0]), com.bytedance.sdk.component.adexpress.Zd.dZO.NP(com.bytedance.sdk.component.adexpress.Zd.EW(), NP2[1])};
    }

    public static String EW() {
        return NP;
    }
}
