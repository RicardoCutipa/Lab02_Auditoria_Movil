package o;

import android.app.Fragment;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import com.snaptube.imageloader.DiskCacheStrategy;
import com.snaptube.imageloader.DownsampleStrategy;
import com.snaptube.imageloader.Priority;
/* loaded from: classes3.dex */
public class r44 {
    public int A;
    public Drawable B;
    public Bitmap C;
    public ri6 D;
    public boolean E;
    public DiskCacheStrategy F;
    public DownsampleStrategy G;
    public boolean H;
    public boolean I;
    public int a;
    public int b;
    public String c;
    public Uri d;
    public String e;
    public Context f;
    public Fragment g;
    public androidx.fragment.app.Fragment h;
    public View i;
    public ImageView j;
    public Object k;
    public int l;
    public int m;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public Drawable f645o;
    public Drawable p;
    public Drawable q;
    public String r;
    public ImageView.ScaleType s;
    public int t;
    public int u;
    public Priority v;
    public v44 w;
    public long x;
    public int y;
    public int z;

    /* loaded from: classes3.dex */
    public static final class b {
        public int A;
        public int B;
        public int C;
        public Drawable D;
        public Bitmap E;
        public ri6 F;
        public String a;
        public Uri b;
        public String c;
        public Context d;
        public Fragment e;
        public androidx.fragment.app.Fragment f;
        public View g;
        public ImageView h;
        public Object i;
        public int j;
        public int k;
        public int l;
        public Drawable m;
        public Drawable n;

        /* renamed from: o  reason: collision with root package name */
        public Drawable f646o;
        public String p;
        public ImageView.ScaleType q;
        public Priority r;
        public DiskCacheStrategy s;
        public int u;
        public int v;
        public v44 w;
        public int z;
        public DownsampleStrategy t = DownsampleStrategy.DEFAULT;
        public long x = 20000;
        public int y = 1;
        public boolean G = true;
        public boolean H = false;
        public boolean I = false;

        public b I(View view) {
            this.g = view;
            return this;
        }

        public r44 J() {
            return new r44(this);
        }

        public b K(Context context) {
            this.d = context;
            return this;
        }

        public b L(DiskCacheStrategy diskCacheStrategy) {
            this.s = diskCacheStrategy;
            return this;
        }

        public b M(boolean z) {
            this.H = z;
            return this;
        }

        public b N(DownsampleStrategy downsampleStrategy) {
            this.t = downsampleStrategy;
            return this;
        }

        public b O(Drawable drawable) {
            this.n = drawable;
            return this;
        }

        public b P(int i) {
            this.k = i;
            return this;
        }

        public b Q(Drawable drawable) {
            this.f646o = drawable;
            return this;
        }

        public b R(int i) {
            this.l = i;
            return this;
        }

        public b S(androidx.fragment.app.Fragment fragment) {
            this.f = fragment;
            return this;
        }

        public b T(v44 v44Var) {
            this.w = v44Var;
            return this;
        }

        public b U(int i) {
            this.j = i;
            return this;
        }

        public b V(Drawable drawable) {
            this.m = drawable;
            return this;
        }

        public b W(Priority priority) {
            this.r = priority;
            return this;
        }

        public b X(int i) {
            this.A = i;
            return this;
        }

        public b Y(ri6 ri6Var) {
            this.F = ri6Var;
            return this;
        }

        public b Z(int i) {
            this.B = i;
            return this;
        }

        public b a0(ImageView.ScaleType scaleType) {
            this.q = scaleType;
            return this;
        }

        public b b0(int i) {
            this.z = i;
            return this;
        }

        public b c0(boolean z) {
            this.G = z;
            return this;
        }

        public b d0(int i, int i2) {
            this.u = i;
            this.v = i2;
            return this;
        }

        public b e0(boolean z) {
            this.I = z;
            return this;
        }

        public b f0(Object obj) {
            this.i = obj;
            return this;
        }

        public b g0(ImageView imageView) {
            this.h = imageView;
            return this;
        }

        public b h0(Uri uri) {
            this.b = uri;
            return this;
        }

        public b i0(String str) {
            this.a = str;
            return this;
        }
    }

    public String toString() {
        return "LoadConfig{resourceType=" + this.a + ", resourceId=" + this.b + ", url='" + this.c + "', thumbnailUrl='" + this.e + "', context=" + this.f + ", fragment=" + this.g + ", anchorView=" + this.i + ", targetView=" + this.j + ", target=" + this.k + ", placeholder=" + this.l + ", errorDrawableRes=" + this.m + ", fallbackRes=" + this.n + ", placeholderDrawable=" + this.f645o + ", errorDrawable=" + this.p + ", fallbackDrawable=" + this.q + ", fallbackRequestUrl='" + this.r + "', scaleType=" + this.s + ", width=" + this.t + ", height=" + this.u + ", priority=" + this.v + ", loadListener=" + this.w + ", timeout=" + this.x + ", shape=" + this.z + ", radius=" + this.A + ", supportFragment=" + this.h + ", requestListener=" + this.D + ", showAnim=" + this.E + ", diskCacheStrategy=" + this.F + '}';
    }

    public r44(b bVar) {
        this.z = 0;
        this.E = true;
        this.G = DownsampleStrategy.DEFAULT;
        this.H = false;
        this.I = false;
        this.b = bVar.C;
        this.c = bVar.a;
        this.d = bVar.b;
        this.e = bVar.c;
        this.f = bVar.d;
        this.g = bVar.e;
        this.h = bVar.f;
        this.i = bVar.g;
        this.j = bVar.h;
        this.k = bVar.i;
        this.l = bVar.j;
        this.m = bVar.k;
        this.n = bVar.l;
        this.f645o = bVar.m;
        this.p = bVar.n;
        this.q = bVar.f646o;
        this.r = bVar.p;
        this.s = bVar.q;
        this.t = bVar.u;
        this.u = bVar.v;
        this.v = bVar.r;
        this.w = bVar.w;
        this.x = bVar.x;
        this.y = bVar.y;
        this.z = bVar.z;
        this.A = bVar.A;
        this.B = bVar.D;
        this.C = bVar.E;
        this.D = bVar.F;
        this.E = bVar.G;
        this.a = bVar.B;
        this.F = bVar.s;
        this.G = bVar.t;
        this.H = bVar.H;
        this.I = bVar.I;
    }
}
