package com.bytedance.adsdk.ugeno.EW.NP;

import android.animation.ArgbEvaluator;
import android.animation.IntEvaluator;
import android.animation.Keyframe;
import android.animation.TypeEvaluator;
import android.content.Context;
import java.util.TreeMap;
/* loaded from: classes.dex */
public class lc extends EW {
    public lc(Context context, com.bytedance.adsdk.ugeno.NP.lc lcVar, String str, TreeMap<Float, String> treeMap) {
        super(context, lcVar, str, treeMap);
    }

    @Override // com.bytedance.adsdk.ugeno.EW.NP.EW
    public void EW(float f, String str) {
        Keyframe ofInt;
        if (this.Zd == com.bytedance.adsdk.ugeno.EW.Zd.BACKGROUND_COLOR) {
            ofInt = Keyframe.ofInt(f, com.bytedance.adsdk.ugeno.oIF.EW.EW(str));
        } else {
            ofInt = Keyframe.ofInt(f, com.bytedance.adsdk.ugeno.oIF.lc.EW(str, 0));
        }
        this.oA.add(ofInt);
    }

    @Override // com.bytedance.adsdk.ugeno.EW.NP.EW
    public void NP() {
        if (this.Zd == com.bytedance.adsdk.ugeno.EW.Zd.BACKGROUND_COLOR) {
            this.oA.add(Keyframe.ofInt(0.0f, this.oIF.jio()));
        }
    }

    @Override // com.bytedance.adsdk.ugeno.EW.NP.EW
    public TypeEvaluator bTk() {
        if (this.Zd == com.bytedance.adsdk.ugeno.EW.Zd.BACKGROUND_COLOR) {
            return new ArgbEvaluator();
        }
        return new IntEvaluator();
    }
}
