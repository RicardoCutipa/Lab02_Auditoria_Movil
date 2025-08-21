package com.snaptube.premium.ads;

import android.text.TextUtils;
import o.n83;
import o.tb;
import o.vb;
import o.zc3;
/* loaded from: classes3.dex */
public class a {
    public final zc3 a;
    public final n83 b;
    public final tb c;

    public a(n83 n83Var, zc3 zc3Var, tb tbVar) {
        this.c = tbVar;
        this.a = zc3Var;
        this.b = n83Var;
    }

    public final void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.c.c(vb.e(str));
        } else {
            this.a.c(str);
        }
    }

    public void b(String... strArr) {
        if (strArr != null) {
            for (String str : strArr) {
                a(str);
            }
        }
    }
}
