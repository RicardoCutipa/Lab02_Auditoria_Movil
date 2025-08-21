package com.bytedance.adsdk.ugeno.EW.EW;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.Log;
import android.view.View;
import io.intercom.android.sdk.models.carousel.VerticalAlignment;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc extends EW {
    private LinearGradient AJB;
    private Matrix YB;
    private float Zd;
    private View bTk;
    private Paint dZO;
    private String lc;
    private float oA;
    private Paint oIF;
    private PorterDuffXfermode seu;

    public lc(com.bytedance.adsdk.ugeno.NP.lc lcVar, JSONObject jSONObject) {
        super(lcVar, jSONObject);
        this.bTk = this.NP.seu();
        Paint paint = new Paint();
        this.oIF = paint;
        paint.setAntiAlias(true);
        this.bTk.setLayerType(2, null);
        this.seu = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.dZO = new Paint();
        this.YB = new Matrix();
    }

    @Override // com.bytedance.adsdk.ugeno.EW.EW.EW
    public void EW(Canvas canvas) {
        char c;
        try {
            if (this.NP.ktR() > 0.0f) {
                int ktR = (int) (this.Zd * this.NP.ktR());
                int ktR2 = (int) (this.oA * this.NP.ktR());
                this.oIF.setXfermode(this.seu);
                String str = this.lc;
                switch (str.hashCode()) {
                    case -1383228885:
                        if (str.equals(VerticalAlignment.BOTTOM)) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case 115029:
                        if (str.equals(VerticalAlignment.TOP)) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3317767:
                        if (str.equals("left")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case 108511772:
                        if (str.equals("right")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                if (c == 0) {
                    float f = ktR;
                    canvas.drawRect(f, 0.0f, this.Zd, this.oA, this.oIF);
                    this.YB.setTranslate(f, this.oA);
                    this.AJB.setLocalMatrix(this.YB);
                    this.dZO.setShader(this.AJB);
                    if (this.NP.ktR() <= 1.0f && this.NP.ktR() > 0.9f) {
                        this.dZO.setAlpha((int) (255.0f - (this.NP.ktR() * 255.0f)));
                    }
                    canvas.drawRect(0.0f, 0.0f, f, this.oA, this.dZO);
                } else if (c == 1) {
                    float f2 = ktR;
                    canvas.drawRect(0.0f, 0.0f, this.Zd - f2, this.oA, this.oIF);
                    this.YB.setTranslate(this.Zd - f2, 0.0f);
                    this.AJB.setLocalMatrix(this.YB);
                    this.dZO.setShader(this.AJB);
                    if (this.NP.ktR() <= 1.0f && this.NP.ktR() > 0.9f) {
                        this.dZO.setAlpha((int) (255.0f - (this.NP.ktR() * 255.0f)));
                    }
                    float f3 = this.Zd;
                    canvas.drawRect(f3, this.oA, f3 - f2, 0.0f, this.dZO);
                } else if (c == 2) {
                    float f4 = ktR2;
                    canvas.drawRect(0.0f, f4, this.Zd, this.oA, this.oIF);
                    this.YB.setTranslate(0.0f, f4);
                    this.AJB.setLocalMatrix(this.YB);
                    this.dZO.setShader(this.AJB);
                    if (this.NP.ktR() <= 1.0f && this.NP.ktR() > 0.9f) {
                        this.dZO.setAlpha((int) (255.0f - (this.NP.ktR() * 255.0f)));
                    }
                    canvas.drawRect(0.0f, 0.0f, this.Zd, f4, this.dZO);
                } else if (c != 3) {
                } else {
                    float f5 = ktR2;
                    canvas.drawRect(0.0f, 0.0f, this.Zd, this.oA - f5, this.oIF);
                    this.YB.setTranslate(0.0f, this.oA - f5);
                    this.AJB.setLocalMatrix(this.YB);
                    this.dZO.setShader(this.AJB);
                    if (this.NP.ktR() <= 1.0f && this.NP.ktR() > 0.9f) {
                        this.dZO.setAlpha((int) (255.0f - (this.NP.ktR() * 255.0f)));
                    }
                    float f6 = this.Zd;
                    float f7 = this.oA;
                    canvas.drawRect(f6, f7, 0.0f, f7 - f5, this.dZO);
                }
            }
        } catch (Throwable th) {
            Log.e("BaseEffectWrapper", th.getMessage());
        }
    }

    @Override // com.bytedance.adsdk.ugeno.EW.EW.EW
    public void NP() {
        this.lc = this.EW.optString("direction", "left");
    }

    @Override // com.bytedance.adsdk.ugeno.EW.EW.EW
    public List<PropertyValuesHolder> lc() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PropertyValuesHolder.ofFloat("rubIn", 0.0f, 1.0f));
        arrayList.add(PropertyValuesHolder.ofFloat(com.bytedance.adsdk.ugeno.EW.Zd.ALPHA.NP(), 0.0f, 1.0f));
        return arrayList;
    }

    @Override // com.bytedance.adsdk.ugeno.EW.EW.EW
    public void EW(int i, int i2) {
        this.Zd = i;
        this.oA = i2;
        String str = this.lc;
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1383228885:
                if (str.equals(VerticalAlignment.BOTTOM)) {
                    c = 0;
                    break;
                }
                break;
            case 115029:
                if (str.equals(VerticalAlignment.TOP)) {
                    c = 1;
                    break;
                }
                break;
            case 3317767:
                if (str.equals("left")) {
                    c = 2;
                    break;
                }
                break;
            case 108511772:
                if (str.equals("right")) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                this.AJB = new LinearGradient(0.0f, -this.oA, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                return;
            case 1:
                this.AJB = new LinearGradient(0.0f, this.oA, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                return;
            case 2:
                this.AJB = new LinearGradient(this.Zd, 0.0f, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                return;
            case 3:
                this.AJB = new LinearGradient(-this.Zd, 0.0f, 0.0f, this.oA, 0, -1, Shader.TileMode.CLAMP);
                return;
            default:
                return;
        }
    }
}
