package com.bytedance.adsdk.ugeno.EW.EW;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import io.intercom.android.sdk.models.carousel.VerticalAlignment;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oA extends EW {
    private Path AJB;
    private Path YB;
    private float Zd;
    private float bTk;
    private boolean dZO;
    private PorterDuffXfermode dms;
    private float lc;
    private Paint oA;
    private String oIF;
    private boolean seu;
    private Path ypP;

    public oA(com.bytedance.adsdk.ugeno.NP.lc lcVar, JSONObject jSONObject) {
        super(lcVar, jSONObject);
        this.dZO = true;
        this.seu = true;
        Paint paint = new Paint();
        this.oA = paint;
        paint.setAntiAlias(true);
        this.NP.seu().setLayerType(2, null);
        this.dms = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.AJB = new Path();
        this.YB = new Path();
        this.ypP = new Path();
    }

    @Override // com.bytedance.adsdk.ugeno.EW.EW.EW
    public void EW(Canvas canvas) {
        if (this.NP.pi() > 0.0f) {
            int pi = (int) (this.lc * this.NP.pi());
            int pi2 = (int) (this.Zd * this.NP.pi());
            this.oA.setXfermode(this.dms);
            String str = this.oIF;
            str.hashCode();
            char c = 65535;
            switch (str.hashCode()) {
                case -1383228885:
                    if (str.equals(VerticalAlignment.BOTTOM)) {
                        c = 0;
                        break;
                    }
                    break;
                case -1364013995:
                    if (str.equals("center")) {
                        c = 1;
                        break;
                    }
                    break;
                case 115029:
                    if (str.equals(VerticalAlignment.TOP)) {
                        c = 2;
                        break;
                    }
                    break;
                case 3317767:
                    if (str.equals("left")) {
                        c = 3;
                        break;
                    }
                    break;
                case 108511772:
                    if (str.equals("right")) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    canvas.drawRect(0.0f, pi2, this.lc, this.Zd, this.oA);
                    return;
                case 1:
                    this.AJB.reset();
                    this.YB.reset();
                    this.ypP.reset();
                    Path.Direction direction = Path.Direction.CW;
                    this.AJB.addCircle(this.lc / 2.0f, this.Zd / 2.0f, pi, direction);
                    Path path = this.YB;
                    float f = this.lc;
                    path.addRect(f / 2.0f, 0.0f, f, this.Zd, direction);
                    Path path2 = this.YB;
                    Path path3 = this.AJB;
                    Path.Op op = Path.Op.DIFFERENCE;
                    path2.op(path3, op);
                    this.ypP.addRect(0.0f, 0.0f, this.lc / 2.0f, this.Zd, direction);
                    this.ypP.op(this.AJB, op);
                    canvas.drawPath(this.YB, this.oA);
                    canvas.drawPath(this.ypP, this.oA);
                    return;
                case 2:
                    canvas.drawRect(0.0f, 0.0f, this.lc, this.Zd - pi2, this.oA);
                    return;
                case 3:
                    canvas.drawRect(0.0f, 0.0f, this.lc - pi, this.Zd, this.oA);
                    return;
                case 4:
                    canvas.drawRect(pi, 0.0f, this.lc, this.Zd, this.oA);
                    return;
                default:
                    return;
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.EW.EW.EW
    public void NP() {
        this.bTk = (float) this.EW.optDouble("start", 0.0d);
        this.oIF = this.EW.optString("direction", "center");
    }

    @Override // com.bytedance.adsdk.ugeno.EW.EW.EW
    public List<PropertyValuesHolder> lc() {
        PropertyValuesHolder ofFloat = PropertyValuesHolder.ofFloat(Zd(), this.bTk, 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(ofFloat);
        return arrayList;
    }

    @Override // com.bytedance.adsdk.ugeno.EW.EW.EW
    public void EW(int i, int i2) {
        if (i > 0 && this.dZO) {
            this.lc = i;
            this.dZO = false;
        }
        if (i2 <= 0 || !this.seu) {
            return;
        }
        this.Zd = i2;
        this.seu = false;
    }
}
