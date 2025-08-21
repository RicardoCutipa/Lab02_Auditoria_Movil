package o;

import android.net.Uri;
import android.text.TextUtils;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.push_lib.protocol.PushEntityV1;
import com.snaptube.util.ProductionEnv;
import java.util.List;
/* loaded from: classes4.dex */
public class ra6 {
    public static void a(nf3 nf3Var, String str) {
        Uri parse = Uri.parse(str);
        if (parse == null) {
            return;
        }
        nf3Var.setProperty(PushEntityV1.Intent.Extra.KEY_PUSH_TYPE, "url");
        nf3Var.setProperty("content_url", parse.getQueryParameter("url"));
        nf3Var.setProperty("position_source", parse.getQueryParameter(IntentUtil.POS));
        nf3Var.setProperty("push_id", Long.valueOf(lc5.e(parse.getQueryParameter("push_id"))));
        nf3Var.setProperty("channel", parse.getQueryParameter("channel"));
    }

    public static void b(PushEntityV1.Intent intent) {
        nf3 property = new ReportPropertyBuilder().setEventName("Push").setProperty("action", "click");
        Uri parse = Uri.parse(intent.getData());
        if (parse == null) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("push intent has no data!"));
            return;
        }
        property.setProperty("content_url", parse.getQueryParameter("url"));
        property.setProperty("position_source", parse.getQueryParameter(IntentUtil.POS));
        List<PushEntityV1.Intent.Extra> extras = intent.getExtras();
        if (extras != null && !extras.isEmpty()) {
            for (PushEntityV1.Intent.Extra extra : extras) {
                String key = extra.getKey();
                key.hashCode();
                char c = 65535;
                switch (key.hashCode()) {
                    case -768607937:
                        if (key.equals(PushEntityV1.Intent.Extra.KEY_PUSH_TYPE)) {
                            c = 0;
                            break;
                        }
                        break;
                    case -219794336:
                        if (key.equals("push_id")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 110371416:
                        if (key.equals("title")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 264552097:
                        if (key.equals("content_id")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 738950403:
                        if (key.equals("channel")) {
                            c = 4;
                            break;
                        }
                        break;
                    case 1379332622:
                        if (key.equals("creator_id")) {
                            c = 5;
                            break;
                        }
                        break;
                    case 1950269671:
                        if (key.equals("snap_list_id")) {
                            c = 6;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        property.setProperty(PushEntityV1.Intent.Extra.KEY_PUSH_TYPE, extra.getValue());
                        break;
                    case 1:
                        property.setProperty("push_id", Long.valueOf(extra.getValue()));
                        break;
                    case 2:
                        property.setProperty("title", extra.getValue());
                        break;
                    case 3:
                        property.setProperty("content_id", extra.getValue());
                        break;
                    case 4:
                        property.setProperty("channel", extra.getValue());
                        break;
                    case 5:
                        property.setProperty("creator_id", extra.getValue());
                        break;
                    case 6:
                        property.setProperty("snap_list_id", extra.getValue());
                        break;
                }
            }
            bo6.K().g(property);
            return;
        }
        ProductionEnv.throwExceptForDebugging(new RuntimeException("push intent has no extra!"));
    }

    public static void c(PushEntityV1.Redirect redirect) {
        if (redirect == null) {
            return;
        }
        if (redirect.getIntent() != null) {
            b(redirect.getIntent());
        } else if (!TextUtils.isEmpty(redirect.getUrl())) {
            d(redirect.getUrl());
        }
    }

    public static void d(String str) {
        nf3 property = new ReportPropertyBuilder().setEventName("Push").setProperty("action", "click");
        a(property, str);
        bo6.K().g(property);
    }
}
