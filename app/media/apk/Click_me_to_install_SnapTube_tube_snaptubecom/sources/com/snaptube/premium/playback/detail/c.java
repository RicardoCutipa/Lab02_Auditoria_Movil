package com.snaptube.premium.playback.detail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.snaptube.premium.R;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.Iterator;
import o.o18;
/* loaded from: classes4.dex */
public class c {
    public static String c = "VideoPlaybackAsyncInflator";
    public boolean b = false;
    public ArrayList a = new ArrayList();

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ ViewGroup b;
        public final /* synthetic */ InterfaceC0425c c;

        /* renamed from: com.snaptube.premium.playback.detail.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class RunnableC0424a implements Runnable {
            public final /* synthetic */ View a;

            public RunnableC0424a(View view) {
                this.a = view;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.this.b != null) {
                    a.this.b.addView(this.a, new ViewGroup.LayoutParams(-1, -1));
                }
                a.this.c.a(this.a);
                String str = c.c;
                ProductionEnv.debugLog(str, "on inflate finished. " + this.a);
                c.this.f();
            }
        }

        public a(Context context, ViewGroup viewGroup, InterfaceC0425c interfaceC0425c) {
            this.a = context;
            this.b = viewGroup;
            this.c = interfaceC0425c;
        }

        @Override // java.lang.Runnable
        public void run() {
            o18.k(new RunnableC0424a(LayoutInflater.from(this.a).inflate(R.layout.media_controller_ytb, (ViewGroup) null, false)));
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.b = true;
            Iterator it2 = c.this.a.iterator();
            while (it2.hasNext()) {
                d dVar = (d) it2.next();
                dVar.onInit();
                String str = c.c;
                ProductionEnv.debugLog(str, "notify listener do init: " + dVar);
            }
        }
    }

    /* renamed from: com.snaptube.premium.playback.detail.c$c  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0425c {
        void a(View view);
    }

    /* loaded from: classes4.dex */
    public interface d {
        void onInit();
    }

    public void d(d dVar) {
        if (this.b) {
            dVar.onInit();
            ProductionEnv.debugLog(c, "direct do listener.");
            return;
        }
        String str = c;
        ProductionEnv.debugLog(str, "addInitListener:" + dVar);
        this.a.add(dVar);
    }

    public void e(Context context, ViewGroup viewGroup, int i, InterfaceC0425c interfaceC0425c) {
        ProductionEnv.debugLog(c, "----------initViewAsync---------- ");
        o18.e(new a(context, viewGroup, interfaceC0425c));
    }

    public final void f() {
        o18.k(new b());
    }

    public void g() {
        this.b = false;
        ArrayList arrayList = this.a;
        if (arrayList != null) {
            arrayList.clear();
        }
        ProductionEnv.debugLog(c, "onDestroy");
    }
}
