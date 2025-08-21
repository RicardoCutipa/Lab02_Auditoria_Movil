package com.bytedance.sdk.component.oIF.lc;

import java.util.Map;
/* loaded from: classes.dex */
public class Zd {
    public boolean EW = false;
    public boolean NP = true;
    public Map<String, Integer> lc = null;
    public Map<String, String> Zd = null;
    public int oA = 10;
    public int bTk = 1;
    public int oIF = 1;
    public int dZO = 10;
    public int seu = 1;
    public int AJB = 1;
    public int YB = 900;
    public int ypP = 120;
    public String dms = null;
    public int Wd = 0;
    public long Jjt = 0;

    public String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(" localEnable: ");
        sb.append(this.EW);
        sb.append(" probeEnable: ");
        sb.append(this.NP);
        sb.append(" hostFilter: ");
        Map<String, Integer> map = this.lc;
        int i2 = 0;
        if (map != null) {
            i = map.size();
        } else {
            i = 0;
        }
        sb.append(i);
        sb.append(" hostMap: ");
        Map<String, String> map2 = this.Zd;
        if (map2 != null) {
            i2 = map2.size();
        }
        sb.append(i2);
        sb.append(" reqTo: ");
        sb.append(this.oA);
        sb.append("#");
        sb.append(this.bTk);
        sb.append("#");
        sb.append(this.oIF);
        sb.append(" reqErr: ");
        sb.append(this.dZO);
        sb.append("#");
        sb.append(this.seu);
        sb.append("#");
        sb.append(this.AJB);
        sb.append(" updateInterval: ");
        sb.append(this.YB);
        sb.append(" updateRandom: ");
        sb.append(this.ypP);
        sb.append(" httpBlack: ");
        sb.append(this.dms);
        return sb.toString();
    }
}
