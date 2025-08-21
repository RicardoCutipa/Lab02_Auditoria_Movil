package o;

import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.parser.moshi.JsonReader;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
/* loaded from: classes.dex */
public abstract class ni4 {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Mask a(JsonReader jsonReader, pc4 pc4Var) {
        char c;
        char c2;
        jsonReader.c();
        Mask.MaskMode maskMode = null;
        ni niVar = null;
        ii iiVar = null;
        boolean z = false;
        while (jsonReader.g()) {
            String o2 = jsonReader.o();
            o2.hashCode();
            switch (o2.hashCode()) {
                case 111:
                    if (o2.equals(com.mbridge.msdk.foundation.same.report.o.a)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 3588:
                    if (o2.equals("pt")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 104433:
                    if (o2.equals("inv")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 3357091:
                    if (o2.equals(SnaptubeNetworkAdapter.MODE)) {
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
                    iiVar = vi.h(jsonReader, pc4Var);
                    break;
                case 1:
                    niVar = vi.k(jsonReader, pc4Var);
                    break;
                case 2:
                    z = jsonReader.k();
                    break;
                case 3:
                    String r = jsonReader.r();
                    r.hashCode();
                    switch (r.hashCode()) {
                        case 97:
                            if (r.equals("a")) {
                                c2 = 0;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 105:
                            if (r.equals("i")) {
                                c2 = 1;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 110:
                            if (r.equals("n")) {
                                c2 = 2;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 115:
                            if (r.equals("s")) {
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
                            maskMode = Mask.MaskMode.MASK_MODE_ADD;
                            continue;
                        case 1:
                            pc4Var.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            maskMode = Mask.MaskMode.MASK_MODE_INTERSECT;
                            continue;
                        case 2:
                            maskMode = Mask.MaskMode.MASK_MODE_NONE;
                            continue;
                        case 3:
                            maskMode = Mask.MaskMode.MASK_MODE_SUBTRACT;
                            continue;
                        default:
                            ib4.c("Unknown mask mode " + o2 + ". Defaulting to Add.");
                            maskMode = Mask.MaskMode.MASK_MODE_ADD;
                            continue;
                    }
                default:
                    jsonReader.y();
                    break;
            }
        }
        jsonReader.f();
        return new Mask(maskMode, niVar, iiVar, z);
    }
}
