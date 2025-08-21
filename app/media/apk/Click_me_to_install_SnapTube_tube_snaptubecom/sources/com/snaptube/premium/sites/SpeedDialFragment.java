package com.snaptube.premium.sites;

import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.snaptube.base.BaseFragment;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.sites.DragSortGridView;
import com.snaptube.premium.sites.b;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import o.bf3;
import o.bo6;
import o.bw2;
import o.ef5;
import o.ev8;
import o.fb1;
import o.fj7;
import o.hi6;
import o.ib8;
import o.j93;
import o.jk1;
import o.ln;
import o.m03;
import o.mj7;
import o.q18;
import o.qr7;
import o.rb7;
import o.v45;
import o.w3;
import o.yh;
import o.yv6;
import o.zw1;
/* loaded from: classes4.dex */
public class SpeedDialFragment extends BaseFragment implements AdapterView.OnItemClickListener, DragSortGridView.g, b.c, DragSortGridView.f, yv6, ef5, j93 {
    public static final String y = PhoenixApplication.y().getString(R.string.tab_sites);
    public Context f;
    public l g;
    public boolean i;
    public boolean j;
    public View k;
    public ScrollView l;
    public DragSortGridView m;
    public qr7 n;

    /* renamed from: o  reason: collision with root package name */
    public qr7 f470o;
    public boolean p;
    public boolean q;
    public String r;
    public boolean s;
    public List t;
    public ActionMode u;
    public View v;
    public DataSetObserver x;
    public List h = new ArrayList();
    public final ActionMode.Callback w = new b();

    /* loaded from: classes4.dex */
    public class a implements ViewTreeObserver.OnPreDrawListener {
        public final /* synthetic */ View a;

        public a(View view) {
            this.a = view;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            int[] iArr = new int[2];
            this.a.getLocationOnScreen(iArr);
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(iArr[0]));
            arrayList.add(Integer.valueOf(iArr[1]));
            arrayList.add(Integer.valueOf(this.a.getMeasuredWidth()));
            arrayList.add(Integer.valueOf(this.a.getMeasuredHeight()));
            RxBus.d().g(1203, arrayList);
            this.a.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
    }

    /* loaded from: classes4.dex */
    public class b implements ActionMode.Callback {
        public b() {
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            SpeedDialFragment.this.s = true;
            actionMode.finish();
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            int i;
            if (SpeedDialFragment.this.p) {
                i = R.menu.menu_edit_done_white;
            } else {
                i = R.menu.menu_edit_done;
            }
            actionMode.getMenuInflater().inflate(i, menu);
            SpeedDialFragment.this.s = false;
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            SpeedDialFragment.this.u = null;
            SpeedDialFragment.this.c3();
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            return false;
        }
    }

    /* loaded from: classes4.dex */
    public class c implements w3 {
        public c() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            SpeedDialFragment.this.j = true;
            SpeedDialFragment.this.o3();
        }
    }

    /* loaded from: classes4.dex */
    public class d implements w3 {
        public d() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(new IllegalStateException(th));
        }
    }

    /* loaded from: classes4.dex */
    public class e extends DataSetObserver {
        public e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            int i;
            View view = SpeedDialFragment.this.v;
            int i2 = 8;
            if (SpeedDialFragment.this.g.getCount() == 0) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
            DragSortGridView dragSortGridView = SpeedDialFragment.this.m;
            if (SpeedDialFragment.this.g.getCount() != 0) {
                i2 = 0;
            }
            dragSortGridView.setVisibility(i2);
        }
    }

    /* loaded from: classes4.dex */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SpeedDialFragment.this.i && SpeedDialFragment.this.u != null) {
                SpeedDialFragment.this.u.finish();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class g extends rb7 {
        public g() {
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(Void r1) {
            if (SpeedDialFragment.this.g != null) {
                SpeedDialFragment.this.g.j();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class h implements Callable {
        public h() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            SpeedDialFragment.this.a3();
            return null;
        }
    }

    /* loaded from: classes4.dex */
    public class i implements w3 {
        public i() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(List list) {
            int size = SpeedDialFragment.this.h.size();
            SpeedDialFragment.this.h.clear();
            SpeedDialFragment.this.h.addAll(list);
            SpeedDialFragment.this.g.o(SpeedDialFragment.this.h);
            if (!SpeedDialFragment.this.g.isEmpty() || !SpeedDialFragment.this.i) {
                SpeedDialFragment.this.i3();
            } else {
                SpeedDialFragment.this.c3();
            }
            if (size != SpeedDialFragment.this.h.size()) {
                SpeedDialFragment.this.h3();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class j implements w3 {
        public j() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
        }
    }

    /* loaded from: classes4.dex */
    public interface k {
        void H(SpeedDialFragment speedDialFragment);
    }

    /* loaded from: classes4.dex */
    public class l extends ArrayAdapter {
        public LayoutInflater a;
        public List b;
        public int c;
        public final List d;
        public final List e;

        /* loaded from: classes4.dex */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SpeeddialInfo speeddialInfo = (SpeeddialInfo) view.getTag();
                if (speeddialInfo.getType() == 1) {
                    l.this.d.add(speeddialInfo);
                } else {
                    l.this.e.add(speeddialInfo);
                }
                l.this.b.remove(speeddialInfo);
                l.this.notifyDataSetChanged();
            }
        }

        /* loaded from: classes4.dex */
        public class b {
            public final View a;
            public final TextView b;
            public final ImageView c;
            public final View d;
            public final AppCompatImageView e;
            public final View f;

            public b(View view) {
                this.a = view;
                this.b = (TextView) view.findViewById(R.id.title);
                this.c = (ImageView) view.findViewById(R.id.favicon);
                this.d = view.findViewById(R.id.background);
                this.e = (AppCompatImageView) view.findViewById(R.id.action_remove);
                this.f = view.findViewById(R.id.progress);
            }

            public void a() {
                boolean z;
                int i;
                int i2;
                int b = jk1.b(this.c.getContext(), 22);
                ev8.h(this.c, b, b);
                this.b.setText(SpeedDialFragment.this.f.getString(R.string.add_site));
                this.b.setTextColor(l.this.c);
                Drawable background = this.d.getBackground();
                if (!SpeedDialFragment.this.p && !v45.b(l.this.getContext())) {
                    z = false;
                } else {
                    z = true;
                }
                Context context = SpeedDialFragment.this.f;
                if (z) {
                    i = R.color.browser_add_site_incognito_bg;
                } else {
                    i = R.color.browser_add_site_bg;
                }
                int color = ContextCompat.getColor(context, i);
                if (background instanceof GradientDrawable) {
                    ((GradientDrawable) background).setColor(color);
                } else {
                    this.d.setBackgroundColor(color);
                }
                Drawable b2 = ln.b(SpeedDialFragment.this.f, R.drawable.ic_add);
                Context context2 = SpeedDialFragment.this.f;
                if (z) {
                    i2 = R.color.white_opacity100;
                } else {
                    i2 = R.color.content_main;
                }
                this.c.setImageDrawable(zw1.a(context2, b2, i2));
                this.e.setVisibility(8);
                this.f.setVisibility(8);
            }

            public void b(SpeeddialInfo speeddialInfo) {
                l.this.i(this.e, speeddialInfo);
                int i = SpeedDialUtil.i(speeddialInfo.url);
                if (i > 0) {
                    this.b.setText(i);
                } else {
                    this.b.setText(speeddialInfo.getTitle());
                }
                this.b.setTextColor(l.this.c);
                Drawable background = this.d.getBackground();
                if (background instanceof GradientDrawable) {
                    ((GradientDrawable) background).setColor(ib8.l(speeddialInfo.backgroundColor));
                } else {
                    this.d.setBackgroundColor(ib8.l(speeddialInfo.backgroundColor));
                }
                int g = SpeedDialUtil.g(speeddialInfo.url);
                if (g <= 0) {
                    SpeedDialFragment.this.e3(speeddialInfo, this.c);
                } else {
                    int b = jk1.b(this.c.getContext(), 44);
                    ev8.h(this.c, b, b);
                    this.c.setImageResource(g);
                }
                PlayerGuideAdPos b2 = mj7.c().b(speeddialInfo.url);
                if (b2 != null) {
                    String x = m03.x(b2);
                    if ((this.f instanceof bf3) && !TextUtils.isEmpty(x)) {
                        ((com.snaptube.premium.app.a) fb1.a(SpeedDialFragment.this.f.getApplicationContext())).D0().c(x, (bf3) this.f);
                    }
                    this.f.setVisibility(0);
                } else {
                    this.f.setVisibility(8);
                }
                SpeedDialFragment.this.j3(this.a, speeddialInfo);
            }
        }

        public l(Context context) {
            super(context, -1);
            this.d = new LinkedList();
            this.e = new LinkedList();
            this.a = LayoutInflater.from(context);
            this.b = new ArrayList();
            this.c = ContextCompat.getColor(getContext(), R.color.text_secondary_color);
        }

        @Override // android.widget.ArrayAdapter
        public void clear() {
            List list = this.b;
            if (list != null) {
                list.clear();
            }
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public int getCount() {
            return l() + (!SpeedDialFragment.this.i ? 1 : 0);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            b bVar;
            SpeeddialInfo item = getItem(i);
            if (view == null) {
                view = this.a.inflate(R.layout.speeddial_sites_item, viewGroup, false);
                bVar = new b(view);
                view.setTag(bVar);
            } else {
                bVar = (b) view.getTag();
            }
            if (item != null) {
                bVar.b(item);
            } else {
                bVar.a();
            }
            return view;
        }

        public final List h(List list) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                SpeeddialInfo speeddialInfo = (SpeeddialInfo) it2.next();
                if (TextUtils.isEmpty(speeddialInfo.getBackgroundColor()) || speeddialInfo.getBackgroundColor().equals("#DDE9F1")) {
                    speeddialInfo.setBackgroundColor("#DDE9F1");
                }
                if (TextUtils.isEmpty(speeddialInfo.getForegroundColor())) {
                    speeddialInfo.setForegroundColor("#ff3e5765");
                }
            }
            return list;
        }

        public final void i(View view, SpeeddialInfo speeddialInfo) {
            int i;
            if (SpeedDialFragment.this.i) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
            view.setTag(speeddialInfo);
            view.setOnClickListener(new a());
            ib8.b(view, jk1.b(PhoenixApplication.y(), 4));
        }

        public void j() {
            this.d.clear();
            this.e.clear();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        /* renamed from: k */
        public SpeeddialInfo getItem(int i) {
            if (i < l()) {
                return (SpeeddialInfo) this.b.get(i);
            }
            return null;
        }

        public final int l() {
            List list = this.b;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public List m() {
            return this.b;
        }

        public int n(int i) {
            if (i < l() && l() > 0) {
                return 0;
            }
            return 1;
        }

        public void o(List list) {
            ArrayList arrayList = new ArrayList(list);
            this.b = arrayList;
            h(arrayList);
            notifyDataSetChanged();
        }
    }

    private void k3() {
        qr7 qr7Var = this.n;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
        this.n = RxBus.d().c(3).g(RxBus.f).s0(new c(), new d());
    }

    @Override // com.snaptube.premium.sites.DragSortGridView.f
    public void C1(int i2, int i3) {
        int i4;
        if (i2 != i3 && i2 >= 0 && i3 < this.h.size() && i3 >= 0 && i2 < this.h.size()) {
            List list = this.h;
            list.add(i3, (SpeeddialInfo) list.remove(i2));
            if (i3 < i2) {
                i4 = i3;
            } else {
                i4 = i2;
            }
            if (i3 >= i2) {
                i2 = i3;
            }
            while (i4 <= i2) {
                ((SpeeddialInfo) this.h.get(i4)).setPosition(i4);
                i4++;
            }
            this.g.o(this.h);
            n3();
        }
    }

    @Override // o.j93
    public void R1(boolean z) {
    }

    @Override // com.snaptube.premium.sites.b.c
    public void S1() {
        o3();
    }

    @Override // o.yv6
    public void T0() {
        bw2.l("/list/sites");
        bo6.K().h("/list/sites", null);
    }

    public final void a3() {
        l lVar = this.g;
        if (lVar != null) {
            List<SpeeddialInfo> list = lVar.d;
            if (list != null) {
                for (SpeeddialInfo speeddialInfo : list) {
                    com.snaptube.premium.sites.b.h(this.f).k(speeddialInfo.getId());
                }
            }
            List<SpeeddialInfo> list2 = this.g.e;
            if (list2 != null) {
                for (SpeeddialInfo speeddialInfo2 : list2) {
                    com.snaptube.premium.sites.b.h(this.f).m(speeddialInfo2);
                }
            }
            this.h = this.g.b;
            n3();
        }
    }

    public final void b3() {
        if (this.i) {
            return;
        }
        this.i = true;
        l lVar = this.g;
        if (lVar != null) {
            lVar.notifyDataSetChanged();
        }
        this.t = new ArrayList(this.h);
        if (getActivity() != null) {
            this.u = getActivity().startActionMode(this.w);
        }
    }

    public final void c3() {
        if (!this.i) {
            return;
        }
        this.i = false;
        if (this.s) {
            f3();
        } else {
            m3();
        }
    }

    public final String d3(SpeeddialInfo speeddialInfo) {
        if (TextUtils.isEmpty(this.r)) {
            this.r = "speeddial_activity";
        }
        if (speeddialInfo == null) {
            return this.r;
        }
        return com.snaptube.premium.share.c.m(com.snaptube.premium.share.c.f(this.r, speeddialInfo.getTitle()));
    }

    public final void e3(SpeeddialInfo speeddialInfo, ImageView imageView) {
        int b2 = jk1.b(imageView.getContext(), 22);
        ev8.h(imageView, b2, b2);
        ((hi6) ((hi6) com.bumptech.glide.a.x(this).y(speeddialInfo.largeIconUrl).e0(R.drawable.speeddial_icon_placeholder)).m(R.drawable.speeddial_icon_placeholder)).H0(imageView);
    }

    public final void f3() {
        rx.c.K(new h()).x0(q18.b).W(yh.c()).v0(new g());
    }

    public final void g3(SpeeddialInfo speeddialInfo) {
        if (speeddialInfo != null) {
            if (fj7.a.b(this.f, speeddialInfo)) {
                return;
            }
            NavigationManager.L0(this.f, speeddialInfo, this.q, d3(speeddialInfo));
            return;
        }
        NavigationManager.U(this.f, true);
    }

    public void h3() {
        List m;
        l lVar = this.g;
        if (lVar == null) {
            m = null;
        } else {
            m = lVar.m();
        }
        if (m != null && !m.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            int size = m.size();
            for (int i2 = 0; i2 < size; i2++) {
                sb.append("<");
                sb.append(((SpeeddialInfo) m.get(i2)).getTitle());
                sb.append(">");
            }
            new ReportPropertyBuilder().setEventName("Exposure").setAction("speeddial_exposure").setProperty("title", sb.toString()).setProperty("card_id", 3002).setProperty("position_source", "browser").reportEvent();
        }
    }

    public final void i3() {
        ScrollView scrollView = this.l;
        if (scrollView != null && this.j) {
            scrollView.smoothScrollTo(0, 0);
            this.j = false;
        }
    }

    public void j3(View view, SpeeddialInfo speeddialInfo) {
        if (speeddialInfo.url.contains("WhatsAppStatusActivity") && Config.U4()) {
            view.getViewTreeObserver().addOnPreDrawListener(new a(view));
        }
    }

    public final void l3() {
        qr7 qr7Var = this.f470o;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
            this.f470o = null;
        }
    }

    public final void m3() {
        this.h = this.t;
        this.t = null;
        l lVar = this.g;
        if (lVar != null) {
            lVar.j();
            this.g.o(this.h);
        }
    }

    @Override // o.j93
    public void n1() {
    }

    public void n3() {
        com.snaptube.premium.sites.b.h(this.f).C(this.h);
    }

    public void o3() {
        l3();
        this.f470o = com.snaptube.premium.sites.b.h(this.f).t().s0(new i(), new j());
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        ((k) fb1.a(context)).H(this);
        this.f = context;
    }

    @Override // o.ef5
    public boolean onBackPressed() {
        if (this.i) {
            c3();
            return true;
        }
        return false;
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z;
        this.k = layoutInflater.inflate(R.layout.speeddial_fragment, viewGroup, false);
        Bundle arguments = getArguments();
        if (arguments != null && !arguments.isEmpty()) {
            z = arguments.getBoolean("ARG_EDIT_MODE");
            this.p = arguments.getBoolean("incognito_mode");
            this.q = arguments.getBoolean("is_from_web");
            this.r = arguments.getString(IntentUtil.POS);
        } else {
            z = false;
        }
        this.m = (DragSortGridView) this.k.findViewById(R.id.grid);
        this.v = this.k.findViewById(R.id.lay_empty);
        l lVar = new l(this.f);
        this.g = lVar;
        this.m.setAdapter((ListAdapter) lVar);
        e eVar = new e();
        this.x = eVar;
        this.g.registerDataSetObserver(eVar);
        this.m.setOnItemClickListener(this);
        this.m.setOnReorderingListener(this);
        this.m.setOnStartDragListener(this);
        ViewCompat.setNestedScrollingEnabled(this.m, false);
        ScrollView scrollView = (ScrollView) this.k.findViewById(R.id.scroll_view);
        this.l = scrollView;
        ViewCompat.setNestedScrollingEnabled(scrollView, true);
        S1();
        com.snaptube.premium.sites.b.h(this.f).c(this);
        if (z) {
            b3();
        }
        if (this.p) {
            this.k.setBackgroundColor(androidx.core.content.res.a.d(getResources(), R.color.black, null));
        }
        this.k.setOnClickListener(new f());
        return this.k;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        DataSetObserver dataSetObserver;
        super.onDestroy();
        com.snaptube.premium.sites.b.h(PhoenixApplication.y()).y(this);
        l lVar = this.g;
        if (lVar != null && (dataSetObserver = this.x) != null) {
            lVar.unregisterDataSetObserver(dataSetObserver);
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f = null;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
        if (this.i) {
            return;
        }
        g3(this.g.getItem(i2));
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        n1();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        s0();
        super.onResume();
        com.snaptube.premium.minibar.c.a.b(getActivity());
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        k3();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        qr7 qr7Var = this.n;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
            this.n = null;
        }
        l3();
    }

    @Override // o.j93
    public void s0() {
    }

    @Override // com.snaptube.premium.sites.DragSortGridView.g
    public boolean w2(AdapterView adapterView, View view, int i2, long j2) {
        if (this.g.n(i2) == 0) {
            b3();
            return false;
        }
        return true;
    }
}
