package o;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.premium.NavigationManager;
/* loaded from: classes4.dex */
public class bc2 {
    public static void a(Context context) {
        try {
            Uri.Builder appendQueryParameter = Uri.parse(hq6.b()).buildUpon().appendQueryParameter(GuardianManager.LANG, rz3.a());
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(appendQueryParameter.build());
            context.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            NavigationManager.C1(context);
            e.printStackTrace();
        }
    }
}
