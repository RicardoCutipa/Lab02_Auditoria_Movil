package o;

import android.os.Bundle;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.premium.log.ReportPropertyBuilder;
import java.util.Map;
import java.util.Set;
/* loaded from: classes4.dex */
public abstract class sh6 {
    public static final Bundle a(nf3 nf3Var) {
        cr3.f(nf3Var, "<this>");
        Bundle bundle = new Bundle();
        bundle.putString(DbParams.KEY_CHANNEL_EVENT_NAME, nf3Var.getEventName());
        bundle.putString("action", nf3Var.getAction());
        Map propertyMap = nf3Var.getPropertyMap();
        cr3.e(propertyMap, "propertyMap");
        for (Map.Entry entry : propertyMap.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof String) {
                bundle.putString((String) entry.getKey(), (String) value);
            } else if (value instanceof Boolean) {
                bundle.putBoolean((String) entry.getKey(), ((Boolean) value).booleanValue());
            } else if (value instanceof Integer) {
                bundle.putInt((String) entry.getKey(), ((Number) value).intValue());
            } else if (value instanceof Float) {
                bundle.putFloat((String) entry.getKey(), ((Number) value).floatValue());
            } else {
                throw new IllegalArgumentException("the type is not supported");
            }
        }
        return bundle;
    }

    public static final nf3 b(Bundle bundle) {
        cr3.f(bundle, "<this>");
        nf3 e = ReportPropertyBuilder.e();
        Set<String> keySet = bundle.keySet();
        cr3.e(keySet, "keySet()");
        for (String str : keySet) {
            if (TextUtils.equals(str, DbParams.KEY_CHANNEL_EVENT_NAME)) {
                e.setEventName(bundle.getString(DbParams.KEY_CHANNEL_EVENT_NAME));
            } else if (TextUtils.equals(str, "action")) {
                e.setAction(bundle.getString("action"));
            } else {
                e.setProperty(str, bundle.get(str));
            }
        }
        cr3.e(e, "newBuilder().apply {\n   …et(it))\n      }\n    }\n  }");
        return e;
    }
}
