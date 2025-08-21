package o;

import android.content.Context;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
/* loaded from: classes4.dex */
public class vd2 extends androidx.recyclerview.widget.m {
    public vd2(Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.m
    public int x(int i) {
        if (i > 3000) {
            i = AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS;
        }
        return super.x(i);
    }
}
