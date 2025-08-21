package o;

import android.content.Context;
import com.snaptube.premium.push.fcm.model.PayloadDataType;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public final class md8 extends rh1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md8(Context context, boolean z, qn5 qn5Var) {
        super(context, z, qn5Var);
        cr3.f(context, "context");
        cr3.f(qn5Var, "payloadData");
    }

    @Override // o.ef3
    public boolean d() {
        PayloadDataType payloadDataType = l().c;
        ProductionEnv.throwExceptForDebugging(new RuntimeException("Unknown type: " + payloadDataType));
        return false;
    }

    @Override // o.ef3
    public String tag() {
        return "UnknownTypePushHandler";
    }
}
