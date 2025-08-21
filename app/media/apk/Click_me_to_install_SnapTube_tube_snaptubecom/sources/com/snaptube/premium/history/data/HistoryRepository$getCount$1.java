package com.snaptube.premium.history.data;

import androidx.lifecycle.LiveData;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cz4;
import o.m33;
import o.vu2;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u000f\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001¢\u0006\u0002\b\u00032\u000b\u0010\u0004\u001a\u00070\u0005¢\u0006\u0002\b\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "Lkotlin/jvm/JvmSuppressWildcards;", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
final class HistoryRepository$getCount$1 extends Lambda implements vu2 {
    final /* synthetic */ HistoryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryRepository$getCount$1(HistoryRepository historyRepository) {
        super(1);
        this.this$0 = historyRepository;
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Boolean) obj).booleanValue());
    }

    @Nullable
    public final LiveData invoke(boolean z) {
        m33 m33Var;
        if (z) {
            m33Var = this.this$0.a;
            return m33Var.e();
        }
        return new cz4(-1);
    }
}
