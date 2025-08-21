package com.bytedance.adsdk.ugeno.EW.NP;

import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
/* loaded from: classes.dex */
public abstract class EW {
    protected Context EW;
    protected String NP;
    protected com.bytedance.adsdk.ugeno.EW.Zd Zd;
    protected Map<Float, String> lc;
    protected com.bytedance.adsdk.ugeno.NP.lc oIF;
    protected List<PropertyValuesHolder> bTk = new ArrayList();
    protected List<Keyframe> oA = new ArrayList();

    public EW(Context context, com.bytedance.adsdk.ugeno.NP.lc lcVar, String str, Map<Float, String> map) {
        this.EW = context;
        this.NP = str;
        this.lc = map;
        this.Zd = com.bytedance.adsdk.ugeno.EW.Zd.EW(this.NP);
        this.oIF = lcVar;
    }

    public abstract void EW(float f, String str);

    public boolean EW() {
        Map<Float, String> map = this.lc;
        if (map == null || map.size() <= 0) {
            return false;
        }
        return this.lc.containsKey(Float.valueOf(0.0f));
    }

    public abstract void NP();

    public void Zd() {
        Map<Float, String> map = this.lc;
        if (map != null && map.size() > 0) {
            if (!EW()) {
                NP();
            }
            for (Map.Entry<Float, String> entry : this.lc.entrySet()) {
                if (entry != null) {
                    EW(entry.getKey().floatValue() / 100.0f, entry.getValue());
                }
            }
            lc();
        }
    }

    public abstract TypeEvaluator bTk();

    public void lc() {
        Map<Float, String> map = this.lc;
        if (map != null && map.size() > 0) {
            Map<Float, String> map2 = this.lc;
            if (map2 instanceof TreeMap) {
                Float f = (Float) ((TreeMap) map2).lastKey();
                if (f.floatValue() != 100.0f) {
                    EW(100.0f, this.lc.get(f));
                }
            }
        }
    }

    public List<PropertyValuesHolder> oA() {
        String NP = this.Zd.NP();
        Zd();
        PropertyValuesHolder ofKeyframe = PropertyValuesHolder.ofKeyframe(NP, (Keyframe[]) this.oA.toArray(new Keyframe[0]));
        TypeEvaluator bTk = bTk();
        if (bTk != null) {
            ofKeyframe.setEvaluator(bTk);
        }
        this.bTk.add(ofKeyframe);
        return this.bTk;
    }
}
