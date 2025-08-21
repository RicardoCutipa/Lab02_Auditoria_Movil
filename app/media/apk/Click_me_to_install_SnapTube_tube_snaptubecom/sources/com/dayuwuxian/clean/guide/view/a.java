package com.dayuwuxian.clean.guide.view;

import android.content.Context;
import android.os.Bundle;
import android.view.WindowManager;
import com.dayuwuxian.clean.guide.view.c;
import com.dayuwuxian.clean.ui.SettingsGuideActivity;
import o.cr3;
/* loaded from: classes2.dex */
public final class a implements c {
    public final Context a;
    public final String b;
    public final int c;
    public final WindowManager.LayoutParams d;
    public final Bundle e;

    public a(Context context, String str, int i, WindowManager.LayoutParams layoutParams, Bundle bundle) {
        cr3.f(context, "context");
        cr3.f(str, "title");
        cr3.f(layoutParams, "param");
        this.a = context;
        this.b = str;
        this.c = i;
        this.d = layoutParams;
        this.e = bundle;
    }

    @Override // com.dayuwuxian.clean.guide.view.c
    public boolean a() {
        SettingsGuideActivity.c.b(this.a, this.b, this.c, this.d, this.e);
        return true;
    }

    @Override // com.dayuwuxian.clean.guide.view.c
    public boolean b() {
        return c.a.a(this);
    }

    @Override // com.dayuwuxian.clean.guide.view.c
    public void dismiss() {
        SettingsGuideActivity.c.a(this.a);
    }
}
