package o;

import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.snaptube.imageloader.DiskCacheStrategy;
import com.snaptube.imageloader.DownsampleStrategy;
import com.snaptube.imageloader.Priority;
import java.io.File;
import o.r44;
/* loaded from: classes3.dex */
public class ui6 {
    public final Context a;
    public final r44.b b;
    public nj3 c;

    public ui6(View view) {
        r44.b I = new r44.b().I(view);
        this.b = I;
        if (view != null && (view.getContext() instanceof Application)) {
            I.K(view.getContext());
        }
        Context context = view.getContext();
        this.a = context;
        p(context);
    }

    public ui6 A(ri6 ri6Var) {
        this.b.Y(ri6Var);
        return this;
    }

    public ui6 B(ImageView.ScaleType scaleType) {
        this.b.a0(scaleType);
        return this;
    }

    public ui6 C(boolean z) {
        this.b.c0(z);
        return this;
    }

    public ui6 D(int i, int i2) {
        this.b.d0(i, i2);
        return this;
    }

    public ui6 E(boolean z) {
        this.b.e0(z);
        return this;
    }

    public Drawable F() {
        return o().e(this.b.J());
    }

    public ui6 a() {
        this.b.Z(5);
        return this;
    }

    public ui6 b() {
        this.b.b0(2);
        return this;
    }

    public void c(ImageView imageView) {
        this.b.g0(imageView);
        o().c(this.b.J());
    }

    public void d(Object obj) {
        this.b.f0(obj);
        o().c(this.b.J());
    }

    public ui6 e(int i) {
        this.b.b0(3).X(i);
        return this;
    }

    public ui6 f(DiskCacheStrategy diskCacheStrategy) {
        this.b.L(diskCacheStrategy);
        return this;
    }

    public ui6 g() {
        this.b.M(true);
        return this;
    }

    public ui6 h(DownsampleStrategy downsampleStrategy) {
        this.b.N(downsampleStrategy);
        return this;
    }

    public ui6 i(int i) {
        this.b.P(i);
        return this;
    }

    public ui6 j(Drawable drawable) {
        this.b.O(drawable);
        return this;
    }

    public ui6 k(int i) {
        this.b.R(i);
        return this;
    }

    public ui6 l(Drawable drawable) {
        this.b.Q(drawable);
        return this;
    }

    public ui6 m() {
        this.b.a0(ImageView.ScaleType.FIT_CENTER);
        return this;
    }

    public File n(String str) {
        nj3 o2 = o();
        this.b.i0(str);
        return o2.b(this.b.J());
    }

    public final nj3 o() {
        return this.c;
    }

    public final void p(Context context) {
        this.c = fk3.a(context).b();
    }

    public void q(ImageView imageView) {
        this.b.g0(imageView);
        v();
    }

    public void r(ax7 ax7Var) {
        this.b.f0(ax7Var);
        v();
    }

    public ui6 s(v44 v44Var) {
        this.b.T(v44Var);
        return this;
    }

    public ui6 t(Uri uri) {
        this.b.h0(uri);
        return this;
    }

    public ui6 u(String str) {
        this.b.i0(str);
        return this;
    }

    public final void v() {
        o().a(this.b.J());
    }

    public ui6 w(int i) {
        this.b.U(i);
        return this;
    }

    public ui6 x(Drawable drawable) {
        this.b.V(drawable);
        return this;
    }

    public void y() {
        o().d(this.b.J());
    }

    public ui6 z(Priority priority) {
        this.b.W(priority);
        return this;
    }

    public ui6(Fragment fragment) {
        this.b = new r44.b().S(fragment);
        FragmentActivity activity = fragment.getActivity();
        this.a = activity;
        p(activity);
    }

    public ui6(Context context) {
        this.b = new r44.b().K(context);
        this.a = context;
        p(context);
    }
}
