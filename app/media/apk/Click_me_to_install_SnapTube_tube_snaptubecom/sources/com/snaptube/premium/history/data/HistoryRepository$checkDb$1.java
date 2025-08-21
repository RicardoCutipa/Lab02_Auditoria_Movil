package com.snaptube.premium.history.data;

import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cz4;
import o.dd8;
import o.m33;
import o.tu2;
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lo/dd8;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes4.dex */
final class HistoryRepository$checkDb$1 extends Lambda implements tu2 {
    final /* synthetic */ cz4 $checkDbLive;
    final /* synthetic */ HistoryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryRepository$checkDb$1(HistoryRepository historyRepository, cz4 cz4Var) {
        super(0);
        this.this$0 = historyRepository;
        this.$checkDbLive = cz4Var;
    }

    @Override // o.tu2
    public /* bridge */ /* synthetic */ Object invoke() {
        m139invoke();
        return dd8.a;
    }

    /* renamed from: invoke  reason: collision with other method in class */
    public final void m139invoke() {
        m33 m33Var;
        try {
            m33Var = this.this$0.a;
            m33Var.f();
            this.$checkDbLive.m(Boolean.TRUE);
        } catch (Exception e) {
            ProductionEnv.printStacktrace(e);
            this.$checkDbLive.m(Boolean.FALSE);
        }
    }
}
