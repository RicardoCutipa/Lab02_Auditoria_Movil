package com.snaptube.premium.history.data;

import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.reyclerbin.db.AppDatabase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import o.cr3;
import o.dd8;
import o.jv2;
import o.m33;
import o.nf1;
import o.tm6;
import o.tu2;
import o.wt7;
import o.y23;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class HistoryRepository {
    public static final a c = new a(null);
    public final m33 a;
    public final wt7 b;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public HistoryRepository() {
        this(null, 1, null);
    }

    public final void b(final List list) {
        cr3.f(list, "histories");
        tm6.d(null, new tu2() { // from class: com.snaptube.premium.history.data.HistoryRepository$delete$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m140invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m140invoke() {
                m33 m33Var;
                m33Var = HistoryRepository.this.a;
                m33Var.b(list);
            }
        }, 1, null);
    }

    public final y23 c(String str) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        return this.a.c(str);
    }

    public final List d() {
        return e(100, this.a.g(), new jv2() { // from class: com.snaptube.premium.history.data.HistoryRepository$getAllPath$1
            {
                super(2);
            }

            @Override // o.jv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Number) obj).intValue(), ((Number) obj2).intValue());
            }

            @NotNull
            public final List<String> invoke(int i, int i2) {
                m33 m33Var;
                m33Var = HistoryRepository.this.a;
                return m33Var.h(i, i2);
            }
        });
    }

    public final List e(int i, int i2, jv2 jv2Var) {
        ArrayList arrayList = new ArrayList();
        int i3 = i2 / i;
        int i4 = 0;
        do {
            arrayList.addAll((Collection) jv2Var.invoke(Integer.valueOf(i), Integer.valueOf(i4 * i)));
            i4++;
        } while (i4 < i3);
        int i5 = i2 % i;
        if (i5 == 0) {
            return arrayList;
        }
        arrayList.addAll((Collection) jv2Var.invoke(Integer.valueOf(i5), Integer.valueOf(i4 * i)));
        return arrayList;
    }

    public final void f(final y23 y23Var) {
        cr3.f(y23Var, "history");
        tm6.d(null, new tu2() { // from class: com.snaptube.premium.history.data.HistoryRepository$insert$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m141invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m141invoke() {
                m33 m33Var;
                m33Var = HistoryRepository.this.a;
                m33Var.i(y23Var);
            }
        }, 1, null);
    }

    public final void g(final y23 y23Var) {
        cr3.f(y23Var, "history");
        tm6.d(null, new tu2() { // from class: com.snaptube.premium.history.data.HistoryRepository$updateHistory$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m142invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m142invoke() {
                m33 m33Var;
                m33Var = HistoryRepository.this.a;
                m33Var.d(y23Var);
            }
        }, 1, null);
    }

    public HistoryRepository(m33 m33Var) {
        cr3.f(m33Var, "historyDao");
        this.a = m33Var;
        this.b = AppDatabase.a.d().s();
    }

    public /* synthetic */ HistoryRepository(m33 m33Var, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? AppDatabase.a.d().q() : m33Var);
    }
}
