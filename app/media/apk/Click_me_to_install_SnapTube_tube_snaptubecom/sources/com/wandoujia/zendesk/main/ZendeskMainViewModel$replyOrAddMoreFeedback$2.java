package com.wandoujia.zendesk.main;

import com.snaptube.util.ProductionEnv;
import com.wandoujia.feedback.model.FeedbackCreateUpdateRequest;
import com.wandoujia.feedback.model.FeedbackUpdateResponse;
import com.wandoujia.zendesk.main.ZendeskMainViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.cz4;
import o.dd8;
import o.md9;
import o.mf2;
import o.vu2;
import o.w3;
import o.yh;
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/wandoujia/feedback/model/FeedbackCreateUpdateRequest;", "kotlin.jvm.PlatformType", "it", "Lo/dd8;", "invoke", "(Lcom/wandoujia/feedback/model/FeedbackCreateUpdateRequest;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class ZendeskMainViewModel$replyOrAddMoreFeedback$2 extends Lambda implements vu2 {
    final /* synthetic */ long $ticketId;
    final /* synthetic */ ZendeskMainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZendeskMainViewModel$replyOrAddMoreFeedback$2(long j, ZendeskMainViewModel zendeskMainViewModel) {
        super(1);
        this.$ticketId = j;
        this.this$0 = zendeskMainViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(ZendeskMainViewModel zendeskMainViewModel, Throwable th) {
        cz4 cz4Var;
        cr3.f(zendeskMainViewModel, "this$0");
        String message = th.getMessage();
        ProductionEnv.d("ZendeskMainViewModel", "replyOrAddMoreFeedback fail" + message);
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
        long j = this.$ticketId;
        cr3.e(feedbackCreateUpdateRequest, "it");
        rx.c W = c.a("SNAPTUBE", j, feedbackCreateUpdateRequest).W(yh.c());
        final ZendeskMainViewModel zendeskMainViewModel = this.this$0;
        final vu2 vu2Var = new vu2() { // from class: com.wandoujia.zendesk.main.ZendeskMainViewModel$replyOrAddMoreFeedback$2.1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((FeedbackUpdateResponse) obj);
                return dd8.a;
            }

            public final void invoke(FeedbackUpdateResponse feedbackUpdateResponse) {
                cz4 cz4Var;
                ProductionEnv.d("ZendeskMainViewModel", "replyOrAddMoreFeedback complete " + feedbackUpdateResponse);
                cz4Var = ZendeskMainViewModel.this.a;
                cz4Var.m(new ZendeskMainViewModel.b.a(null, 1, null));
            }
        };
        w3 w3Var = new w3() { // from class: com.wandoujia.zendesk.main.d
            @Override // o.w3
            public final void call(Object obj) {
                ZendeskMainViewModel$replyOrAddMoreFeedback$2.c(vu2.this, obj);
            }
        };
        final ZendeskMainViewModel zendeskMainViewModel2 = this.this$0;
        W.s0(w3Var, new w3() { // from class: com.wandoujia.zendesk.main.e
            @Override // o.w3
            public final void call(Object obj) {
                ZendeskMainViewModel$replyOrAddMoreFeedback$2.d(ZendeskMainViewModel.this, (Throwable) obj);
            }
        });
    }
}
