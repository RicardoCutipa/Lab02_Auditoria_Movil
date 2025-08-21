package com.snaptube.premium.playback.detail;

import android.view.View;
import android.view.ViewStub;
import com.snaptube.premium.log.video.VideoTracker;
import o.cr3;
/* loaded from: classes4.dex */
public final class a {
    public final ViewStub a;
    public final InterfaceC0423a b;
    public View c;
    public boolean d;

    /* renamed from: com.snaptube.premium.playback.detail.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0423a {
        void w();
    }

    public a(ViewStub viewStub, InterfaceC0423a interfaceC0423a) {
        cr3.f(viewStub, "stub");
        cr3.f(interfaceC0423a, "callback");
        this.a = viewStub;
        this.b = interfaceC0423a;
    }

    public static final void e(a aVar, View view) {
        cr3.f(aVar, "this$0");
        aVar.b.w();
    }

    public final boolean b() {
        return this.d;
    }

    public final void c() {
        View view = this.c;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void d() {
        if (this.c == null) {
            this.c = this.a.inflate();
        }
        View view = this.c;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.c;
        if (view2 != null) {
            view2.setOnClickListener(new View.OnClickListener() { // from class: o.l06
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    com.snaptube.premium.playback.detail.a.e(com.snaptube.premium.playback.detail.a.this, view3);
                }
            });
        }
        this.d = true;
        VideoTracker.p();
    }
}
