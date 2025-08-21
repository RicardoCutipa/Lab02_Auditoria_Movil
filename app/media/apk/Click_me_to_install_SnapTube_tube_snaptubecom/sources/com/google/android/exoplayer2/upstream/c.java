package com.google.android.exoplayer2.upstream;

import android.content.Context;
import com.google.android.exoplayer2.upstream.a;
import o.r78;
/* loaded from: classes2.dex */
public final class c implements a.InterfaceC0227a {
    public final Context a;
    public final r78 b;
    public final a.InterfaceC0227a c;

    public c(Context context, String str) {
        this(context, str, (r78) null);
    }

    @Override // com.google.android.exoplayer2.upstream.a.InterfaceC0227a
    /* renamed from: a */
    public b createDataSource() {
        b bVar = new b(this.a, this.c.createDataSource());
        r78 r78Var = this.b;
        if (r78Var != null) {
            bVar.b(r78Var);
        }
        return bVar;
    }

    public c(Context context, String str, r78 r78Var) {
        this(context, r78Var, new e(str, r78Var));
    }

    public c(Context context, a.InterfaceC0227a interfaceC0227a) {
        this(context, (r78) null, interfaceC0227a);
    }

    public c(Context context, r78 r78Var, a.InterfaceC0227a interfaceC0227a) {
        this.a = context.getApplicationContext();
        this.b = r78Var;
        this.c = interfaceC0227a;
    }
}
