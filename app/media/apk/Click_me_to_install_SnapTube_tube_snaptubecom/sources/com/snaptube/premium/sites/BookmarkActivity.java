package com.snaptube.premium.sites;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.BaseSwipeBackActivity;
import com.snaptube.premium.adapter.BaseCardSelectableAdapter2;
import com.snaptube.premium.sites.BookmarkActivity;
import com.snaptube.premium.sites.b;
import com.snaptube.premium.viewmodel.UiDarkConfig;
import com.wandoujia.base.view.c;
import com.wandoujia.mvc.BaseController;
import com.wandoujia.mvc.BaseView;
import java.util.ArrayList;
import java.util.List;
import o.bv8;
import o.hd;
import o.lj3;
import o.o18;
import o.qb0;
import o.qq4;
import o.tu2;
import o.v45;
import o.xq4;
/* loaded from: classes4.dex */
public class BookmarkActivity extends BaseSwipeBackActivity implements b.c {
    public d h;
    public final List i = new ArrayList();
    public List j;
    public List k;
    public ListView l;
    public LinearLayout m;
    public h n;

    /* renamed from: o  reason: collision with root package name */
    public g f469o;

    /* loaded from: classes4.dex */
    public class a implements h {
        public a() {
        }

        @Override // com.snaptube.premium.sites.BookmarkActivity.h
        public void a(List list) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                SiteInfo siteInfo = (SiteInfo) list.get(i);
                if (siteInfo.getType() == 1) {
                    com.snaptube.premium.sites.b.h(BookmarkActivity.this).w(siteInfo.getId(), false);
                    com.snaptube.premium.sites.b.h(BookmarkActivity.this).z(siteInfo.getUrl(), true);
                } else {
                    com.snaptube.premium.sites.b.h(BookmarkActivity.this).j(siteInfo, false);
                    com.snaptube.premium.sites.b.h(BookmarkActivity.this).l(siteInfo.getUrl(), true);
                }
            }
            bv8.i(String.format(BookmarkActivity.this.getString(R.string.toast_bookmark_deleted), Integer.valueOf(size)), 1);
        }
    }

    /* loaded from: classes4.dex */
    public class b implements g {
        public b() {
        }

        @Override // com.snaptube.premium.sites.BookmarkActivity.g
        public void a(List list) {
            int size = list.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                SiteInfo siteInfo = (SiteInfo) list.get(i2);
                if (!TextUtils.isEmpty(siteInfo.getUrl()) && !com.snaptube.premium.sites.b.h(BookmarkActivity.this).p(siteInfo.getUrl()) && -1 != com.snaptube.premium.sites.b.h(BookmarkActivity.this).d(new SpeeddialInfo(siteInfo.getUrl(), siteInfo.getTitle(), siteInfo.getSmallIconUrl(), siteInfo.getLargeIconUrl(), siteInfo.getBackgroundColor(), siteInfo.getForegroundColor(), 1, siteInfo.getTimestamp(), siteInfo.isHot()))) {
                    i++;
                }
            }
            if (i <= 0) {
                bv8.h(R.string.toast_no_bookmark_added, 0);
            } else {
                bv8.i(String.format(BookmarkActivity.this.getString(R.string.toast_multi_add_to_homepage), Integer.valueOf(i)), 1);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c implements Runnable {

        /* loaded from: classes4.dex */
        public class a implements Runnable {
            public final /* synthetic */ List a;
            public final /* synthetic */ List b;

            public a(List list, List list2) {
                this.a = list;
                this.b = list2;
            }

            @Override // java.lang.Runnable
            public void run() {
                int i;
                BookmarkActivity.this.j1(this.a);
                BookmarkActivity.this.i1(this.b);
                BookmarkActivity.this.l1();
                if (BookmarkActivity.this.h.isEmpty()) {
                    BookmarkActivity.this.h.j();
                }
                ListView listView = BookmarkActivity.this.l;
                int i2 = 8;
                if (!BookmarkActivity.this.h.isEmpty()) {
                    i = 0;
                } else {
                    i = 8;
                }
                listView.setVisibility(i);
                LinearLayout linearLayout = BookmarkActivity.this.m;
                if (BookmarkActivity.this.h.isEmpty()) {
                    i2 = 0;
                }
                linearLayout.setVisibility(i2);
            }
        }

        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o18.k(new a(com.snaptube.premium.sites.b.h(BookmarkActivity.this).u(), com.snaptube.premium.sites.b.h(BookmarkActivity.this).s()));
        }
    }

    /* loaded from: classes4.dex */
    public class d extends BaseCardSelectableAdapter2 {
        public h h;
        public g i;

        /* loaded from: classes4.dex */
        public class a implements DialogInterface.OnClickListener {
            public final /* synthetic */ List a;

            public a(List list) {
                this.a = list;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (d.this.h != null) {
                    d.this.h.a(this.a);
                }
                d.this.j();
            }
        }

        public d(Context context) {
            super(context);
        }

        public final void D(Menu menu, int i, int i2, int i3) {
            qq4.h(menu.add(0, i, 0, i2).setIcon(i3), 2);
        }

        public final void E(Menu menu, int i, int i2, int i3, int i4) {
            MenuItem add = menu.add(0, i, 0, i2);
            xq4.c(add, i3, i4);
            qq4.h(add, 2);
        }

        @Override // com.snaptube.premium.adapter.BaseCardSelectableAdapter2
        /* renamed from: F */
        public BaseController n(int i, SiteInfo siteInfo) {
            if (getItemViewType(i) == 1) {
                return new e();
            }
            return new f();
        }

        @Override // com.snaptube.premium.adapter.BaseCardSelectableAdapter2
        /* renamed from: G */
        public BaseView o(int i, SiteInfo siteInfo, ViewGroup viewGroup) {
            if (getItemViewType(i) == 1) {
                return qb0.b(viewGroup);
            }
            return BookmarkView.b(viewGroup);
        }

        public void H(g gVar) {
            this.i = gVar;
        }

        public void I(h hVar) {
            this.h = hVar;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            SiteInfo siteInfo = (SiteInfo) getItem(i);
            if (siteInfo != null) {
                return siteInfo.getId();
            }
            return 0L;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i) {
            if (((SiteInfo) getItem(i)).getType() == 4) {
                return 1;
            }
            return 0;
        }

        @Override // com.snaptube.premium.adapter.BaseCardSelectableAdapter2, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            SiteInfo siteInfo = (SiteInfo) getItem(i);
            if (siteInfo.getType() == 4) {
                BaseView o2 = o(i, siteInfo, viewGroup);
                BaseController n = n(i, siteInfo);
                if (o2 != null && n != null) {
                    n.bind(o2, siteInfo);
                }
                return o2.getView();
            }
            return super.getView(i, view, viewGroup);
        }

        @Override // com.snaptube.premium.adapter.BaseCardSelectableAdapter2
        public boolean m(int i) {
            if (getItemViewType(i) != 1) {
                return true;
            }
            return false;
        }

        @Override // com.snaptube.premium.adapter.BaseCardSelectableAdapter2
        public boolean p(MenuItem menuItem) {
            if (menuItem.getItemId() == R.id.menu_delete_bookmark) {
                new c.e(this.a).m(R.string.title_delete_from_bookmark).k(R.string.ok, new a(i())).h(R.string.cancel, null).p();
                j();
                return true;
            } else if (menuItem.getItemId() == R.id.menu_add_to_homepage) {
                List i = i();
                g gVar = this.i;
                if (gVar != null) {
                    gVar.a(i);
                }
                j();
                return true;
            } else if (menuItem.getItemId() == R.id.action_menu_select_all) {
                BookmarkActivity.this.h.e();
                return true;
            } else if (menuItem.getItemId() == R.id.action_menu_deselect_all) {
                BookmarkActivity.this.h.z();
                return true;
            } else {
                return true;
            }
        }

        @Override // com.snaptube.premium.adapter.BaseCardSelectableAdapter2
        public boolean s(Menu menu) {
            super.s(menu);
            E(menu, R.id.action_menu_select_all, R.string.actionmode_select_all, R.drawable.ic_select_all, R.color.system_main);
            E(menu, R.id.action_menu_deselect_all, R.string.actionmode_unselect_all, R.drawable.ic_unselect_all, R.color.system_main);
            E(menu, R.id.menu_add_to_homepage, R.string.title_add_to_homepage, R.drawable.ic_add, R.color.system_main);
            D(menu, R.id.menu_delete_bookmark, R.string.delete_all_uppercase, R.drawable.ic_delete_blue_selector);
            return true;
        }
    }

    /* loaded from: classes4.dex */
    public static class e implements BaseController {
        public e() {
        }

        @Override // com.wandoujia.mvc.BaseController
        /* renamed from: a */
        public void bind(qb0 qb0Var, SiteInfo siteInfo) {
            qb0Var.getTitleView().setText(siteInfo.getTitle());
        }
    }

    /* loaded from: classes4.dex */
    public class f implements BaseController {

        /* loaded from: classes4.dex */
        public class a implements View.OnClickListener {
            public final /* synthetic */ BookmarkView a;

            public a(BookmarkView bookmarkView) {
                this.a = bookmarkView;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ImageView addView = this.a.getAddView();
                SiteInfo siteInfo = (SiteInfo) addView.getTag();
                if (com.snaptube.premium.sites.b.h(BookmarkActivity.this).p(siteInfo.getUrl())) {
                    if (1 == com.snaptube.premium.sites.b.h(BookmarkActivity.this).l(siteInfo.getUrl(), true)) {
                        addView.setImageResource(R.drawable.ic_item_unselected);
                        bv8.h(R.string.toast_delete_from_speeddial, 0);
                        return;
                    }
                    bv8.h(R.string.toast_fail_delete_from_speeddial, 0);
                }
            }
        }

        /* loaded from: classes4.dex */
        public class b implements View.OnClickListener {
            public final /* synthetic */ BookmarkView a;

            public b(BookmarkView bookmarkView) {
                this.a = bookmarkView;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ImageView addView = this.a.getAddView();
                SiteInfo siteInfo = (SiteInfo) addView.getTag();
                if (!com.snaptube.premium.sites.b.h(BookmarkActivity.this).p(siteInfo.getUrl())) {
                    if (-1 != com.snaptube.premium.sites.b.h(BookmarkActivity.this).d(new SpeeddialInfo(siteInfo.getUrl(), siteInfo.getTitle(), siteInfo.getSmallIconUrl(), siteInfo.getLargeIconUrl(), siteInfo.getBackgroundColor(), siteInfo.getForegroundColor(), 1, siteInfo.getTimestamp(), siteInfo.isHot()))) {
                        addView.setImageResource(R.drawable.ic_item_selected);
                        bv8.h(R.string.toast_add_to_homepage, 0);
                        return;
                    }
                    bv8.h(R.string.toast_fail_add_to_homepage, 0);
                }
            }
        }

        /* loaded from: classes4.dex */
        public class c implements View.OnClickListener {
            public c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SiteInfo siteInfo = (SiteInfo) view.getTag();
                if (BookmarkActivity.this.h != null && siteInfo != null) {
                    BookmarkActivity.this.h.v(siteInfo.getId());
                }
            }
        }

        /* loaded from: classes4.dex */
        public class d implements View.OnClickListener {
            public d() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SiteInfo siteInfo = (SiteInfo) view.getTag();
                if (BookmarkActivity.this.h != null && siteInfo != null) {
                    BookmarkActivity.this.h1(siteInfo);
                    BookmarkActivity.this.finish();
                }
            }
        }

        /* loaded from: classes4.dex */
        public class e implements View.OnLongClickListener {
            public e() {
            }

            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                SiteInfo siteInfo = (SiteInfo) view.getTag();
                if (BookmarkActivity.this.h != null && siteInfo != null) {
                    BookmarkActivity.this.h.v(siteInfo.getId());
                    return false;
                }
                return false;
            }
        }

        public f() {
        }

        @Override // com.wandoujia.mvc.BaseController
        /* renamed from: a */
        public void bind(BookmarkView bookmarkView, SiteInfo siteInfo) {
            int i;
            if (siteInfo != null && bookmarkView != null) {
                int i2 = SpeedDialUtil.i(siteInfo.url);
                if (i2 > 0) {
                    bookmarkView.getTitleView().setText(i2);
                } else {
                    bookmarkView.getTitleView().setText(siteInfo.getTitle());
                }
                String url = siteInfo.getUrl();
                bookmarkView.getSubTitleView().setText(url);
                TextView subTitleView = bookmarkView.getSubTitleView();
                if (TextUtils.isEmpty(url)) {
                    i = 8;
                } else {
                    i = 0;
                }
                subTitleView.setVisibility(i);
                d(bookmarkView, siteInfo);
                c(bookmarkView, siteInfo);
                b(bookmarkView, siteInfo);
            }
        }

        public final void b(BookmarkView bookmarkView, SiteInfo siteInfo) {
            if (com.snaptube.premium.sites.b.h(BookmarkActivity.this).p(siteInfo.getUrl())) {
                bookmarkView.getAddView().setImageResource(R.drawable.ic_item_selected);
                bookmarkView.getAddView().setTag(siteInfo);
                ((View) bookmarkView.getAddView().getParent()).setOnClickListener(new a(bookmarkView));
                return;
            }
            bookmarkView.getAddView().setImageResource(R.drawable.ic_item_unselected);
            bookmarkView.getAddView().setTag(siteInfo);
            ((View) bookmarkView.getAddView().getParent()).setOnClickListener(new b(bookmarkView));
        }

        public final void c(BookmarkView bookmarkView, SiteInfo siteInfo) {
            ImageView iconView = bookmarkView.getIconView();
            iconView.setTag(siteInfo);
            String smallIconUrl = siteInfo.getSmallIconUrl();
            int g = SpeedDialUtil.g(siteInfo.url);
            if (g > 0) {
                iconView.setImageResource(g);
            } else if (TextUtils.isEmpty(smallIconUrl)) {
                iconView.setImageResource(R.drawable.speeddial_icon_placeholder);
            } else {
                lj3.b(bookmarkView).u(smallIconUrl).w(R.drawable.speeddial_icon_placeholder).i(R.drawable.speeddial_icon_placeholder).q(iconView);
            }
            iconView.setOnClickListener(new c());
        }

        public final void d(BookmarkView bookmarkView, SiteInfo siteInfo) {
            bookmarkView.getInfoView().setTag(siteInfo);
            bookmarkView.getInfoView().setOnClickListener(new d());
            bookmarkView.getInfoView().setOnLongClickListener(new e());
        }
    }

    /* loaded from: classes4.dex */
    public interface g {
        void a(List list);
    }

    /* loaded from: classes4.dex */
    public interface h {
        void a(List list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean b1() {
        return Boolean.valueOf(v45.b(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean c1() {
        return Boolean.valueOf(v45.b(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer d1() {
        return Integer.valueOf(getResources().getColor(R.color.bg));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer f1() {
        return Integer.valueOf(getResources().getColor(R.color.bg));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l1() {
        this.i.clear();
        if (!a1().isEmpty()) {
            W0(g1());
            X0(a1());
        }
        X0(Z0());
        this.h.w(this.i);
    }

    @Override // com.snaptube.premium.sites.b.c
    public void S1() {
        o18.i(new c());
    }

    public void W0(SiteInfo siteInfo) {
        this.i.add(siteInfo);
    }

    public void X0(List list) {
        this.i.addAll(list);
    }

    public List Z0() {
        return this.j;
    }

    public List a1() {
        return this.k;
    }

    public SiteInfo g1() {
        return new SiteInfo(getString(R.string.bookmark_my_website));
    }

    public final void h1(SiteInfo siteInfo) {
        if (siteInfo == null) {
            return;
        }
        String url = siteInfo.getUrl();
        if (!TextUtils.isEmpty(url) && url.startsWith("http")) {
            NavigationManager.X0(this, url, siteInfo.getTitle(), false, "bookmark_activity", null, true);
        }
    }

    public void i1(List list) {
        this.j = list;
    }

    public void j1(List list) {
        this.k = list;
    }

    @Override // com.snaptube.base.BaseActivity
    public UiDarkConfig o0() {
        return new UiDarkConfig(new tu2() { // from class: o.lb0
            @Override // o.tu2
            public final Object invoke() {
                Boolean b1;
                b1 = BookmarkActivity.this.b1();
                return b1;
            }
        }, new tu2() { // from class: o.mb0
            @Override // o.tu2
            public final Object invoke() {
                Boolean c1;
                c1 = BookmarkActivity.this.c1();
                return c1;
            }
        }, new tu2() { // from class: o.nb0
            @Override // o.tu2
            public final Object invoke() {
                Integer d1;
                d1 = BookmarkActivity.this.d1();
                return d1;
            }
        }, new tu2() { // from class: o.ob0
            @Override // o.tu2
            public final Object invoke() {
                Integer f1;
                f1 = BookmarkActivity.this.f1();
                return f1;
            }
        });
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        d dVar = this.h;
        if (dVar != null) {
            dVar.j();
        }
        super.onBackPressed();
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_bookmark);
        Intent intent = getIntent();
        if (intent != null && intent.getBooleanExtra("is_add_sites", false)) {
            setTitle(R.string.add_site);
        } else {
            setTitle(R.string.title_bookmark);
        }
        setSupportActionBar((Toolbar) findViewById(R.id.toolbar));
        ActionBar supportActionBar = getSupportActionBar();
        supportActionBar.setDisplayShowHomeEnabled(true);
        supportActionBar.setDisplayHomeAsUpEnabled(true);
        this.l = (ListView) findViewById(R.id.list);
        this.m = (LinearLayout) findViewById(R.id.prompt_no_bookmark);
        this.j = new ArrayList();
        this.k = new ArrayList();
        d dVar = new d(this);
        this.h = dVar;
        this.l.setAdapter((ListAdapter) dVar);
        com.snaptube.premium.sites.b.h(this).c(this);
        S1();
        com.snaptube.premium.sites.b.h(this).g();
        this.n = new a();
        this.f469o = new b();
        this.h.I(this.n);
        this.h.H(this.f469o);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuItem add = menu.add(0, R.id.menu_add_bookmark, 1, R.string.title_add_to_bookmark);
        add.setIcon(R.drawable.ic_add);
        add.setShowAsAction(2);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.menu_add_bookmark) {
            hd.l(this);
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
