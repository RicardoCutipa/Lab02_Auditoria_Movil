package com.wandoujia.zendesk.main;

import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.feedback.model.FeedbackCreateResponse;
import com.wandoujia.feedback.model.FeedbackCreateUpdateRequest;
import com.wandoujia.zendesk.main.ZendeskMainViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.cz4;
import o.dd8;
import o.eb8;
import o.md9;
import o.mf2;
import o.vu2;
import o.w3;
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/wandoujia/feedback/model/FeedbackCreateUpdateRequest;", "kotlin.jvm.PlatformType", "createRequest", "Lo/dd8;", "invoke", "(Lcom/wandoujia/feedback/model/FeedbackCreateUpdateRequest;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class ZendeskMainViewModel$onUploadFeedback$1 extends Lambda implements vu2 {
    final /* synthetic */ ZendeskMainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZendeskMainViewModel$onUploadFeedback$1(ZendeskMainViewModel zendeskMainViewModel) {
        super(1);
        this.this$0 = zendeskMainViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void d(ZendeskMainViewModel zendeskMainViewModel, Throwable th) {
        cz4 cz4Var;
        cr3.f(zendeskMainViewModel, "this$0");
        String message = th.getMessage();
        ProductionEnv.d("ZendeskMainViewModel", "onUploadFeedback fail" + message);
        cz4Var = zendeskMainViewModel.a;
        cz4Var.m(new ZendeskMainViewModel.b.C0488b(th.getMessage()));
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((FeedbackCreateUpdateRequest) obj);
        return dd8.a;
    }

    public final void invoke(FeedbackCreateUpdateRequest feedbackCreateUpdateRequest) {
        mf2 c = md9.a.c();
        String g = eb8.g(GlobalConfig.getAppContext());
        cr3.e(g, "getUDID(GlobalConfig.getAppContext())");
        cr3.e(feedbackCreateUpdateRequest, "createRequest");
        rx.c<FeedbackCreateResponse> c2 = c.c("SNAPTUBE", g, feedbackCreateUpdateRequest);
        final ZendeskMainViewModel zendeskMainViewModel = this.this$0;
        final vu2 vu2Var = new vu2() { // from class: com.wandoujia.zendesk.main.ZendeskMainViewModel$onUploadFeedback$1.1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((FeedbackCreateResponse) obj);
                return dd8.a;
            }

            public final void invoke(FeedbackCreateResponse feedbackCreateResponse) {
                cz4 cz4Var;
                cz4 cz4Var2;
                ProductionEnv.d("ZendeskMainViewModel", "onUploadFeedback complete " + feedbackCreateResponse);
                cr3.e(feedbackCreateResponse, "it");
                if (com.wandoujia.feedback.model.a.a(feedbackCreateResponse)) {
                    cz4Var2 = ZendeskMainViewModel.this.a;
                    cz4Var2.m(new ZendeskMainViewModel.b.a(null, 1, null));
                    return;
                }
                ProductionEnv.d("ZendeskMainViewModel", "onUploadFeedback fail" + feedbackCreateResponse);
                cz4Var = ZendeskMainViewModel.this.a;
                int code = feedbackCreateResponse.getCode();
                String data = feedbackCreateResponse.getData();
                cz4Var.m(new ZendeskMainViewModel.b.C0488b("code:" + code + ", data:" + data));
            }
        };
        w3 w3Var = new w3() { // from class: com.wandoujia.zendesk.main.b
            @Override // o.w3
            public final void call(Object obj) {
                ZendeskMainViewModel$onUploadFeedback$1.c(vu2.this, obj);
            }
        };
        final ZendeskMainViewModel zendeskMainViewModel2 = this.this$0;
        c2.s0(w3Var, new w3() { // from class: com.wandoujia.zendesk.main.c
            @Override // o.w3
            public final void call(Object obj) {
                ZendeskMainViewModel$onUploadFeedback$1.d(ZendeskMainViewModel.this, (Throwable) obj);
            }
        });
    }
}
