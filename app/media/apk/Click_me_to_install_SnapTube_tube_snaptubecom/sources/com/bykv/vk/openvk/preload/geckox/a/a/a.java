package com.bykv.vk.openvk.preload.geckox.a.a;
/* loaded from: classes.dex */
public final class a {
    final int a;
    private final b b;
    private c c;

    /* renamed from: com.bykv.vk.openvk.preload.geckox.a.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0079a {
        private int a;
        private b b = b.a;

        public final C0079a a() {
            this.a = 20;
            return this;
        }

        public final a b() {
            return new a(this, (byte) 0);
        }

        public final C0079a a(b bVar) {
            if (bVar == null) {
                bVar = b.a;
            }
            this.b = bVar;
            return this;
        }
    }

    public /* synthetic */ a(C0079a c0079a, byte b) {
        this(c0079a);
    }

    public final b a() {
        return this.b;
    }

    private a(C0079a c0079a) {
        this.a = c0079a.a;
        this.b = c0079a.b;
        this.c = null;
    }
}
