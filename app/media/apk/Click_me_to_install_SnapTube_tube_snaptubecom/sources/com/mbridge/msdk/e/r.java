package com.mbridge.msdk.e;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class r {
    private final c a;
    private final int b;
    private final int c;
    private final int d;
    private final k e;
    private Handler i;
    private final AtomicInteger f = new AtomicInteger(0);
    private final AtomicInteger g = new AtomicInteger(0);
    private final Object h = new Object();
    private boolean j = true;
    private long k = 0;
    private volatile boolean l = false;
    private volatile boolean m = false;

    /* loaded from: classes2.dex */
    public static final class b extends Handler {
        private final r a;

        public b(Looper looper, r rVar) {
            super(looper);
            this.a = rVar;
        }

        private void a(String str) {
            Log.d("TrackManager", this.a.e.c() + " " + str + this.a.g.addAndGet(0) + " 数据库记录数：" + this.a.a.a());
        }

        private void b() {
            try {
                removeMessages(1);
                removeMessages(6);
                removeMessages(2);
                removeMessages(3);
            } catch (Exception e) {
                if (com.mbridge.msdk.e.a.a) {
                    Log.e("TrackManager", this.a.e.c() + " removeMessages failed ", e);
                }
            }
            if (!this.a.f()) {
                try {
                    sendMessageDelayed(Message.obtain(this, 1), y.a(this.a.f.get(), this.a.k, this.a.c));
                } catch (Exception e2) {
                    if (com.mbridge.msdk.e.a.a) {
                        Log.e("TrackManager", this.a.e.c() + " sendMessageDelayed failed ", e2);
                    }
                }
            }
        }

        @Override // android.os.Handler
        public final void dispatchMessage(Message message) {
            e eVar;
            super.dispatchMessage(message);
            int i = message.what;
            if (i != 2 && i != 3) {
                if (i != 5) {
                    if (i != 6) {
                        if (i != 7) {
                            b();
                            if (com.mbridge.msdk.e.a.a) {
                                a("触发上报（timer）当前 Event 数量：");
                            }
                            a();
                            return;
                        }
                        this.a.c();
                        b();
                        if (com.mbridge.msdk.e.a.a) {
                            a("触发上报（flush）当前 Event 数量：");
                        }
                        a();
                        return;
                    }
                    Object obj = message.obj;
                    if (obj instanceof e) {
                        eVar = (e) obj;
                    } else {
                        eVar = null;
                    }
                    if (com.mbridge.msdk.e.a.a && !y.a(eVar)) {
                        a(String.format("收到 Event( %s )，当前 Event 数量：", eVar.a()));
                    }
                    if ((y.b(eVar) && eVar.c() == 1) || this.a.e()) {
                        b();
                        if (com.mbridge.msdk.e.a.a) {
                            a("触发上报（notice check）当前 Event 数量：");
                        }
                        a();
                        return;
                    }
                    return;
                }
                if (com.mbridge.msdk.e.a.a) {
                    a("触发删除 当前 Event 数量：");
                }
                r.a(this.a);
                sendMessageDelayed(Message.obtain(this, 5), 120000L);
                return;
            }
            b();
            if (com.mbridge.msdk.e.a.a) {
                a("触发上报（report result）当前 Event 数量：");
            }
            a();
        }

        private synchronized void a() {
            try {
                r.e(this.a);
            } catch (Exception e) {
                if (com.mbridge.msdk.e.a.a) {
                    Log.e("TrackManager", this.a.e.c() + " report failed ", e);
                }
            }
        }
    }

    public r(k kVar) {
        this.a = kVar.g();
        this.b = kVar.l();
        this.c = kVar.m();
        this.d = kVar.n();
        this.e = kVar;
    }

    public static /* synthetic */ void i(r rVar) {
        rVar.f.set(0);
    }

    public static /* synthetic */ int j(r rVar) {
        return rVar.f.getAndIncrement();
    }

    public final boolean e() {
        return this.g.addAndGet(0) >= this.b;
    }

    public static /* synthetic */ void e(r rVar) {
        List<i> a2 = rVar.a.a(rVar.b);
        if (y.a((List<?>) a2)) {
            if (com.mbridge.msdk.e.a.a) {
                Log.d("TrackManager", rVar.e.c() + " report: 没有可以上报的数据");
                return;
            }
            return;
        }
        rVar.a.a(a2);
        int size = a2.size();
        rVar.g.addAndGet(-size);
        boolean z = false;
        if (com.mbridge.msdk.e.a.a) {
            Log.d("TrackManager", rVar.e.c() + " report: 上报的数量 = " + size + " 当前剩余事件数 = " + rVar.g.addAndGet(0) + " 数据库中剩余事件数 = " + rVar.a.a());
        }
        try {
            z = rVar.e.p();
        } catch (IllegalStateException e) {
            if (com.mbridge.msdk.e.a.a) {
                Log.e("TrackManager", rVar.e.c() + " report environment check failed ", e);
            }
        }
        if (!z) {
            if (com.mbridge.msdk.e.a.a) {
                Log.e("TrackManager", rVar.e.c() + " report 失败，请检查 TrackConfig 配置是否正确");
                return;
            }
            return;
        }
        n q = rVar.e.q();
        q.a(new a(rVar.i, rVar));
        Map<String, String> hashMap = new HashMap<>();
        try {
            hashMap = rVar.e.j().a(rVar.e.k(), a2, rVar.e.f());
        } catch (Exception e2) {
            if (com.mbridge.msdk.e.a.a) {
                Log.e("TrackManager", rVar.e.c() + " report decorate request params failed ", e2);
            }
        }
        q.a(new s(a2), hashMap, y.b(a2));
    }

    public final void a() {
        HandlerThread handlerThread = new HandlerThread("report_timer");
        handlerThread.start();
        b bVar = new b(handlerThread.getLooper(), this);
        this.i = bVar;
        bVar.sendMessageDelayed(Message.obtain(bVar, 5), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        Handler handler = this.i;
        handler.sendMessageDelayed(Message.obtain(handler, 1), this.c);
        this.j = false;
    }

    public final void b() {
        this.i.removeMessages(1);
        Handler handler = this.i;
        handler.sendMessage(Message.obtain(handler, 7));
    }

    public final void c() {
        synchronized (this.h) {
            try {
                if (!this.l) {
                    this.l = true;
                    this.a.c();
                }
                if (!this.m) {
                    this.m = true;
                    this.g.addAndGet(this.a.a());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        this.g.incrementAndGet();
    }

    public final boolean f() {
        return this.j;
    }

    public static /* synthetic */ void b(r rVar, List list) {
        if (y.a((List<?>) list)) {
            return;
        }
        Iterator it2 = list.iterator();
        int i = 0;
        while (it2.hasNext()) {
            i iVar = (i) it2.next();
            if (!y.a(iVar)) {
                boolean z = true;
                boolean z2 = !iVar.b() && iVar.d() >= rVar.d;
                z = (iVar.a() || iVar.g() >= System.currentTimeMillis()) ? false : false;
                if (!z2 && !z) {
                    iVar.a(iVar.d() + (y.a(rVar.e.e()) ? 1 : 0));
                    iVar.b(3);
                    i++;
                } else {
                    iVar.b(-1);
                }
            }
        }
        rVar.a.c(list);
        rVar.g.addAndGet(i);
    }

    /* loaded from: classes2.dex */
    public static final class a implements q {
        private final Handler a;
        private final r b;

        public a(Handler handler, r rVar) {
            this.a = handler;
            this.b = rVar;
        }

        @Override // com.mbridge.msdk.e.q
        public final void a(s sVar) {
            r.a(this.b, sVar.a());
            r.i(this.b);
            this.b.k = 0L;
            if (this.b.e()) {
                Handler handler = this.a;
                handler.sendMessage(Message.obtain(handler, 2));
            }
            if (com.mbridge.msdk.e.a.a) {
                Log.d("TrackManager", this.b.e.c() + " report success " + sVar.a().size() + " 剩余事件数：" + this.b.g.addAndGet(0) + " 个，数据库记录数：" + this.b.a.a() + " 个");
            }
        }

        @Override // com.mbridge.msdk.e.q
        public final void a(s sVar, int i, String str) {
            r.b(this.b, sVar.a());
            this.b.k = System.currentTimeMillis();
            int j = r.j(this.b);
            if (j <= 10) {
                Handler handler = this.a;
                handler.sendMessageDelayed(Message.obtain(handler, 3), j * 1000);
            }
            if (com.mbridge.msdk.e.a.a) {
                Log.d("TrackManager", this.b.e.c() + " report failed " + sVar.a().size() + " 剩余事件数：" + this.b.g.addAndGet(0) + " 个，数据库记录数：" + this.b.a.a() + " 个 连续失败次数： " + j);
            }
        }
    }

    public final void a(e eVar) {
        Handler handler = this.i;
        handler.sendMessage(Message.obtain(handler, 6, eVar));
    }

    public static /* synthetic */ void a(r rVar) {
        if (com.mbridge.msdk.e.a.a && com.mbridge.msdk.f.e.b) {
            return;
        }
        int b2 = rVar.a.b();
        if (com.mbridge.msdk.e.a.a) {
            Log.d("TrackManager", rVar.e.c() + " 删除无效数据的数量 = " + b2 + " 当前剩余事件数 = " + rVar.g.addAndGet(0) + " 数据库中剩余事件数 = " + rVar.a.a());
        }
    }

    public static /* synthetic */ void a(r rVar, List list) {
        if (y.a((List<?>) list)) {
            return;
        }
        rVar.a.b(list);
    }
}
