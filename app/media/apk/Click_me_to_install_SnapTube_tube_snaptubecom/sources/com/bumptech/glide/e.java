package com.bumptech.glide;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.b;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.data.c;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import o.aa0;
import o.b73;
import o.ba0;
import o.cd1;
import o.cy2;
import o.ed8;
import o.ej;
import o.eo;
import o.ey2;
import o.f68;
import o.fd8;
import o.fq7;
import o.gd8;
import o.gg8;
import o.gw1;
import o.ix2;
import o.j58;
import o.je0;
import o.jx2;
import o.kh2;
import o.kj6;
import o.kx2;
import o.la0;
import o.le0;
import o.mf8;
import o.mp7;
import o.ne0;
import o.ng8;
import o.np7;
import o.nt;
import o.oe0;
import o.oj6;
import o.ou;
import o.pe0;
import o.ph2;
import o.px2;
import o.qe0;
import o.qj6;
import o.re0;
import o.u62;
import o.ua6;
import o.uo4;
import o.vj6;
import o.vo4;
import o.w90;
import o.xo4;
import o.y90;
import o.ym3;
import o.z90;
import o.zl5;
/* loaded from: classes.dex */
public abstract class e {

    /* loaded from: classes.dex */
    public class a implements cy2.b {
        public boolean a;
        public final /* synthetic */ com.bumptech.glide.a b;
        public final /* synthetic */ List c;
        public final /* synthetic */ eo d;

        public a(com.bumptech.glide.a aVar, List list, eo eoVar) {
            this.b = aVar;
            this.c = list;
            this.d = eoVar;
        }

        @Override // o.cy2.b
        /* renamed from: a */
        public Registry get() {
            if (!this.a) {
                this.a = true;
                f68.a("Glide registry");
                try {
                    return e.a(this.b, this.c, this.d);
                } finally {
                    f68.b();
                }
            }
            throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
        }
    }

    public static Registry a(com.bumptech.glide.a aVar, List list, eo eoVar) {
        la0 f = aVar.f();
        nt e = aVar.e();
        Context applicationContext = aVar.i().getApplicationContext();
        d g = aVar.i().g();
        Registry registry = new Registry();
        b(applicationContext, registry, f, e, g);
        c(applicationContext, aVar, registry, list, eoVar);
        return registry;
    }

    public static void b(Context context, Registry registry, la0 la0Var, nt ntVar, d dVar) {
        oj6 le0Var;
        oj6 dVar2;
        Registry registry2;
        Class cls;
        registry.q(new DefaultImageHeaderParser());
        int i = Build.VERSION.SDK_INT;
        if (i >= 27) {
            registry.q(new u62());
        }
        Resources resources = context.getResources();
        List g = registry.g();
        qe0 qe0Var = new qe0(context, g, la0Var, ntVar);
        oj6 l = VideoDecoder.l(la0Var);
        com.bumptech.glide.load.resource.bitmap.a aVar = new com.bumptech.glide.load.resource.bitmap.a(registry.g(), resources.getDisplayMetrics(), la0Var, ntVar);
        if (i >= 28 && dVar.a(b.c.class)) {
            dVar2 = new ym3();
            le0Var = new ne0();
        } else {
            le0Var = new le0(aVar);
            dVar2 = new com.bumptech.glide.load.resource.bitmap.d(aVar, ntVar);
        }
        if (i >= 28) {
            registry.e("Animation", InputStream.class, Drawable.class, ej.f(g, ntVar));
            registry.e("Animation", ByteBuffer.class, Drawable.class, ej.a(g, ntVar));
        }
        qj6 qj6Var = new qj6(context);
        vj6.c cVar = new vj6.c(resources);
        vj6.d dVar3 = new vj6.d(resources);
        vj6.b bVar = new vj6.b(resources);
        vj6.a aVar2 = new vj6.a(resources);
        ba0 ba0Var = new ba0(ntVar);
        w90 w90Var = new w90();
        jx2 jx2Var = new jx2();
        ContentResolver contentResolver = context.getContentResolver();
        registry.c(ByteBuffer.class, new oe0()).c(InputStream.class, new mp7(ntVar)).e("Bitmap", ByteBuffer.class, Bitmap.class, le0Var).e("Bitmap", InputStream.class, Bitmap.class, dVar2);
        if (ParcelFileDescriptorRewinder.a()) {
            registry.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new zl5(aVar));
        }
        registry.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, l).e("Bitmap", AssetFileDescriptor.class, Bitmap.class, VideoDecoder.c(la0Var)).a(Bitmap.class, Bitmap.class, gd8.a.b()).e("Bitmap", Bitmap.class, Bitmap.class, new ed8()).d(Bitmap.class, ba0Var).e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new y90(resources, le0Var)).e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new y90(resources, dVar2)).e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new y90(resources, l)).d(BitmapDrawable.class, new z90(la0Var, ba0Var)).e("Animation", InputStream.class, ix2.class, new np7(g, qe0Var, ntVar)).e("Animation", ByteBuffer.class, ix2.class, qe0Var).d(ix2.class, new kx2()).a(GifDecoder.class, GifDecoder.class, gd8.a.b()).e("Bitmap", GifDecoder.class, Bitmap.class, new px2(la0Var)).b(Uri.class, Drawable.class, qj6Var).b(Uri.class, Bitmap.class, new kj6(qj6Var, la0Var)).r(new re0.a()).a(File.class, ByteBuffer.class, new pe0.b()).a(File.class, InputStream.class, new ph2.e()).b(File.class, File.class, new kh2()).a(File.class, ParcelFileDescriptor.class, new ph2.b()).a(File.class, File.class, gd8.a.b()).r(new c.a(ntVar));
        if (ParcelFileDescriptorRewinder.a()) {
            registry2 = registry;
            cls = AssetFileDescriptor.class;
            registry2.r(new ParcelFileDescriptorRewinder.a());
        } else {
            registry2 = registry;
            cls = AssetFileDescriptor.class;
        }
        Class cls2 = Integer.TYPE;
        registry2.a(cls2, InputStream.class, cVar).a(cls2, ParcelFileDescriptor.class, bVar).a(Integer.class, InputStream.class, cVar).a(Integer.class, ParcelFileDescriptor.class, bVar).a(Integer.class, Uri.class, dVar3).a(cls2, cls, aVar2).a(Integer.class, cls, aVar2).a(cls2, Uri.class, dVar3).a(String.class, InputStream.class, new cd1.c()).a(Uri.class, InputStream.class, new cd1.c()).a(String.class, InputStream.class, new fq7.c()).a(String.class, ParcelFileDescriptor.class, new fq7.b()).a(String.class, cls, new fq7.a()).a(Uri.class, InputStream.class, new ou.c(context.getAssets())).a(Uri.class, cls, new ou.b(context.getAssets())).a(Uri.class, InputStream.class, new vo4.a(context)).a(Uri.class, InputStream.class, new xo4.a(context));
        if (i >= 29) {
            registry2.a(Uri.class, InputStream.class, new ua6.c(context));
            registry2.a(Uri.class, ParcelFileDescriptor.class, new ua6.b(context));
        }
        registry2.a(Uri.class, InputStream.class, new mf8.d(contentResolver)).a(Uri.class, ParcelFileDescriptor.class, new mf8.b(contentResolver)).a(Uri.class, cls, new mf8.a(contentResolver)).a(Uri.class, InputStream.class, new ng8.a()).a(URL.class, InputStream.class, new gg8.a()).a(Uri.class, File.class, new uo4.a(context)).a(ey2.class, InputStream.class, new b73.a()).a(byte[].class, ByteBuffer.class, new je0.a()).a(byte[].class, InputStream.class, new je0.d()).a(Uri.class, Uri.class, gd8.a.b()).a(Drawable.class, Drawable.class, gd8.a.b()).b(Drawable.class, Drawable.class, new fd8()).s(Bitmap.class, BitmapDrawable.class, new aa0(resources)).s(Bitmap.class, byte[].class, w90Var).s(Drawable.class, byte[].class, new gw1(la0Var, w90Var, jx2Var)).s(ix2.class, byte[].class, jx2Var);
        if (i >= 23) {
            oj6 d = VideoDecoder.d(la0Var);
            registry2.b(ByteBuffer.class, Bitmap.class, d);
            registry2.b(ByteBuffer.class, BitmapDrawable.class, new y90(resources, d));
        }
    }

    public static void c(Context context, com.bumptech.glide.a aVar, Registry registry, List list, eo eoVar) {
        Iterator it2 = list.iterator();
        if (!it2.hasNext()) {
            if (eoVar != null) {
                eoVar.a(context, aVar, registry);
                return;
            }
            return;
        }
        j58.a(it2.next());
        throw null;
    }

    public static cy2.b d(com.bumptech.glide.a aVar, List list, eo eoVar) {
        return new a(aVar, list, eoVar);
    }
}
