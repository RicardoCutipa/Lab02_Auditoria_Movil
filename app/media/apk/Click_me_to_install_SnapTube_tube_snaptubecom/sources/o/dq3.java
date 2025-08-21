package o;

import android.content.Intent;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.text.TextUtils;
import com.snaptube.util.ProductionEnv;
import java.util.Set;
/* loaded from: classes3.dex */
public class dq3 {
    public static String a(Intent intent) {
        if (intent == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder("action: ");
        sb.append(intent.getAction());
        sb.append("\n data: ");
        sb.append(intent.getDataString());
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return sb.toString();
        }
        try {
            Set<String> keySet = extras.keySet();
            sb.append("\n extras:");
            for (String str : keySet) {
                sb.append(" | ");
                sb.append(str);
                sb.append("=");
                sb.append(extras.get(str));
            }
            return sb.toString();
        } catch (BadParcelableException e) {
            sb.append("\n Unable to get extras caused by: ");
            sb.append(e.getMessage());
            return sb.toString();
        }
    }

    public static Intent b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Intent.parseUri(str, 1);
        } catch (Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
            return null;
        }
    }

    public static String c(Intent intent) {
        if (intent != null && intent.getData() != null) {
            return intent.getData().getQueryParameter("url");
        }
        return null;
    }

    public static String d(String str, String str2, String str3) {
        Intent b = b(str);
        if (b != null) {
            b.putExtra(str2, str3);
            return b.toUri(1);
        }
        return str;
    }
}
