package com.bytedance.adsdk.ugeno.EW.EW;

import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.oIF.EW;
import com.bytedance.adsdk.ugeno.oIF.dZO;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Zd extends EW {
    private static final float Jjt;
    private static final float Mw;
    private static final float PS;
    private static final float Wd;
    private int AJB;
    private float UtC;
    private int YB;
    private Paint Zd;
    private EW.C0096EW bTk;
    private int dZO;
    private Path dms;
    private int lc;
    private Path oA;
    private int oIF;
    private float seu;
    private boolean ypP;

    static {
        float radians = (float) Math.toRadians(30.0d);
        Wd = radians;
        Jjt = (float) Math.tan(radians);
        Mw = (float) Math.cos(radians);
        PS = (float) Math.sin(radians);
    }

    public Zd(com.bytedance.adsdk.ugeno.NP.lc lcVar, JSONObject jSONObject) {
        super(lcVar, jSONObject);
        this.ypP = true;
        Paint paint = new Paint();
        this.Zd = paint;
        paint.setAntiAlias(true);
        this.oA = new Path();
        this.seu = this.NP.fg();
        this.dms = new Path();
    }

    @Override // com.bytedance.adsdk.ugeno.EW.EW.EW
    @SuppressLint({"DrawAllocation"})
    public void EW(Canvas canvas) {
        LinearGradient linearGradient;
        try {
            if (this.NP.kso() > 0.0f) {
                int i = this.AJB;
                float f = Jjt;
                float kso = (i + (i * f)) * this.NP.kso();
                this.dms.reset();
                this.dms.moveTo(kso, 0.0f);
                int i2 = this.YB;
                float f2 = kso - (i2 * f);
                this.dms.lineTo(f2, i2);
                this.dms.lineTo(f2 + this.lc, this.YB);
                this.dms.lineTo(this.lc + kso, 0.0f);
                this.dms.close();
                float f3 = this.UtC;
                float f4 = Mw * f3;
                float f5 = f3 * PS;
                if (this.ypP && this.bTk != null) {
                    linearGradient = new LinearGradient(kso, 0.0f, kso + f4, f5, this.bTk.NP, (float[]) null, Shader.TileMode.CLAMP);
                } else {
                    float f6 = kso + f4;
                    int i3 = this.dZO;
                    linearGradient = new LinearGradient(kso, 0.0f, f6, f5, new int[]{i3, this.oIF, i3}, (float[]) null, Shader.TileMode.CLAMP);
                }
                this.Zd.setShader(linearGradient);
                Path path = this.oA;
                if (path != null) {
                    canvas.clipPath(path, Region.Op.INTERSECT);
                }
                canvas.drawPath(this.dms, this.Zd);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.EW.EW.EW
    public void NP() {
        this.lc = (int) dZO.EW(this.NP.seu().getContext(), this.EW.optInt("shineWidth", 30));
        String str = "linear-gradient(90deg, rgba(255, 255, 255, 0), rgba(255, 255, 255, 0.25) 30%, rgba(255, 255, 255, 0.3) 50%, rgba(255, 255, 255, 0.25) 70%, rgba(255, 255, 255, 0))";
        String optString = this.EW.optString(TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "linear-gradient(90deg, rgba(255, 255, 255, 0), rgba(255, 255, 255, 0.25) 30%, rgba(255, 255, 255, 0.3) 50%, rgba(255, 255, 255, 0.25) 70%, rgba(255, 255, 255, 0))");
        if (!TextUtils.isEmpty(optString)) {
            str = optString;
        }
        if (str.startsWith("linear")) {
            this.bTk = com.bytedance.adsdk.ugeno.oIF.EW.NP(str);
        } else {
            int EW = com.bytedance.adsdk.ugeno.oIF.EW.EW(str);
            this.oIF = EW;
            this.dZO = com.bytedance.adsdk.ugeno.oIF.EW.EW(EW, 32);
            this.ypP = false;
        }
        this.UtC = Mw * this.lc;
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
        this.AJB = i;
        this.YB = i2;
        try {
            RectF rectF = new RectF(0.0f, 0.0f, i, i2);
            Path path = this.oA;
            float f = this.seu;
            path.addRoundRect(rectF, f, f, Path.Direction.CW);
        } catch (Throwable unused) {
        }
    }
}
