package com.snaptube.premium.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.dayuwuxian.clean.util.AppUtil;
import com.dayuwuxian.safebox.exception.VaultException;
import com.dayuwuxian.safebox.ui.password.PasswordFragment;
import com.dayuwuxian.safebox.widget.LockStatus;
import com.snaptube.base.BaseActivity;
import com.snaptube.permission.PermissionHelper;
import com.snaptube.permission.a;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.LockFromSendActivity;
import com.snaptube.premium.locker.LockerManager;
import com.snaptube.premium.vault.LockManager;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import o.am4;
import o.di2;
import o.dl8;
import o.k31;
import o.ln;
import o.lo5;
import o.lp4;
import o.lq6;
import o.nn5;
import o.no5;
import o.pu6;
import o.q18;
import o.q48;
import o.qd3;
import o.qr7;
import o.w3;
import o.w94;
import o.xp0;
import o.yh;
/* loaded from: classes3.dex */
public class LockFromSendActivity extends BaseActivity {
    public static final String C = "LockFromSendActivity";
    public static boolean D;
    public static int E;
    public static int F;
    public static int G;
    public static String H;
    public static boolean I;
    public View b;
    public ProgressBar c;
    public TextView d;
    public View e;
    public View f;
    public TextView g;
    public TextView h;
    public View i;
    public TextView j;
    public TextView k;
    public TextView l;
    public ImageView m;
    public View n;

    /* renamed from: o  reason: collision with root package name */
    public c f414o;
    public Handler p;
    public TextView q;
    public View r;
    public qr7 u;
    public qr7 v;
    public ArrayList w;
    public boolean s = true;
    public String t = "outside";
    public boolean x = false;
    public boolean y = false;
    public boolean z = false;
    public boolean A = false;
    public View.OnClickListener B = new b();

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LockFromSendActivity.this.y = true;
        }
    }

    /* loaded from: classes3.dex */
    public class b implements View.OnClickListener {

        /* loaded from: classes3.dex */
        public class a extends lo5.a {
            public a() {
            }

            @Override // o.lo5.a, com.snaptube.permission.PermissionHelper.a
            public void a() {
                LockFromSendActivity.this.z = true;
            }

            @Override // o.lo5.a, com.snaptube.permission.PermissionHelper.a
            public void b() {
                if (!LockFromSendActivity.this.z) {
                    LockFromSendActivity.this.Q0();
                }
            }
        }

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z = false;
            switch (view.getId()) {
                case R.id.tv_cancel /* 2131298938 */:
                    if (LockFromSendActivity.this.f414o != null) {
                        LockFromSendActivity.this.f414o.d = true;
                        LockFromSendActivity lockFromSendActivity = LockFromSendActivity.this;
                        lockFromSendActivity.u1(lockFromSendActivity.f414o, true);
                    }
                    LockManager.a.d0();
                    return;
                case R.id.tv_done_ok /* 2131298967 */:
                    if (LockFromSendActivity.this.s) {
                        if (TextUtils.equals(LockFromSendActivity.this.t, "vault")) {
                            z = true;
                        } else if (!TextUtils.equals(LockFromSendActivity.this.t, "myfiles_download") && !TextUtils.equals(LockFromSendActivity.this.t, "myfiles_video") && !TextUtils.equals(LockFromSendActivity.this.t, "myfiles_music")) {
                            if (TextUtils.equals(LockFromSendActivity.this.t, "outside")) {
                                NavigationManager.B0(view.getContext(), "outside_locked_dialog");
                            }
                        } else {
                            NavigationManager.B0(view.getContext(), "myfile_locked_dialog");
                        }
                    }
                    if (LockFromSendActivity.this.s && z) {
                        RxBus.d().g(1135, Integer.valueOf(LockFromSendActivity.this.b1()));
                    }
                    LockFromSendActivity.this.finish();
                    return;
                case R.id.tv_fail_ok /* 2131298982 */:
                    if (!no5.g()) {
                        PermissionHelper.a.i(LockFromSendActivity.this, new a.C0382a().g(no5.e()).d(1).b(true).e(R.string.allow_files_access_to_use_vault).i("external_lock_into_vault").a(), new a());
                        return;
                    }
                    if (LockFromSendActivity.this.s && k31.k()) {
                        k31.C(true);
                        k31.z(false);
                    }
                    LockFromSendActivity.this.finish();
                    return;
                case R.id.v_outside /* 2131299236 */:
                    LockFromSendActivity.this.finish();
                    return;
                default:
                    return;
            }
        }
    }

    /* loaded from: classes3.dex */
    public class c implements w94 {
        public List a;
        public int c = 0;
        public boolean d = false;
        public Set b = new HashSet();
        public Set e = new HashSet();

        public c(List list) {
            this.a = list;
        }

        @Override // o.w94
        public void a(boolean z) {
            String str = LockFromSendActivity.C;
            ProductionEnv.d(str, "onFinish hasError: " + z);
            LockFromSendActivity.this.u1(this, true);
        }

        @Override // o.w94
        public void b(int i, LockStatus lockStatus, Throwable th, String str, String str2) {
            String str3 = LockFromSendActivity.C;
            ProductionEnv.d(str3, "LockStatus: " + lockStatus + " position: " + i + " path: " + ((String) this.a.get(i)));
            this.c = i;
            if (lockStatus == LockStatus.Locked || lockStatus == LockStatus.Unlocked) {
                this.b.add(Integer.valueOf(i));
            }
            VaultException b = dl8.b(th);
            if (b != null) {
                this.e.add(b);
            }
            if (th != null) {
                dl8.d(th, (String) this.a.get(i), str, str2);
            }
            LockFromSendActivity.this.u1(this, false);
        }

        public List g() {
            return new ArrayList(this.e);
        }
    }

    private void c1() {
        Intent intent = getIntent();
        if (intent != null) {
            this.s = intent.getBooleanExtra("is_lock", true);
            this.t = intent.getStringExtra("from");
            m1(intent);
        }
        this.x = false;
        if (TextUtils.isEmpty(this.t)) {
            this.t = "outside";
        }
        if ("outside".equals(this.t)) {
            getSharedPreferences("safe_box_content_sp", 0).edit().putBoolean("key_need_show_lock_tip", false).apply();
            RxBus.d().f(1175);
        }
        Q0();
    }

    private void g1() {
        this.b = findViewById(R.id.vg_locking_container);
        this.c = (ProgressBar) findViewById(R.id.pb_locking);
        this.d = (TextView) findViewById(R.id.tv_locking_progress);
        this.e = findViewById(R.id.tv_cancel);
        this.f = findViewById(R.id.vg_done_container);
        this.g = (TextView) findViewById(R.id.tv_done_subtitle);
        this.h = (TextView) findViewById(R.id.tv_done_ok);
        this.k = (TextView) findViewById(R.id.tv_done_title);
        this.i = findViewById(R.id.vg_fail_container);
        this.j = (TextView) findViewById(R.id.tv_fail_title);
        this.l = (TextView) findViewById(R.id.tv_fail_subtitle);
        this.m = (ImageView) findViewById(R.id.iv_fail);
        this.n = findViewById(R.id.tv_fail_ok);
        this.e.setOnClickListener(this.B);
        this.q = (TextView) findViewById(R.id.tv_locking_title);
        View findViewById = findViewById(R.id.v_outside);
        this.r = findViewById;
        findViewById.setOnClickListener(this.B);
        this.h.setOnClickListener(this.B);
        this.n.setOnClickListener(this.B);
    }

    public static /* synthetic */ boolean i1(String str) {
        if (!di2.v(str) && TaskInfoDBUtils.v0(str) == null) {
            return true;
        }
        return false;
    }

    private void m1(Intent intent) {
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        if ("android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action)) {
            intent.putExtra("app_start_pos_new", "intent_vault");
        }
    }

    public final void Q0() {
        int i;
        if (getIntent() == null) {
            finish();
        } else if (!no5.c()) {
            p1();
        } else {
            TextView textView = this.q;
            if (textView != null) {
                if (this.s) {
                    i = R.string.label_locking;
                } else {
                    i = R.string.label_unlocking;
                }
                textView.setText(i);
            }
            this.u = rx.c.K(new Callable() { // from class: o.z84
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    List a1;
                    a1 = LockFromSendActivity.this.a1();
                    return a1;
                }
            }).x0(pu6.d()).W(yh.c()).r0(new w3() { // from class: o.a94
                @Override // o.w3
                public final void call(Object obj) {
                    LockFromSendActivity.this.h1((List) obj);
                }
            });
        }
    }

    public final boolean T0() {
        ArrayList arrayList = this.w;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it2 = this.w.iterator();
            while (it2.hasNext()) {
                if (di2.d(new File((String) it2.next()).getParentFile())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final File W0(Context context, Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (TextUtils.isEmpty(lastPathSegment)) {
            return null;
        }
        File file = new File(context.getCacheDir(), lastPathSegment);
        try {
            InputStream openInputStream = context.getContentResolver().openInputStream(uri);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = openInputStream.read(bArr);
                    if (read > 0) {
                        fileOutputStream.write(bArr, 0, read);
                    } else {
                        fileOutputStream.close();
                        openInputStream.close();
                        return file;
                    }
                }
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public final String X0(Uri uri) {
        try {
            return nn5.b(GlobalConfig.getAppContext(), uri);
        } catch (IllegalArgumentException e) {
            File W0 = W0(this, uri);
            if (W0 != null) {
                return W0.getPath();
            }
            ProductionEnv.throwExceptForDebugging("GetLockPathException", new IllegalArgumentException(" url = " + uri, e));
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final List Z0(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(am4.b((String) it2.next()));
            }
        }
        return arrayList;
    }

    public final List a1() {
        String X0;
        String X02;
        Intent intent = getIntent();
        String action = intent.getAction();
        this.w = new ArrayList();
        if (TextUtils.equals(action, "android.intent.action.SEND")) {
            Parcelable parcelableExtra = intent.getParcelableExtra("android.intent.extra.STREAM");
            if ((parcelableExtra instanceof Uri) && (X02 = X0((Uri) parcelableExtra)) != null) {
                this.w.add(X02);
            }
        } else if (TextUtils.equals(action, "android.intent.action.SEND_MULTIPLE")) {
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("android.intent.extra.STREAM");
            if (parcelableArrayListExtra != null) {
                Iterator it2 = parcelableArrayListExtra.iterator();
                while (it2.hasNext()) {
                    Parcelable parcelable = (Parcelable) it2.next();
                    if ((parcelable instanceof Uri) && (X0 = X0((Uri) parcelable)) != null) {
                        this.w.add(X0);
                    }
                }
            }
        } else if (TextUtils.equals(action, "action_from_inner")) {
            this.w = intent.getStringArrayListExtra("data_paths");
        }
        this.w.removeAll(Arrays.asList(null, ""));
        LinkedHashSet linkedHashSet = new LinkedHashSet(this.w);
        this.w.clear();
        this.w.addAll(linkedHashSet);
        return this.w;
    }

    public final int b1() {
        if (f1()) {
            return 1;
        }
        if (d1()) {
            return 3;
        }
        return 2;
    }

    public final boolean d1() {
        Iterator it2 = this.w.iterator();
        while (it2.hasNext()) {
            if (lp4.d((String) it2.next()) == 3) {
                return true;
            }
        }
        return false;
    }

    public final boolean f1() {
        Iterator it2 = this.w.iterator();
        while (it2.hasNext()) {
            if (lp4.d((String) it2.next()) == 1) {
                return true;
            }
        }
        return false;
    }

    @Override // com.snaptube.base.BaseActivity
    public boolean forceUseNightMode() {
        return true;
    }

    public final /* synthetic */ void h1(List list) {
        n1();
    }

    public final /* synthetic */ void j1(c cVar, boolean z) {
        boolean z2;
        if (this.f414o != cVar) {
            return;
        }
        if (cVar.b.size() != cVar.a.size()) {
            z2 = true;
        } else {
            z2 = false;
        }
        D = z2;
        E = cVar.a.size() - cVar.b.size();
        F = cVar.b.size();
        G = (this.c.getMax() * (cVar.c + 1)) / cVar.a.size();
        String str = (cVar.c + 1) + "/" + cVar.a.size();
        H = str;
        I = z;
        o1(D, E, F, G, str, z, cVar.g());
    }

    public final void l1() {
        this.y = false;
        q18.a.postDelayed(new a(), 500L);
    }

    public final void n1() {
        String str;
        this.A = true;
        ArrayList arrayList = this.w;
        if (arrayList != null && !arrayList.isEmpty()) {
            l1();
            this.f414o = new c(this.w);
            try {
                if (this.s) {
                    str = "lock_start";
                } else {
                    str = "unlock_start";
                }
                lq6.g(str, this.t, "batch", Z0(this.w));
                LockManager.a.N(this.s, this.t, "batch", this.w, this.f414o);
                return;
            } catch (Exception e) {
                dl8.d(e, this.w.toString(), this.t, "batch");
                return;
            }
        }
        q1();
    }

    public final void o1(boolean z, int i, int i2, int i3, String str, boolean z2, List list) {
        String str2;
        String L;
        String str3;
        String string;
        if (z2 && z) {
            setFinishOnTouchOutside(true);
            this.b.setVisibility(8);
            this.f.setVisibility(8);
            this.i.setVisibility(0);
            this.m.setImageDrawable(ln.b(this, R.drawable.pic_failed));
            if (i2 > 0) {
                this.j.setText(getString(R.string.vault_partial_failed_dialog_title));
                if (this.s) {
                    string = getResources().getQuantityString(R.plurals.vault_partial_failed_dialog_subtitle, i, Integer.valueOf(i));
                } else {
                    string = getResources().getString(R.string.vault_unlock_batch_failed, String.valueOf(i2), String.valueOf(i));
                }
                this.l.setText(string);
            } else {
                TextView textView = this.j;
                if (this.s) {
                    L = AppUtil.L(R.string.vault_all_locks_failed);
                } else {
                    L = AppUtil.L(R.string.vault_all_unlocks_failed);
                }
                textView.setText(L);
                this.l.setVisibility(8);
            }
            ArrayList arrayList = new ArrayList();
            if (list != null && list.size() > 0) {
                int size = list.size();
                for (int i4 = 0; i4 < size; i4++) {
                    arrayList.add(((VaultException) list.get(i4)).getSrcPath());
                }
            }
            if (!this.x) {
                this.x = true;
                t1();
            }
            if (this.s) {
                str3 = "lock_failed";
            } else {
                str3 = "unlock_failed";
            }
            lq6.g(str3, this.t, "batch", Z0(arrayList));
        } else if (z2 && !z) {
            if (this.s) {
                str2 = "lock_succeed";
            } else {
                str2 = "unlock_succeed";
            }
            lq6.g(str2, this.t, "batch", Z0(this.w));
            boolean z3 = this.s;
            if (!z3) {
                finish();
            } else if (z3 && TextUtils.equals(getIntent().getAction(), "action_from_inner")) {
                finish();
            } else {
                setFinishOnTouchOutside(true);
                this.b.setVisibility(8);
                this.f.setVisibility(0);
                this.i.setVisibility(8);
                this.k.setText(R.string.vault_locked_successfully);
                this.h.setText(R.string.vault_check_in_snaptube);
                this.g.setVisibility(8);
                if (!this.x) {
                    this.x = true;
                    t1();
                }
            }
        } else if (this.y) {
            this.b.setVisibility(0);
            this.f.setVisibility(8);
            this.i.setVisibility(8);
            this.c.setProgress(i3);
            this.d.setText(str);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f.getVisibility() != 0 && this.i.getVisibility() != 0) {
            if (this.b.getVisibility() == 0) {
                this.e.performClick();
                return;
            }
            return;
        }
        finish();
    }

    @Override // com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_lock_from_send);
        setFinishOnTouchOutside(false);
        this.p = new Handler();
        g1();
        if (bundle == null) {
            c1();
        } else {
            o1(D, E, F, G, H, I, null);
        }
        LockerManager lockerManager = LockerManager.a;
        if (!lockerManager.j()) {
            lockerManager.g(new qd3() { // from class: o.y84
                @Override // o.qd3
                public final boolean a(String str) {
                    boolean i1;
                    i1 = LockFromSendActivity.i1(str);
                    return i1;
                }
            });
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        qr7 qr7Var = this.v;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            this.v.unsubscribe();
        }
        this.v = null;
        qr7 qr7Var2 = this.u;
        if (qr7Var2 != null && !qr7Var2.isUnsubscribed()) {
            this.u.unsubscribe();
        }
        this.u = null;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent != null) {
            setIntent(intent);
            c1();
        }
    }

    public final void p1() {
        setFinishOnTouchOutside(true);
        this.b.setVisibility(8);
        this.f.setVisibility(8);
        this.i.setVisibility(0);
        this.j.setText(R.string.storage_dialog_title);
        this.l.setVisibility(8);
        this.m.setImageDrawable(ln.b(this, R.drawable.pic_file_normal));
    }

    public final void q1() {
        int i;
        boolean T0 = T0();
        Context applicationContext = getApplicationContext();
        if (T0) {
            i = R.string.vault_lock_no_access;
        } else {
            i = R.string.notification_download_failed;
        }
        q48.e(applicationContext, i);
        finish();
    }

    public void s1(String str) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("key_need_reset_pw", false);
        bundle.putBoolean("key_need_auto_jump_to_home", false);
        Intent intent = new Intent(this, SingleVaultActivity.class);
        intent.putExtra("safe_box_content_sp", PasswordFragment.class.getCanonicalName());
        intent.putExtra("need_adapt", true);
        intent.putExtra("fragment_argument", bundle);
        intent.putExtra("vault_from", str);
        startActivity(intent);
    }

    public final void t1() {
        if (this.s && !TextUtils.equals(this.t, "vault")) {
            xp0.n0(xp0.u() + F);
        }
    }

    public final void u1(final c cVar, final boolean z) {
        this.p.post(new Runnable() { // from class: o.b94
            @Override // java.lang.Runnable
            public final void run() {
                LockFromSendActivity.this.j1(cVar, z);
            }
        });
    }

    @Override // com.snaptube.base.BaseActivity
    public boolean useThemeColor() {
        return false;
    }
}
