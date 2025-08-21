package com.phoenix.view.button;

import com.snaptube.premium.app.PhoenixApplication;
import o.u3;
/* loaded from: classes3.dex */
public class a {
    public int a;
    public CharSequence b;
    public u3 c;
    public boolean d;
    public int e;
    public int f;

    /* renamed from: com.phoenix.view.button.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public interface InterfaceC0349a {
        void a(u3 u3Var);
    }

    public a(int i, CharSequence charSequence, u3 u3Var, boolean z, int i2) {
        this.a = i;
        this.b = charSequence;
        this.c = u3Var;
        this.d = z;
        this.e = i2;
    }

    public u3 a() {
        return this.c;
    }

    public int b() {
        return this.f;
    }

    public int c() {
        return this.a;
    }

    public CharSequence d() {
        return this.b;
    }

    public int e() {
        return this.e;
    }

    public boolean f() {
        return this.d;
    }

    public a(int i, int i2, int i3, u3 u3Var) {
        this.a = i;
        this.b = PhoenixApplication.y().getString(i2);
        this.f = i3;
        this.c = u3Var;
        this.d = true;
        this.e = 0;
    }

    public a(int i, int i2, u3 u3Var, boolean z, int i3) {
        this(i, PhoenixApplication.y().getString(i2), u3Var, z, i3);
    }

    public a(int i, int i2, u3 u3Var) {
        this(i, (CharSequence) PhoenixApplication.y().getString(i2), u3Var, true, 0);
    }
}
