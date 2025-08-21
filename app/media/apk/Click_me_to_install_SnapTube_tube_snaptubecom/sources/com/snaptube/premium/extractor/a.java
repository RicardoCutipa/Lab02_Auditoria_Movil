package com.snaptube.premium.extractor;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public final class a {
    public final String a;
    public String b;
    public String c;
    public boolean d;
    public Map e;

    /* renamed from: com.snaptube.premium.extractor.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C0405a {
        public String a;
        public String b;
        public String c;
        public boolean d;
        public final Map e;

        public a a() {
            a aVar = new a(this.a, this.b);
            aVar.c = this.c;
            aVar.d = this.d;
            aVar.e = this.e;
            return aVar;
        }

        public C0405a b(String str) {
            this.c = str;
            return this;
        }

        public C0405a c(boolean z) {
            this.d = z;
            return this;
        }

        public C0405a(String str, String str2) {
            this.c = "EXTRACT_FROM_QUERY";
            this.d = false;
            this.e = new HashMap();
            this.a = str;
            this.b = str2;
        }

        public C0405a(a aVar) {
            this.c = "EXTRACT_FROM_QUERY";
            this.d = false;
            HashMap hashMap = new HashMap();
            this.e = hashMap;
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
            hashMap.putAll(aVar.e);
        }
    }

    public Map i() {
        return this.e;
    }

    public String j() {
        return this.c;
    }

    public String k() {
        return this.b;
    }

    public String l() {
        return this.a;
    }

    public boolean m() {
        return this.d;
    }

    public C0405a n() {
        return new C0405a();
    }

    public a(String str, String str2) {
        this.d = false;
        this.a = str;
        this.b = str2;
    }
}
