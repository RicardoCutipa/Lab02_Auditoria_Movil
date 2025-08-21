package com.snaptube.premium.web.history;

import android.app.Application;
import android.text.format.DateUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.premium.base.ui.R$drawable;
import com.snaptube.premium.web.R$id;
import com.snaptube.premium.web.R$layout;
import com.snaptube.premium.web.history.HistoryAdapter;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import o.a43;
import o.b43;
import o.cr3;
import o.dd8;
import o.nd0;
import o.nf1;
import o.t33;
import o.v3;
import o.vu2;
import o.w3;
import o.yh;
import rx.e;
/* loaded from: classes4.dex */
public final class HistoryAdapter extends RecyclerView.Adapter {
    public static final a e = new a(null);
    public final Application a;
    public final c b;
    public b43 c;
    public final ArrayList d;

    /* loaded from: classes4.dex */
    public final class ContentViewHolder extends b {
        public final ImageView b;
        public final ImageView c;
        public final TextView d;
        public final TextView e;
        public final /* synthetic */ HistoryAdapter f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContentViewHolder(HistoryAdapter historyAdapter, View view) {
            super(historyAdapter, view);
            cr3.f(view, "itemView");
            this.f = historyAdapter;
            View findViewById = view.findViewById(R$id.delete);
            cr3.e(findViewById, "itemView.findViewById(R.id.delete)");
            this.b = (ImageView) findViewById;
            View findViewById2 = view.findViewById(R$id.icon);
            cr3.e(findViewById2, "itemView.findViewById(R.id.icon)");
            this.c = (ImageView) findViewById2;
            View findViewById3 = view.findViewById(R$id.title);
            cr3.e(findViewById3, "itemView.findViewById(R.id.title)");
            this.d = (TextView) findViewById3;
            View findViewById4 = view.findViewById(R$id.url);
            cr3.e(findViewById4, "itemView.findViewById(R.id.url)");
            this.e = (TextView) findViewById4;
        }

        public static final void U(final HistoryAdapter historyAdapter, String str, final a43 a43Var, View view) {
            cr3.f(historyAdapter, "this$0");
            cr3.f(str, "$url");
            cr3.f(a43Var, "$node");
            rx.b e = historyAdapter.q().b(str).e(yh.c());
            v3 v3Var = new v3() { // from class: o.k33
                @Override // o.v3
                public final void call() {
                    HistoryAdapter.ContentViewHolder.V(HistoryAdapter.this, a43Var);
                }
            };
            final HistoryAdapter$ContentViewHolder$bind$1$2 historyAdapter$ContentViewHolder$bind$1$2 = new vu2() { // from class: com.snaptube.premium.web.history.HistoryAdapter$ContentViewHolder$bind$1$2
                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return dd8.a;
                }

                public final void invoke(Throwable th) {
                    ProductionEnv.throwExceptForDebugging(th);
                }
            };
            e.g(v3Var, new w3() { // from class: o.l33
                @Override // o.w3
                public final void call(Object obj) {
                    HistoryAdapter.ContentViewHolder.W(vu2.this, obj);
                }
            });
            historyAdapter.n().a(str);
        }

        public static final void V(HistoryAdapter historyAdapter, a43 a43Var) {
            a43 a43Var2;
            cr3.f(historyAdapter, "this$0");
            cr3.f(a43Var, "$node");
            int indexOf = historyAdapter.d.indexOf(a43Var);
            int i = indexOf - 1;
            a43 a43Var3 = null;
            if (i < 0) {
                a43Var2 = null;
            } else {
                a43Var2 = (a43) historyAdapter.d.get(i);
            }
            int i2 = indexOf + 1;
            if (i2 < historyAdapter.d.size()) {
                a43Var3 = (a43) historyAdapter.d.get(i2);
            }
            historyAdapter.d.remove(a43Var);
            if (a43Var2 != null && a43Var2.c() == 0 && (a43Var3 == null || a43Var3.c() == 0)) {
                historyAdapter.d.remove(a43Var2);
            }
            historyAdapter.notifyDataSetChanged();
        }

        public static final void W(vu2 vu2Var, Object obj) {
            cr3.f(vu2Var, "$tmp0");
            vu2Var.invoke(obj);
        }

        public static final void X(HistoryAdapter historyAdapter, String str, View view) {
            cr3.f(historyAdapter, "this$0");
            cr3.f(str, "$url");
            historyAdapter.n().b(str);
        }

        @Override // com.snaptube.premium.web.history.HistoryAdapter.b
        public void O(final a43 a43Var) {
            cr3.f(a43Var, "node");
            if (a43Var.c() != 1) {
                ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("node is not content node"));
                return;
            }
            t33 a = a43Var.a();
            if (a == null) {
                return;
            }
            this.d.setText(a.b());
            final String c = a.c();
            this.e.setText(c);
            ImageView imageView = this.b;
            final HistoryAdapter historyAdapter = this.f;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: o.i33
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HistoryAdapter.ContentViewHolder.U(HistoryAdapter.this, c, a43Var, view);
                }
            });
            nd0.a.e(c, R$drawable.ic_document_old, this.c);
            View view = this.itemView;
            final HistoryAdapter historyAdapter2 = this.f;
            view.setOnClickListener(new View.OnClickListener() { // from class: o.j33
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    HistoryAdapter.ContentViewHolder.X(HistoryAdapter.this, c, view2);
                }
            });
        }
    }

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public abstract class b extends RecyclerView.a0 {
        public final /* synthetic */ HistoryAdapter a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(HistoryAdapter historyAdapter, View view) {
            super(view);
            cr3.f(view, "itemView");
            this.a = historyAdapter;
        }

        public abstract void O(a43 a43Var);
    }

    /* loaded from: classes4.dex */
    public interface c {
        void a(String str);

        void b(String str);
    }

    /* loaded from: classes4.dex */
    public final class d extends b {
        public final TextView b;
        public final /* synthetic */ HistoryAdapter c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(HistoryAdapter historyAdapter, View view) {
            super(historyAdapter, view);
            cr3.f(view, "itemView");
            this.c = historyAdapter;
            View findViewById = view.findViewById(R$id.title);
            cr3.e(findViewById, "itemView.findViewById(R.id.title)");
            this.b = (TextView) findViewById;
        }

        @Override // com.snaptube.premium.web.history.HistoryAdapter.b
        public void O(a43 a43Var) {
            cr3.f(a43Var, "node");
            if (a43Var.c() != 0) {
                ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("node is not title node"));
            } else {
                this.b.setText(a43Var.b());
            }
        }
    }

    public HistoryAdapter(Application application, c cVar) {
        cr3.f(application, MimeTypes.BASE_TYPE_APPLICATION);
        cr3.f(cVar, "clickListener");
        this.a = application;
        this.b = cVar;
        this.c = com.snaptube.premium.web.history.a.b.a(application);
        this.d = new ArrayList();
    }

    public static final void s(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void t(Throwable th) {
        ProductionEnv.throwExceptForDebugging(th);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.d.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return p(i).c();
    }

    public final void m() {
        this.d.clear();
        notifyDataSetChanged();
    }

    public final c n() {
        return this.b;
    }

    public final String o(t33 t33Var) {
        if (DateUtils.isToday(t33Var.a())) {
            String string = GlobalConfig.getAppContext().getString(R$string.today);
            cr3.e(string, "getAppContext().getStrin…ujia.base.R.string.today)");
            return string;
        } else if (DateUtils.isToday(t33Var.a() + TimeUnit.DAYS.toMillis(1L))) {
            String string2 = GlobalConfig.getAppContext().getString(R$string.yesterday);
            cr3.e(string2, "getAppContext().getStrin….base.R.string.yesterday)");
            return string2;
        } else {
            String formatDateTime = DateUtils.formatDateTime(GlobalConfig.getAppContext(), t33Var.a(), 22);
            cr3.e(formatDateTime, "formatDateTime(GlobalCon…ils.FORMAT_SHOW_WEEKDAY))");
            return formatDateTime;
        }
    }

    public final a43 p(int i) {
        Object obj = this.d.get(i);
        cr3.e(obj, "data[position]");
        return (a43) obj;
    }

    public final b43 q() {
        return this.c;
    }

    public final void r() {
        e c2 = this.c.c(500).c(yh.c());
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.web.history.HistoryAdapter$loadHistoryData$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List) obj);
                return dd8.a;
            }

            public final void invoke(List<t33> list) {
                String o2;
                cr3.e(list, "list");
                HistoryAdapter historyAdapter = HistoryAdapter.this;
                String str = "";
                for (t33 t33Var : list) {
                    o2 = historyAdapter.o(t33Var);
                    if (!cr3.a(o2, str)) {
                        historyAdapter.d.add(new a43(0, o2, null));
                        str = o2;
                    }
                    historyAdapter.d.add(new a43(1, o2, t33Var));
                }
                HistoryAdapter.this.notifyDataSetChanged();
            }
        };
        c2.d(new w3() { // from class: o.g33
            @Override // o.w3
            public final void call(Object obj) {
                HistoryAdapter.s(vu2.this, obj);
            }
        }, new w3() { // from class: o.h33
            @Override // o.w3
            public final void call(Object obj) {
                HistoryAdapter.t((Throwable) obj);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: u */
    public void onBindViewHolder(b bVar, int i) {
        cr3.f(bVar, "holder");
        a43 p = p(i);
        if (p != null) {
            bVar.O(p);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: v */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        if (i == 0) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.history_title, viewGroup, false);
            cr3.e(inflate, "from(parent.context).inf…ory_title, parent, false)");
            return new d(this, inflate);
        }
        View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.history_content, viewGroup, false);
        cr3.e(inflate2, "from(parent.context).inf…y_content, parent, false)");
        return new ContentViewHolder(this, inflate2);
    }
}
