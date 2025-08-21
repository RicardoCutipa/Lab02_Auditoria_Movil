package com.bytedance.adsdk.ugeno.EW.NP;

import android.animation.FloatEvaluator;
import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.oIF.dZO;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
/* loaded from: classes.dex */
public class Zd extends EW {
    private List<Keyframe> dZO;

    /* renamed from: com.bytedance.adsdk.ugeno.EW.NP.Zd$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] EW;

        static {
            int[] iArr = new int[com.bytedance.adsdk.ugeno.EW.Zd.values().length];
            EW = iArr;
            try {
                iArr[com.bytedance.adsdk.ugeno.EW.Zd.TRANSLATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                EW[com.bytedance.adsdk.ugeno.EW.Zd.SCALE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public Zd(Context context, com.bytedance.adsdk.ugeno.NP.lc lcVar, String str, Map<Float, String> map) {
        super(context, lcVar, str, map);
        this.dZO = new ArrayList();
    }

    @Override // com.bytedance.adsdk.ugeno.EW.NP.EW
    public void EW(float f, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() != 2) {
                return;
            }
            float optDouble = (float) jSONArray.optDouble(0);
            float optDouble2 = (float) jSONArray.optDouble(1);
            if (this.Zd == com.bytedance.adsdk.ugeno.EW.Zd.TRANSLATE) {
                optDouble = dZO.EW(this.EW, optDouble);
                optDouble2 = dZO.EW(this.EW, optDouble2);
            }
            this.oA.add(Keyframe.ofFloat(f, optDouble));
            this.dZO.add(Keyframe.ofFloat(f, optDouble2));
        } catch (JSONException unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.EW.NP.EW
    public void NP() {
        Keyframe ofFloat;
        Keyframe ofFloat2;
        int i = AnonymousClass1.EW[this.Zd.ordinal()];
        if (i != 1) {
            if (i != 2) {
                ofFloat = null;
                ofFloat2 = null;
            } else {
                ofFloat = Keyframe.ofFloat(0.0f, this.oIF.Wd());
                ofFloat2 = Keyframe.ofFloat(0.0f, this.oIF.Jjt());
            }
        } else {
            ofFloat = Keyframe.ofFloat(0.0f, this.oIF.ypP());
            ofFloat2 = Keyframe.ofFloat(0.0f, this.oIF.dms());
        }
        if (ofFloat != null) {
            this.oA.add(ofFloat);
        }
        if (ofFloat2 != null) {
            this.dZO.add(ofFloat2);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.EW.NP.EW
    public TypeEvaluator bTk() {
        return new FloatEvaluator();
    }

    @Override // com.bytedance.adsdk.ugeno.EW.NP.EW
    public List<PropertyValuesHolder> oA() {
        String NP = this.Zd.NP();
        Zd();
        PropertyValuesHolder ofKeyframe = PropertyValuesHolder.ofKeyframe(NP + "X", (Keyframe[]) this.oA.toArray(new Keyframe[0]));
        this.bTk.add(ofKeyframe);
        PropertyValuesHolder ofKeyframe2 = PropertyValuesHolder.ofKeyframe(NP + "Y", (Keyframe[]) this.dZO.toArray(new Keyframe[0]));
        this.bTk.add(ofKeyframe2);
        TypeEvaluator bTk = bTk();
        if (bTk != null) {
            ofKeyframe.setEvaluator(bTk);
            ofKeyframe2.setEvaluator(bTk);
        }
        return this.bTk;
    }
}
