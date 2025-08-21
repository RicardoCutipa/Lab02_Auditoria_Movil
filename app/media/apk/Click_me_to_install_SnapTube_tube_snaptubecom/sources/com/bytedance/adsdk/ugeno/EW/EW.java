package com.bytedance.adsdk.ugeno.EW;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import com.bytedance.adsdk.ugeno.EW.EW.EW;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    private com.bytedance.adsdk.ugeno.NP.lc EW;
    private NP NP;
    private Context Zd;
    private com.bytedance.adsdk.ugeno.EW.EW.EW bTk;
    private ValueAnimator lc;
    private int oA;

    public EW(Context context, com.bytedance.adsdk.ugeno.NP.lc lcVar, NP np) {
        this.EW = lcVar;
        this.NP = np;
        this.Zd = context;
    }

    public void EW() {
        ValueAnimator valueAnimator = this.lc;
        if (valueAnimator == null || this.oA == -2) {
            return;
        }
        valueAnimator.start();
    }

    public void NP() {
        ValueAnimator valueAnimator = this.lc;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public ValueAnimator lc() {
        com.bytedance.adsdk.ugeno.EW.NP.EW lcVar;
        NP np = this.NP;
        if (np == null || this.EW == null) {
            return null;
        }
        Map<String, TreeMap<Float, String>> NP = np.NP();
        ArrayList arrayList = new ArrayList();
        if (NP != null && !NP.isEmpty()) {
            for (Map.Entry<String, TreeMap<Float, String>> entry : NP.entrySet()) {
                if (entry != null) {
                    String key = entry.getKey();
                    String lc = Zd.EW(key).lc();
                    lc.hashCode();
                    char c = 65535;
                    switch (lc.hashCode()) {
                        case 104431:
                            if (lc.equals("int")) {
                                c = 0;
                                break;
                            }
                            break;
                        case 97526364:
                            if (lc.equals(AttributeType.FLOAT)) {
                                c = 1;
                                break;
                            }
                            break;
                        case 106845584:
                            if (lc.equals("point")) {
                                c = 2;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                            lcVar = new com.bytedance.adsdk.ugeno.EW.NP.lc(this.Zd, this.EW, key, entry.getValue());
                            break;
                        case 1:
                            lcVar = new com.bytedance.adsdk.ugeno.EW.NP.NP(this.Zd, this.EW, key, entry.getValue());
                            break;
                        case 2:
                            lcVar = new com.bytedance.adsdk.ugeno.EW.NP.Zd(this.Zd, this.EW, key, entry.getValue());
                            break;
                        default:
                            lcVar = null;
                            break;
                    }
                    if (lcVar != null) {
                        arrayList.addAll(lcVar.oA());
                    }
                }
            }
        }
        JSONObject EW = this.NP.EW();
        if (EW != null) {
            com.bytedance.adsdk.ugeno.EW.EW.EW EW2 = EW.C0087EW.EW(this.EW, EW);
            this.bTk = EW2;
            if (EW2 != null) {
                arrayList.addAll(EW2.lc());
            }
        }
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.EW.seu(), (PropertyValuesHolder[]) arrayList.toArray(new PropertyValuesHolder[0]));
        this.oA = lc.EW(this.NP.Zd());
        ofPropertyValuesHolder.setDuration(this.NP.lc());
        int i = this.oA;
        if (i != -2) {
            ofPropertyValuesHolder.setRepeatCount(i);
        }
        ofPropertyValuesHolder.setStartDelay(this.NP.bTk());
        ofPropertyValuesHolder.setRepeatMode(lc.EW(this.NP.oA()));
        ofPropertyValuesHolder.setInterpolator(lc.NP(this.NP.oIF()));
        this.lc = ofPropertyValuesHolder;
        return ofPropertyValuesHolder;
    }

    public void EW(Canvas canvas) {
        com.bytedance.adsdk.ugeno.EW.EW.EW ew = this.bTk;
        if (ew != null) {
            ew.EW(canvas);
        }
    }

    public void EW(int i, int i2) {
        com.bytedance.adsdk.ugeno.EW.EW.EW ew = this.bTk;
        if (ew != null) {
            ew.EW(i, i2);
        }
    }
}
