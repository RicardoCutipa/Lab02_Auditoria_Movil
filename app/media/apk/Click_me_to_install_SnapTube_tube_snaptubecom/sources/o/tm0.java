package o;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.R;
import com.snaptube.premium.clean.CleanJunkStatusManager;
/* loaded from: classes3.dex */
public final class tm0 extends r22 {
    public final String a;
    public final String b;
    public a c;

    /* loaded from: classes3.dex */
    public interface a {
        void a();

        void b(String str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tm0(Context context, String str, String str2) {
        super(context);
        cr3.f(context, "context");
        cr3.f(str, "newDownloadDir");
        cr3.f(str2, IntentUtil.POS);
        this.a = str;
        this.b = str2;
    }

    public static final void g(tm0 tm0Var, View view) {
        cr3.f(tm0Var, "this$0");
        es1.c(tm0Var.b, false, CleanJunkStatusManager.a.o());
        a aVar = tm0Var.c;
        if (aVar != null) {
            aVar.b(tm0Var.a);
        }
    }

    public static final void h(tm0 tm0Var, View view) {
        cr3.f(tm0Var, "this$0");
        a aVar = tm0Var.c;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // o.r22
    public int c() {
        return R.layout.dialog_choose_ext_sd_card_notice;
    }

    public final void i(a aVar) {
        this.c = aVar;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        findViewById(R.id.btn_continue).setOnClickListener(new View.OnClickListener() { // from class: o.rm0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                tm0.g(tm0.this, view);
            }
        });
        findViewById(R.id.btn_cancel).setOnClickListener(new View.OnClickListener() { // from class: o.sm0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                tm0.h(tm0.this, view);
            }
        });
    }
}
