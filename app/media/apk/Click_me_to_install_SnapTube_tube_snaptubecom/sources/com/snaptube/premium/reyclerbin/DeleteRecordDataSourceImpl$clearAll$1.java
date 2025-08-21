package com.snaptube.premium.reyclerbin;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.dd8;
import o.fk1;
import o.tu2;
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lo/dd8;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes4.dex */
final class DeleteRecordDataSourceImpl$clearAll$1 extends Lambda implements tu2 {
    final /* synthetic */ int $deleteSource;
    final /* synthetic */ DeleteRecordDataSourceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteRecordDataSourceImpl$clearAll$1(DeleteRecordDataSourceImpl deleteRecordDataSourceImpl, int i) {
        super(0);
        this.this$0 = deleteRecordDataSourceImpl;
        this.$deleteSource = i;
    }

    @Override // o.tu2
    public /* bridge */ /* synthetic */ Object invoke() {
        m178invoke();
        return dd8.a;
    }

    /* renamed from: invoke  reason: collision with other method in class */
    public final void m178invoke() {
        fk1 fk1Var;
        fk1Var = this.this$0.a;
        fk1Var.f(this.$deleteSource);
    }
}
