package com.wandoujia.zendesk;

import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.feedback.model.FeedbackUnReadResponse;
import com.wandoujia.feedback.model.a;
import com.wandoujia.zendesk.FeedbackUnReadHelper;
import java.util.concurrent.TimeUnit;
import o.cr3;
import o.cz4;
import o.dd8;
import o.eb8;
import o.md9;
import o.mf2;
import o.qr7;
import o.vu2;
import o.w3;
import o.zr7;
import rx.c;
/* loaded from: classes4.dex */
public final class FeedbackUnReadHelper {
    public static final FeedbackUnReadHelper a = new FeedbackUnReadHelper();
    public static final cz4 b = new cz4();
    public static final cz4 c = new cz4();
    public static qr7 d;

    public static final void d(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void e(Throwable th) {
        String message = th.getMessage();
        ProductionEnv.w("FeedbackViewModel", "fetchFeedBackNewReply fail" + message);
    }

    public final void c() {
        ProductionEnv.d("FeedbackViewModel", "fetchFeedBackNewReply");
        zr7.a(d);
        mf2 c2 = md9.a.c();
        String g = eb8.g(GlobalConfig.getAppContext());
        cr3.e(g, "getUDID(GlobalConfig.getAppContext())");
        c<FeedbackUnReadResponse> b2 = c2.b("SNAPTUBE", g);
        final FeedbackUnReadHelper$fetchFeedBackNewReply$1 feedbackUnReadHelper$fetchFeedBackNewReply$1 = new vu2() { // from class: com.wandoujia.zendesk.FeedbackUnReadHelper$fetchFeedBackNewReply$1
            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((FeedbackUnReadResponse) obj);
                return dd8.a;
            }

            public final void invoke(FeedbackUnReadResponse feedbackUnReadResponse) {
                FeedbackUnReadResponse.Data data;
                ProductionEnv.d("FeedbackViewModel", "fetchFeedBackNewReply success " + feedbackUnReadResponse);
                cr3.e(feedbackUnReadResponse, "it");
                if (!a.b(feedbackUnReadResponse) || (data = feedbackUnReadResponse.getData()) == null) {
                    return;
                }
                FeedbackUnReadHelper feedbackUnReadHelper = FeedbackUnReadHelper.a;
                feedbackUnReadHelper.g().m(data);
                Integer unReadCount = data.getUnReadCount();
                int intValue = unReadCount != null ? unReadCount.intValue() : 0;
                feedbackUnReadHelper.f().m(Integer.valueOf(intValue));
                if (intValue > 0) {
                    GlobalConfig.updateFeedbackTime();
                }
            }
        };
        d = b2.s0(new w3() { // from class: o.kg2
            @Override // o.w3
            public final void call(Object obj) {
                FeedbackUnReadHelper.d(vu2.this, obj);
            }
        }, new w3() { // from class: o.lg2
            @Override // o.w3
            public final void call(Object obj) {
                FeedbackUnReadHelper.e((Throwable) obj);
            }
        });
    }

    public final cz4 f() {
        return b;
    }

    public final cz4 g() {
        return c;
    }

    public final boolean h() {
        long feedbackTime = GlobalConfig.getFeedbackTime();
        if (feedbackTime != -1 && System.currentTimeMillis() - feedbackTime < TimeUnit.DAYS.toMillis(60L)) {
            return true;
        }
        return false;
    }

    public final boolean i() {
        return cr3.a(GlobalConfig.ZENDESK, GlobalConfig.getFeedbackUrl());
    }
}
