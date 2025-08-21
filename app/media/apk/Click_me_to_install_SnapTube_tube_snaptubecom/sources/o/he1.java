package o;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.InputStream;
import java.nio.ByteBuffer;
/* loaded from: classes2.dex */
public final class he1 extends v14 {
    @Override // o.v14
    public void a(Context context, com.bumptech.glide.a aVar, Registry registry) {
        cr3.f(context, "context");
        cr3.f(aVar, "glide");
        cr3.f(registry, "registry");
        la0 f = aVar.f();
        cr3.e(f, "glide.bitmapPool");
        nt e = aVar.e();
        cr3.e(e, "glide.arrayPool");
        Resources resources = context.getApplicationContext().getResources();
        com.bumptech.glide.load.resource.bitmap.b bVar = new com.bumptech.glide.load.resource.bitmap.b(registry.g(), resources.getDisplayMetrics(), f, e);
        me0 me0Var = new me0(bVar);
        com.bumptech.glide.load.resource.bitmap.e eVar = new com.bumptech.glide.load.resource.bitmap.e(bVar, e);
        am5 am5Var = new am5(bVar);
        registry.p("Bitmap", ByteBuffer.class, Bitmap.class, me0Var);
        registry.p("Bitmap", InputStream.class, Bitmap.class, eVar);
        if (ParcelFileDescriptorRewinder.a()) {
            registry.p("Bitmap", ParcelFileDescriptor.class, Bitmap.class, am5Var);
        }
        registry.p("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new y90(resources, me0Var)).p("BitmapDrawable", InputStream.class, BitmapDrawable.class, new y90(resources, eVar)).p("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new y90(resources, am5Var));
    }
}
