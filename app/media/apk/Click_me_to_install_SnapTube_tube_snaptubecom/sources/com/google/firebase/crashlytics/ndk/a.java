package com.google.firebase.crashlytics.ndk;

import android.content.Context;
import o.jb4;
import o.l15;
import o.q71;
import o.s47;
import o.t61;
import o.vn7;
import o.zh2;
/* loaded from: classes2.dex */
public class a implements t61 {
    public static a e;
    public final q71 a;
    public boolean b;
    public String c;
    public InterfaceC0264a d;

    /* renamed from: com.google.firebase.crashlytics.ndk.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0264a {
        void a();
    }

    public a(q71 q71Var, boolean z) {
        this.a = q71Var;
        this.b = z;
    }

    public static a f(Context context, boolean z) {
        a aVar = new a(new q71(context, new JniNativeApi(context), new zh2(context)), z);
        e = aVar;
        return aVar;
    }

    @Override // o.t61
    public l15 a(String str) {
        return new s47(this.a.a(str));
    }

    @Override // o.t61
    public boolean b() {
        String str = this.c;
        if (str != null && c(str)) {
            return true;
        }
        return false;
    }

    @Override // o.t61
    public boolean c(String str) {
        return this.a.c(str);
    }

    @Override // o.t61
    public synchronized void d(final String str, final String str2, final long j, final vn7 vn7Var) {
        this.c = str;
        InterfaceC0264a interfaceC0264a = new InterfaceC0264a() { // from class: o.wj2
            @Override // com.google.firebase.crashlytics.ndk.a.InterfaceC0264a
            public final void a() {
                com.google.firebase.crashlytics.ndk.a.this.g(str, str2, j, vn7Var);
            }
        };
        this.d = interfaceC0264a;
        if (this.b) {
            interfaceC0264a.a();
        }
    }

    public final /* synthetic */ void g(String str, String str2, long j, vn7 vn7Var) {
        jb4 f = jb4.f();
        f.b("Initializing native session: " + str);
        if (!this.a.d(str, str2, j, vn7Var)) {
            jb4 f2 = jb4.f();
            f2.k("Failed to initialize Crashlytics NDK for session " + str);
        }
    }
}
