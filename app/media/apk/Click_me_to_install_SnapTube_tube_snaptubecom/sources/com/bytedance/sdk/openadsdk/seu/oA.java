package com.bytedance.sdk.openadsdk.seu;

import com.bytedance.sdk.component.oA.fg;
import com.bytedance.sdk.component.oA.seu;
import io.intercom.android.sdk.metrics.MetricTracker;
/* loaded from: classes.dex */
public class oA implements fg {
    private static int EW;
    private long NP = 0;
    private boolean Zd;
    private long lc;
    private final String oA;

    public oA() {
        EW++;
        this.oA = "image_request_" + EW;
    }

    private String lc(String str, seu seuVar) {
        com.bytedance.sdk.component.oA.lc.EW UtC;
        String str2;
        if (str != null) {
            char c = 65535;
            switch (str.hashCode()) {
                case -1867169789:
                    if (str.equals("success")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1584526165:
                    if (str.equals("raw_cache")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1442758754:
                    if (str.equals("image_type")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1428113824:
                    if (str.equals("disk_cache")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1335717394:
                    if (str.equals("decode")) {
                        c = 4;
                        break;
                    }
                    break;
                case -1281977283:
                    if (str.equals(MetricTracker.Action.FAILED)) {
                        c = 5;
                        break;
                    }
                    break;
                case -1076854124:
                    if (str.equals("check_duplicate")) {
                        c = 6;
                        break;
                    }
                    break;
                case 1017400004:
                    if (str.equals("memory_cache")) {
                        c = 7;
                        break;
                    }
                    break;
                case 1478448621:
                    if (str.equals("net_request")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 1718821013:
                    if (str.equals("generate_key")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 2067979407:
                    if (str.equals("cache_policy")) {
                        c = '\n';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    return "success";
                case 1:
                    return "raw cache";
                case 2:
                    return "image type：";
                case 3:
                    return "disk cache";
                case 4:
                    return "decode";
                case 5:
                    if ((seuVar instanceof com.bytedance.sdk.component.oA.lc.lc) && (UtC = ((com.bytedance.sdk.component.oA.lc.lc) seuVar).UtC()) != null) {
                        Throwable lc = UtC.lc();
                        StringBuilder sb = new StringBuilder("fail：code:");
                        sb.append(UtC.EW());
                        sb.append(", msg:");
                        sb.append(UtC.NP());
                        sb.append(", exception:");
                        if (lc != null) {
                            str2 = lc.getMessage();
                        } else {
                            str2 = "null \r\n";
                        }
                        sb.append(str2);
                        return sb.toString();
                    }
                    return "fail";
                case 6:
                    return "duplicate request";
                case 7:
                    return "memory cache";
                case '\b':
                    return "net request";
                case '\t':
                    return "generate key:" + seuVar.oA();
                case '\n':
                    return "cache policy";
            }
        }
        return str;
    }

    @Override // com.bytedance.sdk.component.oA.fg
    public void EW(String str, seu seuVar) {
        if (!this.Zd) {
            seuVar.EW();
            seuVar.NP();
            seuVar.lc();
            this.Zd = true;
        }
        this.NP = System.currentTimeMillis();
        lc(str, seuVar);
    }

    @Override // com.bytedance.sdk.component.oA.fg
    public void NP(String str, seu seuVar) {
        this.lc += System.currentTimeMillis() - this.NP;
        lc(str, seuVar);
    }
}
