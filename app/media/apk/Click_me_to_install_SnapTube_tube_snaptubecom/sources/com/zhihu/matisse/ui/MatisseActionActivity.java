package com.zhihu.matisse.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Intent;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import com.zhihu.matisse.R$attr;
import com.zhihu.matisse.R$drawable;
import com.zhihu.matisse.R$id;
import com.zhihu.matisse.R$layout;
import com.zhihu.matisse.R$string;
import com.zhihu.matisse.internal.entity.Album;
import com.zhihu.matisse.internal.entity.Item;
import com.zhihu.matisse.internal.ui.AlbumPreviewActivity;
import com.zhihu.matisse.internal.ui.MediaSelectionFragment;
import com.zhihu.matisse.internal.ui.SelectedPreviewActivity;
import com.zhihu.matisse.internal.ui.widget.CheckRadioView;
import com.zhihu.matisse.internal.ui.widget.IncapableDialog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import o.a27;
import o.c27;
import o.i4;
import o.nn5;
import o.pu6;
import o.qf;
import o.qr7;
import o.sf;
import o.td2;
import o.to4;
import o.vf;
import o.w3;
import o.yh;
import o.yp5;
/* loaded from: classes5.dex */
public class MatisseActionActivity extends AppCompatActivity implements qf.a, MediaSelectionFragment.a, View.OnClickListener, sf.c, sf.e, sf.f, AdapterView.OnItemClickListener {
    public to4 b;
    public c27 d;
    public vf e;
    public TextView f;
    public TextView g;
    public View h;
    public View i;
    public ListView j;
    public LinearLayout k;
    public CheckRadioView l;
    public boolean m;
    public TextView n;
    public View p;
    public MediaSelectionFragment q;
    public MenuItem r;
    public MenuItem s;
    public TextView t;
    public qr7 v;
    public boolean w;
    public final qf a = new qf();
    public final a27 c = x0();

    /* renamed from: o  reason: collision with root package name */
    public boolean f515o = false;
    public final Handler u = new Handler(Looper.getMainLooper());

    /* loaded from: classes5.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(List list) {
            if (MatisseActionActivity.this.d.A != null) {
                MatisseActionActivity.this.d.A.a(list);
                MatisseActionActivity.this.w = false;
            }
        }
    }

    /* loaded from: classes5.dex */
    public class b implements w3 {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            MatisseActionActivity.this.w = false;
        }
    }

    /* loaded from: classes5.dex */
    public class c implements Callable {
        public c() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public List call() {
            return MatisseActionActivity.this.c.c();
        }
    }

    /* loaded from: classes5.dex */
    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            MatisseActionActivity.this.j.setVisibility(8);
        }
    }

    /* loaded from: classes5.dex */
    public class e extends AnimatorListenerAdapter {
        public e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            MatisseActionActivity.this.j.setTranslationY(-MatisseActionActivity.this.j.getHeight());
            MatisseActionActivity.this.j.setAlpha(0.0f);
            MatisseActionActivity.this.j.setVisibility(0);
        }
    }

    /* loaded from: classes5.dex */
    public class f implements Runnable {
        public final /* synthetic */ Cursor a;

        public f(Cursor cursor) {
            this.a = cursor;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.moveToPosition(MatisseActionActivity.this.a.a());
            Album i = Album.i(this.a);
            if (i.f() && c27.b().k) {
                i.a();
            }
            MatisseActionActivity.this.y0(i);
        }
    }

    private void B0(boolean z) {
        MediaSelectionFragment mediaSelectionFragment = this.q;
        if (mediaSelectionFragment != null) {
            mediaSelectionFragment.D2(z);
        }
        this.r.setVisible(!z);
        this.s.setVisible(z);
    }

    private void G0() {
        this.l.setChecked(this.m);
        if (v0() > 0 && this.m) {
            IncapableDialog.A2("", getString(R$string.error_over_original_size, Integer.valueOf(this.d.s))).show(getSupportFragmentManager(), IncapableDialog.class.getName());
            this.l.setChecked(false);
            this.m = false;
        }
    }

    private int v0() {
        int f2 = this.c.f();
        int i = 0;
        for (int i2 = 0; i2 < f2; i2++) {
            Item item = (Item) this.c.b().get(i2);
            if (item.d() && yp5.d(item.d) > this.d.s) {
                i++;
            }
        }
        return i;
    }

    public final void A0() {
        D0();
        this.w = true;
        this.v = rx.c.K(new c()).x0(pu6.d()).W(yh.c()).s0(new a(), new b());
    }

    public final void C0() {
        View view = this.p;
        view.setPivotX(view.getWidth() / 2.0f);
        View view2 = this.p;
        view2.setPivotY(view2.getHeight() / 2.0f);
        if (this.f515o) {
            this.j.animate().translationY(-this.j.getHeight()).alpha(0.0f).setInterpolator(new td2()).setListener(new d()).start();
            this.p.animate().rotationBy(-180.0f).start();
        } else {
            this.j.animate().translationY(0.0f).alpha(1.0f).setInterpolator(new td2()).setListener(new e()).start();
            this.p.animate().rotationBy(180.0f).start();
        }
        boolean z = this.f515o;
        this.f515o = !z;
        z0(z);
    }

    public final void D0() {
        qr7 qr7Var = this.v;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            this.v.unsubscribe();
        }
    }

    public final void E0() {
        int f2 = this.c.f();
        if (f2 == 0) {
            this.f.setEnabled(false);
            this.g.setEnabled(false);
            this.g.setText(getString(R$string.button_sure_default));
        } else if (f2 == 1 && this.d.g()) {
            this.f.setEnabled(true);
            this.g.setText(R$string.button_sure_default);
            this.g.setEnabled(true);
        } else {
            this.f.setEnabled(true);
            this.g.setEnabled(true);
            this.g.setText(getString(R$string.button_sure, Integer.valueOf(f2)));
        }
        if (this.d.q) {
            this.k.setVisibility(0);
            G0();
            return;
        }
        this.k.setVisibility(4);
    }

    public final void H0(Album album) {
        if (TextUtils.isEmpty(this.d.u)) {
            this.n.setText(album.d(this));
        }
    }

    public void h2(Album album, Item item, int i) {
        Intent intent = new Intent(this, AlbumPreviewActivity.class);
        intent.putExtra("extra_album", album);
        intent.putExtra("extra_item", item);
        intent.putExtra("extra_default_bundle", this.c.h());
        intent.putExtra("extra_result_original_enable", this.m);
        startActivityForResult(intent, 23);
    }

    @Override // com.zhihu.matisse.internal.ui.MediaSelectionFragment.a
    public a27 j() {
        return this.c;
    }

    @Override // o.qf.a
    public void k(Cursor cursor) {
        this.e.swapCursor(cursor);
        this.u.post(new f(cursor));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 != -1) {
            return;
        }
        if (i == 23) {
            Bundle bundleExtra = intent.getBundleExtra("extra_result_bundle");
            ArrayList parcelableArrayList = bundleExtra.getParcelableArrayList("state_selection");
            this.m = intent.getBooleanExtra("extra_result_original_enable", false);
            int i3 = bundleExtra.getInt("state_collection_type", 0);
            if (intent.getBooleanExtra("extra_result_apply", false)) {
                Intent intent2 = new Intent();
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                ArrayList<String> arrayList2 = new ArrayList<>();
                if (parcelableArrayList != null) {
                    Iterator it2 = parcelableArrayList.iterator();
                    while (it2.hasNext()) {
                        Item item = (Item) it2.next();
                        arrayList.add(item.a());
                        arrayList2.add(nn5.b(this, item.a()));
                    }
                }
                intent2.putParcelableArrayListExtra("extra_result_selection", arrayList);
                intent2.putStringArrayListExtra("extra_result_selection_path", arrayList2);
                intent2.putExtra("extra_result_original_enable", this.m);
                setResult(-1, intent2);
                finish();
                return;
            }
            this.c.o(parcelableArrayList, i3);
            Fragment findFragmentByTag = getSupportFragmentManager().findFragmentByTag(MediaSelectionFragment.class.getSimpleName());
            if (findFragmentByTag instanceof MediaSelectionFragment) {
                ((MediaSelectionFragment) findFragmentByTag).C2();
            }
            onUpdate();
        } else if (i == 24) {
            Uri d2 = this.b.d();
            String c2 = this.b.c();
            ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
            arrayList3.add(d2);
            ArrayList<String> arrayList4 = new ArrayList<>();
            arrayList4.add(c2);
            Intent intent3 = new Intent();
            intent3.putParcelableArrayListExtra("extra_result_selection", arrayList3);
            intent3.putStringArrayListExtra("extra_result_selection_path", arrayList4);
            setResult(-1, intent3);
            finish();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        setResult(0);
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R$id.button_preview) {
            Intent intent = new Intent(this, SelectedPreviewActivity.class);
            intent.putExtra("extra_default_bundle", this.c.h());
            intent.putExtra("extra_result_original_enable", this.m);
            startActivityForResult(intent, 23);
        } else if (view.getId() == R$id.button_apply) {
            Intent intent2 = new Intent();
            intent2.putParcelableArrayListExtra("extra_result_selection", (ArrayList) this.c.d());
            intent2.putStringArrayListExtra("extra_result_selection_path", (ArrayList) this.c.c());
            intent2.putExtra("extra_result_original_enable", this.m);
            setResult(-1, intent2);
            finish();
        } else if (view.getId() == R$id.originalLayout) {
            int v0 = v0();
            if (v0 > 0) {
                IncapableDialog.A2("", getString(R$string.error_over_original_count, Integer.valueOf(v0), Integer.valueOf(this.d.s))).show(getSupportFragmentManager(), IncapableDialog.class.getName());
                return;
            }
            boolean z = !this.m;
            this.m = z;
            this.l.setChecked(z);
            this.d.getClass();
        } else if (view.getId() == R$id.title_container) {
            C0();
        } else if (view.getId() == R$id.button_action && this.d.A != null && !this.w) {
            A0();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        c27 b2 = c27.b();
        this.d = b2;
        setTheme(b2.d);
        super.onCreate(bundle);
        if (!this.d.p) {
            setResult(0);
            finish();
            return;
        }
        setContentView(R$layout.activity_matisse_action);
        if (this.d.c()) {
            setRequestedOrientation(this.d.e);
        }
        if (!this.d.k) {
            Toolbar toolbar = (Toolbar) findViewById(R$id.toolbar);
            setSupportActionBar(toolbar);
            ActionBar supportActionBar = getSupportActionBar();
            supportActionBar.setDisplayShowTitleEnabled(false);
            supportActionBar.setDisplayHomeAsUpEnabled(true);
            Drawable navigationIcon = toolbar.getNavigationIcon();
            TypedArray obtainStyledAttributes = getTheme().obtainStyledAttributes(new int[]{R$attr.toolbar_navigation_icon_color});
            int color = obtainStyledAttributes.getColor(0, 0);
            obtainStyledAttributes.recycle();
            if (color != 0) {
                navigationIcon.setColorFilter(color, PorterDuff.Mode.SRC_IN);
            }
            this.f = (TextView) findViewById(R$id.button_preview);
            this.g = (TextView) findViewById(R$id.button_apply);
            this.f.setOnClickListener(this);
            this.g.setOnClickListener(this);
            this.h = findViewById(R$id.container);
            this.i = findViewById(R$id.empty_view);
            this.k = (LinearLayout) findViewById(R$id.originalLayout);
            this.l = (CheckRadioView) findViewById(R$id.original);
            this.j = (ListView) findViewById(R$id.album_list);
            this.p = findViewById(R$id.iv_arrow);
            this.n = (TextView) findViewById(R$id.selected_album);
            this.t = (TextView) findViewById(R$id.button_action);
            this.k.setOnClickListener(this);
            this.t.setOnClickListener(this);
            findViewById(R$id.title_container).setOnClickListener(this);
            this.c.m(bundle);
            if (bundle != null) {
                this.m = bundle.getBoolean("checkState");
            }
            E0();
            vf vfVar = new vf(this, null, false);
            this.e = vfVar;
            this.j.setAdapter((ListAdapter) vfVar);
            this.j.setOnItemClickListener(this);
            this.a.c(this, this);
            this.a.f(bundle);
            this.a.b();
            return;
        }
        this.b = new to4(this);
        this.d.getClass();
        throw new RuntimeException("Don't forget to set CaptureStrategy.");
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuItem add = menu.add(0, R$id.menu_action_select_all, 0, R$string.menu_select_all);
        this.r = add;
        add.setIcon(R$drawable.ic_matisse_select_all).setShowAsAction(2);
        MenuItem add2 = menu.add(0, R$id.menu_action_deselect_all, 0, R$string.menu_deselect_all);
        this.s = add2;
        add2.setIcon(R$drawable.ic_matisse_unselect_all).setShowAsAction(2);
        this.s.setVisible(false);
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.u.removeCallbacksAndMessages(null);
        D0();
        super.onDestroy();
        this.a.d();
        this.d.getClass();
        this.d.getClass();
    }

    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.a.h(i);
        this.e.getCursor().moveToPosition(i);
        Album i2 = Album.i(this.e.getCursor());
        if (i2.f() && c27.b().k) {
            i2.a();
        }
        y0(i2);
        C0();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
            return true;
        } else if (menuItem.getItemId() == R$id.menu_action_select_all) {
            B0(true);
            return true;
        } else if (menuItem.getItemId() == R$id.menu_action_deselect_all) {
            B0(false);
            return true;
        } else {
            return super.onOptionsItemSelected(menuItem);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.c.n(bundle);
        this.a.g(bundle);
        bundle.putBoolean("checkState", this.m);
    }

    @Override // o.sf.c
    public void onUpdate() {
        E0();
        this.e.notifyDataSetChanged();
        this.d.getClass();
        if (!this.d.v) {
            this.g.performClick();
        }
        boolean z = true;
        if (this.q != null) {
            z0(true);
        }
        int f2 = this.c.f();
        TextView textView = this.t;
        if (f2 <= 0) {
            z = false;
        }
        textView.setEnabled(z);
        i4 i4Var = this.d.A;
        if (i4Var != null) {
            i4Var.b(this.t, f2);
        }
    }

    @Override // o.sf.f
    public void t() {
        to4 to4Var = this.b;
        if (to4Var != null) {
            to4Var.b(this, 24);
        }
    }

    @Override // o.qf.a
    public void w() {
        this.e.swapCursor(null);
    }

    public a27 x0() {
        return new a27(this);
    }

    public final void y0(Album album) {
        H0(album);
        if (album.f() && album.h()) {
            this.h.setVisibility(8);
            this.i.setVisibility(0);
            z0(false);
            return;
        }
        this.h.setVisibility(0);
        this.i.setVisibility(8);
        this.q = MediaSelectionFragment.B2(album);
        getSupportFragmentManager().beginTransaction().replace(R$id.container, this.q, MediaSelectionFragment.class.getSimpleName()).commitAllowingStateLoss();
        z0(true);
    }

    public final void z0(boolean z) {
        MediaSelectionFragment mediaSelectionFragment;
        MenuItem menuItem = this.r;
        if (menuItem != null && this.s != null) {
            if (z && (mediaSelectionFragment = this.q) != null) {
                boolean A2 = mediaSelectionFragment.A2();
                this.r.setVisible(!A2);
                this.s.setVisible(A2);
                return;
            }
            menuItem.setVisible(false);
            this.s.setVisible(false);
        }
    }
}
