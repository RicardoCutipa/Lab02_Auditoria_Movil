package com.bumptech.glide.load.data;

import com.bumptech.glide.load.data.a;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import java.io.InputStream;
import o.nt;
/* loaded from: classes.dex */
public final class c implements com.bumptech.glide.load.data.a {
    public final RecyclableBufferedInputStream a;

    /* loaded from: classes.dex */
    public static final class a implements a.InterfaceC0063a {
        public final nt a;

        public a(nt ntVar) {
            this.a = ntVar;
        }

        @Override // com.bumptech.glide.load.data.a.InterfaceC0063a
        public Class a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.a.InterfaceC0063a
        /* renamed from: b */
        public com.bumptech.glide.load.data.a build(InputStream inputStream) {
            return new c(inputStream, this.a);
        }
    }

    public c(InputStream inputStream, nt ntVar) {
        RecyclableBufferedInputStream recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream, ntVar);
        this.a = recyclableBufferedInputStream;
        recyclableBufferedInputStream.mark(5242880);
    }

    public void a() {
        this.a.b();
    }

    @Override // com.bumptech.glide.load.data.a
    public void b() {
        this.a.release();
    }

    @Override // com.bumptech.glide.load.data.a
    /* renamed from: d */
    public InputStream c() {
        this.a.reset();
        return this.a;
    }
}
