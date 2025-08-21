package com.snaptube.premium.app.task;

import com.wandoujia.feedback.model.FeedbackUnReadResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.dd8;
import o.o18;
import o.od9;
import o.vu2;
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/wandoujia/feedback/model/FeedbackUnReadResponse$Data;", "kotlin.jvm.PlatformType", "it", "Lo/dd8;", "invoke", "(Lcom/wandoujia/feedback/model/FeedbackUnReadResponse$Data;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class FeedbackFetchTask$observeFeedbackUnReadData$1$1 extends Lambda implements vu2 {
    public static final FeedbackFetchTask$observeFeedbackUnReadData$1$1 INSTANCE = new FeedbackFetchTask$observeFeedbackUnReadData$1$1();

    public FeedbackFetchTask$observeFeedbackUnReadData$1$1() {
        super(1);
    }

    public static final void b(FeedbackUnReadResponse.Data data) {
        od9 od9Var = od9.a;
        cr3.e(data, "it");
        od9Var.c(data);
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((FeedbackUnReadResponse.Data) obj);
        return dd8.a;
    }

    public final void invoke(final FeedbackUnReadResponse.Data data) {
        o18.i(new Runnable() { // from class: com.snaptube.premium.app.task.a
            @Override // java.lang.Runnable
            public final void run() {
                FeedbackFetchTask$observeFeedbackUnReadData$1$1.b(FeedbackUnReadResponse.Data.this);
            }
        });
    }
}
