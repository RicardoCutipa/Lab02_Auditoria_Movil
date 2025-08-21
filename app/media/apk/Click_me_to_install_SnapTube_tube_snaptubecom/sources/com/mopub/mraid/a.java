package com.mopub.mraid;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.webkit.ConsoleMessage;
import android.webkit.JsResult;
import android.widget.FrameLayout;
import com.mopub.mraid.CloseableLayout;
import com.mopub.mraid.MraidBridge;
import java.lang.ref.WeakReference;
import java.net.URI;
import o.c26;
import o.fw4;
import o.jw4;
import o.nm1;
import o.sl1;
import o.vv8;
import o.z92;
/* loaded from: classes3.dex */
public class a {
    public final AdReport a;
    public WeakReference b;
    public final Context c;
    public final PlacementType d;
    public final FrameLayout e;
    public final CloseableLayout f;
    public ViewGroup g;
    public final j h;
    public final jw4 i;
    public ViewState j;
    public g k;
    public MraidBridge.MraidWebView l;
    public MraidBridge.MraidWebView m;
    public final MraidBridge n;

    /* renamed from: o  reason: collision with root package name */
    public final MraidBridge f347o;
    public i p;
    public Integer q;
    public boolean r;
    public MraidOrientation s;
    public final fw4 t;
    public boolean u;
    public final MraidBridge.e v;
    public final MraidBridge.e w;

    /* renamed from: com.mopub.mraid.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public class C0339a implements CloseableLayout.b {
        public C0339a() {
        }

        @Override // com.mopub.mraid.CloseableLayout.b
        public void a() {
            a.this.x();
        }
    }

    /* loaded from: classes3.dex */
    public class b implements View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* loaded from: classes3.dex */
    public class c implements MraidBridge.e {
        public c() {
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public void a() {
            a.this.x();
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public void b(boolean z) {
            if (!a.this.f347o.m()) {
                a.this.n.v(z);
            }
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public void c(MoPubErrorCode moPubErrorCode) {
            a.this.F(moPubErrorCode);
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public boolean d(String str, JsResult jsResult) {
            return a.this.B(str, jsResult);
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public void e(URI uri, boolean z) {
            a.this.A(uri, z);
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public boolean f(ConsoleMessage consoleMessage) {
            return a.this.y(consoleMessage);
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public void g() {
            a.this.E();
            if (a.this.k != null) {
                a.this.k.e(a.this.e);
            }
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public void h(URI uri) {
            a.this.C(uri.toString());
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public void i(boolean z, MraidOrientation mraidOrientation) {
            a.this.H(z, mraidOrientation);
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public void j(int i, int i2, int i3, int i4, CloseableLayout.ClosePosition closePosition, boolean z) {
            a.this.G(i, i2, i3, i4, closePosition, z);
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public void k(URI uri) {
            a.this.I(uri.toString());
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public void l(boolean z) {
            a.this.z(z);
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public void m() {
            if (a.this.k != null) {
                a.this.k.g();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class d implements MraidBridge.e {
        public d() {
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public void a() {
            a.this.x();
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public void b(boolean z) {
            a.this.n.v(z);
            a.this.f347o.v(z);
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public void c(MoPubErrorCode moPubErrorCode) {
            a.this.F(moPubErrorCode);
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public boolean d(String str, JsResult jsResult) {
            return a.this.B(str, jsResult);
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public void e(URI uri, boolean z) {
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public boolean f(ConsoleMessage consoleMessage) {
            return a.this.y(consoleMessage);
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public void g() {
            a.this.J();
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public void h(URI uri) {
            a.this.C(uri.toString());
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public void i(boolean z, MraidOrientation mraidOrientation) {
            a.this.H(z, mraidOrientation);
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public void j(int i, int i2, int i3, int i4, CloseableLayout.ClosePosition closePosition, boolean z) {
            throw new MraidCommandException("Not allowed to resize from an expanded state");
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public void k(URI uri) {
            a.this.I(uri.toString());
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public void l(boolean z) {
            a.this.z(z);
        }

        @Override // com.mopub.mraid.MraidBridge.e
        public void m() {
        }
    }

    /* loaded from: classes3.dex */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MraidBridge mraidBridge = a.this.f347o;
            boolean b = a.this.t.b(a.this.c);
            boolean d = a.this.t.d(a.this.c);
            fw4 unused = a.this.t;
            boolean a = fw4.a(a.this.c);
            fw4 unused2 = a.this.t;
            mraidBridge.t(b, d, a, fw4.c(a.this.c), a.this.K());
            a.this.f347o.u(a.this.j);
            a.this.f347o.q(a.this.d);
            a.this.f347o.v(a.this.f347o.p());
            a.this.f347o.r();
        }
    }

    /* loaded from: classes3.dex */
    public class f implements Runnable {
        public final /* synthetic */ View a;
        public final /* synthetic */ Runnable b;

        public f(View view, Runnable runnable) {
            this.a = view;
            this.b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            DisplayMetrics displayMetrics = a.this.c.getResources().getDisplayMetrics();
            a.this.i.k(displayMetrics.widthPixels, displayMetrics.heightPixels);
            int[] iArr = new int[2];
            ViewGroup w = a.this.w();
            w.getLocationOnScreen(iArr);
            a.this.i.j(iArr[0], iArr[1], w.getWidth(), w.getHeight());
            a.this.e.getLocationOnScreen(iArr);
            a.this.i.i(iArr[0], iArr[1], a.this.e.getWidth(), a.this.e.getHeight());
            this.a.getLocationOnScreen(iArr);
            a.this.i.h(iArr[0], iArr[1], this.a.getWidth(), this.a.getHeight());
            a.this.n.s(a.this.i);
            if (a.this.f347o.m()) {
                a.this.f347o.s(a.this.i);
            }
            Runnable runnable = this.b;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface g {
        void a();

        void b(boolean z);

        void c(MoPubErrorCode moPubErrorCode);

        void d(String str);

        void e(View view);

        void f();

        void g();
    }

    /* loaded from: classes3.dex */
    public interface h {
        void a(MraidBridge.MraidWebView mraidWebView, z92 z92Var);
    }

    /* loaded from: classes3.dex */
    public class i extends BroadcastReceiver {
        public Context a;
        public int b = -1;

        public i() {
        }

        public void a(Context context) {
            c26.a(context);
            Context applicationContext = context.getApplicationContext();
            this.a = applicationContext;
            if (applicationContext != null) {
                if (Build.VERSION.SDK_INT >= 34) {
                    applicationContext.registerReceiver(this, new IntentFilter("android.intent.action.CONFIGURATION_CHANGED"), 2);
                } else {
                    applicationContext.registerReceiver(this, new IntentFilter("android.intent.action.CONFIGURATION_CHANGED"));
                }
            }
        }

        public void b() {
            Context context = this.a;
            if (context != null) {
                context.unregisterReceiver(this);
                this.a = null;
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int v;
            if (this.a != null && "android.intent.action.CONFIGURATION_CHANGED".equals(intent.getAction()) && (v = a.this.v()) != this.b) {
                this.b = v;
                a.this.D(v);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class j {
        public final Handler a = new Handler();
        public C0340a b;

        /* renamed from: com.mopub.mraid.a$j$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static class C0340a {
            public final View[] a;
            public final Handler b;
            public Runnable c;
            public int d;
            public final Runnable e;

            /* renamed from: com.mopub.mraid.a$j$a$a  reason: collision with other inner class name */
            /* loaded from: classes3.dex */
            public class RunnableC0341a implements Runnable {

                /* renamed from: com.mopub.mraid.a$j$a$a$a  reason: collision with other inner class name */
                /* loaded from: classes3.dex */
                public class ViewTreeObserver$OnPreDrawListenerC0342a implements ViewTreeObserver.OnPreDrawListener {
                    public final /* synthetic */ View a;

                    public ViewTreeObserver$OnPreDrawListenerC0342a(View view) {
                        this.a = view;
                    }

                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public boolean onPreDraw() {
                        this.a.getViewTreeObserver().removeOnPreDrawListener(this);
                        C0340a.this.d();
                        return true;
                    }
                }

                public RunnableC0341a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    View[] viewArr;
                    for (View view : C0340a.this.a) {
                        if (view.getHeight() > 0 || view.getWidth() > 0) {
                            C0340a.this.d();
                        } else {
                            view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver$OnPreDrawListenerC0342a(view));
                        }
                    }
                }
            }

            public /* synthetic */ C0340a(Handler handler, View[] viewArr, C0339a c0339a) {
                this(handler, viewArr);
            }

            public void c() {
                this.b.removeCallbacks(this.e);
                this.c = null;
            }

            public final void d() {
                Runnable runnable;
                int i = this.d - 1;
                this.d = i;
                if (i == 0 && (runnable = this.c) != null) {
                    runnable.run();
                    this.c = null;
                }
            }

            public void e(Runnable runnable) {
                this.c = runnable;
                this.d = this.a.length;
                this.b.post(this.e);
            }

            public C0340a(Handler handler, View[] viewArr) {
                this.e = new RunnableC0341a();
                this.b = handler;
                this.a = viewArr;
            }
        }

        public void a() {
            C0340a c0340a = this.b;
            if (c0340a != null) {
                c0340a.c();
                this.b = null;
            }
        }

        public C0340a b(View... viewArr) {
            C0340a c0340a = new C0340a(this.a, viewArr, null);
            this.b = c0340a;
            return c0340a;
        }
    }

    public a(Context context, AdReport adReport, PlacementType placementType) {
        this(context, adReport, placementType, new MraidBridge(adReport, placementType), new MraidBridge(adReport, PlacementType.INTERSTITIAL), new j());
    }

    public static void m(g gVar, ViewState viewState, ViewState viewState2) {
        c26.a(gVar);
        c26.a(viewState);
        c26.a(viewState2);
        ViewState viewState3 = ViewState.EXPANDED;
        if (viewState2 == viewState3) {
            gVar.f();
        } else if (viewState == viewState3 && viewState2 == ViewState.DEFAULT) {
            gVar.a();
        } else if (viewState2 == ViewState.HIDDEN) {
            gVar.a();
        } else {
            ViewState viewState4 = ViewState.RESIZED;
            if (viewState == viewState4 && viewState2 == ViewState.DEFAULT) {
                gVar.b(true);
            } else if (viewState2 == viewState4) {
                gVar.b(false);
            }
        }
    }

    public void A(URI uri, boolean z) {
        boolean z2;
        if (this.l != null) {
            if (this.d == PlacementType.INTERSTITIAL) {
                return;
            }
            ViewState viewState = this.j;
            ViewState viewState2 = ViewState.DEFAULT;
            if (viewState != viewState2 && viewState != ViewState.RESIZED) {
                return;
            }
            l();
            if (uri != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                MraidBridge.MraidWebView mraidWebView = new MraidBridge.MraidWebView(this.c);
                this.m = mraidWebView;
                this.f347o.d(mraidWebView);
                this.f347o.F(uri.toString());
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            ViewState viewState3 = this.j;
            if (viewState3 == viewState2) {
                if (z2) {
                    this.f.addView(this.m, layoutParams);
                } else {
                    this.e.removeView(this.l);
                    this.e.setVisibility(4);
                    this.f.addView(this.l, layoutParams);
                }
                t().addView(this.f, new FrameLayout.LayoutParams(-1, -1));
            } else if (viewState3 == ViewState.RESIZED && z2) {
                this.f.removeView(this.l);
                this.e.addView(this.l, layoutParams);
                this.e.setVisibility(4);
                this.f.addView(this.m, layoutParams);
            }
            this.f.setLayoutParams(layoutParams);
            z(z);
            P(ViewState.EXPANDED);
            return;
        }
        throw new MraidCommandException("Unable to expand after the WebView is destroyed");
    }

    public boolean B(String str, JsResult jsResult) {
        jsResult.confirm();
        return true;
    }

    public void C(String str) {
        g gVar = this.k;
        if (gVar != null) {
            gVar.d(str);
        }
    }

    public void D(int i2) {
        S(null);
    }

    public void E() {
        this.n.t(this.t.b(this.c), this.t.d(this.c), fw4.a(this.c), fw4.c(this.c), K());
        this.n.q(this.d);
        MraidBridge mraidBridge = this.n;
        mraidBridge.v(mraidBridge.p());
        this.n.s(this.i);
        P(ViewState.DEFAULT);
        this.n.r();
    }

    public void F(MoPubErrorCode moPubErrorCode) {
        g gVar = this.k;
        if (gVar != null) {
            gVar.c(moPubErrorCode);
        }
    }

    public void G(int i2, int i3, int i4, int i5, CloseableLayout.ClosePosition closePosition, boolean z) {
        if (this.l != null) {
            ViewState viewState = this.j;
            if (viewState != ViewState.LOADING && viewState != ViewState.HIDDEN) {
                if (viewState != ViewState.EXPANDED) {
                    if (this.d != PlacementType.INTERSTITIAL) {
                        int d2 = nm1.d(i2, this.c);
                        int d3 = nm1.d(i3, this.c);
                        int d4 = nm1.d(i4, this.c);
                        int d5 = nm1.d(i5, this.c);
                        int i6 = this.i.c().left + d4;
                        int i7 = this.i.c().top + d5;
                        Rect rect = new Rect(i6, i7, d2 + i6, i7 + d3);
                        if (!z) {
                            Rect e2 = this.i.e();
                            if (rect.width() <= e2.width() && rect.height() <= e2.height()) {
                                rect.offsetTo(n(e2.left, rect.left, e2.right - rect.width()), n(e2.top, rect.top, e2.bottom - rect.height()));
                            } else {
                                throw new MraidCommandException("resizeProperties specified a size (" + i2 + ", " + i3 + ") and offset (" + i4 + ", " + i5 + ") that doesn't allow the ad to appear within the max allowed size (" + this.i.f().width() + ", " + this.i.f().height() + ")");
                            }
                        }
                        Rect rect2 = new Rect();
                        this.f.d(closePosition, rect, rect2);
                        if (this.i.e().contains(rect2)) {
                            if (rect.contains(rect2)) {
                                this.f.setCloseVisible(false);
                                this.f.setClosePosition(closePosition);
                                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(rect.width(), rect.height());
                                layoutParams.leftMargin = rect.left - this.i.e().left;
                                layoutParams.topMargin = rect.top - this.i.e().top;
                                ViewState viewState2 = this.j;
                                if (viewState2 == ViewState.DEFAULT) {
                                    this.e.removeView(this.l);
                                    this.e.setVisibility(4);
                                    this.f.addView(this.l, new FrameLayout.LayoutParams(-1, -1));
                                    t().addView(this.f, layoutParams);
                                } else if (viewState2 == ViewState.RESIZED) {
                                    this.f.setLayoutParams(layoutParams);
                                }
                                this.f.setClosePosition(closePosition);
                                P(ViewState.RESIZED);
                                return;
                            }
                            throw new MraidCommandException("resizeProperties specified a size (" + i2 + ", " + d3 + ") and offset (" + i4 + ", " + i5 + ") that don't allow the close region to appear within the resized ad.");
                        }
                        throw new MraidCommandException("resizeProperties specified a size (" + i2 + ", " + i3 + ") and offset (" + i4 + ", " + i5 + ") that doesn't allow the close region to appear within the max allowed size (" + this.i.f().width() + ", " + this.i.f().height() + ")");
                    }
                    throw new MraidCommandException("Not allowed to resize from an interstitial ad");
                }
                throw new MraidCommandException("Not allowed to resize from an already expanded ad");
            }
            return;
        }
        throw new MraidCommandException("Unable to resize after the WebView is destroyed");
    }

    public void H(boolean z, MraidOrientation mraidOrientation) {
        if (Q(mraidOrientation)) {
            this.r = z;
            this.s = mraidOrientation;
            if (this.j == ViewState.EXPANDED || (this.d == PlacementType.INTERSTITIAL && !this.u)) {
                l();
                return;
            }
            return;
        }
        throw new MraidCommandException("Unable to force orientation to " + mraidOrientation);
    }

    public void I(String str) {
    }

    public void J() {
        S(new e());
    }

    public boolean K() {
        return false;
    }

    public final boolean L() {
        return !this.f.f();
    }

    public void M(int i2) {
        Activity activity = (Activity) this.b.get();
        if (activity != null && Q(this.s)) {
            if (this.q == null) {
                this.q = Integer.valueOf(activity.getRequestedOrientation());
            }
            activity.setRequestedOrientation(i2);
            return;
        }
        throw new MraidCommandException("Attempted to lock orientation to unsupported value: " + this.s.name());
    }

    public void N(boolean z) {
        this.u = true;
        MraidBridge.MraidWebView mraidWebView = this.l;
        if (mraidWebView != null) {
            WebViews.b(mraidWebView, z);
        }
        MraidBridge.MraidWebView mraidWebView2 = this.m;
        if (mraidWebView2 != null) {
            WebViews.b(mraidWebView2, z);
        }
    }

    public void O(g gVar) {
        this.k = gVar;
    }

    public final void P(ViewState viewState) {
        ViewState viewState2 = this.j;
        this.j = viewState;
        this.n.u(viewState);
        if (this.f347o.o()) {
            this.f347o.u(viewState);
        }
        g gVar = this.k;
        if (gVar != null) {
            m(gVar, viewState2, viewState);
        }
        S(null);
    }

    public boolean Q(MraidOrientation mraidOrientation) {
        return false;
    }

    public void R() {
        Integer num;
        Activity activity = (Activity) this.b.get();
        if (activity != null && (num = this.q) != null) {
            activity.setRequestedOrientation(num.intValue());
        }
        this.q = null;
    }

    public final void S(Runnable runnable) {
        this.h.a();
        MraidBridge.MraidWebView u = u();
        if (u == null) {
            return;
        }
        this.h.b(this.e, u).e(new f(u, runnable));
    }

    public void l() {
        MraidOrientation mraidOrientation = this.s;
        if (mraidOrientation == MraidOrientation.NONE) {
            if (this.r) {
                R();
                return;
            }
            Activity activity = (Activity) this.b.get();
            if (activity != null) {
                M(sl1.a(activity));
                return;
            }
            throw new MraidCommandException("Unable to set MRAID expand orientation to 'none'; expected passed in Activity Context.");
        }
        M(mraidOrientation.getActivityInfoOrientation());
    }

    public int n(int i2, int i3, int i4) {
        return Math.max(i2, Math.min(i3, i4));
    }

    public void o() {
        this.h.a();
        try {
            this.p.b();
        } catch (IllegalArgumentException e2) {
            if (!e2.getMessage().contains("Receiver not registered")) {
                throw e2;
            }
        }
        if (!this.u) {
            N(true);
        }
        vv8.d(this.f);
        p();
        q();
        R();
    }

    public final void p() {
        this.n.f();
        this.l = null;
    }

    public final void q() {
        this.f347o.f();
        this.m = null;
    }

    public void r(String str, h hVar) {
        c26.b(str, "htmlData cannot be null");
        MraidBridge.MraidWebView mraidWebView = new MraidBridge.MraidWebView(this.c);
        this.l = mraidWebView;
        if (hVar != null) {
            hVar.a(mraidWebView, null);
        }
        this.n.d(this.l);
        this.e.addView(this.l, new FrameLayout.LayoutParams(-1, -1));
        this.n.E(str);
    }

    public FrameLayout s() {
        return this.e;
    }

    public final ViewGroup t() {
        if (this.g == null) {
            this.g = w();
        }
        return this.g;
    }

    public MraidBridge.MraidWebView u() {
        if (this.f347o.m()) {
            return this.m;
        }
        return this.l;
    }

    public final int v() {
        return ((WindowManager) this.c.getSystemService("window")).getDefaultDisplay().getRotation();
    }

    public final ViewGroup w() {
        ViewGroup viewGroup = this.g;
        if (viewGroup != null) {
            return viewGroup;
        }
        View c2 = vv8.c((Context) this.b.get(), this.e);
        if (c2 instanceof ViewGroup) {
            return (ViewGroup) c2;
        }
        return this.e;
    }

    public void x() {
        ViewState viewState;
        ViewState viewState2;
        MraidBridge.MraidWebView mraidWebView;
        if (this.l != null && (viewState = this.j) != ViewState.LOADING && viewState != (viewState2 = ViewState.HIDDEN)) {
            ViewState viewState3 = ViewState.EXPANDED;
            if (viewState == viewState3 || this.d == PlacementType.INTERSTITIAL) {
                R();
            }
            ViewState viewState4 = this.j;
            if (viewState4 != ViewState.RESIZED && viewState4 != viewState3) {
                if (viewState4 == ViewState.DEFAULT) {
                    this.e.setVisibility(4);
                    P(viewState2);
                    return;
                }
                return;
            }
            if (this.f347o.m() && (mraidWebView = this.m) != null) {
                q();
                this.f.removeView(mraidWebView);
            } else {
                this.f.removeView(this.l);
                this.e.addView(this.l, new FrameLayout.LayoutParams(-1, -1));
                this.e.setVisibility(0);
            }
            vv8.d(this.f);
            P(ViewState.DEFAULT);
        }
    }

    public boolean y(ConsoleMessage consoleMessage) {
        return true;
    }

    public void z(boolean z) {
        if (z == L()) {
            return;
        }
        this.f.setCloseVisible(!z);
    }

    public a(Context context, AdReport adReport, PlacementType placementType, MraidBridge mraidBridge, MraidBridge mraidBridge2, j jVar) {
        ViewState viewState = ViewState.LOADING;
        this.j = viewState;
        this.p = new i();
        this.r = true;
        this.s = MraidOrientation.NONE;
        this.u = true;
        c cVar = new c();
        this.v = cVar;
        d dVar = new d();
        this.w = dVar;
        Context applicationContext = context.getApplicationContext();
        this.c = applicationContext;
        c26.a(applicationContext);
        this.a = adReport;
        if (context instanceof Activity) {
            this.b = new WeakReference((Activity) context);
        } else {
            this.b = new WeakReference(null);
        }
        this.d = placementType;
        this.n = mraidBridge;
        this.f347o = mraidBridge2;
        this.h = jVar;
        this.j = viewState;
        this.i = new jw4(applicationContext, applicationContext.getResources().getDisplayMetrics().density);
        this.e = new FrameLayout(applicationContext);
        CloseableLayout closeableLayout = new CloseableLayout(applicationContext);
        this.f = closeableLayout;
        closeableLayout.setOnCloseListener(new C0339a());
        View view = new View(applicationContext);
        view.setOnTouchListener(new b());
        closeableLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
        this.p.a(applicationContext);
        mraidBridge.G(cVar);
        mraidBridge2.G(dVar);
        this.t = new fw4();
    }
}
