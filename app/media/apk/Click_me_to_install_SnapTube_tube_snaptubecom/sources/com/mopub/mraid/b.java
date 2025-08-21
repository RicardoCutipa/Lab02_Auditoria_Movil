package com.mopub.mraid;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import o.vv8;
/* loaded from: classes3.dex */
public class b {
    public final ArrayList a;
    public long b;
    public final ViewTreeObserver.OnPreDrawListener c;
    public WeakReference d;
    public final Map e;
    public final c f;
    public e g;
    public final d h;
    public final Handler i;
    public boolean j;

    /* loaded from: classes3.dex */
    public class a implements ViewTreeObserver.OnPreDrawListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            b.this.h();
            return true;
        }
    }

    /* renamed from: com.mopub.mraid.b$b  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0343b {
        public int a;
        public int b;
        public long c;
        public View d;
        public Integer e;
    }

    /* loaded from: classes3.dex */
    public static class c {
        public final Rect a = new Rect();

        public boolean a(View view, View view2, int i, Integer num) {
            if (view2 == null || view2.getVisibility() != 0 || view.getParent() == null || !view2.getGlobalVisibleRect(this.a)) {
                return false;
            }
            long height = this.a.height() * this.a.width();
            long height2 = view2.getHeight() * view2.getWidth();
            if (height2 <= 0) {
                return false;
            }
            if (num != null && num.intValue() > 0) {
                if (height < num.intValue()) {
                    return false;
                }
                return true;
            } else if (height * 100 < i * height2) {
                return false;
            } else {
                return true;
            }
        }
    }

    /* loaded from: classes3.dex */
    public class d implements Runnable {
        public final ArrayList b = new ArrayList();
        public final ArrayList a = new ArrayList();

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.j = false;
            for (Map.Entry entry : b.this.e.entrySet()) {
                View view = (View) entry.getKey();
                int i = ((C0343b) entry.getValue()).a;
                int i2 = ((C0343b) entry.getValue()).b;
                Integer num = ((C0343b) entry.getValue()).e;
                View view2 = ((C0343b) entry.getValue()).d;
                if (b.this.f.a(view2, view, i, num)) {
                    this.a.add(view);
                } else if (!b.this.f.a(view2, view, i2, null)) {
                    this.b.add(view);
                }
            }
            if (b.this.g != null) {
                b.this.g.a(this.a, this.b);
            }
            this.a.clear();
            this.b.clear();
        }
    }

    /* loaded from: classes3.dex */
    public interface e {
        void a(List list, List list2);
    }

    public b(Context context) {
        this(context, new WeakHashMap(10), new c(), new Handler());
    }

    public void e(View view, View view2, int i, int i2, Integer num) {
        i(view2.getContext(), view2);
        C0343b c0343b = (C0343b) this.e.get(view2);
        if (c0343b == null) {
            c0343b = new C0343b();
            this.e.put(view2, c0343b);
            h();
        }
        int min = Math.min(i2, i);
        c0343b.d = view;
        c0343b.a = i;
        c0343b.b = min;
        long j = this.b;
        c0343b.c = j;
        c0343b.e = num;
        long j2 = 1 + j;
        this.b = j2;
        if (j2 % 50 == 0) {
            k(j - 49);
        }
    }

    public void f() {
        this.e.clear();
        this.i.removeMessages(0);
        this.j = false;
    }

    public void g(View view) {
        this.e.remove(view);
    }

    public void h() {
        if (this.j) {
            return;
        }
        this.j = true;
        this.i.postDelayed(this.h, 100L);
    }

    public final void i(Context context, View view) {
        View c2;
        ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.d.get();
        if ((viewTreeObserver != null && viewTreeObserver.isAlive()) || (c2 = vv8.c(context, view)) == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver2 = c2.getViewTreeObserver();
        if (!viewTreeObserver2.isAlive()) {
            return;
        }
        this.d = new WeakReference(viewTreeObserver2);
        viewTreeObserver2.addOnPreDrawListener(this.c);
    }

    public void j(e eVar) {
        this.g = eVar;
    }

    public final void k(long j) {
        for (Map.Entry entry : this.e.entrySet()) {
            if (((C0343b) entry.getValue()).c < j) {
                this.a.add((View) entry.getKey());
            }
        }
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            g((View) it2.next());
        }
        this.a.clear();
    }

    public b(Context context, Map map, c cVar, Handler handler) {
        this.b = 0L;
        this.e = map;
        this.f = cVar;
        this.i = handler;
        this.h = new d();
        this.a = new ArrayList(50);
        this.c = new a();
        this.d = new WeakReference(null);
        i(context, null);
    }
}
