package com.snaptube.player_guide.resAction;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.phoenix.download.DownloadInfo;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.player_guide.apkFileManager.ApkManager;
import com.snaptube.player_guide.resAction.ApkResAction;
import com.snaptube.player_guide.strategy.model.AppRes;
import com.snaptube.premium.R;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.text.StringsKt__StringsKt;
import o.ai;
import o.cr3;
import o.d61;
import o.dd8;
import o.di2;
import o.ee5;
import o.fb1;
import o.g6;
import o.gn6;
import o.go3;
import o.hl6;
import o.ho3;
import o.i14;
import o.m03;
import o.ng4;
import o.nn1;
import o.no5;
import o.pu2;
import o.pu6;
import o.q48;
import o.tu2;
import o.vu2;
import o.w3;
import o.wq7;
import o.x13;
import o.yh;
import o.yk6;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class ApkResAction extends d {
    public final AppRes i;
    public final boolean j;
    public final ApkManager k;
    public String l;
    public final i14 m;
    public final String n;

    /* renamed from: o  reason: collision with root package name */
    public ee5 f385o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApkResAction(AppRes appRes, final Map map, boolean z) {
        super(appRes, map, z);
        String str;
        cr3.f(appRes, "appRes");
        this.i = appRes;
        this.j = z;
        this.k = ApkManager.b.a();
        this.m = kotlin.b.b(new tu2() { // from class: com.snaptube.player_guide.resAction.ApkResAction$hasNotified$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                String str2;
                Boolean Z0;
                Map<String, String> map2 = map;
                return Boolean.valueOf((map2 == null || (str2 = map2.get(SnaptubeAdModel.KEY_HAS_CLICK_NOTIFIED)) == null || (Z0 = StringsKt__StringsKt.Z0(str2)) == null) ? false : Z0.booleanValue());
            }
        });
        this.n = ApkResAction.class.getSimpleName();
        ee5 Y = ((com.snaptube.premium.app.a) fb1.b(GlobalConfig.getAppContext())).Y();
        cr3.e(Y, "getAppComponent<AppCompo…ontext()).appHttpClient()");
        this.f385o = Y;
        Long l = appRes.getGuideTask().f;
        if (l != null) {
            str = String.valueOf(l);
        } else {
            str = "null";
        }
        this.l = str;
    }

    public static final com.snaptube.taskManager.datasets.a Q(ApkResAction apkResAction) {
        cr3.f(apkResAction, "this$0");
        return apkResAction.O();
    }

    public static final void S(Boolean bool) {
    }

    public static final void T(ApkResAction apkResAction, Context context, com.snaptube.taskManager.datasets.a aVar) {
        cr3.f(apkResAction, "this$0");
        cr3.f(context, "$context");
        String str = null;
        TaskInfoDBUtils.j(aVar, null);
        File file = new File(apkResAction.M());
        if (file.isFile() && file.exists()) {
            apkResAction.r(context);
            if (!apkResAction.i.getGuideTask().l) {
                String path = file.getPath();
                AppRes.b guideTask = apkResAction.i.getGuideTask();
                if (guideTask != null) {
                    str = guideTask.c;
                }
                ho3.i(path, str, aVar, "manually_install");
            }
        } else if (!apkResAction.a0()) {
            apkResAction.i0(context);
        }
    }

    public static final void V(Boolean bool) {
    }

    public static final void W(com.snaptube.taskManager.datasets.a aVar) {
        TaskInfoDBUtils.j(aVar, null);
    }

    public static final List Y() {
        return TaskInfoDBUtils.u0();
    }

    public static final TaskInfo c0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (TaskInfo) vu2Var.invoke(obj);
    }

    public static final void d0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final String f0(ApkResAction apkResAction) {
        cr3.f(apkResAction, "this$0");
        gn6.g("getVersion");
        return x13.c(apkResAction.f385o, apkResAction.i.getGuideTask().b);
    }

    public static final void g0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void h0(ApkResAction apkResAction, Context context, Throwable th) {
        cr3.f(apkResAction, "this$0");
        cr3.f(context, "$context");
        String str = apkResAction.n;
        ProductionEnv.debugLog(str, "error " + th);
        apkResAction.b0(context, false);
    }

    public final String M() {
        ApkManager apkManager = this.k;
        String str = this.i.getBaseInfo().a;
        cr3.e(str, "appRes.baseInfo.packageName");
        return apkManager.e(str, this.l);
    }

    public final String N() {
        try {
            ApkManager apkManager = this.k;
            String str = this.i.getBaseInfo().a;
            cr3.e(str, "appRes.baseInfo.packageName");
            return ng4.e(apkManager.a(str, this.l));
        } catch (NoSuchAlgorithmException unused) {
            ApkManager apkManager2 = this.k;
            String str2 = this.i.getBaseInfo().a;
            cr3.e(str2, "appRes.baseInfo.packageName");
            return apkManager2.a(str2, this.l);
        }
    }

    public final com.snaptube.taskManager.datasets.a O() {
        String str;
        com.snaptube.taskManager.datasets.a aVar = new com.snaptube.taskManager.datasets.a();
        aVar.a0(this.i.getBaseInfo().a);
        aVar.P(M());
        aVar.w = N();
        aVar.k = this.i.getBaseInfo().d;
        String str2 = this.i.getGuideTask().b;
        Context appContext = GlobalConfig.getAppContext();
        cr3.e(appContext, "getAppContext()");
        aVar.f487o = e(str2, appContext);
        aVar.r = DownloadInfo.ContentType.APP;
        aVar.B = TaskInfo.ContentType.APK;
        aVar.Z(this.i.getGuideTask().c);
        aVar.l = this.i.getBaseInfo().c;
        aVar.A = this.l;
        aVar.X(this.i.getGuideTask().e);
        aVar.Y(this.i.getGuideTask().d);
        aVar.x = !this.i.getGuideTask().l;
        aVar.S = this.i.getGuideTask().m;
        aVar.D = this.i.getGuideTask().q;
        try {
            JSONObject jSONObject = new JSONObject();
            Map h = h();
            String str3 = null;
            if (h != null) {
                str = (String) h.get("content_source");
            } else {
                str = null;
            }
            jSONObject.put("content_source", str);
            Map h2 = h();
            if (h2 != null) {
                str3 = (String) h2.get("video_source");
            }
            jSONObject.put("video_source", str3);
            aVar.y = jSONObject.toString();
        } catch (Exception unused) {
        }
        return aVar;
    }

    public final rx.c P() {
        rx.c K = rx.c.K(new Callable() { // from class: o.xl
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.snaptube.taskManager.datasets.a Q;
                Q = ApkResAction.Q(ApkResAction.this);
                return Q;
            }
        });
        cr3.e(K, "fromCallable(Callable<Ap…\n      buildTask()\n    })");
        return K;
    }

    public final void R(final Context context) {
        this.k.l(1).x0(pu6.d()).r0(new w3() { // from class: o.ql
            @Override // o.w3
            public final void call(Object obj) {
                ApkResAction.S((Boolean) obj);
            }
        });
        P().x0(pu6.d()).W(yh.c()).r0(new w3() { // from class: o.rl
            @Override // o.w3
            public final void call(Object obj) {
                ApkResAction.T(ApkResAction.this, context, (com.snaptube.taskManager.datasets.a) obj);
            }
        });
    }

    public final void U() {
        this.k.l(1).x0(pu6.d()).r0(new w3() { // from class: o.nl
            @Override // o.w3
            public final void call(Object obj) {
                ApkResAction.V((Boolean) obj);
            }
        });
        P().x0(pu6.d()).r0(new w3() { // from class: o.pl
            @Override // o.w3
            public final void call(Object obj) {
                ApkResAction.W((com.snaptube.taskManager.datasets.a) obj);
            }
        });
    }

    public final rx.c X() {
        rx.c K = rx.c.K(new Callable() { // from class: o.ol
            @Override // java.util.concurrent.Callable
            public final Object call() {
                List Y;
                Y = ApkResAction.Y();
                return Y;
            }
        });
        cr3.e(K, "fromCallable(Callable<Li…QueryAllApkTasks()\n    })");
        return K;
    }

    public final Activity Z() {
        Object obj;
        Iterator it2 = g6.b().iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                Activity activity = (Activity) obj;
                if (!activity.isFinishing() && !activity.isDestroyed()) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (Activity) obj;
    }

    public final boolean a0() {
        return ((Boolean) this.m.getValue()).booleanValue();
    }

    public final void b0(final Context context, final boolean z) {
        rx.c x0 = X().x0(pu6.d());
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.player_guide.resAction.ApkResAction$onExecuteDownloadAndInstall$1
            {
                super(1);
            }

            @Override // o.vu2
            @Nullable
            public final TaskInfo invoke(List<? extends TaskInfo> list) {
                Object obj;
                AppRes appRes;
                cr3.e(list, "it");
                ApkResAction apkResAction = ApkResAction.this;
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    TaskInfo taskInfo = (TaskInfo) obj;
                    if (taskInfo instanceof com.snaptube.taskManager.datasets.a) {
                        String str = ((com.snaptube.taskManager.datasets.a) taskInfo).r0;
                        appRes = apkResAction.i;
                        if (cr3.a(str, appRes.getBaseInfo().a)) {
                            break;
                        }
                    }
                }
                return (TaskInfo) obj;
            }
        };
        rx.c W = x0.S(new pu2() { // from class: o.vl
            @Override // o.pu2
            public final Object call(Object obj) {
                TaskInfo c0;
                c0 = ApkResAction.c0(vu2.this, obj);
                return c0;
            }
        }).W(yh.c());
        final vu2 vu2Var2 = new vu2() { // from class: com.snaptube.player_guide.resAction.ApkResAction$onExecuteDownloadAndInstall$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((TaskInfo) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable TaskInfo taskInfo) {
                AppRes appRes;
                AppRes appRes2;
                AppRes appRes3;
                if (taskInfo == null) {
                    ApkResAction.this.R(context);
                    return;
                }
                TaskInfo.TaskStatus taskStatus = taskInfo.i;
                TaskInfo.TaskStatus taskStatus2 = TaskInfo.TaskStatus.FINISH;
                if (taskStatus == taskStatus2) {
                    if (!di2.v(taskInfo.i())) {
                        ApkResAction.this.U();
                    } else {
                        ApkResAction.this.r(context);
                        appRes2 = ApkResAction.this.i;
                        if (!appRes2.getGuideTask().l) {
                            String i = taskInfo.i();
                            appRes3 = ApkResAction.this.i;
                            AppRes.b guideTask = appRes3.getGuideTask();
                            com.snaptube.taskManager.datasets.a aVar = (com.snaptube.taskManager.datasets.a) taskInfo;
                            ho3.i(i, guideTask != null ? guideTask.c : null, aVar, "manually_install");
                            if (!aVar.x) {
                                TaskInfoDBUtils.v(aVar.a, true);
                            }
                        }
                    }
                } else if (taskStatus == TaskInfo.TaskStatus.ERROR) {
                    new hl6(context, taskInfo).execute();
                    if (!m03.a0(taskInfo) && z) {
                        ApkResAction.this.i0(context);
                    }
                } else if (taskStatus != TaskInfo.TaskStatus.RUNNING && taskStatus != TaskInfo.TaskStatus.PENDING) {
                    new yk6(context, taskInfo).execute();
                    if (z) {
                        ApkResAction.this.i0(context);
                    }
                } else if (z) {
                    ApkResAction.this.i0(context);
                }
                if (taskInfo.i != taskStatus2) {
                    appRes = ApkResAction.this.i;
                    if (appRes.getGuideTask().l || taskInfo.x) {
                        return;
                    }
                    TaskInfoDBUtils.v(taskInfo.a, true);
                }
            }
        };
        W.r0(new w3() { // from class: o.wl
            @Override // o.w3
            public final void call(Object obj) {
                ApkResAction.d0(vu2.this, obj);
            }
        });
    }

    public final void e0(final Context context) {
        if (this.i.getGuideTask().f == null) {
            String str = this.i.getGuideTask().b;
            cr3.e(str, "appRes.guideTask.downloadUrl");
            if (wq7.w(str, "latest.apk", false, 2, null)) {
                String c = this.k.c();
                if (!TextUtils.isEmpty(c) && !TextUtils.equals("null", c)) {
                    this.l = c;
                    b0(context, !a0());
                    return;
                }
                if (!a0()) {
                    i0(context);
                }
                rx.c W = rx.c.K(new Callable() { // from class: o.sl
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        String f0;
                        f0 = ApkResAction.f0(ApkResAction.this);
                        return f0;
                    }
                }).x0(pu6.d()).W(yh.c());
                final vu2 vu2Var = new vu2() { // from class: com.snaptube.player_guide.resAction.ApkResAction$onExecuteWithCheckVersion$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((String) obj);
                        return dd8.a;
                    }

                    public final void invoke(String str2) {
                        ApkManager apkManager;
                        ApkResAction.this.l = str2;
                        apkManager = ApkResAction.this.k;
                        apkManager.b(str2);
                        ApkResAction.this.b0(context, false);
                    }
                };
                W.s0(new w3() { // from class: o.tl
                    @Override // o.w3
                    public final void call(Object obj) {
                        ApkResAction.g0(vu2.this, obj);
                    }
                }, new w3() { // from class: o.ul
                    @Override // o.w3
                    public final void call(Object obj) {
                        ApkResAction.h0(ApkResAction.this, context, (Throwable) obj);
                    }
                });
                return;
            }
        }
        b0(context, !a0());
    }

    @Override // com.snaptube.player_guide.resAction.d
    public String f(Context context, AppRes appRes) {
        cr3.f(context, "context");
        cr3.f(appRes, "appRes");
        String str = appRes.getBaseInfo().a;
        if (!TextUtils.isEmpty(str) && cr3.a(str, GlobalConfig.getSnapCleanerPackageName(go3.d))) {
            String string = context.getString(R.string.cleaner_toast_with_apk);
            cr3.e(string, "context.getString(com.wa…g.cleaner_toast_with_apk)");
            return string;
        }
        return "";
    }

    public final void i0(Context context) {
        String str;
        if (!this.i.getGuideTask().l && this.i.getGuideTask().j) {
            String f = f(context, this.i);
            AppRes.b guideTask = this.i.getGuideTask();
            if (guideTask != null) {
                str = guideTask.i;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str) && TextUtils.isEmpty(f)) {
                q48.g(context, R.string.toast_start_downloading, this.i.getBaseInfo().d);
            } else {
                r(context);
            }
        }
    }

    @Override // com.snaptube.player_guide.resAction.d
    public boolean k() {
        if (this.i.getGuideTask() != null && URLUtil.isValidUrl(this.i.getGuideTask().b)) {
            return true;
        }
        return false;
    }

    @Override // com.snaptube.player_guide.resAction.d
    public boolean l(Context context) {
        cr3.f(context, "context");
        if (super.l(context)) {
            return true;
        }
        if (!ai.c() && !no5.c()) {
            zd0.d(d61.a(nn1.c()), null, null, new ApkResAction$onExecute$1(context, this, null), 3, null);
        } else {
            e0(context);
            RxBus.d().f(1244);
        }
        return true;
    }
}
