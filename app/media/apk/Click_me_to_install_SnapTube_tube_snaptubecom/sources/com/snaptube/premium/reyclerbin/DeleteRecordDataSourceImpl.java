package com.snaptube.premium.reyclerbin;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.snaptube.util.ProductionEnv;
import java.util.List;
import o.cr3;
import o.cz4;
import o.dd8;
import o.fk1;
import o.hk1;
import o.tm6;
import o.tu2;
import o.vu0;
import o.vu2;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public final class DeleteRecordDataSourceImpl implements hk1 {
    public final fk1 a;

    public DeleteRecordDataSourceImpl(fk1 fk1Var) {
        cr3.f(fk1Var, "deleteRecordDao");
        this.a = fk1Var;
    }

    @Override // o.hk1
    public void a(List list) {
        cr3.f(list, "records");
        this.a.a(list);
    }

    @Override // o.hk1
    public LiveData b(final int i) {
        return Transformations.b(f(i), new vu2() { // from class: com.snaptube.premium.reyclerbin.DeleteRecordDataSourceImpl$observeDeleteRecords$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Boolean) obj).booleanValue());
            }

            @Nullable
            public final LiveData invoke(boolean z) {
                fk1 fk1Var;
                if (z) {
                    fk1Var = DeleteRecordDataSourceImpl.this.a;
                    return fk1Var.e(i);
                }
                cz4 cz4Var = new cz4();
                cz4Var.p(vu0.j());
                return cz4Var;
            }
        });
    }

    @Override // o.hk1
    public void c(final long j) {
        tm6.d(null, new tu2() { // from class: com.snaptube.premium.reyclerbin.DeleteRecordDataSourceImpl$deleteById$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m179invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m179invoke() {
                fk1 fk1Var;
                fk1Var = DeleteRecordDataSourceImpl.this.a;
                fk1Var.d(j);
            }
        }, 1, null);
    }

    @Override // o.hk1
    public void d(final List list) {
        cr3.f(list, "records");
        tm6.d(null, new tu2() { // from class: com.snaptube.premium.reyclerbin.DeleteRecordDataSourceImpl$asyncDelete$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m176invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m176invoke() {
                fk1 fk1Var;
                fk1Var = DeleteRecordDataSourceImpl.this.a;
                fk1Var.c(list);
            }
        }, 1, null);
    }

    public final LiveData f(final int i) {
        final cz4 cz4Var = new cz4();
        tm6.d(null, new tu2() { // from class: com.snaptube.premium.reyclerbin.DeleteRecordDataSourceImpl$checkDb$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m177invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m177invoke() {
                try {
                    DeleteRecordDataSourceImpl.this.g(i);
                    cz4Var.m(Boolean.TRUE);
                } catch (Exception e) {
                    ProductionEnv.throwExceptForDebugging("RecordLoadAllError", e);
                    cz4Var.m(Boolean.FALSE);
                }
            }
        }, 1, null);
        return cz4Var;
    }

    public List g(int i) {
        return this.a.b(i);
    }
}
