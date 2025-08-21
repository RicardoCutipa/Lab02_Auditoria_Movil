package com.bytedance.sdk.openadsdk.core.seu;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.NP.lc;
import com.bytedance.sdk.openadsdk.core.model.AJB;
import com.bytedance.sdk.openadsdk.utils.jio;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class dZO extends com.bytedance.sdk.openadsdk.core.NP.EW {
    public dZO(@NonNull Context context, @NonNull com.bytedance.sdk.openadsdk.core.model.UtC utC, @NonNull String str, int i) {
        super(context, utC, str, i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.NP.NP
    public com.bytedance.sdk.openadsdk.core.model.AJB EW(float f, float f2, float f3, float f4, SparseArray<lc.EW> sparseArray, long j, long j2, View view, View view2, String str, float f5, int i, float f6, int i2, JSONObject jSONObject, JSONObject jSONObject2) {
        float f7;
        float f8;
        float f9;
        float f10;
        int i3;
        int i4;
        long j3;
        long j4;
        char c;
        char c2;
        int i5;
        int i6;
        int[] EW = jio.EW(view);
        int i7 = 0;
        if (EW == null || EW.length != 2) {
            f7 = f;
            f8 = f2;
            f9 = f3;
            f10 = f4;
            i3 = 0;
            i4 = 0;
        } else {
            i3 = EW[0];
            i4 = EW[1];
            if (this.fg == 0) {
                f10 = (jio.lc(this.Zd, f4) + i4) - 0.5f;
                f9 = (jio.lc(this.Zd, f3) + i3) - 0.5f;
                f7 = (jio.lc(this.Zd, f) + i3) - 0.5f;
                f8 = (jio.lc(this.Zd, f2) + i4) - 0.5f;
            } else {
                f7 = f;
                f8 = f2;
                f9 = f3;
                f10 = f4;
            }
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        com.bytedance.sdk.openadsdk.core.model.Wd wd = this.oA;
        if (wd != null) {
            j3 = wd.oA;
            j4 = wd.bTk;
            if (this.fg == 0) {
                iArr[0] = jio.lc(this.Zd, wd.oIF) + i3;
                iArr[1] = jio.lc(this.Zd, this.oA.dZO) + i4;
                i5 = jio.lc(this.Zd, this.oA.seu);
                i6 = jio.lc(this.Zd, this.oA.AJB);
                c = 0;
                c2 = 1;
            } else {
                c = 0;
                iArr[0] = wd.oIF;
                c2 = 1;
                iArr[1] = wd.dZO;
                i5 = wd.seu;
                i6 = wd.AJB;
            }
            iArr2[c] = i5;
            iArr2[c2] = i6;
            if (i5 == 0 && i6 == 0 && view2 != null) {
                iArr = jio.EW(view2);
                iArr2 = jio.lc(view2);
            }
            i7 = 0;
        } else {
            j3 = j;
            j4 = j2;
        }
        this.fg = i7;
        return new AJB.EW().bTk(f7).oA(f8).Zd(f9).lc(f10).NP(j3).EW(j4).NP(EW).EW(iArr).lc(jio.lc(view)).Zd(iArr2).Zd(this.PVN).oA(this.MsH).bTk(this.KW).NP(com.bytedance.sdk.openadsdk.core.seu.NP().EW() ? 1 : 2).EW(sparseArray).EW(str).EW(f5).lc(i).NP(f6).EW(i2).EW(jSONObject).NP(jSONObject2).EW();
    }

    public void EW(com.bytedance.sdk.openadsdk.core.model.Wd wd) {
        this.oA = wd;
    }
}
