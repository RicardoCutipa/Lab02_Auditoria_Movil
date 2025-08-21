package com.snaptube.premium.push;

import android.text.TextUtils;
import com.google.gson.JsonSyntaxException;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.push.PushReporter;
import com.snaptube.premium.push.fcm.model.PayloadDataType;
import com.snaptube.premium.push.fcm.model.PayloadExtraDataBase;
import com.snaptube.util.ProductionEnv;
import java.util.Map;
import o.d03;
import o.ih3;
import o.qn5;
/* loaded from: classes4.dex */
public class b {
    public static String a() {
        ih3 r = PhoenixApplication.B().b().r();
        if (r == null || r.f() == null) {
            return "";
        }
        return r.f().e();
    }

    public static qn5 b(Map map, String str, long j) {
        PayloadExtraDataBase payloadExtraDataBase;
        if (map != null && map.size() > 0) {
            boolean parseBoolean = Boolean.parseBoolean((String) map.get("report_arrive"));
            String str2 = (String) map.get("campaign_id");
            String str3 = (String) map.get("type");
            if (parseBoolean && TextUtils.isEmpty(str2)) {
                PushReporter.g(PushReporter.PushError.CAMPAIGN_ID_EMPTY, map);
                return null;
            }
            PayloadDataType fromTypeName = PayloadDataType.fromTypeName(str3);
            if (fromTypeName == null) {
                PushReporter.g(PushReporter.PushError.DATA_TYPE_EMPTY, map);
                return null;
            }
            String str4 = (String) map.get(fromTypeName.getKeyName());
            if (TextUtils.isEmpty(str4)) {
                PushReporter.g(PushReporter.PushError.EXTRA_JSON_EMPTY, map);
                return null;
            }
            try {
                payloadExtraDataBase = (PayloadExtraDataBase) d03.b(str4, fromTypeName.getClazz());
            } catch (JsonSyntaxException e) {
                PushReporter.g(PushReporter.PushError.JSON_EXCEPTION, map);
                ProductionEnv.throwExceptForDebugging(new RuntimeException("Parses json string failed. ExtraDataJson: " + str4, e));
                payloadExtraDataBase = null;
            }
            if (payloadExtraDataBase != null && payloadExtraDataBase.isValid()) {
                qn5 qn5Var = new qn5(parseBoolean, str2, fromTypeName, payloadExtraDataBase);
                qn5Var.f = str;
                qn5Var.e = j;
                return qn5Var;
            }
            PushReporter.g(PushReporter.PushError.EXTRA_INVALID, map);
            return null;
        }
        PushReporter.g(PushReporter.PushError.DATA_EMPTY, map);
        return null;
    }
}
