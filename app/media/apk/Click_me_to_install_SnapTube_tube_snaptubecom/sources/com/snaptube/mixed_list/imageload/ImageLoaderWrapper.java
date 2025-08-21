package com.snaptube.mixed_list.imageload;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.snaptube.util.DeviceUtil;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import o.ax7;
import o.lj3;
import o.ri6;
import o.ui6;
/* loaded from: classes3.dex */
public class ImageLoaderWrapper {

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes3.dex */
    public @interface ImageLoadType {
        public static final int NO_INIT = -1;
        public static final int USE_GLIDE = 0;
        public static final int USE_PICASSO = 1;
    }

    /* loaded from: classes3.dex */
    public static class b {
        public static final ImageLoaderWrapper a = new ImageLoaderWrapper();
    }

    public static final ImageLoaderWrapper c() {
        return b.a;
    }

    public a a(View view) {
        return new a(view);
    }

    public a b(Context context) {
        return new a(context);
    }

    public a d(Fragment fragment) {
        return new a(fragment);
    }

    public ImageLoaderWrapper() {
        GlobalConfig.getAppContext();
    }

    /* loaded from: classes3.dex */
    public static final class a {
        public Fragment a;
        public View b;
        public Context c;
        public String d;
        public ImageView e;
        public int f;
        public int g;
        public int h;
        public Drawable i;
        public Drawable j;
        public Drawable k;
        public boolean l;
        public float m;
        public Object n;

        /* renamed from: o  reason: collision with root package name */
        public ImageView.ScaleType f379o = ImageView.ScaleType.CENTER_CROP;
        public ri6 p;
        public boolean q;
        public boolean r;
        public int s;
        public int t;
        public boolean u;

        public a(Fragment fragment) {
            this.a = fragment;
        }

        public a a(boolean z) {
            this.q = z;
            return this;
        }

        public void b(ui6 ui6Var, Object obj) {
            if (obj == null) {
                return;
            }
            if (obj instanceof ImageView) {
                ImageView imageView = (ImageView) obj;
                if (imageView.getTag() instanceof ax7) {
                    c(ui6Var, imageView.getTag());
                    return;
                } else {
                    c(ui6Var, obj);
                    return;
                }
            }
            c(ui6Var, obj);
        }

        public final void c(ui6 ui6Var, Object obj) {
            if (ui6Var == null) {
                ui6Var = e();
            }
            if (ui6Var == null) {
                return;
            }
            if (obj instanceof ax7) {
                ui6Var.d(obj);
            } else if (obj instanceof ImageView) {
                ui6Var.c((ImageView) obj);
            }
        }

        public a d(boolean z) {
            this.l = z;
            return this;
        }

        public final ui6 e() {
            Fragment fragment = this.a;
            if (fragment != null) {
                return lj3.c(fragment);
            }
            View view = this.b;
            if (view != null) {
                return lj3.b(view);
            }
            Context context = this.c;
            if (context != null) {
                return lj3.a(context);
            }
            return null;
        }

        public a f(int i) {
            this.g = i;
            return this;
        }

        public void g(ImageView imageView) {
            this.e = imageView;
            if (imageView != null) {
                if (this.a != null || this.b != null || this.c != null) {
                    if (TextUtils.isEmpty(this.d)) {
                        Drawable drawable = this.i;
                        if (drawable != null) {
                            this.e.setImageDrawable(drawable);
                            return;
                        }
                        int i = this.f;
                        if (i != 0) {
                            this.e.setImageResource(i);
                            return;
                        }
                        return;
                    }
                    i();
                }
            }
        }

        public boolean h() {
            if (DeviceUtil.c(GlobalConfig.getAppContext()).getValue() > DeviceUtil.LEVEL.MIDDLE.getValue()) {
                return true;
            }
            return false;
        }

        public final void i() {
            int i;
            ui6 e = e();
            if (e == null) {
                return;
            }
            e.C(h());
            if (this.q) {
                ImageView imageView = this.e;
                if (imageView != null) {
                    b(e, imageView);
                } else {
                    Object obj = this.n;
                    if (obj != null) {
                        b(e, obj);
                    }
                }
            }
            if (this.r) {
                e.u(Uri.fromFile(new File(this.d)).toString());
            } else {
                e.u(this.d);
            }
            e.B(this.f379o);
            Drawable drawable = this.i;
            if (drawable != null) {
                e.x(drawable);
            } else {
                int i2 = this.f;
                if (i2 != 0) {
                    e.w(i2);
                }
            }
            int i3 = this.s;
            if (i3 > 0 && (i = this.t) > 0) {
                e.D(i3, i);
            }
            Drawable drawable2 = this.j;
            if (drawable2 != null) {
                e.j(drawable2);
            } else {
                int i4 = this.g;
                if (i4 != 0) {
                    e.i(i4);
                }
            }
            Drawable drawable3 = this.k;
            if (drawable3 != null) {
                e.l(drawable3);
            } else {
                int i5 = this.h;
                if (i5 != 0) {
                    e.k(i5);
                }
            }
            if (this.l) {
                e.b();
            } else {
                float f = this.m;
                if (f > 0.0f) {
                    e.e((int) f);
                }
            }
            ri6 ri6Var = this.p;
            if (ri6Var != null) {
                e.A(ri6Var);
            }
            if (this.u) {
                e.a();
            }
            Object obj2 = this.n;
            if (obj2 instanceof ax7) {
                e.r((ax7) obj2);
                return;
            }
            ImageView imageView2 = this.e;
            if (imageView2 != null) {
                e.q(imageView2);
            }
        }

        public a j(int i) {
            this.f = i;
            return this;
        }

        public a k(float f) {
            this.m = f;
            return this;
        }

        public a l(ri6 ri6Var) {
            this.p = ri6Var;
            return this;
        }

        public a m(ImageView.ScaleType scaleType) {
            this.f379o = scaleType;
            return this;
        }

        public a n(boolean z) {
            this.r = z;
            return this;
        }

        public a o(String str) {
            this.d = str;
            return this;
        }

        public a(View view) {
            this.b = view;
        }

        public a(Context context) {
            this.c = context;
        }
    }
}
