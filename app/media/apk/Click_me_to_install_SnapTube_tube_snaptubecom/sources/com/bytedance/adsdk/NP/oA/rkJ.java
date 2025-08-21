package com.bytedance.adsdk.NP.oA;

import android.util.JsonReader;
import com.bytedance.adsdk.NP.lc.NP.dZO;
import com.mbridge.msdk.foundation.same.report.o;
import java.io.IOException;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
/* loaded from: classes.dex */
class rkJ {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static com.bytedance.adsdk.NP.lc.NP.dZO EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        char c;
        char c2;
        jsonReader.beginObject();
        dZO.EW ew = null;
        com.bytedance.adsdk.NP.lc.EW.dZO dzo = null;
        com.bytedance.adsdk.NP.lc.EW.Zd zd = null;
        boolean z = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName.hashCode()) {
                case 111:
                    if (nextName.equals(o.a)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 3588:
                    if (nextName.equals("pt")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 104433:
                    if (nextName.equals("inv")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 3357091:
                    if (nextName.equals(SnaptubeNetworkAdapter.MODE)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    zd = Zd.NP(jsonReader, oif);
                    break;
                case 1:
                    dzo = Zd.oA(jsonReader, oif);
                    break;
                case 2:
                    z = jsonReader.nextBoolean();
                    break;
                case 3:
                    String nextString = jsonReader.nextString();
                    nextString.hashCode();
                    switch (nextString.hashCode()) {
                        case 97:
                            if (nextString.equals("a")) {
                                c2 = 0;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 105:
                            if (nextString.equals("i")) {
                                c2 = 1;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 110:
                            if (nextString.equals("n")) {
                                c2 = 2;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 115:
                            if (nextString.equals("s")) {
                                c2 = 3;
                                break;
                            }
                            c2 = 65535;
                            break;
                        default:
                            c2 = 65535;
                            break;
                    }
                    switch (c2) {
                        case 0:
                            ew = dZO.EW.MASK_MODE_ADD;
                            continue;
                        case 1:
                            oif.EW("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            ew = dZO.EW.MASK_MODE_INTERSECT;
                            continue;
                        case 2:
                            ew = dZO.EW.MASK_MODE_NONE;
                            continue;
                        case 3:
                            ew = dZO.EW.MASK_MODE_SUBTRACT;
                            continue;
                        default:
                            ew = dZO.EW.MASK_MODE_ADD;
                            continue;
                    }
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new com.bytedance.adsdk.NP.lc.NP.dZO(ew, dzo, zd, z);
    }
}
