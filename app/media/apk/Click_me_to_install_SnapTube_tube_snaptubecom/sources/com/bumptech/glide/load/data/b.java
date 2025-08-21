package com.bumptech.glide.load.data;

import com.bumptech.glide.load.data.a;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import o.w16;
/* loaded from: classes.dex */
public class b {
    public static final a.InterfaceC0063a b = new a();
    public final Map a = new HashMap();

    /* loaded from: classes.dex */
    public class a implements a.InterfaceC0063a {
        @Override // com.bumptech.glide.load.data.a.InterfaceC0063a
        public Class a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.bumptech.glide.load.data.a.InterfaceC0063a
        public com.bumptech.glide.load.data.a build(Object obj) {
            return new C0064b(obj);
        }
    }

    /* renamed from: com.bumptech.glide.load.data.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0064b implements com.bumptech.glide.load.data.a {
        public final Object a;

        public C0064b(Object obj) {
            this.a = obj;
        }

        @Override // com.bumptech.glide.load.data.a
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.a
        public Object c() {
            return this.a;
        }
    }

    public synchronized com.bumptech.glide.load.data.a a(Object obj) {
        a.InterfaceC0063a interfaceC0063a;
        try {
            w16.d(obj);
            interfaceC0063a = (a.InterfaceC0063a) this.a.get(obj.getClass());
            if (interfaceC0063a == null) {
                Iterator it2 = this.a.values().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    a.InterfaceC0063a interfaceC0063a2 = (a.InterfaceC0063a) it2.next();
                    if (interfaceC0063a2.a().isAssignableFrom(obj.getClass())) {
                        interfaceC0063a = interfaceC0063a2;
                        break;
                    }
                }
            }
            if (interfaceC0063a == null) {
                interfaceC0063a = b;
            }
        } catch (Throwable th) {
            throw th;
        }
        return interfaceC0063a.build(obj);
    }

    public synchronized void b(a.InterfaceC0063a interfaceC0063a) {
        this.a.put(interfaceC0063a.a(), interfaceC0063a);
    }
}
