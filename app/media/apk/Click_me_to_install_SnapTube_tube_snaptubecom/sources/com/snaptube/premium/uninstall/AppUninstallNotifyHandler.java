package com.snaptube.premium.uninstall;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.snaptube.premium.NavigationManager;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import o.cs;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/snaptube/premium/uninstall/AppUninstallNotifyHandler;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "bundle", "Lo/dd8;", "handleRedirect", "(Landroid/content/Context;Landroid/os/Bundle;)V", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class AppUninstallNotifyHandler {
    public void handleRedirect(@Nullable Context context, @Nullable Bundle bundle) {
        String string;
        String string2;
        if (context == null) {
            return;
        }
        Intent intent = null;
        if (bundle != null) {
            try {
                string = bundle.getString("uri");
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging("ParseUriException", e);
            }
        } else {
            string = null;
        }
        intent = Intent.parseUri(string, 0);
        if (intent != null && NavigationManager.q1(context, intent) && bundle != null && (string2 = bundle.getString("uninstall_package")) != null) {
            cs.a.a(string2);
        }
    }
}
