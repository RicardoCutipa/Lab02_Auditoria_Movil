package o;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.snaptube.dataadapter.utils.TextUtils;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.activity.DeepLinkActivity;
import com.snaptube.util.ProductionEnv;
import java.net.URISyntaxException;
/* loaded from: classes4.dex */
public final class te1 {
    public static final te1 a = new te1();

    public static final boolean a(Context context) {
        cr3.f(context, "context");
        String l = fm.l(context);
        if (TextUtils.isEmpty(l)) {
            return false;
        }
        try {
            if (wq7.M(l, "intent:", false, 2, null)) {
                NavigationManager.q1(context, Intent.parseUri(l, 1));
            } else {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(l));
                intent.setClass(context, DeepLinkActivity.class);
                context.startActivity(intent);
            }
        } catch (URISyntaxException e) {
            ProductionEnv.throwExceptForDebugging("DeepLinkException", e);
        }
        return false;
    }
}
