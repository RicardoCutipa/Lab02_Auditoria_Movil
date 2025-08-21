package com.snaptube.premium.minibar;

import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.LiveData;
import androidx.paging.CachedPagingDataKt;
import androidx.paging.Pager;
import androidx.paging.PagingDataTransforms;
import androidx.paging.PagingSource;
import com.snaptube.premium.minibar.e;
import java.util.Collection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.cr3;
import o.en7;
import o.gt8;
import o.hz4;
import o.io2;
import o.it8;
import o.jl5;
import o.kl5;
import o.mo2;
import o.tu2;
import o.vu0;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class OnlineAudioViewModel extends gt8 {
    public final hz4 a;
    public final io2 b;
    public final LiveData c;

    public OnlineAudioViewModel() {
        hz4 a = en7.a(vu0.j());
        this.a = a;
        io2 F = mo2.F(CachedPagingDataKt.a(new Pager(new jl5(12, 5, false, 12, 9999, 0, 32, null), null, new tu2() { // from class: com.snaptube.premium.minibar.OnlineAudioViewModel$combined$1
            @Override // o.tu2
            @NotNull
            public final PagingSource invoke() {
                return new OnlineMediaPagingSource();
            }
        }, 2, null).a(), it8.a(this)), a, new OnlineAudioViewModel$combined$2(this, null));
        this.b = F;
        this.c = FlowLiveDataConversions.b(F, null, 0L, 3, null);
    }

    public final void C(e eVar) {
        cr3.f(eVar, "sampleViewEvents");
        hz4 hz4Var = this.a;
        hz4Var.setValue(CollectionsKt___CollectionsKt.s0((Collection) hz4Var.getValue(), eVar));
    }

    public final kl5 t(kl5 kl5Var, e eVar) {
        if (eVar instanceof e.a) {
            return PagingDataTransforms.a(kl5Var, new OnlineAudioViewModel$applyEvents$1(eVar, null));
        }
        throw new NoWhenBranchMatchedException();
    }

    public final LiveData y() {
        return this.c;
    }
}
