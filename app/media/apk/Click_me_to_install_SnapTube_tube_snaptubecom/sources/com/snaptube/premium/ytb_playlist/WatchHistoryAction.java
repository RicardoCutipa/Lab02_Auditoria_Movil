package com.snaptube.premium.ytb_playlist;

import android.content.Context;
import android.content.DialogInterface;
import com.google.gson.reflect.TypeToken;
import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.dataadapter.model.Button;
import com.snaptube.dataadapter.model.ConfirmDialog;
import com.snaptube.dataadapter.model.ServiceEndpoint;
import com.snaptube.premium.R;
import com.snaptube.premium.views.a;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.base.view.c;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import o.bv8;
import o.d79;
import o.fb1;
import o.q18;
import o.q48;
import o.ri0;
import o.sc9;
import o.w3;
import o.yh;
/* loaded from: classes4.dex */
public class WatchHistoryAction {
    public Context a;
    public List b;
    public Map c = new HashMap();
    public com.wandoujia.base.view.c d;
    @Inject
    IYouTubeDataAdapter e;

    /* loaded from: classes4.dex */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    /* loaded from: classes4.dex */
    public class b implements DialogInterface.OnClickListener {
        public final /* synthetic */ Button a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;

        public b(Button button, int i, int i2) {
            this.a = button;
            this.b = i;
            this.c = i2;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            WatchHistoryAction.this.i(this.a, R.string.operation_success, R.string.toast_operation_failed, this.b, this.c);
        }
    }

    /* loaded from: classes4.dex */
    public class c implements w3 {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ Button c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;

        public c(int i, int i2, Button button, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = button;
            this.d = i3;
            this.e = i4;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Boolean bool) {
            int i;
            boolean booleanValue = bool.booleanValue();
            if (booleanValue) {
                RxBus.d().i(new RxBus.d(1059));
            }
            if (booleanValue) {
                i = this.a;
            } else {
                i = this.b;
            }
            q48.l(WatchHistoryAction.this.a, i);
            WatchHistoryAction.this.e();
            RxBus.d().f(1015);
            sc9.h(this.c.getText(), this.d, this.e, true);
        }
    }

    /* loaded from: classes4.dex */
    public class d implements w3 {
        public final /* synthetic */ int a;
        public final /* synthetic */ Button b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        public d(int i, Button button, int i2, int i3) {
            this.a = i;
            this.b = button;
            this.c = i2;
            this.d = i3;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
            q48.l(WatchHistoryAction.this.a, this.a);
            WatchHistoryAction.this.e();
            sc9.h(this.b.getText(), this.c, this.d, false);
        }
    }

    /* loaded from: classes4.dex */
    public class e implements Callable {
        public final /* synthetic */ ServiceEndpoint a;

        public e(ServiceEndpoint serviceEndpoint) {
            this.a = serviceEndpoint;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Boolean call() {
            return Boolean.valueOf(WatchHistoryAction.this.e.executeCommand(this.a));
        }
    }

    /* loaded from: classes4.dex */
    public interface f {
        void F(WatchHistoryAction watchHistoryAction);
    }

    public WatchHistoryAction(Context context, Card card) {
        this.a = context;
        this.b = h(card);
        if (context != null) {
            ((f) fb1.a(context)).F(this);
        }
    }

    public List d() {
        int size;
        this.c.clear();
        List list = this.b;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        ArrayList arrayList = new ArrayList();
        if (size > 0) {
            Button button = (Button) this.b.get(0);
            arrayList.add(new a.c(R.id.menu_delete_watch_history, button.getText(), R.drawable.ic_delete));
            this.c.put(Integer.valueOf((int) R.id.menu_delete_watch_history), button);
        }
        if (size > 1) {
            Button button2 = (Button) this.b.get(1);
            arrayList.add(new a.c(R.id.menu_pause_watch_history, button2.getText(), R.drawable.ic_pause));
            this.c.put(Integer.valueOf((int) R.id.menu_pause_watch_history), button2);
        }
        return arrayList;
    }

    public final void e() {
        com.wandoujia.base.view.c cVar = this.d;
        if (cVar != null && cVar.isShowing()) {
            this.d.dismiss();
            this.d = null;
        }
    }

    public void f(int i) {
        Button button;
        Map map = this.c;
        if (map == null) {
            button = null;
        } else {
            button = (Button) map.get(Integer.valueOf(i));
        }
        g(button);
    }

    public void g(Button button) {
        int indexOf;
        int size;
        if (button != null && this.a != null) {
            ConfirmDialog confirmDialog = button.getConfirmDialog();
            List list = this.b;
            if (list == null) {
                indexOf = 0;
            } else {
                indexOf = list.indexOf(button);
            }
            List list2 = this.b;
            if (list2 == null) {
                size = 0;
            } else {
                size = list2.size();
            }
            if (confirmDialog == null) {
                i(button, R.string.operation_success, R.string.toast_operation_failed, indexOf, size);
            } else {
                j(button, confirmDialog, indexOf, size);
            }
        }
    }

    public final List h(Card card) {
        CardAnnotation c2 = ri0.c(card, 20056);
        if (c2 != null) {
            try {
                return (List) d79.J0(c2.stringValue, new TypeToken<List<Button>>() { // from class: com.snaptube.premium.ytb_playlist.WatchHistoryAction.6
                }.getType());
            } catch (Exception e2) {
                ProductionEnv.throwExceptForDebugging(new RuntimeException("Parse watch history error", e2));
            }
        }
        return null;
    }

    public final void i(Button button, int i, int i2, int i3, int i4) {
        ServiceEndpoint defaultServiceEndpoint = button.getDefaultServiceEndpoint();
        Context context = this.a;
        if (context != null && this.e != null && defaultServiceEndpoint != null && k(context)) {
            sc9.g(button.getText(), i3, i4);
            rx.c.K(new e(defaultServiceEndpoint)).x0(q18.c).W(yh.c()).s0(new c(i, i2, button, i3, i4), new d(i2, button, i3, i4));
        }
    }

    public final void j(Button button, ConfirmDialog confirmDialog, int i, int i2) {
        Context context = this.a;
        if (context == null) {
            return;
        }
        new c.e(context).n(confirmDialog.getTitle()).g(confirmDialog.getMessage()).l(confirmDialog.getConfirmButtonText(), new b(button, i, i2)).i(confirmDialog.getCancelButtonText(), new a()).p();
    }

    public final boolean k(Context context) {
        com.wandoujia.base.view.c cVar = this.d;
        if (cVar != null && cVar.isShowing()) {
            return false;
        }
        this.d = new c.e(context).o(bv8.b(context, R.layout.item_wait_loading)).c(false).p();
        return true;
    }
}
