package com.dayuwuxian.safebox.ui.home;

import android.content.Context;
import android.view.View;
import com.wandoujia.base.R$string;
import com.wandoujia.base.utils.RxBus;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.as2;
import o.cr3;
import o.dd8;
import o.ve7;
import o.vu2;
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/wandoujia/base/utils/RxBus$d;", "kotlin.jvm.PlatformType", "it", "Lo/dd8;", "invoke", "(Lcom/wandoujia/base/utils/RxBus$d;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public final class SafeBoxHomeFragment$initAfterViewCreated$6 extends Lambda implements vu2 {
    final /* synthetic */ SafeBoxHomeFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafeBoxHomeFragment$initAfterViewCreated$6(SafeBoxHomeFragment safeBoxHomeFragment) {
        super(1);
        this.this$0 = safeBoxHomeFragment;
    }

    public static final void b(ve7.c cVar, View view) {
        cVar.b();
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((RxBus.d) obj);
        return dd8.a;
    }

    public final void invoke(RxBus.d dVar) {
        Context context;
        as2 as2Var;
        as2 as2Var2;
        as2 as2Var3;
        as2 as2Var4;
        int i = dVar.a;
        if (i != 1135) {
            if (i != 1180 || (context = this.this$0.getContext()) == null) {
                return;
            }
            final ve7.c d = ve7.d(context, R$string.add_successfully, 7000);
            d.c(R$string.ok, new View.OnClickListener() { // from class: com.dayuwuxian.safebox.ui.home.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SafeBoxHomeFragment$initAfterViewCreated$6.b(ve7.c.this, view);
                }
            });
            d.f();
            return;
        }
        as2 as2Var5 = null;
        if (cr3.a(dVar.d, 3)) {
            as2Var4 = this.this$0.y;
            if (as2Var4 == null) {
                cr3.w("viewBinding");
                as2Var4 = null;
            }
            as2Var4.h.setCurrentItem(2);
        } else if (cr3.a(dVar.d, 2)) {
            as2Var2 = this.this$0.y;
            if (as2Var2 == null) {
                cr3.w("viewBinding");
                as2Var2 = null;
            }
            as2Var2.h.setCurrentItem(1);
        } else if (cr3.a(dVar.d, 1)) {
            as2Var = this.this$0.y;
            if (as2Var == null) {
                cr3.w("viewBinding");
                as2Var = null;
            }
            as2Var.h.setCurrentItem(0);
        }
        this.this$0.w = true;
        SafeBoxHomeFragment safeBoxHomeFragment = this.this$0;
        as2Var3 = safeBoxHomeFragment.y;
        if (as2Var3 == null) {
            cr3.w("viewBinding");
        } else {
            as2Var5 = as2Var3;
        }
        safeBoxHomeFragment.Z3(as2Var5.h.getCurrentItem());
    }
}
