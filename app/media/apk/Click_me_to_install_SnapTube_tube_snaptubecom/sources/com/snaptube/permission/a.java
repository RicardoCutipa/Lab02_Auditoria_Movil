package com.snaptube.permission;

import android.text.TextUtils;
import o.mo5;
/* loaded from: classes3.dex */
public class a {
    public String a;
    public mo5 b;
    public String c;
    public int d;
    public String e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public boolean j = true;

    /* renamed from: com.snaptube.permission.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0382a {
        public String a;
        public mo5 b;
        public String c;
        public int d;
        public boolean e;
        public int f;
        public int g;
        public int h;
        public String i;
        public boolean j = true;

        public a a() {
            if (!TextUtils.isEmpty(this.a)) {
                a aVar = new a();
                aVar.f = this.e;
                aVar.a = this.a;
                aVar.h = this.g;
                aVar.g = this.f;
                aVar.b = this.b;
                aVar.c = this.c;
                aVar.d = this.d;
                aVar.i = this.h;
                aVar.j = this.j;
                aVar.e = this.i;
                return aVar;
            }
            throw new IllegalArgumentException("permission is null");
        }

        public C0382a b(boolean z) {
            this.e = z;
            return this;
        }

        public C0382a c(int i) {
            this.f = i;
            return this;
        }

        public C0382a d(int i) {
            this.g = i;
            return this;
        }

        public C0382a e(int i) {
            this.d = i;
            return this;
        }

        public C0382a f(boolean z) {
            this.j = z;
            return this;
        }

        public C0382a g(String str) {
            this.a = str;
            return this;
        }

        public C0382a h(mo5 mo5Var) {
            this.b = mo5Var;
            return this;
        }

        public C0382a i(String str) {
            this.c = str;
            return this;
        }
    }
}
