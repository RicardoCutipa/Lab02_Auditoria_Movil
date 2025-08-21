package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.resource.bitmap.a;
import java.io.IOException;
import java.io.InputStream;
import o.ji4;
import o.jj6;
import o.la0;
import o.nt;
import o.oj6;
import o.pj5;
import o.y52;
/* loaded from: classes.dex */
public class d implements oj6 {
    public final com.bumptech.glide.load.resource.bitmap.a a;
    public final nt b;

    /* loaded from: classes.dex */
    public static class a implements a.b {
        public final RecyclableBufferedInputStream a;
        public final y52 b;

        public a(RecyclableBufferedInputStream recyclableBufferedInputStream, y52 y52Var) {
            this.a = recyclableBufferedInputStream;
            this.b = y52Var;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.a.b
        public void a() {
            this.a.b();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.a.b
        public void b(la0 la0Var, Bitmap bitmap) {
            IOException a = this.b.a();
            if (a != null) {
                if (bitmap != null) {
                    la0Var.b(bitmap);
                }
                throw a;
            }
        }
    }

    public d(com.bumptech.glide.load.resource.bitmap.a aVar, nt ntVar) {
        this.a = aVar;
        this.b = ntVar;
    }

    @Override // o.oj6
    /* renamed from: c */
    public jj6 a(InputStream inputStream, int i, int i2, pj5 pj5Var) {
        RecyclableBufferedInputStream recyclableBufferedInputStream;
        boolean z;
        if (inputStream instanceof RecyclableBufferedInputStream) {
            recyclableBufferedInputStream = (RecyclableBufferedInputStream) inputStream;
            z = false;
        } else {
            recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream, this.b);
            z = true;
        }
        y52 b = y52.b(recyclableBufferedInputStream);
        try {
            return this.a.f(new ji4(b), i, i2, pj5Var, new a(recyclableBufferedInputStream, b));
        } finally {
            b.release();
            if (z) {
                recyclableBufferedInputStream.release();
            }
        }
    }

    @Override // o.oj6
    /* renamed from: d */
    public boolean b(InputStream inputStream, pj5 pj5Var) {
        return this.a.p(inputStream);
    }
}
