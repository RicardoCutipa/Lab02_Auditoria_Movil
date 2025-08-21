package com.zhihu.matisse.ui;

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
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import com.zhihu.matisse.R$attr;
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
import o.a27;
import o.c27;
import o.nn5;
import o.pu7;
import o.qf;
import o.sf;
import o.to4;
import o.vf;
import o.wf;
import o.yp5;
/* loaded from: classes5.dex */
public class MatisseActivity extends AppCompatActivity implements qf.a, AdapterView.OnItemSelectedListener, MediaSelectionFragment.a, View.OnClickListener, sf.c, sf.e, sf.f {
    public to4 b;
    public c27 d;
    public wf e;
    public vf f;
    public TextView g;
    public TextView h;
    public FrameLayout i;
    public View j;
    public View k;
    public LinearLayout l;
    public CheckRadioView m;
    public boolean n;
    public final qf a = new qf();
    public a27 c = new a27(this);

    /* loaded from: classes5.dex */
    public class a implements Runnable {
        public final /* synthetic */ Cursor a;

        public a(Cursor cursor) {
            this.a = cursor;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.isClosed()) {
                return;
            }
            this.a.moveToPosition(MatisseActivity.this.a.a());
            if (TextUtils.isEmpty(MatisseActivity.this.d.u)) {
                wf wfVar = MatisseActivity.this.e;
                MatisseActivity matisseActivity = MatisseActivity.this;
                wfVar.j(matisseActivity, matisseActivity.a.a());
            }
            Album i = Album.i(this.a);
            if (i.f() && c27.b().k) {
                i.a();
            }
            MatisseActivity.this.v0(i);
        }
    }

    private int u0() {
        int f = this.c.f();
        int i = 0;
        for (int i2 = 0; i2 < f; i2++) {
            Item item = (Item) this.c.b().get(i2);
            if (item.d() && yp5.d(item.d) > this.d.s) {
                i++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v0(Album album) {
        if (album.f() && album.h()) {
            this.j.setVisibility(8);
            this.k.setVisibility(0);
            return;
        }
        this.j.setVisibility(0);
        this.k.setVisibility(8);
        getSupportFragmentManager().beginTransaction().replace(R$id.container, MediaSelectionFragment.B2(album), MediaSelectionFragment.class.getSimpleName()).commitAllowingStateLoss();
    }

    private void x0() {
        int f = this.c.f();
        if (f == 0) {
            this.g.setEnabled(false);
            this.h.setEnabled(false);
            this.h.setText(getString(R$string.button_sure_default));
        } else if (f == 1 && this.d.g()) {
            this.g.setEnabled(true);
            this.h.setText(R$string.button_sure_default);
            this.h.setEnabled(true);
        } else {
            this.g.setEnabled(true);
            this.h.setEnabled(true);
            this.h.setText(getString(R$string.button_sure, Integer.valueOf(f)));
        }
        if (this.d.q) {
            this.l.setVisibility(0);
            y0();
            return;
        }
        this.l.setVisibility(4);
    }

    private void y0() {
        this.m.setChecked(this.n);
        if (u0() > 0 && this.n) {
            IncapableDialog.A2("", getString(R$string.error_over_original_size, Integer.valueOf(this.d.s))).show(getSupportFragmentManager(), IncapableDialog.class.getName());
            this.m.setChecked(false);
            this.n = false;
        }
    }

    @Override // o.sf.e
    public void h2(Album album, Item item, int i) {
        Intent intent = new Intent(this, AlbumPreviewActivity.class);
        intent.putExtra("extra_album", album);
        intent.putExtra("extra_item", item);
        intent.putExtra("extra_default_bundle", this.c.h());
        intent.putExtra("extra_result_original_enable", this.n);
        startActivityForResult(intent, 23);
    }

    @Override // com.zhihu.matisse.internal.ui.MediaSelectionFragment.a
    public a27 j() {
        return this.c;
    }

    @Override // o.qf.a
    public void k(Cursor cursor) {
        this.f.swapCursor(cursor);
        new Handler(Looper.getMainLooper()).post(new a(cursor));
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
            this.n = intent.getBooleanExtra("extra_result_original_enable", false);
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
                intent2.putExtra("extra_result_original_enable", this.n);
                setResult(-1, intent2);
                finish();
                return;
            }
            this.c.o(parcelableArrayList, i3);
            Fragment findFragmentByTag = getSupportFragmentManager().findFragmentByTag(MediaSelectionFragment.class.getSimpleName());
            if (findFragmentByTag instanceof MediaSelectionFragment) {
                ((MediaSelectionFragment) findFragmentByTag).C2();
            }
            x0();
        } else if (i == 24) {
            Uri d = this.b.d();
            String c = this.b.c();
            ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
            arrayList3.add(d);
            ArrayList<String> arrayList4 = new ArrayList<>();
            arrayList4.add(c);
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
            intent.putExtra("extra_result_original_enable", this.n);
            startActivityForResult(intent, 23);
        } else if (view.getId() == R$id.button_apply) {
            Intent intent2 = new Intent();
            intent2.putParcelableArrayListExtra("extra_result_selection", (ArrayList) this.c.d());
            intent2.putStringArrayListExtra("extra_result_selection_path", (ArrayList) this.c.c());
            intent2.putExtra("extra_result_original_enable", this.n);
            setResult(-1, intent2);
            finish();
        } else if (view.getId() == R$id.originalLayout) {
            int u0 = u0();
            if (u0 > 0) {
                IncapableDialog.A2("", getString(R$string.error_over_original_count, Integer.valueOf(u0), Integer.valueOf(this.d.s))).show(getSupportFragmentManager(), IncapableDialog.class.getName());
                return;
            }
            boolean z = !this.n;
            this.n = z;
            this.m.setChecked(z);
            this.d.getClass();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int i;
        c27 b = c27.b();
        this.d = b;
        setTheme(b.d);
        super.onCreate(bundle);
        if (!this.d.p) {
            setResult(0);
            finish();
            return;
        }
        setContentView(R$layout.activity_matisse);
        if (this.d.c()) {
            setRequestedOrientation(this.d.e);
        }
        if (!this.d.k) {
            int i2 = R$id.toolbar;
            Toolbar toolbar = (Toolbar) findViewById(i2);
            setSupportActionBar(toolbar);
            ActionBar supportActionBar = getSupportActionBar();
            supportActionBar.setDisplayShowTitleEnabled(false);
            supportActionBar.setDisplayHomeAsUpEnabled(true);
            Drawable navigationIcon = toolbar.getNavigationIcon();
            TypedArray obtainStyledAttributes = getTheme().obtainStyledAttributes(new int[]{R$attr.album_element_color});
            int color = obtainStyledAttributes.getColor(0, 0);
            obtainStyledAttributes.recycle();
            navigationIcon.setColorFilter(color, PorterDuff.Mode.SRC_IN);
            pu7.d(toolbar);
            pu7.a(this, true, true, 0, 0, true);
            FrameLayout frameLayout = (FrameLayout) findViewById(R$id.bottom_toolbar);
            this.i = frameLayout;
            if (this.d.t) {
                i = 8;
            } else {
                i = 0;
            }
            frameLayout.setVisibility(i);
            this.g = (TextView) findViewById(R$id.button_preview);
            this.h = (TextView) findViewById(R$id.button_apply);
            this.g.setOnClickListener(this);
            this.h.setOnClickListener(this);
            this.j = findViewById(R$id.container);
            this.k = findViewById(R$id.empty_view);
            this.l = (LinearLayout) findViewById(R$id.originalLayout);
            this.m = (CheckRadioView) findViewById(R$id.original);
            this.l.setOnClickListener(this);
            this.c.m(bundle);
            if (bundle != null) {
                this.n = bundle.getBoolean("checkState");
            }
            x0();
            TextView textView = (TextView) findViewById(R$id.selected_album);
            this.f = new vf(this, null, false);
            wf wfVar = new wf(this);
            this.e = wfVar;
            wfVar.g(this);
            this.e.i(textView);
            this.e.h(findViewById(i2));
            this.e.f(this.f);
            if (TextUtils.isEmpty(this.d.u)) {
                toolbar.setTitle("");
                textView.setVisibility(0);
            } else {
                toolbar.setTitle(this.d.u);
                textView.setVisibility(8);
            }
            this.a.c(this, this);
            this.a.f(bundle);
            this.a.b();
            return;
        }
        this.b = new to4(this);
        this.d.getClass();
        throw new RuntimeException("Don't forget to set CaptureStrategy.");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.a.d();
        this.d.getClass();
        this.d.getClass();
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        this.a.h(i);
        this.f.getCursor().moveToPosition(i);
        Album i2 = Album.i(this.f.getCursor());
        if (i2.f() && c27.b().k) {
            i2.a();
        }
        v0(i2);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView) {
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.c.n(bundle);
        this.a.g(bundle);
        bundle.putBoolean("checkState", this.n);
    }

    @Override // o.sf.c
    public void onUpdate() {
        x0();
        this.d.getClass();
        if (!this.d.v) {
            this.h.performClick();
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
        this.f.swapCursor(null);
    }
}
