package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.appcompat.widget.AppCompatImageView;
import com.airbnb.lottie.LottieAnimationView;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import o.ab7;
import o.be4;
import o.co5;
import o.gy3;
import o.ib4;
import o.j58;
import o.ki3;
import o.kz7;
import o.ln;
import o.pc4;
import o.sd4;
import o.wd4;
import o.xd4;
import o.yc4;
import o.yy3;
import o.zd4;
import o.zi8;
import o.zo2;
/* loaded from: classes.dex */
public class LottieAnimationView extends AppCompatImageView {

    /* renamed from: o  reason: collision with root package name */
    public static final String f70o = "LottieAnimationView";
    public static final sd4 p = new sd4() { // from class: o.nc4
        @Override // o.sd4
        public final void a(Object obj) {
            LottieAnimationView.v((Throwable) obj);
        }
    };
    public final sd4 a;
    public final sd4 b;
    public sd4 c;
    public int d;
    public final LottieDrawable e;
    public String f;
    public int g;
    public boolean h;
    public boolean i;
    public boolean j;
    public final Set k;
    public final Set l;
    public zd4 m;
    public pc4 n;

    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public String a;
        public int b;
        public float c;
        public boolean d;
        public String e;
        public int f;
        public int g;

        /* loaded from: classes.dex */
        public class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.a);
            parcel.writeFloat(this.c);
            parcel.writeInt(this.d ? 1 : 0);
            parcel.writeString(this.e);
            parcel.writeInt(this.f);
            parcel.writeInt(this.g);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readString();
            this.c = parcel.readFloat();
            this.d = parcel.readInt() == 1;
            this.e = parcel.readString();
            this.f = parcel.readInt();
            this.g = parcel.readInt();
        }
    }

    /* loaded from: classes.dex */
    public enum UserActionTaken {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    /* loaded from: classes.dex */
    public class a implements sd4 {
        public a() {
        }

        @Override // o.sd4
        /* renamed from: b */
        public void a(Throwable th) {
            if (LottieAnimationView.this.d != 0) {
                LottieAnimationView lottieAnimationView = LottieAnimationView.this;
                lottieAnimationView.setImageResource(lottieAnimationView.d);
            }
            (LottieAnimationView.this.c == null ? LottieAnimationView.p : LottieAnimationView.this.c).a(th);
        }
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.a = new sd4() { // from class: o.kc4
            @Override // o.sd4
            public final void a(Object obj) {
                LottieAnimationView.this.setComposition((pc4) obj);
            }
        };
        this.b = new a();
        this.d = 0;
        this.e = new LottieDrawable();
        this.h = false;
        this.i = false;
        this.j = true;
        this.k = new HashSet();
        this.l = new HashSet();
        r(null, R$attr.lottieAnimationViewStyle);
    }

    private void setCompositionTask(zd4 zd4Var) {
        this.k.add(UserActionTaken.SET_ANIMATION);
        n();
        m();
        this.m = zd4Var.d(this.a).c(this.b);
    }

    public static /* synthetic */ void v(Throwable th) {
        if (zi8.k(th)) {
            ib4.d("Unable to load composition.", th);
            return;
        }
        throw new IllegalStateException("Unable to parse composition", th);
    }

    public boolean getClipToCompositionBounds() {
        return this.e.I();
    }

    @Nullable
    public pc4 getComposition() {
        return this.n;
    }

    public long getDuration() {
        pc4 pc4Var = this.n;
        if (pc4Var != null) {
            return pc4Var.d();
        }
        return 0L;
    }

    public int getFrame() {
        return this.e.M();
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.e.O();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.e.Q();
    }

    public float getMaxFrame() {
        return this.e.R();
    }

    public float getMinFrame() {
        return this.e.S();
    }

    @Nullable
    public co5 getPerformanceTracker() {
        return this.e.T();
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getProgress() {
        return this.e.U();
    }

    public RenderMode getRenderMode() {
        return this.e.V();
    }

    public int getRepeatCount() {
        return this.e.W();
    }

    public int getRepeatMode() {
        return this.e.X();
    }

    public float getSpeed() {
        return this.e.Y();
    }

    public void i(Animator.AnimatorListener animatorListener) {
        this.e.r(animatorListener);
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof LottieDrawable) && ((LottieDrawable) drawable).V() == RenderMode.SOFTWARE) {
            this.e.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        LottieDrawable lottieDrawable = this.e;
        if (drawable2 == lottieDrawable) {
            super.invalidateDrawable(lottieDrawable);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public void j(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.e.s(animatorUpdateListener);
    }

    public void k(gy3 gy3Var, Object obj, be4 be4Var) {
        this.e.t(gy3Var, obj, be4Var);
    }

    public void l() {
        this.k.add(UserActionTaken.PLAY_OPTION);
        this.e.w();
    }

    public final void m() {
        zd4 zd4Var = this.m;
        if (zd4Var != null) {
            zd4Var.j(this.a);
            this.m.i(this.b);
        }
    }

    public final void n() {
        this.n = null;
        this.e.x();
    }

    public void o(boolean z) {
        this.e.C(z);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode() && this.i) {
            this.e.v0();
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f = savedState.a;
        Set set = this.k;
        UserActionTaken userActionTaken = UserActionTaken.SET_ANIMATION;
        if (!set.contains(userActionTaken) && !TextUtils.isEmpty(this.f)) {
            setAnimation(this.f);
        }
        this.g = savedState.b;
        if (!this.k.contains(userActionTaken) && (i = this.g) != 0) {
            setAnimation(i);
        }
        if (!this.k.contains(UserActionTaken.SET_PROGRESS)) {
            setProgress(savedState.c);
        }
        if (!this.k.contains(UserActionTaken.PLAY_OPTION) && savedState.d) {
            x();
        }
        if (!this.k.contains(UserActionTaken.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(savedState.e);
        }
        if (!this.k.contains(UserActionTaken.SET_REPEAT_MODE)) {
            setRepeatMode(savedState.f);
        }
        if (!this.k.contains(UserActionTaken.SET_REPEAT_COUNT)) {
            setRepeatCount(savedState.g);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.f;
        savedState.b = this.g;
        savedState.c = this.e.U();
        savedState.d = this.e.d0();
        savedState.e = this.e.O();
        savedState.f = this.e.X();
        savedState.g = this.e.W();
        return savedState;
    }

    public final zd4 p(final String str) {
        if (isInEditMode()) {
            return new zd4(new Callable() { // from class: o.mc4
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    xd4 t;
                    t = LottieAnimationView.this.t(str);
                    return t;
                }
            }, true);
        }
        if (this.j) {
            return yc4.j(getContext(), str);
        }
        return yc4.k(getContext(), str, null);
    }

    public final zd4 q(final int i) {
        if (isInEditMode()) {
            return new zd4(new Callable() { // from class: o.oc4
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    xd4 u;
                    u = LottieAnimationView.this.u(i);
                    return u;
                }
            }, true);
        }
        if (this.j) {
            return yc4.s(getContext(), i);
        }
        return yc4.t(getContext(), i, null);
    }

    public final void r(AttributeSet attributeSet, int i) {
        String string;
        boolean z = false;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.LottieAnimationView, i, 0);
        this.j = obtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_cacheComposition, true);
        int i2 = R$styleable.LottieAnimationView_lottie_rawRes;
        boolean hasValue = obtainStyledAttributes.hasValue(i2);
        int i3 = R$styleable.LottieAnimationView_lottie_fileName;
        boolean hasValue2 = obtainStyledAttributes.hasValue(i3);
        int i4 = R$styleable.LottieAnimationView_lottie_url;
        boolean hasValue3 = obtainStyledAttributes.hasValue(i4);
        if (hasValue && hasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (hasValue) {
            int resourceId = obtainStyledAttributes.getResourceId(i2, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (hasValue2) {
            String string2 = obtainStyledAttributes.getString(i3);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (hasValue3 && (string = obtainStyledAttributes.getString(i4)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(obtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_fallbackRes, 0));
        if (obtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_autoPlay, false)) {
            this.i = true;
        }
        if (obtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_loop, false)) {
            this.e.Y0(-1);
        }
        int i5 = R$styleable.LottieAnimationView_lottie_repeatMode;
        if (obtainStyledAttributes.hasValue(i5)) {
            setRepeatMode(obtainStyledAttributes.getInt(i5, 1));
        }
        int i6 = R$styleable.LottieAnimationView_lottie_repeatCount;
        if (obtainStyledAttributes.hasValue(i6)) {
            setRepeatCount(obtainStyledAttributes.getInt(i6, -1));
        }
        int i7 = R$styleable.LottieAnimationView_lottie_speed;
        if (obtainStyledAttributes.hasValue(i7)) {
            setSpeed(obtainStyledAttributes.getFloat(i7, 1.0f));
        }
        int i8 = R$styleable.LottieAnimationView_lottie_clipToCompositionBounds;
        if (obtainStyledAttributes.hasValue(i8)) {
            setClipToCompositionBounds(obtainStyledAttributes.getBoolean(i8, true));
        }
        setImageAssetsFolder(obtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_imageAssetsFolder));
        setProgress(obtainStyledAttributes.getFloat(R$styleable.LottieAnimationView_lottie_progress, 0.0f));
        o(obtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false));
        int i9 = R$styleable.LottieAnimationView_lottie_colorFilter;
        if (obtainStyledAttributes.hasValue(i9)) {
            k(new gy3("**"), wd4.K, new be4(new ab7(ln.a(getContext(), obtainStyledAttributes.getResourceId(i9, -1)).getDefaultColor())));
        }
        int i10 = R$styleable.LottieAnimationView_lottie_renderMode;
        if (obtainStyledAttributes.hasValue(i10)) {
            RenderMode renderMode = RenderMode.AUTOMATIC;
            int i11 = obtainStyledAttributes.getInt(i10, renderMode.ordinal());
            if (i11 >= RenderMode.values().length) {
                i11 = renderMode.ordinal();
            }
            setRenderMode(RenderMode.values()[i11]);
        }
        setIgnoreDisabledSystemAnimations(obtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_ignoreDisabledSystemAnimations, false));
        obtainStyledAttributes.recycle();
        LottieDrawable lottieDrawable = this.e;
        if (zi8.f(getContext()) != 0.0f) {
            z = true;
        }
        lottieDrawable.c1(Boolean.valueOf(z));
    }

    public boolean s() {
        return this.e.c0();
    }

    public void setAnimation(@RawRes int i) {
        this.g = i;
        this.f = null;
        setCompositionTask(q(i));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        setAnimationFromJson(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.j ? yc4.w(getContext(), str) : yc4.x(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.e.B0(z);
    }

    public void setCacheComposition(boolean z) {
        this.j = z;
    }

    public void setClipToCompositionBounds(boolean z) {
        this.e.C0(z);
    }

    public void setComposition(@NonNull pc4 pc4Var) {
        if (yy3.a) {
            String str = f70o;
            Log.v(str, "Set Composition \n" + pc4Var);
        }
        this.e.setCallback(this);
        this.n = pc4Var;
        this.h = true;
        boolean D0 = this.e.D0(pc4Var);
        this.h = false;
        if (getDrawable() == this.e && !D0) {
            return;
        }
        if (!D0) {
            z();
        }
        onVisibilityChanged(this, getVisibility());
        requestLayout();
        Iterator it2 = this.l.iterator();
        if (!it2.hasNext()) {
            return;
        }
        j58.a(it2.next());
        throw null;
    }

    public void setFailureListener(@Nullable sd4 sd4Var) {
        this.c = sd4Var;
    }

    public void setFallbackResource(@DrawableRes int i) {
        this.d = i;
    }

    public void setFontAssetDelegate(zo2 zo2Var) {
        this.e.E0(zo2Var);
    }

    public void setFrame(int i) {
        this.e.F0(i);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.e.G0(z);
    }

    public void setImageAssetDelegate(ki3 ki3Var) {
        this.e.H0(ki3Var);
    }

    public void setImageAssetsFolder(String str) {
        this.e.I0(str);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        m();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        m();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        m();
        super.setImageResource(i);
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.e.J0(z);
    }

    public void setMaxFrame(int i) {
        this.e.K0(i);
    }

    public void setMaxProgress(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.e.M0(f);
    }

    public void setMinAndMaxFrame(String str) {
        this.e.O0(str);
    }

    public void setMinAndMaxProgress(@FloatRange(from = 0.0d, to = 1.0d) float f, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        this.e.Q0(f, f2);
    }

    public void setMinFrame(int i) {
        this.e.R0(i);
    }

    public void setMinProgress(float f) {
        this.e.T0(f);
    }

    public void setOutlineMasksAndMattes(boolean z) {
        this.e.U0(z);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.e.V0(z);
    }

    public void setProgress(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.k.add(UserActionTaken.SET_PROGRESS);
        this.e.W0(f);
    }

    public void setRenderMode(RenderMode renderMode) {
        this.e.X0(renderMode);
    }

    public void setRepeatCount(int i) {
        this.k.add(UserActionTaken.SET_REPEAT_COUNT);
        this.e.Y0(i);
    }

    public void setRepeatMode(int i) {
        this.k.add(UserActionTaken.SET_REPEAT_MODE);
        this.e.Z0(i);
    }

    public void setSafeMode(boolean z) {
        this.e.a1(z);
    }

    public void setSpeed(float f) {
        this.e.b1(f);
    }

    public void setTextDelegate(kz7 kz7Var) {
        this.e.d1(kz7Var);
    }

    public final /* synthetic */ xd4 t(String str) {
        if (this.j) {
            return yc4.l(getContext(), str);
        }
        return yc4.m(getContext(), str, null);
    }

    public final /* synthetic */ xd4 u(int i) {
        if (this.j) {
            return yc4.u(getContext(), i);
        }
        return yc4.v(getContext(), i, null);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        LottieDrawable lottieDrawable;
        if (!this.h && drawable == (lottieDrawable = this.e) && lottieDrawable.c0()) {
            w();
        } else if (!this.h && (drawable instanceof LottieDrawable)) {
            LottieDrawable lottieDrawable2 = (LottieDrawable) drawable;
            if (lottieDrawable2.c0()) {
                lottieDrawable2.u0();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void w() {
        this.i = false;
        this.e.u0();
    }

    public void x() {
        this.k.add(UserActionTaken.PLAY_OPTION);
        this.e.v0();
    }

    public void y() {
        this.e.w0();
    }

    public final void z() {
        boolean s = s();
        setImageDrawable(null);
        setImageDrawable(this.e);
        if (s) {
            this.e.z0();
        }
    }

    public void setAnimationFromJson(String str, @Nullable String str2) {
        setAnimation(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void setMaxFrame(String str) {
        this.e.L0(str);
    }

    public void setMinAndMaxFrame(String str, String str2, boolean z) {
        this.e.P0(str, str2, z);
    }

    public void setMinFrame(String str) {
        this.e.S0(str);
    }

    public void setMinAndMaxFrame(int i, int i2) {
        this.e.N0(i, i2);
    }

    public void setAnimation(String str) {
        this.f = str;
        this.g = 0;
        setCompositionTask(p(str));
    }

    public void setAnimationFromUrl(String str, @Nullable String str2) {
        setCompositionTask(yc4.x(getContext(), str, str2));
    }

    public void setAnimation(InputStream inputStream, @Nullable String str) {
        setCompositionTask(yc4.n(inputStream, str));
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new sd4() { // from class: o.kc4
            @Override // o.sd4
            public final void a(Object obj) {
                LottieAnimationView.this.setComposition((pc4) obj);
            }
        };
        this.b = new a();
        this.d = 0;
        this.e = new LottieDrawable();
        this.h = false;
        this.i = false;
        this.j = true;
        this.k = new HashSet();
        this.l = new HashSet();
        r(attributeSet, R$attr.lottieAnimationViewStyle);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new sd4() { // from class: o.kc4
            @Override // o.sd4
            public final void a(Object obj) {
                LottieAnimationView.this.setComposition((pc4) obj);
            }
        };
        this.b = new a();
        this.d = 0;
        this.e = new LottieDrawable();
        this.h = false;
        this.i = false;
        this.j = true;
        this.k = new HashSet();
        this.l = new HashSet();
        r(attributeSet, i);
    }
}
