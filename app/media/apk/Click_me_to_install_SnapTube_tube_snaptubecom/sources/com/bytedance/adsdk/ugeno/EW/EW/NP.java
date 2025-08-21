package com.bytedance.adsdk.ugeno.EW.EW;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.Log;
import android.view.ViewGroup;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP extends EW {
    private static final int oIF = Color.parseColor("#7ed321");
    private int Zd;
    private Paint bTk;
    private int lc;
    private int oA;

    public NP(com.bytedance.adsdk.ugeno.NP.lc lcVar, JSONObject jSONObject) {
        super(lcVar, jSONObject);
        Paint paint = new Paint();
        this.bTk = paint;
        paint.setAntiAlias(true);
    }

    @Override // com.bytedance.adsdk.ugeno.EW.EW.EW
    public void EW(Canvas canvas) {
        try {
            if (this.NP.qcH() > 0.0f) {
                this.bTk.setColor(this.lc);
                this.bTk.setAlpha((int) ((1.0f - this.NP.qcH()) * 255.0f));
                ((ViewGroup) this.NP.seu().getParent()).setClipChildren(true);
                int i = this.Zd;
                int i2 = this.oA;
                canvas.drawCircle(i, i2, Math.min(i, i2) * 2 * this.NP.qcH(), this.bTk);
            }
        } catch (Throwable th) {
            Log.d("BaseEffectWrapper", "ripple animation error " + th.getMessage());
        }
    }

    @Override // com.bytedance.adsdk.ugeno.EW.EW.EW
    public void NP() {
        this.lc = com.bytedance.adsdk.ugeno.oIF.EW.EW(this.EW.optString(TtmlNode.ATTR_TTS_BACKGROUND_COLOR), oIF);
    }

    @Override // com.bytedance.adsdk.ugeno.EW.EW.EW
    public List<PropertyValuesHolder> lc() {
        PropertyValuesHolder ofFloat = PropertyValuesHolder.ofFloat(Zd(), 0.0f, 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(ofFloat);
        return arrayList;
    }

    @Override // com.bytedance.adsdk.ugeno.EW.EW.EW
    public void EW(int i, int i2) {
        this.Zd = i / 2;
        this.oA = i2 / 2;
    }
}
