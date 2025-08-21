package o;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.push_lib.protocol.PushEntityV1;
import com.snaptube.util.ProductionEnv;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.pubnative.library.request.PubnativeRequest;
/* loaded from: classes4.dex */
public class qh1 {
    public final Context a;
    public String b;
    public final df3 c;
    public Handler f = new Handler(Looper.getMainLooper());
    public Map d = new HashMap();
    public List e = new ArrayList();

    public qh1(Context context, String str, df3 df3Var) {
        this.a = context;
        this.b = str;
        this.c = df3Var;
    }

    public static void e(Context context, Intent intent) {
        if (!intent.hasExtra("launch_from")) {
            intent.putExtra("launch_from", "notification_push");
        }
        NavigationManager.q1(context, intent);
    }

    public boolean a(PushEntityV1.Download download) {
        ProductionEnv.d("Push", "Got push download, " + download.toString());
        df3 df3Var = (df3) this.d.get(download.getType());
        if (df3Var == null && this.c == null) {
            return false;
        }
        if (df3Var == null) {
            df3Var = this.c;
        }
        return df3Var.a(download);
    }

    public void b(cf3 cf3Var) {
        synchronized (this.e) {
            this.e.add(cf3Var);
        }
    }

    public int c(PushEntityV1.Redirect redirect) {
        int i;
        if (redirect.getDownload() != null && a(redirect.getDownload())) {
            i = 1;
        } else {
            i = 0;
        }
        if (redirect.getIntent() != null && d(redirect.getIntent())) {
            return i | 2;
        }
        return i;
    }

    public boolean d(PushEntityV1.Intent intent) {
        Uri uri;
        String lowerCase;
        String lowerCase2;
        Intent intent2 = new Intent();
        if (!TextUtils.isEmpty(intent.getComponent())) {
            intent2.setComponent(ComponentName.unflattenFromString(intent.getComponent()));
        }
        intent2.setAction(intent.getAction());
        if (!TextUtils.isEmpty(intent.getCategory())) {
            intent2.addCategory(intent.getCategory());
        }
        String str = null;
        if (!TextUtils.isEmpty(intent.getData())) {
            uri = Uri.parse(intent.getData());
        } else {
            uri = null;
        }
        if (!TextUtils.isEmpty(intent.getType())) {
            str = intent.getType();
        }
        if (uri != null && str != null) {
            intent2.setDataAndType(uri, str);
        } else if (uri != null) {
            intent2.setData(uri);
        } else if (str != null) {
            intent2.setType(str);
        }
        if (intent.getExtras() != null) {
            for (PushEntityV1.Intent.Extra extra : intent.getExtras()) {
                if (extra.getType() == null) {
                    lowerCase2 = "string";
                } else {
                    lowerCase2 = extra.getType().toLowerCase();
                }
                if ("string".equals(lowerCase2)) {
                    intent2.putExtra(extra.getKey(), extra.getValue());
                } else if ("int".equals(lowerCase2)) {
                    intent2.putExtra(extra.getKey(), lc5.c(extra.getValue()));
                } else if ("double".equals(lowerCase2)) {
                    intent2.putExtra(extra.getKey(), Double.valueOf(extra.getValue()));
                } else if (AttributeType.BOOLEAN.equals(lowerCase2)) {
                    intent2.putExtra(extra.getKey(), Boolean.valueOf(extra.getValue()));
                } else if (PubnativeRequest.Parameters.LONG.equals(lowerCase2)) {
                    intent2.putExtra(extra.getKey(), lc5.e(extra.getValue()));
                }
            }
        }
        ProductionEnv.d("Push", "Send the intent, " + intent);
        if (intent.getTarget() == null) {
            lowerCase = "activity";
        } else {
            lowerCase = intent.getTarget().toLowerCase();
        }
        try {
            if ("activity".equals(lowerCase)) {
                intent2.addFlags(268435456);
                e(this.a, intent2);
                return true;
            } else if (NotificationCompat.CATEGORY_SERVICE.equals(lowerCase)) {
                this.a.startService(intent2);
                return true;
            } else if ("broadcast".equals(lowerCase)) {
                this.a.sendBroadcast(intent2);
                return true;
            } else {
                ProductionEnv.w("Push", "Send intent failed, unknown target " + lowerCase);
                return false;
            }
        } catch (Exception e) {
            ProductionEnv.w("Push", "Send intent failed, got exception", e);
            return false;
        }
    }
}
