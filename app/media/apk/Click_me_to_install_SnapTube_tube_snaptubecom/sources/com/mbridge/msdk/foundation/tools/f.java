package com.mbridge.msdk.foundation.tools;
/* loaded from: classes3.dex */
final class f {

    /* loaded from: classes3.dex */
    public static class a extends j {
        public a(int i, int i2, Object obj, int i3, boolean z) {
            super(i, i2, obj, i3, z);
        }

        @Override // com.mbridge.msdk.foundation.tools.f.b
        public final byte a() {
            return (byte) 7;
        }
    }

    /* loaded from: classes3.dex */
    public static abstract class b {
        int a;

        public abstract byte a();
    }

    /* loaded from: classes3.dex */
    public static class c extends b {
        boolean b;

        public c(int i, boolean z) {
            this.a = i;
            this.b = z;
        }

        @Override // com.mbridge.msdk.foundation.tools.f.b
        public final byte a() {
            return (byte) 1;
        }
    }

    /* loaded from: classes3.dex */
    public static class d extends b {
        double b;

        public d(int i, double d) {
            this.a = i;
            this.b = d;
        }

        @Override // com.mbridge.msdk.foundation.tools.f.b
        public final byte a() {
            return (byte) 5;
        }
    }

    /* loaded from: classes3.dex */
    public static class e extends b {
        float b;

        public e(int i, float f) {
            this.a = i;
            this.b = f;
        }

        @Override // com.mbridge.msdk.foundation.tools.f.b
        public final byte a() {
            return (byte) 3;
        }
    }

    /* renamed from: com.mbridge.msdk.foundation.tools.f$f  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0301f extends b {
        int b;

        public C0301f(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // com.mbridge.msdk.foundation.tools.f.b
        public final byte a() {
            return (byte) 2;
        }
    }

    /* loaded from: classes3.dex */
    public static class g extends b {
        long b;

        public g(int i, long j) {
            this.a = i;
            this.b = j;
        }

        @Override // com.mbridge.msdk.foundation.tools.f.b
        public final byte a() {
            return (byte) 4;
        }
    }

    /* loaded from: classes3.dex */
    public static class h extends j {
        public h(int i, int i2, Object obj, int i3, boolean z) {
            super(i, i2, obj, i3, z);
        }

        @Override // com.mbridge.msdk.foundation.tools.f.b
        public final byte a() {
            return (byte) 8;
        }
    }

    /* loaded from: classes3.dex */
    public static class i extends j {
        public i(int i, int i2, String str, int i3, boolean z) {
            super(i, i2, str, i3, z);
        }

        @Override // com.mbridge.msdk.foundation.tools.f.b
        public final byte a() {
            return (byte) 6;
        }
    }

    /* loaded from: classes3.dex */
    public static abstract class j extends b {
        boolean b;
        int c;
        Object d;
        int e;

        public j(int i, int i2, Object obj, int i3, boolean z) {
            this.c = i;
            this.a = i2;
            this.d = obj;
            this.e = i3;
            this.b = z;
        }
    }
}
