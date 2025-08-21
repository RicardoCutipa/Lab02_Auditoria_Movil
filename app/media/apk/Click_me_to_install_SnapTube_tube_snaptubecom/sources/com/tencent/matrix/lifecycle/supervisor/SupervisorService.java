package com.tencent.matrix.lifecycle.supervisor;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Process;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.player_guide.c;
import com.tencent.matrix.lifecycle.MatrixLifecycleThread;
import com.tencent.matrix.lifecycle.supervisor.ProcessSubordinate;
import com.tencent.matrix.lifecycle.supervisor.ProcessToken;
import com.tencent.matrix.lifecycle.supervisor.SupervisorService;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import o.cr3;
import o.dd8;
import o.hj4;
import o.i14;
import o.jv2;
import o.lv2;
import o.mn1;
import o.nf1;
import o.qg3;
import o.tg3;
import o.tu2;
import o.ws7;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000W\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\b*\u0001*\u0018\u0000 .2\u00020\u0001:\u0003\u0014/0B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r*\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R!\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR_\u0010)\u001aK\u0012\u0013\u0012\u00110!¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110!¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u00061"}, d2 = {"Lcom/tencent/matrix/lifecycle/supervisor/SupervisorService;", "Landroid/app/Service;", "<init>", "()V", "Lo/dd8;", "onCreate", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lcom/tencent/matrix/lifecycle/supervisor/ProcessToken;", "", CampaignEx.JSON_KEY_AD_K, "(Ljava/util/concurrent/ConcurrentLinkedQueue;)Ljava/lang/String;", BidResponsed.KEY_TOKEN, "m", "(Ljava/util/concurrent/ConcurrentLinkedQueue;Lcom/tencent/matrix/lifecycle/supervisor/ProcessToken;)V", "Landroid/os/Handler;", "a", "Landroid/os/Handler;", "runningHandler", "Lcom/tencent/matrix/lifecycle/supervisor/SupervisorService$TokenRecord;", "b", "Lcom/tencent/matrix/lifecycle/supervisor/SupervisorService$TokenRecord;", "tokenRecord", c.a, "Lo/i14;", "l", "()Ljava/util/concurrent/ConcurrentLinkedQueue;", "backgroundProcessLru", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", DbParams.KEY_CHANNEL_RESULT, "target", "pid", "d", "Lo/lv2;", "targetKilledCallback", "com/tencent/matrix/lifecycle/supervisor/SupervisorService$b", "e", "Lcom/tencent/matrix/lifecycle/supervisor/SupervisorService$b;", "binder", "i", "RemoteProcessLifecycleProxy", "TokenRecord", "lib_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes4.dex */
public final class SupervisorService extends Service {
    public static volatile boolean f;
    public static volatile SupervisorService h;
    public lv2 d;
    public static final a i = new a(null);
    public static volatile String g = "";
    public final Handler a = MatrixLifecycleThread.f.h();
    public final TokenRecord b = new TokenRecord();
    public final i14 c = kotlin.b.a(LazyThreadSafetyMode.SYNCHRONIZED, new tu2() { // from class: com.tencent.matrix.lifecycle.supervisor.SupervisorService$backgroundProcessLru$2
        @Override // o.tu2
        @NotNull
        public final ConcurrentLinkedQueue<ProcessToken> invoke() {
            return new ConcurrentLinkedQueue<>();
        }
    });
    public final b e = new b();

    /* loaded from: classes4.dex */
    public static final class RemoteProcessLifecycleProxy extends com.tencent.matrix.lifecycle.a {
        public final ProcessToken d;
        public static final a f = new a(null);
        public static final i14 e = kotlin.b.b(new tu2() { // from class: com.tencent.matrix.lifecycle.supervisor.SupervisorService$RemoteProcessLifecycleProxy$Companion$processProxies$2
            @Override // o.tu2
            @NotNull
            public final ConcurrentHashMap<ProcessToken, ConcurrentHashMap<String, SupervisorService.RemoteProcessLifecycleProxy>> invoke() {
                return new ConcurrentHashMap<>();
            }
        });

        /* loaded from: classes4.dex */
        public static final class a {
            public a() {
            }

            public final ConcurrentHashMap a() {
                return (ConcurrentHashMap) RemoteProcessLifecycleProxy.e.getValue();
            }

            public final RemoteProcessLifecycleProxy b(ProcessToken processToken) {
                Object putIfAbsent;
                Object putIfAbsent2;
                cr3.f(processToken, BidResponsed.KEY_TOKEN);
                ConcurrentHashMap a = a();
                Object obj = a.get(processToken);
                if (obj == null && (putIfAbsent2 = a.putIfAbsent(processToken, (obj = new ConcurrentHashMap()))) != null) {
                    obj = putIfAbsent2;
                }
                cr3.e(obj, "processProxies.getOrPut(… { ConcurrentHashMap() })");
                ConcurrentMap concurrentMap = (ConcurrentMap) obj;
                String d = processToken.d();
                Object obj2 = concurrentMap.get(d);
                if (obj2 == null && (putIfAbsent = concurrentMap.putIfAbsent(d, (obj2 = new RemoteProcessLifecycleProxy(processToken)))) != null) {
                    obj2 = putIfAbsent;
                }
                cr3.c(obj2);
                return (RemoteProcessLifecycleProxy) obj2;
            }

            public final boolean c(ProcessToken processToken) {
                cr3.f(processToken, BidResponsed.KEY_TOKEN);
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) a().remove(processToken);
                if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
                    for (Map.Entry entry : concurrentHashMap.entrySet()) {
                        mn1.i.c((String) entry.getKey(), (com.tencent.matrix.lifecycle.a) entry.getValue());
                    }
                    return true;
                }
                return false;
            }

            public /* synthetic */ a(nf1 nf1Var) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RemoteProcessLifecycleProxy(ProcessToken processToken) {
            super(false, 1, null);
            cr3.f(processToken, BidResponsed.KEY_TOKEN);
            this.d = processToken;
            mn1.i.a(processToken.d(), this);
        }

        public final void s(boolean z) {
            if (z) {
                o();
            } else {
                n();
            }
        }

        public String toString() {
            return "OwnerProxy_" + this.d.d() + '_' + f() + '@' + hashCode() + '_' + this.d.a() + '_' + this.d.b();
        }
    }

    /* loaded from: classes4.dex */
    public static final class TokenRecord {
        public final i14 a;
        public final i14 b;

        public TokenRecord() {
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
            this.a = kotlin.b.a(lazyThreadSafetyMode, new tu2() { // from class: com.tencent.matrix.lifecycle.supervisor.SupervisorService$TokenRecord$pidToToken$2
                @Override // o.tu2
                @NotNull
                public final ConcurrentHashMap<Integer, ProcessToken> invoke() {
                    return new ConcurrentHashMap<>();
                }
            });
            this.b = kotlin.b.a(lazyThreadSafetyMode, new tu2() { // from class: com.tencent.matrix.lifecycle.supervisor.SupervisorService$TokenRecord$nameToToken$2
                @Override // o.tu2
                @NotNull
                public final ConcurrentHashMap<String, ProcessToken> invoke() {
                    return new ConcurrentHashMap<>();
                }
            });
        }

        public final void a(ProcessToken processToken) {
            cr3.f(processToken, BidResponsed.KEY_TOKEN);
            c().put(Integer.valueOf(processToken.b()), processToken);
            b().put(processToken.a(), processToken);
        }

        public final ConcurrentHashMap b() {
            return (ConcurrentHashMap) this.b.getValue();
        }

        public final ConcurrentHashMap c() {
            return (ConcurrentHashMap) this.a.getValue();
        }

        public final boolean d() {
            if (!c().isEmpty()) {
                ConcurrentHashMap c = c();
                if (!c.isEmpty()) {
                    for (Map.Entry entry : c.entrySet()) {
                        if (((Number) entry.getKey()).intValue() != Process.myPid()) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public final ProcessToken e(int i) {
            ProcessToken processToken = (ProcessToken) c().remove(Integer.valueOf(i));
            if (processToken != null) {
                b().remove(processToken.a());
                return processToken;
            }
            throw new IllegalStateException("token with pid=" + i + " not found");
        }
    }

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final SupervisorService a() {
            return SupervisorService.h;
        }

        public final String b() {
            return SupervisorService.g;
        }

        public final boolean c() {
            return SupervisorService.f;
        }

        public final void d(String str) {
            cr3.f(str, "<set-?>");
            SupervisorService.g = str;
        }

        public final a e(Context context) {
            cr3.f(context, "context");
            try {
                if (a() != null) {
                    hj4.b("Matrix.ProcessSupervisor.Service", "duplicated start", new Object[0]);
                } else {
                    ws7 e = ProcessSupervisor.j.e();
                    if (e != null && true == e.a()) {
                        context.startService(new Intent(context, SupervisorService.class));
                    }
                    hj4.b("Matrix.ProcessSupervisor.Service", "supervisor was disabled", new Object[0]);
                }
            } catch (Throwable th) {
                hj4.d("Matrix.ProcessSupervisor.Service", th, "", new Object[0]);
            }
            return this;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends tg3.a {

        /* loaded from: classes4.dex */
        public static final class a implements Runnable {
            public final /* synthetic */ ProcessToken b;

            public a(ProcessToken processToken) {
                this.b = processToken;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    lv2 lv2Var = SupervisorService.this.d;
                    if (lv2Var != null) {
                        dd8 dd8Var = (dd8) lv2Var.invoke(3, this.b.a(), Integer.valueOf(this.b.b()));
                    }
                } catch (Throwable th) {
                    hj4.d("Matrix.ProcessSupervisor.Service", th, "", new Object[0]);
                }
            }
        }

        /* renamed from: com.tencent.matrix.lifecycle.supervisor.SupervisorService$b$b  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class RunnableC0474b implements Runnable {
            public final /* synthetic */ ProcessToken b;

            public RunnableC0474b(ProcessToken processToken) {
                this.b = processToken;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    lv2 lv2Var = SupervisorService.this.d;
                    if (lv2Var != null) {
                        dd8 dd8Var = (dd8) lv2Var.invoke(1, this.b.a(), Integer.valueOf(this.b.b()));
                    }
                } catch (Throwable th) {
                    hj4.d("Matrix.ProcessSupervisor.Service", th, "", new Object[0]);
                }
                SupervisorService.this.l().remove(this.b);
                RemoteProcessLifecycleProxy.f.c(this.b);
                StringBuilder sb = new StringBuilder();
                sb.append("KILL: [");
                sb.append(this.b.b());
                sb.append('-');
                sb.append(this.b.a());
                sb.append("] X [");
                sb.append(SupervisorService.this.l().size());
                sb.append(']');
                SupervisorService supervisorService = SupervisorService.this;
                sb.append(supervisorService.k(supervisorService.l()));
                hj4.c("Matrix.ProcessSupervisor.Service", sb.toString(), new Object[0]);
            }
        }

        /* loaded from: classes4.dex */
        public static final class c implements Runnable {
            public final /* synthetic */ ProcessToken b;

            public c(ProcessToken processToken) {
                this.b = processToken;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    lv2 lv2Var = SupervisorService.this.d;
                    if (lv2Var != null) {
                        dd8 dd8Var = (dd8) lv2Var.invoke(2, this.b.a(), Integer.valueOf(this.b.b()));
                    }
                } catch (Throwable th) {
                    hj4.d("Matrix.ProcessSupervisor.Service", th, "", new Object[0]);
                }
            }
        }

        /* loaded from: classes4.dex */
        public static final class d implements Runnable {
            public final /* synthetic */ ProcessToken b;

            public d(ProcessToken processToken) {
                this.b = processToken;
            }

            @Override // java.lang.Runnable
            public final void run() {
                hj4.c("Matrix.ProcessSupervisor.Service", "onStateChanged: " + this.b.d() + ' ' + this.b.c() + ' ' + this.b.a(), new Object[0]);
                RemoteProcessLifecycleProxy.f.b(this.b).s(this.b.c());
                b.this.g0(this.b);
            }
        }

        /* loaded from: classes4.dex */
        public static final class e implements Runnable {
            public final /* synthetic */ ProcessToken[] b;
            public final /* synthetic */ qg3 c;
            public final /* synthetic */ int d;

            /* loaded from: classes4.dex */
            public static final class a implements IBinder.DeathRecipient {
                public final /* synthetic */ ProcessToken a;
                public final /* synthetic */ e b;

                public a(ProcessToken processToken, e eVar) {
                    this.a = processToken;
                    this.b = eVar;
                }

                @Override // android.os.IBinder.DeathRecipient
                public final void binderDied() {
                    boolean z;
                    try {
                        ProcessToken e = SupervisorService.this.b.e(this.b.d);
                        boolean remove = SupervisorService.this.l().remove(e);
                        ProcessSubordinate processSubordinate = ProcessSubordinate.f;
                        processSubordinate.b().f(e);
                        boolean c = RemoteProcessLifecycleProxy.f.c(e);
                        ProcessSubordinate.Manager b = processSubordinate.b();
                        String o2 = b.this.o();
                        String a = e.a();
                        int b2 = e.b();
                        boolean z2 = true;
                        if (!remove && !c) {
                            z = true;
                        } else {
                            z = false;
                        }
                        b.b(o2, a, b2, z);
                        StringBuilder sb = new StringBuilder();
                        sb.append(this.b.d);
                        sb.append('-');
                        sb.append(e);
                        sb.append(" was dead. is LRU kill? ");
                        if (remove || c) {
                            z2 = false;
                        }
                        sb.append(z2);
                        hj4.c("Matrix.ProcessSupervisor.Service", sb.toString(), new Object[0]);
                    } catch (Throwable th) {
                        hj4.d("Matrix.ProcessSupervisor.Service", th, "", new Object[0]);
                    }
                }
            }

            public e(ProcessToken[] processTokenArr, qg3 qg3Var, int i) {
                this.b = processTokenArr;
                this.c = qg3Var;
                this.d = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ProcessToken[] processTokenArr;
                StringBuilder sb = new StringBuilder();
                sb.append("supervisor called register, tokens(");
                sb.append(this.b.length);
                sb.append("): ");
                String arrays = Arrays.toString(this.b);
                cr3.e(arrays, "java.util.Arrays.toString(this)");
                sb.append(arrays);
                hj4.a("Matrix.ProcessSupervisor.Service", sb.toString(), new Object[0]);
                try {
                    ProcessToken processToken = (ProcessToken) ArraysKt___ArraysKt.x(this.b);
                    SupervisorService.this.b.a(processToken);
                    ProcessSubordinate.f.b().a(processToken, this.c);
                    SupervisorService supervisorService = SupervisorService.this;
                    supervisorService.m(supervisorService.l(), processToken);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("CREATED: [");
                    sb2.append(processToken.b());
                    sb2.append('-');
                    sb2.append(processToken.a());
                    sb2.append("] -> [");
                    sb2.append(SupervisorService.this.l().size());
                    sb2.append(']');
                    SupervisorService supervisorService2 = SupervisorService.this;
                    sb2.append(supervisorService2.k(supervisorService2.l()));
                    hj4.c("Matrix.ProcessSupervisor.Service", sb2.toString(), new Object[0]);
                    processToken.e(new a(processToken, this));
                } catch (Throwable th) {
                    hj4.d("Matrix.ProcessSupervisor.Service", th, "", new Object[0]);
                }
                for (ProcessToken processToken2 : this.b) {
                    hj4.a("Matrix.ProcessSupervisor.Service", "register: " + processToken2.a() + ", " + processToken2.d() + ", " + processToken2.c(), new Object[0]);
                    RemoteProcessLifecycleProxy.f.b(processToken2).s(processToken2.c());
                }
                if (SupervisorService.this.b.d()) {
                    hj4.c("Matrix.ProcessSupervisor.Service", "stateRegister: no other process registered, ignore state changes", new Object[0]);
                    return;
                }
                mn1.a aVar = mn1.i;
                ProcessToken.b bVar = ProcessToken.f;
                Context applicationContext = SupervisorService.this.getApplicationContext();
                cr3.e(applicationContext, "applicationContext");
                aVar.d(ProcessToken.b.b(bVar, applicationContext, null, false, 6, null), b.this.o());
            }
        }

        public b() {
        }

        @Override // o.tg3
        public void F(ProcessToken processToken) {
            cr3.f(processToken, BidResponsed.KEY_TOKEN);
            ws7 e2 = ProcessSupervisor.j.e();
            if (e2 != null && true == e2.a()) {
                SupervisorService.this.a.post(new RunnableC0474b(processToken));
            } else {
                hj4.b("Matrix.ProcessSupervisor.Service", "supervisor was disabled", new Object[0]);
            }
        }

        @Override // o.tg3
        public void J(ProcessToken processToken) {
            cr3.f(processToken, BidResponsed.KEY_TOKEN);
            ws7 e2 = ProcessSupervisor.j.e();
            if (e2 != null && true == e2.a()) {
                SupervisorService.this.a.post(new d(processToken));
            } else {
                hj4.b("Matrix.ProcessSupervisor.Service", "supervisor was disabled", new Object[0]);
            }
        }

        @Override // o.tg3
        public void b(ProcessToken processToken) {
            cr3.f(processToken, BidResponsed.KEY_TOKEN);
            ws7 e2 = ProcessSupervisor.j.e();
            if (e2 != null && true == e2.a()) {
                SupervisorService.this.a.post(new a(processToken));
            } else {
                hj4.b("Matrix.ProcessSupervisor.Service", "supervisor was disabled", new Object[0]);
            }
        }

        public final void g0(ProcessToken processToken) {
            ws7 e2 = ProcessSupervisor.j.e();
            if (e2 != null && true == e2.a()) {
                if (cr3.a("ExplicitBackgroundOwner", processToken.d())) {
                    if (processToken.c()) {
                        SupervisorService supervisorService = SupervisorService.this;
                        supervisorService.m(supervisorService.l(), processToken);
                        StringBuilder sb = new StringBuilder();
                        sb.append("BACKGROUND: [");
                        sb.append(processToken.b());
                        sb.append('-');
                        sb.append(processToken.a());
                        sb.append("] -> [");
                        sb.append(SupervisorService.this.l().size());
                        sb.append(']');
                        SupervisorService supervisorService2 = SupervisorService.this;
                        sb.append(supervisorService2.k(supervisorService2.l()));
                        hj4.c("Matrix.ProcessSupervisor.Service", sb.toString(), new Object[0]);
                        return;
                    }
                    SupervisorService.this.l().remove(processToken);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("FOREGROUND: [");
                    sb2.append(processToken.b());
                    sb2.append('-');
                    sb2.append(processToken.a());
                    sb2.append("] <- [");
                    sb2.append(SupervisorService.this.l().size());
                    sb2.append(']');
                    SupervisorService supervisorService3 = SupervisorService.this;
                    sb2.append(supervisorService3.k(supervisorService3.l()));
                    hj4.c("Matrix.ProcessSupervisor.Service", sb2.toString(), new Object[0]);
                    return;
                }
                return;
            }
            hj4.b("Matrix.ProcessSupervisor.Service", "supervisor was disabled", new Object[0]);
        }

        @Override // o.tg3
        public void l(String str) {
            cr3.f(str, "scene");
            ws7 e2 = ProcessSupervisor.j.e();
            if (e2 != null && true == e2.a()) {
                SupervisorService.i.d(str);
            } else {
                hj4.b("Matrix.ProcessSupervisor.Service", "supervisor was disabled", new Object[0]);
            }
        }

        @Override // o.tg3
        public String o() {
            ws7 e2 = ProcessSupervisor.j.e();
            if (e2 != null && true == e2.a()) {
                return SupervisorService.i.b();
            }
            hj4.b("Matrix.ProcessSupervisor.Service", "supervisor was disabled", new Object[0]);
            return "";
        }

        @Override // o.tg3
        public void r(ProcessToken[] processTokenArr, qg3 qg3Var) {
            cr3.f(processTokenArr, "tokens");
            cr3.f(qg3Var, "subordinateProxy");
            int callingPid = Binder.getCallingPid();
            ws7 e2 = ProcessSupervisor.j.e();
            if (e2 != null && true == e2.a()) {
                SupervisorService.this.a.post(new e(processTokenArr, qg3Var, callingPid));
            } else {
                hj4.b("Matrix.ProcessSupervisor.Service", "supervisor was disabled", new Object[0]);
            }
        }

        @Override // o.tg3
        public void v(ProcessToken processToken) {
            cr3.f(processToken, BidResponsed.KEY_TOKEN);
            ws7 e2 = ProcessSupervisor.j.e();
            if (e2 != null && true == e2.a()) {
                SupervisorService.this.a.post(new c(processToken));
            } else {
                hj4.b("Matrix.ProcessSupervisor.Service", "supervisor was disabled", new Object[0]);
            }
        }
    }

    public final String k(ConcurrentLinkedQueue concurrentLinkedQueue) {
        Iterator it2 = concurrentLinkedQueue.iterator();
        cr3.e(it2, "iterator()");
        if (!it2.hasNext()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        while (true) {
            ProcessToken processToken = (ProcessToken) it2.next();
            sb.append(processToken.b() + '-' + processToken.a());
            if (!it2.hasNext()) {
                sb.append(']');
                String sb2 = sb.toString();
                cr3.e(sb2, "sb.append(']').toString()");
                return sb2;
            }
            sb.append(',');
            sb.append(' ');
        }
    }

    public final ConcurrentLinkedQueue l() {
        return (ConcurrentLinkedQueue) this.c.getValue();
    }

    public final void m(ConcurrentLinkedQueue concurrentLinkedQueue, ProcessToken processToken) {
        concurrentLinkedQueue.remove(processToken);
        concurrentLinkedQueue.add(processToken);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        hj4.a("Matrix.ProcessSupervisor.Service", "onBind", new Object[0]);
        return this.e;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        hj4.a("Matrix.ProcessSupervisor.Service", "onCreate", new Object[0]);
        f = true;
        h = this;
        ws7 e = ProcessSupervisor.j.e();
        if (e != null && true == e.a()) {
            mn1.i.b(new jv2() { // from class: com.tencent.matrix.lifecycle.supervisor.SupervisorService$onCreate$1
                {
                    super(2);
                }

                @Override // o.jv2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((String) obj, ((Boolean) obj2).booleanValue());
                    return dd8.a;
                }

                public final void invoke(@NotNull String str, boolean z) {
                    cr3.f(str, "stateName");
                    if (SupervisorService.this.b.d()) {
                        hj4.c("Matrix.ProcessSupervisor.Service", "observe: no other process registered, ignore state changes", new Object[0]);
                        return;
                    }
                    hj4.a("Matrix.ProcessSupervisor.Service", "supervisor dispatch " + str + ' ' + z, new Object[0]);
                    ProcessSubordinate.Manager b2 = ProcessSubordinate.f.b();
                    ProcessToken.b bVar = ProcessToken.f;
                    Context applicationContext = SupervisorService.this.getApplicationContext();
                    cr3.e(applicationContext, "applicationContext");
                    b2.c(ProcessToken.b.b(bVar, applicationContext, null, false, 6, null), SupervisorService.i.b(), str, z);
                }
            });
            SubordinatePacemaker.d.d(getApplicationContext());
            return;
        }
        hj4.b("Matrix.ProcessSupervisor.Service", "supervisor was disabled", new Object[0]);
    }
}
