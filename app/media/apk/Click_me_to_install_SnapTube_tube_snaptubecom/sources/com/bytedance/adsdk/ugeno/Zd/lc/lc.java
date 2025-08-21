package com.bytedance.adsdk.ugeno.Zd.lc;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.Zd.oIF;
import com.bytedance.adsdk.ugeno.oIF.dZO;
import java.util.Map;
/* loaded from: classes.dex */
public class lc extends EW {
    private float AJB;
    private int YB;
    private float seu;
    private String ypP;

    public lc(Context context) {
        super(context);
        this.YB = 0;
        this.ypP = "up";
    }

    @Override // com.bytedance.adsdk.ugeno.Zd.lc.EW
    public boolean EW(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        Map<String, String> map = this.oA;
        if (map != null) {
            this.ypP = TextUtils.isEmpty(map.get("direction")) ? "all" : this.oA.get("direction");
            this.YB = com.bytedance.adsdk.ugeno.oIF.lc.EW(this.oA.get("distance"), 0);
        }
        return EW(this.NP, (MotionEvent) objArr[0]);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private boolean EW(com.bytedance.adsdk.ugeno.NP.lc lcVar, MotionEvent motionEvent) {
        char c;
        oIF oif;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.seu = motionEvent.getX();
            this.AJB = motionEvent.getY();
        } else if (action == 1 || action == 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (this.YB == 0 && (oif = this.EW) != null) {
                oif.EW(lcVar, this.bTk, this.lc.NP());
                return true;
            }
            int NP = dZO.NP(this.dZO, x - this.seu);
            int NP2 = dZO.NP(this.dZO, y - this.AJB);
            String str = this.ypP;
            switch (str.hashCode()) {
                case 3739:
                    if (str.equals("up")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 96673:
                    if (str.equals("all")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 3089570:
                    if (str.equals("down")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 3317767:
                    if (str.equals("left")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 108511772:
                    if (str.equals("right")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            if (c == 0) {
                NP = -NP2;
            } else if (c == 1) {
                NP = NP2;
            } else if (c == 2) {
                NP = -NP;
            } else if (c != 3) {
                NP = (int) Math.abs(Math.sqrt(Math.pow(NP, 2.0d) + Math.pow(NP2, 2.0d)));
            }
            if (NP < this.YB) {
                return false;
            }
            oIF oif2 = this.EW;
            if (oif2 != null) {
                this.seu = 0.0f;
                this.AJB = 0.0f;
                oif2.EW(lcVar, this.bTk, this.lc.NP());
                return true;
            }
        }
        return true;
    }
}
