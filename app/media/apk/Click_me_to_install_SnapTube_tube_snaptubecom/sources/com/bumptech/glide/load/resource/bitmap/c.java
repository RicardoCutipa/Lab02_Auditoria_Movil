package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import o.nt;
import o.se0;
import o.w16;
/* loaded from: classes.dex */
public interface c {

    /* loaded from: classes.dex */
    public static final class a implements c {
        public final ByteBuffer a;
        public final List b;
        public final nt c;

        public a(ByteBuffer byteBuffer, List list, nt ntVar) {
            this.a = byteBuffer;
            this.b = list;
            this.c = ntVar;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.c
        public Bitmap a(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(e(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.c
        public void b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.c
        public int c() {
            return com.bumptech.glide.load.a.c(this.b, se0.d(this.a), this.c);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.c
        public ImageHeaderParser.ImageType d() {
            return com.bumptech.glide.load.a.g(this.b, se0.d(this.a));
        }

        public final InputStream e() {
            return se0.g(se0.d(this.a));
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements c {
        public final com.bumptech.glide.load.data.c a;
        public final nt b;
        public final List c;

        public b(InputStream inputStream, List list, nt ntVar) {
            this.b = (nt) w16.d(ntVar);
            this.c = (List) w16.d(list);
            this.a = new com.bumptech.glide.load.data.c(inputStream, ntVar);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.c
        public Bitmap a(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(this.a.c(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.c
        public void b() {
            this.a.a();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.c
        public int c() {
            return com.bumptech.glide.load.a.b(this.c, this.a.c(), this.b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.c
        public ImageHeaderParser.ImageType d() {
            return com.bumptech.glide.load.a.f(this.c, this.a.c(), this.b);
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0070c implements c {
        public final nt a;
        public final List b;
        public final ParcelFileDescriptorRewinder c;

        public C0070c(ParcelFileDescriptor parcelFileDescriptor, List list, nt ntVar) {
            this.a = (nt) w16.d(ntVar);
            this.b = (List) w16.d(list);
            this.c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.c
        public Bitmap a(BitmapFactory.Options options) {
            return BitmapFactory.decodeFileDescriptor(this.c.c().getFileDescriptor(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.c
        public void b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.c
        public int c() {
            return com.bumptech.glide.load.a.a(this.b, this.c, this.a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.c
        public ImageHeaderParser.ImageType d() {
            return com.bumptech.glide.load.a.e(this.b, this.c, this.a);
        }
    }

    Bitmap a(BitmapFactory.Options options);

    void b();

    int c();

    ImageHeaderParser.ImageType d();
}
