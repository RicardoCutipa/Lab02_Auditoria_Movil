package com.snaptube.premium.choosepath;

import android.content.Intent;
import android.os.Environment;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.choosepath.ChooseDownloadPathViewModel;
import com.snaptube.premium.configs.Config;
import com.snaptube.util.ProductionEnv;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;
import o.ai;
import o.ca8;
import o.co1;
import o.cr3;
import o.cz4;
import o.dd8;
import o.di2;
import o.eo0;
import o.es1;
import o.gt8;
import o.it8;
import o.l31;
import o.nn1;
import o.no5;
import o.ou6;
import o.qm0;
import o.rh2;
import o.vc5;
import o.vu2;
import o.wq7;
import o.xh;
import o.zd0;
/* loaded from: classes4.dex */
public final class ChooseDownloadPathViewModel extends gt8 {
    public final cz4 a = new cz4();
    public final cz4 b = new cz4();
    public final cz4 c = new cz4();
    public final cz4 d = new cz4(Action.DEFAULT);
    public final cz4 e = new cz4();
    public final cz4 f = new cz4(ChangePathResult.DEFAULT);
    public co1 g;
    public final String h;
    public final List i;
    public final String j;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/snaptube/premium/choosepath/ChooseDownloadPathViewModel$Action;", "", "(Ljava/lang/String;I)V", "DEFAULT", "FILE_DISMISS", "CURRENT_PATH_INVALID", "ACTIVITY_BACK_PRESSED", "CONFIRM_PATH", "CLICK_CONFIRM_PATH", "DISPLAY_PATH", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public enum Action {
        DEFAULT,
        FILE_DISMISS,
        CURRENT_PATH_INVALID,
        ACTIVITY_BACK_PRESSED,
        CONFIRM_PATH,
        CLICK_CONFIRM_PATH,
        DISPLAY_PATH
    }

    public ChooseDownloadPathViewModel() {
        String path = Environment.getExternalStorageDirectory().getPath();
        String str = File.separator;
        this.h = path + str + "Android";
        this.i = new CopyOnWriteArrayList();
        this.j = "...";
    }

    public static final Pair e0(ChooseDownloadPathViewModel chooseDownloadPathViewModel, String str) {
        cr3.f(chooseDownloadPathViewModel, "this$0");
        cr3.f(str, "$folderPath");
        return ca8.a(Boolean.valueOf(chooseDownloadPathViewModel.b0(str)), Boolean.valueOf(di2.Q(null, str)));
    }

    public static final void f0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void g0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public final void A0(String str) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        this.c.p(str);
    }

    public final void B0(Intent intent) {
        String str;
        String str2;
        cr3.f(intent, "intent");
        cz4 cz4Var = this.a;
        String stringExtra = intent.getStringExtra("intent_init_dir");
        String str3 = "";
        if (stringExtra == null) {
            str = "";
        } else {
            str = stringExtra;
        }
        cr3.e(str, "getStringExtra(INTENT_INIT_DIR) ?: \"\"");
        long longExtra = intent.getLongExtra("intent_needed_file_size", 0L);
        boolean booleanExtra = intent.getBooleanExtra("intent_change_default_dir", false);
        String stringExtra2 = intent.getStringExtra("position_source");
        if (stringExtra2 == null) {
            str2 = "";
        } else {
            str2 = stringExtra2;
        }
        cr3.e(str2, "getStringExtra(TrackerCo…TY_POSITION_SOURCE) ?: \"\"");
        cz4Var.p(new eo0(str, longExtra, booleanExtra, str2));
        cz4 cz4Var2 = this.c;
        String stringExtra3 = intent.getStringExtra("intent_init_dir");
        if (stringExtra3 != null) {
            str3 = stringExtra3;
        }
        cz4Var2.p(str3);
    }

    public final void C0(String str) {
        this.e.p(ca8.a(Action.DISPLAY_PATH, no5.e()));
    }

    public final void D0(String str, boolean z) {
        this.f.m(ChangePathResult.SUCCESS);
        if (!cr3.a(str, Config.K())) {
            Config.u5(str);
            Config.t5(true);
            es1.c("setting", z, -1L);
        }
    }

    public final void Z() {
        String str;
        String str2 = (String) this.c.f();
        str = qm0.a;
        if (TextUtils.equals(str2, str)) {
            this.d.p(Action.ACTIVITY_BACK_PRESSED);
            return;
        }
        cr3.c(str2);
        if (r0(str2)) {
            z0();
            w0();
            return;
        }
        int g0 = StringsKt__StringsKt.g0(str2, File.separatorChar, str2.length() - 2, false, 4, null);
        cz4 cz4Var = this.c;
        String substring = str2.substring(0, g0 + 1);
        cr3.e(substring, "substring(...)");
        cz4Var.p(substring);
        w0();
    }

    public final boolean b0(String str) {
        try {
            File file = new File(str);
            di2.S(file);
            if (!di2.d(file)) {
                return false;
            }
            return true;
        } catch (Exception e) {
            boolean b = no5.b();
            boolean c = no5.c();
            ProductionEnv.logException("canManageStorage: " + b + " canWriteStorage:" + c + " folderPath:" + str + " is illegal", e);
            this.f.m(ChangePathResult.FAIL);
            return false;
        }
    }

    public final void d0(final String str) {
        cr3.f(str, "folderPath");
        co1 co1Var = this.g;
        if (co1Var != null) {
            co1Var.dispose();
        }
        vc5 s = vc5.l(new Callable() { // from class: o.nm0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Pair e0;
                e0 = ChooseDownloadPathViewModel.e0(ChooseDownloadPathViewModel.this, str);
                return e0;
            }
        }).B(ou6.c()).s(xh.c());
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.choosepath.ChooseDownloadPathViewModel$confirmSelectPath$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Pair) obj);
                return dd8.a;
            }

            public final void invoke(Pair<Boolean, Boolean> pair) {
                cz4 cz4Var;
                if (pair.getFirst().booleanValue()) {
                    ChooseDownloadPathViewModel.this.D0(str, pair.getSecond().booleanValue());
                } else if (no5.g()) {
                } else {
                    cz4Var = ChooseDownloadPathViewModel.this.e;
                    cz4Var.p(ca8.a(ChooseDownloadPathViewModel.Action.CLICK_CONFIRM_PATH, no5.e()));
                }
            }
        };
        l31 l31Var = new l31() { // from class: o.om0
            @Override // o.l31
            public final void accept(Object obj) {
                ChooseDownloadPathViewModel.f0(vu2.this, obj);
            }
        };
        final vu2 vu2Var2 = new vu2() { // from class: com.snaptube.premium.choosepath.ChooseDownloadPathViewModel$confirmSelectPath$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return dd8.a;
            }

            public final void invoke(Throwable th) {
                cz4 cz4Var;
                boolean b = no5.b();
                boolean c = no5.c();
                String str2 = str;
                ProductionEnv.logException("canManageStorage: " + b + " canWriteStorage:" + c + " folderPath:" + str2 + " is illegal", th);
                cz4Var = this.f;
                cz4Var.m(ChangePathResult.FAIL);
            }
        };
        this.g = s.x(l31Var, new l31() { // from class: o.pm0
            @Override // o.l31
            public final void accept(Object obj) {
                ChooseDownloadPathViewModel.g0(vu2.this, obj);
            }
        });
    }

    public final LiveData h0() {
        return this.d;
    }

    public final LiveData i0() {
        return this.f;
    }

    public final LiveData j0() {
        return this.a;
    }

    public final LiveData k0() {
        return this.c;
    }

    public final LiveData l0() {
        return this.b;
    }

    public final List m0() {
        return this.i;
    }

    public final void n0(FragmentActivity fragmentActivity) {
        FragmentManager supportFragmentManager;
        if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            if (supportFragmentManager.getBackStackEntryCount() > 0) {
                fragmentActivity.getSupportFragmentManager().popBackStack();
            } else {
                fragmentActivity.finish();
            }
        } else if (fragmentActivity != null) {
            fragmentActivity.finish();
        }
    }

    public final void o0() {
        String str = (String) k0().f();
        if (TextUtils.isEmpty(str)) {
            z0();
        } else if (!cr3.a(File.separator, str)) {
            File file = new File(str);
            if (!file.mkdirs() && !file.exists()) {
                z0();
            } else {
                w0();
            }
        }
    }

    @Override // o.gt8
    public void onCleared() {
        super.onCleared();
        co1 co1Var = this.g;
        if (co1Var != null) {
            co1Var.dispose();
        }
    }

    public final void p0() {
        zd0.d(it8.a(this), nn1.a(), null, new ChooseDownloadPathViewModel$initRootStorage$1(this, null), 2, null);
    }

    public final boolean q0() {
        String str;
        str = qm0.a;
        return cr3.a(str, k0().f());
    }

    public final boolean r0(String str) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        for (android.util.Pair pair : this.i) {
            if (rh2.h((String) pair.first, str)) {
                return true;
            }
        }
        return false;
    }

    public final boolean s0(String str) {
        if (!ai.c() || !wq7.M(str, this.h, false, 2, null)) {
            return false;
        }
        return true;
    }

    public final void t0() {
        String str = (String) k0().f();
        if (str != null) {
            if (q0()) {
                this.d.p(Action.ACTIVITY_BACK_PRESSED);
            } else if (!new File(str).exists()) {
                z0();
                w0();
            }
        }
    }

    public final void u0(int i) {
        List list = (List) this.b.f();
        if (list != null) {
            Integer num = (Integer) ((android.util.Pair) list.get(i)).second;
            if (num != null && num.intValue() == 3) {
                if (di2.w((String) ((android.util.Pair) list.get(i)).first)) {
                    Object obj = ((android.util.Pair) list.get(i)).first;
                    cr3.e(obj, "filesInCurrentDir[position].first");
                    cz4 cz4Var = this.c;
                    cz4Var.p(rh2.i((String) cz4Var.f(), (String) obj));
                    w0();
                    return;
                }
                this.c.p(((android.util.Pair) list.get(i)).first);
                this.d.p(Action.CURRENT_PATH_INVALID);
                Object obj2 = ((android.util.Pair) list.get(i)).first;
                cr3.e(obj2, "filesInCurrentDir[position].first");
                C0((String) obj2);
            } else if (num != null && num.intValue() == 4) {
                Z();
            } else {
                Object obj3 = ((android.util.Pair) list.get(i)).first;
                cr3.e(obj3, "filesInCurrentDir[position].first");
                cz4 cz4Var2 = this.c;
                cz4Var2.p(rh2.i((String) cz4Var2.f(), (String) obj3));
                w0();
            }
        }
    }

    public final void v0(File[] fileArr, String str) {
        List arrayList;
        String str2;
        List list = (List) this.b.f();
        if (list == null || (arrayList = CollectionsKt___CollectionsKt.M0(list)) == null) {
            arrayList = new ArrayList();
        }
        arrayList.clear();
        for (File file : fileArr) {
            if (file.isDirectory() && !file.isHidden()) {
                String path = file.getPath();
                cr3.e(path, "f.path");
                if (!s0(path)) {
                    android.util.Pair create = android.util.Pair.create(file.getName(), 2);
                    cr3.e(create, "create(\n            f.na…H_FOLDER_TYPE\n          )");
                    arrayList.add(create);
                }
            }
        }
        str2 = qm0.a;
        if (!TextUtils.equals(str, str2)) {
            android.util.Pair create2 = android.util.Pair.create(this.j, 4);
            cr3.e(create2, "create(\n          pathBa…ATH_PARENT_TYPE\n        )");
            arrayList.add(0, create2);
        }
        this.b.m(arrayList);
    }

    public final void w0() {
        String str = (String) this.c.f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (no5.c()) {
            zd0.d(it8.a(this), nn1.a(), null, new ChooseDownloadPathViewModel$refreshDirectory$1(str, this, null), 2, null);
        } else {
            C0("");
        }
    }

    public final void x0() {
        this.d.p(Action.DEFAULT);
    }

    public final void y0() {
        this.f.p(ChangePathResult.DEFAULT);
    }

    public final void z0() {
        String str;
        cz4 cz4Var = this.c;
        str = qm0.a;
        cz4Var.p(str);
    }
}
