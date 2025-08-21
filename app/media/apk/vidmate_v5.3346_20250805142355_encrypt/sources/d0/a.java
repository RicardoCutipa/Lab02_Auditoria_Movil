package d0;

import android.content.Context;
import g0.o;
/* compiled from: BatteryChargingController.java */
/* loaded from: classes.dex */
public final class a extends c {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, j0.a aVar, int i6) {
        super((e0.a) e0.g.a(context, aVar).f1177a);
        this.e = i6;
        if (i6 != 1) {
        } else {
            super((e0.f) e0.g.a(context, aVar).f1180d);
        }
    }

    @Override // d0.c
    public final boolean b(o oVar) {
        switch (this.e) {
            case 0:
                return oVar.f1459j.f4595b;
            default:
                return oVar.f1459j.e;
        }
    }

    @Override // d0.c
    public final boolean c(Object obj) {
        boolean booleanValue;
        boolean booleanValue2;
        int i6 = this.e;
        switch (i6) {
            case 0:
                Boolean bool = (Boolean) obj;
                switch (i6) {
                    case 0:
                        booleanValue2 = bool.booleanValue();
                        break;
                    default:
                        booleanValue2 = bool.booleanValue();
                        break;
                }
                return !booleanValue2;
            default:
                Boolean bool2 = (Boolean) obj;
                switch (i6) {
                    case 0:
                        booleanValue = bool2.booleanValue();
                        break;
                    default:
                        booleanValue = bool2.booleanValue();
                        break;
                }
                return !booleanValue;
        }
    }
}
