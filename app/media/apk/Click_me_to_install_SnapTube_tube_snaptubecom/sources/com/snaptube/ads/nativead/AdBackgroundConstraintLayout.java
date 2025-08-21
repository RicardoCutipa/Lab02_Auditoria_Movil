package com.snaptube.ads.nativead;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.snaptube.ads.R$id;
import net.pubnative.mediation.utils.BitmapUtils;
import o.rl5;
/* loaded from: classes3.dex */
public class AdBackgroundConstraintLayout extends ConstraintLayout {
    public Bitmap A;
    public boolean B;
    public ImageView C;
    public final rl5.d D;
    public Drawable z;

    /* loaded from: classes3.dex */
    public class a implements rl5.d {
        public a() {
        }

        @Override // o.rl5.d
        public void a(rl5 rl5Var) {
            rl5.e k = rl5Var.k();
            int g = rl5Var.g(0);
            if (g == 0) {
                g = rl5Var.i(0);
            }
            if (g == 0 && k != null) {
                g = k.e();
            }
            AdBackgroundConstraintLayout.this.setBackgroundColor(g);
            if (AdBackgroundConstraintLayout.this.A != null && !AdBackgroundConstraintLayout.this.A.isRecycled()) {
                AdBackgroundConstraintLayout.this.A.recycle();
                AdBackgroundConstraintLayout.this.A = null;
            }
        }
    }

    public AdBackgroundConstraintLayout(Context context) {
        this(context, null);
    }

    public void o0() {
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.C = (ImageView) findViewById(R$id.nativeAdCover);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawable;
        super.onDraw(canvas);
        ImageView imageView = this.C;
        if (imageView != null && this.z != (drawable = imageView.getDrawable())) {
            this.z = drawable;
            q0();
            s0(this.C);
            r0(this.C);
        }
        if (!this.B) {
            ViewParent parent = getParent();
            if (parent instanceof View) {
                ((View) parent).setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            }
            this.B = true;
        }
    }

    public boolean p0(View view) {
        if (view.getWidth() != 0 && view.getHeight() / view.getWidth() >= 1.3d) {
            return true;
        }
        return false;
    }

    public void q0() {
        if (this.z == null) {
            setBackgroundColor(0);
            return;
        }
        Bitmap copyDrawbleToBitmap = BitmapUtils.copyDrawbleToBitmap(getContext(), this.z);
        this.A = copyDrawbleToBitmap;
        if (copyDrawbleToBitmap == null) {
            return;
        }
        rl5.b(copyDrawbleToBitmap).a(this.D);
    }

    public void r0(View view) {
        if (view instanceof AdNoAnimFadeImageView) {
            ((AdNoAnimFadeImageView) view).setEnableTopFadingEdge(!p0(view));
        }
    }

    public void s0(View view) {
        float f;
        ConstraintLayout.b bVar = (ConstraintLayout.b) view.getLayoutParams();
        if (p0(view)) {
            f = 0.0f;
        } else {
            f = 0.3f;
        }
        bVar.G = f;
        view.setLayoutParams(bVar);
    }

    public AdBackgroundConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.B = false;
        this.D = new a();
        o0();
    }
}
