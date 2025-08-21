package coil.target;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import kotlin.Metadata;
import o.cr3;
import o.f06;
import o.i88;
import o.ig1;
import o.j24;
import o.jg1;
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u000b\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u0018\u0010\fJ\u000f\u0010\u0019\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0019\u0010\u0012J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010%\u001a\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcoil/target/ImageViewTarget;", "Lo/f06;", "Landroid/widget/ImageView;", "Lo/i88;", "Lo/jg1;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "<init>", "(Landroid/widget/ImageView;)V", "Landroid/graphics/drawable/Drawable;", "placeholder", "Lo/dd8;", "onStart", "(Landroid/graphics/drawable/Drawable;)V", "error", "onError", DbParams.KEY_CHANNEL_RESULT, "onSuccess", "a", "()V", "Lo/j24;", "owner", "(Lo/j24;)V", "onStop", "drawable", "e", f.c, "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroid/widget/ImageView;", "d", "()Landroid/widget/ImageView;", "b", "Z", "isStarted", c.a, "()Landroid/graphics/drawable/Drawable;", "coil-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes.dex */
public class ImageViewTarget implements f06, i88, jg1 {
    public final ImageView a;
    public boolean b;

    public ImageViewTarget(ImageView imageView) {
        cr3.f(imageView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        this.a = imageView;
    }

    @Override // o.jg1
    public /* synthetic */ void F(j24 j24Var) {
        ig1.c(this, j24Var);
    }

    @Override // o.jg1
    public /* synthetic */ void M(j24 j24Var) {
        ig1.d(this, j24Var);
    }

    @Override // o.f06
    public void a() {
        e(null);
    }

    @Override // o.i88
    public Drawable c() {
        return getView().getDrawable();
    }

    @Override // o.nu8, o.i88
    /* renamed from: d */
    public ImageView getView() {
        return this.a;
    }

    public void e(Drawable drawable) {
        Animatable animatable;
        Drawable drawable2 = getView().getDrawable();
        if (drawable2 instanceof Animatable) {
            animatable = (Animatable) drawable2;
        } else {
            animatable = null;
        }
        if (animatable != null) {
            animatable.stop();
        }
        getView().setImageDrawable(drawable);
        f();
    }

    public boolean equals(Object obj) {
        if (this != obj && (!(obj instanceof ImageViewTarget) || !cr3.a(getView(), ((ImageViewTarget) obj).getView()))) {
            return false;
        }
        return true;
    }

    public void f() {
        Animatable animatable;
        Drawable drawable = getView().getDrawable();
        if (drawable instanceof Animatable) {
            animatable = (Animatable) drawable;
        } else {
            animatable = null;
        }
        if (animatable == null) {
            return;
        }
        if (this.b) {
            animatable.start();
        } else {
            animatable.stop();
        }
    }

    public int hashCode() {
        return getView().hashCode();
    }

    @Override // o.jg1
    public /* synthetic */ void onDestroy(j24 j24Var) {
        ig1.b(this, j24Var);
    }

    @Override // o.zw7
    public void onError(Drawable drawable) {
        e(drawable);
    }

    @Override // o.zw7
    public void onStart(Drawable drawable) {
        e(drawable);
    }

    @Override // o.jg1
    public void onStop(j24 j24Var) {
        cr3.f(j24Var, "owner");
        this.b = false;
        f();
    }

    @Override // o.zw7
    public void onSuccess(Drawable drawable) {
        cr3.f(drawable, DbParams.KEY_CHANNEL_RESULT);
        e(drawable);
    }

    public String toString() {
        return "ImageViewTarget(view=" + getView() + ')';
    }

    @Override // o.jg1
    public /* synthetic */ void u(j24 j24Var) {
        ig1.a(this, j24Var);
    }

    @Override // o.jg1
    public void onStart(j24 j24Var) {
        cr3.f(j24Var, "owner");
        this.b = true;
        f();
    }
}
