package com.zhihu.matisse.internal.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager.widget.ViewPager;
import com.zhihu.matisse.R$attr;
import com.zhihu.matisse.R$id;
import com.zhihu.matisse.R$layout;
import com.zhihu.matisse.R$string;
import com.zhihu.matisse.internal.entity.IncapableCause;
import com.zhihu.matisse.internal.entity.Item;
import com.zhihu.matisse.internal.ui.widget.CheckRadioView;
import com.zhihu.matisse.internal.ui.widget.CheckView;
import com.zhihu.matisse.internal.ui.widget.IncapableDialog;
import com.zhihu.matisse.internal.utils.StringPromptType;
import o.a27;
import o.c27;
import o.kf5;
import o.l36;
import o.pu7;
import o.td2;
import o.yp5;
/* loaded from: classes5.dex */
public abstract class BasePreviewActivity extends AppCompatActivity implements View.OnClickListener, ViewPager.i, kf5 {
    public c27 b;
    public ViewPager c;
    public l36 d;
    public CheckView e;
    public TextView f;
    public TextView g;
    public TextView h;
    public LinearLayout j;
    public CheckRadioView k;
    public boolean l;
    public Toolbar m;

    /* renamed from: o  reason: collision with root package name */
    public TextView f514o;
    public final a27 a = y0();
    public int i = -1;
    public boolean n = false;

    /* loaded from: classes5.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BasePreviewActivity basePreviewActivity = BasePreviewActivity.this;
            Item c = basePreviewActivity.d.c(basePreviewActivity.c.getCurrentItem());
            if (BasePreviewActivity.this.a.k(c)) {
                BasePreviewActivity.this.a.q(c);
                BasePreviewActivity basePreviewActivity2 = BasePreviewActivity.this;
                if (basePreviewActivity2.b.f) {
                    basePreviewActivity2.e.setCheckedNum(Integer.MIN_VALUE);
                } else {
                    basePreviewActivity2.e.setChecked(false);
                }
            } else if (BasePreviewActivity.this.v0(c)) {
                BasePreviewActivity.this.a.a(c);
                BasePreviewActivity basePreviewActivity3 = BasePreviewActivity.this;
                if (basePreviewActivity3.b.f) {
                    basePreviewActivity3.e.setCheckedNum(basePreviewActivity3.a.e(c));
                } else {
                    basePreviewActivity3.e.setChecked(true);
                }
            }
            BasePreviewActivity.this.C0();
            BasePreviewActivity.this.b.getClass();
        }
    }

    /* loaded from: classes5.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BasePreviewActivity.this.x0() > 0) {
                IncapableDialog.A2("", BasePreviewActivity.this.z0(StringPromptType.OVER_AMOUNT)).show(BasePreviewActivity.this.getSupportFragmentManager(), IncapableDialog.class.getName());
                return;
            }
            BasePreviewActivity basePreviewActivity = BasePreviewActivity.this;
            basePreviewActivity.l = !basePreviewActivity.l;
            basePreviewActivity.k.setChecked(BasePreviewActivity.this.l);
            BasePreviewActivity basePreviewActivity2 = BasePreviewActivity.this;
            if (!basePreviewActivity2.l) {
                basePreviewActivity2.k.setColor(-1);
            }
            BasePreviewActivity.this.b.getClass();
        }
    }

    /* loaded from: classes5.dex */
    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            pu7.e(BasePreviewActivity.this.getWindow());
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BasePreviewActivity.this.m.setVisibility(0);
        }
    }

    /* loaded from: classes5.dex */
    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BasePreviewActivity.this.m.setVisibility(8);
            pu7.b(BasePreviewActivity.this.getWindow());
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BasePreviewActivity.this.m.setVisibility(0);
        }
    }

    /* loaded from: classes5.dex */
    public static /* synthetic */ class e {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[StringPromptType.values().length];
            a = iArr;
            try {
                iArr[StringPromptType.MEDIA_SELECT_AMOUNT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[StringPromptType.OVER_AMOUNT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[StringPromptType.SURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[StringPromptType.OVER_SIZE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[StringPromptType.SURE_AMOUNT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public void A0(boolean z) {
        Intent intent = new Intent();
        intent.putExtra("extra_result_bundle", this.a.h());
        intent.putExtra("extra_result_apply", z);
        intent.putExtra("extra_result_original_enable", this.l);
        setResult(-1, intent);
    }

    public final void B0() {
        setSupportActionBar(this.m);
        ActionBar supportActionBar = getSupportActionBar();
        supportActionBar.setDisplayShowTitleEnabled(false);
        supportActionBar.setDisplayHomeAsUpEnabled(true);
        Drawable navigationIcon = this.m.getNavigationIcon();
        TypedArray obtainStyledAttributes = getTheme().obtainStyledAttributes(new int[]{R$attr.preview_toolbar_element_color});
        int color = obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
        navigationIcon.setColorFilter(color, PorterDuff.Mode.SRC_IN);
    }

    public final void C0() {
        int f = this.a.f();
        this.f514o.setText(z0(StringPromptType.MEDIA_SELECT_AMOUNT));
        if (f == 0) {
            this.g.setText(z0(StringPromptType.SURE));
            this.g.setEnabled(false);
        } else if (f == 1 && this.b.g()) {
            this.g.setText(z0(StringPromptType.SURE));
            this.g.setEnabled(true);
        } else {
            this.g.setEnabled(true);
            this.g.setText(z0(StringPromptType.SURE_AMOUNT));
        }
        if (this.b.q) {
            this.j.setVisibility(0);
            D0();
            return;
        }
        this.j.setVisibility(8);
    }

    public final void D0() {
        this.k.setChecked(this.l);
        if (!this.l) {
            this.k.setColor(-1);
        }
        if (x0() > 0 && this.l) {
            IncapableDialog.A2("", z0(StringPromptType.OVER_SIZE)).show(getSupportFragmentManager(), IncapableDialog.class.getName());
            this.k.setChecked(false);
            this.k.setColor(-1);
            this.l = false;
        }
    }

    public void E0(Item item) {
        if (item.c()) {
            this.h.setVisibility(0);
            TextView textView = this.h;
            textView.setText(yp5.d(item.d) + "M");
        } else {
            this.h.setVisibility(8);
        }
        if (item.e()) {
            this.j.setVisibility(8);
        } else if (this.b.q) {
            this.j.setVisibility(0);
        }
    }

    @Override // o.kf5
    public void b() {
        if (!this.b.r) {
            return;
        }
        if (this.n) {
            this.m.animate().setInterpolator(new td2()).setListener(new c()).alphaBy(1.0f).start();
        } else {
            this.m.animate().setInterpolator(new td2()).setListener(new d()).alphaBy(-1.0f).start();
        }
        this.n = !this.n;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        A0(false);
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R$id.button_back) {
            onBackPressed();
        } else if (view.getId() == R$id.button_apply) {
            A0(true);
            finish();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        setTheme(c27.b().d);
        super.onCreate(bundle);
        if (!c27.b().p) {
            setResult(0);
            finish();
            return;
        }
        setContentView(R$layout.activity_media_preview);
        c27 b2 = c27.b();
        this.b = b2;
        if (b2.c()) {
            setRequestedOrientation(this.b.e);
        }
        if (bundle == null) {
            this.a.m(getIntent().getBundleExtra("extra_default_bundle"));
            this.l = getIntent().getBooleanExtra("extra_result_original_enable", false);
        } else {
            this.a.m(bundle);
            this.l = bundle.getBoolean("checkState");
        }
        this.f = (TextView) findViewById(R$id.button_back);
        this.g = (TextView) findViewById(R$id.button_apply);
        this.h = (TextView) findViewById(R$id.size);
        this.f.setOnClickListener(this);
        this.g.setOnClickListener(this);
        ViewPager viewPager = (ViewPager) findViewById(R$id.pager);
        this.c = viewPager;
        viewPager.addOnPageChangeListener(this);
        l36 l36Var = new l36(getSupportFragmentManager(), null);
        this.d = l36Var;
        this.c.setAdapter(l36Var);
        CheckView checkView = (CheckView) findViewById(R$id.check_view);
        this.e = checkView;
        checkView.setCountable(this.b.f);
        this.f514o = (TextView) findViewById(R$id.selected_count);
        this.m = (Toolbar) findViewById(R$id.top_toolbar);
        B0();
        pu7.d(this.m);
        pu7.a(this, true, true, 0, 0, true);
        this.e.setOnClickListener(new a());
        this.j = (LinearLayout) findViewById(R$id.originalLayout);
        this.k = (CheckRadioView) findViewById(R$id.original);
        this.j.setOnClickListener(new b());
        C0();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.viewpager.widget.ViewPager.i
    public void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.i
    public void onPageScrolled(int i, float f, int i2) {
    }

    @Override // androidx.viewpager.widget.ViewPager.i
    public void onPageSelected(int i) {
        l36 l36Var = (l36) this.c.getAdapter();
        int i2 = this.i;
        if (i2 != -1 && i2 != i) {
            ((PreviewItemFragment) l36Var.instantiateItem((ViewGroup) this.c, i2)).C2();
            Item c2 = l36Var.c(i);
            if (this.b.f) {
                int e2 = this.a.e(c2);
                this.e.setCheckedNum(e2);
                if (e2 > 0) {
                    this.e.setEnabled(true);
                } else {
                    this.e.setEnabled(true ^ this.a.l());
                }
            } else {
                boolean k = this.a.k(c2);
                this.e.setChecked(k);
                if (k) {
                    this.e.setEnabled(true);
                } else {
                    this.e.setEnabled(true ^ this.a.l());
                }
            }
            E0(c2);
        }
        this.i = i;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        this.a.n(bundle);
        bundle.putBoolean("checkState", this.l);
        super.onSaveInstanceState(bundle);
    }

    public final boolean v0(Item item) {
        IncapableCause j = this.a.j(item);
        IncapableCause.a(this, j);
        if (j == null) {
            return true;
        }
        return false;
    }

    public final int x0() {
        int f = this.a.f();
        int i = 0;
        for (int i2 = 0; i2 < f; i2++) {
            Item item = (Item) this.a.b().get(i2);
            if (item.d() && yp5.d(item.d) > this.b.s) {
                i++;
            }
        }
        return i;
    }

    public a27 y0() {
        return new a27(this);
    }

    public String z0(StringPromptType stringPromptType) {
        int i = e.a[stringPromptType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            return getString(R$string.button_sure, Integer.valueOf(this.a.f()));
                        }
                        throw new IllegalArgumentException("Please check type is correct:" + stringPromptType);
                    }
                    return getString(R$string.error_over_original_size, Integer.valueOf(this.b.s));
                }
                return getString(R$string.button_sure_default);
            }
            return getString(R$string.error_over_original_count, Integer.valueOf(x0()), Integer.valueOf(this.b.s));
        }
        return getString(R$string.photo_selected, String.valueOf(this.a.f()));
    }
}
