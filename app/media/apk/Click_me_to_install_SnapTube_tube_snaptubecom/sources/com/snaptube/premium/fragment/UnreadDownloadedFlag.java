package com.snaptube.premium.fragment;

import com.snaptube.plugin.extension.nonlifecycle.youtubemode.StartDownloadEvent;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.fragment.UnreadDownloadedFlag;
import com.snaptube.taskManager.TaskMessageCenter;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import it.sephiroth.android.library.tooltip.Tooltip;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import o.cr3;
import o.dd8;
import o.dh3;
import o.it3;
import o.k24;
import o.qr7;
import o.vu2;
import o.w3;
import o.yh;
import o.zd0;
import o.zr7;
/* loaded from: classes4.dex */
public final class UnreadDownloadedFlag implements dh3 {
    public final HomePageFragment a;
    public TaskMessageCenter.d b;
    public Tooltip.b c;
    public int d;
    public Set e;
    public qr7 f;
    public Set g;
    public it3 h;

    /* loaded from: classes4.dex */
    public static final class a extends TaskMessageCenter.c {

        /* renamed from: com.snaptube.premium.fragment.UnreadDownloadedFlag$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public /* synthetic */ class C0407a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[TaskInfo.TaskStatus.values().length];
                try {
                    iArr[TaskInfo.TaskStatus.PENDING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TaskInfo.TaskStatus.FINISH.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        public a() {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.c, com.snaptube.taskManager.TaskMessageCenter.d
        public void f(List list) {
            cr3.f(list, "taskIds");
            UnreadDownloadedFlag.this.q(list);
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.c, com.snaptube.taskManager.TaskMessageCenter.d
        public void i(TaskInfo taskInfo) {
            int i;
            if (taskInfo == null) {
                return;
            }
            TaskInfo.TaskStatus taskStatus = taskInfo.i;
            if (taskStatus == null) {
                i = -1;
            } else {
                i = C0407a.a[taskStatus.ordinal()];
            }
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                if (taskInfo.x || taskInfo.T) {
                    UnreadDownloadedFlag.this.p(taskInfo);
                }
            } else if (taskInfo.x) {
                UnreadDownloadedFlag.this.m(taskInfo);
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements Tooltip.b {
        public b() {
        }

        @Override // it.sephiroth.android.library.tooltip.Tooltip.b
        public void a(Tooltip.d dVar) {
        }

        @Override // it.sephiroth.android.library.tooltip.Tooltip.b
        public void b(Tooltip.d dVar) {
        }

        @Override // it.sephiroth.android.library.tooltip.Tooltip.b
        public void c(Tooltip.d dVar, boolean z, boolean z2) {
            if (z && z2) {
                UnreadDownloadedFlag.this.d();
                UnreadDownloadedFlag.this.a.V3();
            } else if (z) {
                UnreadDownloadedFlag.this.o();
            }
        }

        @Override // it.sephiroth.android.library.tooltip.Tooltip.b
        public void d(Tooltip.d dVar) {
        }
    }

    public UnreadDownloadedFlag(HomePageFragment homePageFragment) {
        cr3.f(homePageFragment, "fragment");
        this.a = homePageFragment;
        this.e = new HashSet();
        this.g = new LinkedHashSet();
        this.b = new a();
        PhoenixApplication.J().x(this.b);
        ProductionEnv.debugLog("unread_downloaded_flag", "Task listener registered!");
        this.c = new b();
        rx.c W = RxBus.d().c(1114).W(yh.c());
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.fragment.UnreadDownloadedFlag.3
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                Object obj = dVar.d;
                if (obj instanceof StartDownloadEvent) {
                    cr3.d(obj, "null cannot be cast to non-null type com.snaptube.plugin.extension.nonlifecycle.youtubemode.StartDownloadEvent");
                    List g = ((StartDownloadEvent) obj).g();
                    int size = UnreadDownloadedFlag.this.g.size();
                    UnreadDownloadedFlag.this.g.addAll(g);
                    int size2 = UnreadDownloadedFlag.this.g.size();
                    UnreadDownloadedFlag.this.d += Math.max(size2 - size, 0);
                    Config.B6(UnreadDownloadedFlag.this.d);
                    UnreadDownloadedFlag.this.o();
                }
            }
        };
        this.f = W.r0(new w3() { // from class: o.vd8
            @Override // o.w3
            public final void call(Object obj) {
                UnreadDownloadedFlag.f(vu2.this, obj);
            }
        });
    }

    public static final void f(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    @Override // o.dh3
    public int a() {
        return Config.b2();
    }

    @Override // o.dh3
    public boolean b() {
        if (Config.b2() > 0) {
            return true;
        }
        return false;
    }

    @Override // o.dh3
    public void c() {
        it3 it3Var;
        this.a.C3();
        this.e.clear();
        this.g.clear();
        this.d = 0;
        Config.B6(0);
        it3 it3Var2 = this.h;
        if (it3Var2 != null && it3Var2.isActive() && (it3Var = this.h) != null) {
            it3.a.a(it3Var, null, 1, null);
        }
    }

    @Override // o.dh3
    public void d() {
        c();
    }

    public final void m(TaskInfo taskInfo) {
        if (this.a.H3()) {
            ProductionEnv.debugLog("unread_downloaded_flag", "Already at my file, skipping");
        } else if (!n(taskInfo)) {
            ProductionEnv.debugLog("unread_downloaded_flag", "Task already exists!");
        } else {
            int b2 = Config.b2() + 1;
            this.d = b2;
            if (b2 <= 0) {
                return;
            }
            Config.B6(b2);
            o();
        }
    }

    public boolean n(TaskInfo taskInfo) {
        cr3.f(taskInfo, "taskInfo");
        if (this.g.contains(taskInfo.n()) || this.e.contains(Long.valueOf(taskInfo.a))) {
            return false;
        }
        this.e.add(Long.valueOf(taskInfo.a));
        return true;
    }

    public void o() {
        it3 d;
        it3 it3Var;
        it3 it3Var2 = this.h;
        if (it3Var2 != null && it3Var2.isActive() && (it3Var = this.h) != null) {
            it3.a.a(it3Var, null, 1, null);
        }
        d = zd0.d(k24.a(this.a), null, null, new UnreadDownloadedFlag$onFlagShow$1(this, null), 3, null);
        this.h = d;
    }

    @Override // o.dh3
    public void onDestroy() {
        zr7.a(this.f);
        PhoenixApplication.J().y(this.b);
    }

    public void p(TaskInfo taskInfo) {
        cr3.f(taskInfo, "taskInfo");
    }

    public final void q(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            long longValue = ((Number) it2.next()).longValue();
            if (this.e.contains(Long.valueOf(longValue))) {
                this.e.remove(Long.valueOf(longValue));
                int b2 = Config.b2() - 1;
                this.d = b2;
                if (b2 <= 0) {
                    return;
                }
                Config.B6(b2);
            }
        }
    }
}
