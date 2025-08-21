package o;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.resources.R$styleable;
import java.io.IOException;
import o.in7;
import o.jw1;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* loaded from: classes.dex */
public class xi extends in7 implements t38 {

    /* renamed from: o  reason: collision with root package name */
    private c f679o;
    private g p;
    private int q;
    private int r;
    private boolean s;

    /* loaded from: classes.dex */
    public static class b extends g {
        private final Animatable a;

        public b(Animatable animatable) {
            super();
            this.a = animatable;
        }

        @Override // o.xi.g
        public void c() {
            this.a.start();
        }

        @Override // o.xi.g
        public void d() {
            this.a.stop();
        }
    }

    /* loaded from: classes.dex */
    public static class c extends in7.a {
        gc4 K;
        ji7<Integer> L;

        public c(@Nullable c cVar, @NonNull xi xiVar, @Nullable Resources resources) {
            super(cVar, xiVar, resources);
            if (cVar != null) {
                this.K = cVar.K;
                this.L = cVar.L;
                return;
            }
            this.K = new gc4();
            this.L = new ji7<>();
        }

        private static long E(int i, int i2) {
            return i2 | (i << 32);
        }

        public int C(@NonNull int[] iArr, @NonNull Drawable drawable, int i) {
            int A = super.A(iArr, drawable);
            this.L.m(A, Integer.valueOf(i));
            return A;
        }

        public int D(int i, int i2, @NonNull Drawable drawable, boolean z) {
            long j;
            int a = super.a(drawable);
            long E = E(i, i2);
            if (z) {
                j = 8589934592L;
            } else {
                j = 0;
            }
            long j2 = a;
            this.K.a(E, Long.valueOf(j2 | j));
            if (z) {
                this.K.a(E(i2, i), Long.valueOf(4294967296L | j2 | j));
            }
            return a;
        }

        public int F(int i) {
            if (i < 0) {
                return 0;
            }
            return this.L.h(i, 0).intValue();
        }

        public int G(@NonNull int[] iArr) {
            int B = super.B(iArr);
            if (B >= 0) {
                return B;
            }
            return super.B(StateSet.WILD_CARD);
        }

        public int H(int i, int i2) {
            return (int) ((Long) this.K.h(E(i, i2), -1L)).longValue();
        }

        public boolean I(int i, int i2) {
            if ((((Long) this.K.h(E(i, i2), -1L)).longValue() & 4294967296L) != 0) {
                return true;
            }
            return false;
        }

        public boolean J(int i, int i2) {
            if ((((Long) this.K.h(E(i, i2), -1L)).longValue() & 8589934592L) != 0) {
                return true;
            }
            return false;
        }

        @Override // o.in7.a, android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new xi(this, null);
        }

        @Override // o.in7.a, o.jw1.d
        public void s() {
            this.K = this.K.clone();
            this.L = this.L.clone();
        }

        @Override // o.in7.a, android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return new xi(this, resources);
        }
    }

    /* loaded from: classes.dex */
    public static class d extends g {
        private final zi a;

        public d(zi ziVar) {
            super();
            this.a = ziVar;
        }

        @Override // o.xi.g
        public void c() {
            this.a.start();
        }

        @Override // o.xi.g
        public void d() {
            this.a.stop();
        }
    }

    /* loaded from: classes.dex */
    public static class e extends g {
        private final ObjectAnimator a;
        private final boolean b;

        public e(AnimationDrawable animationDrawable, boolean z, boolean z2) {
            super();
            int i;
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            if (z) {
                i = numberOfFrames - 1;
            } else {
                i = 0;
            }
            int i2 = z ? 0 : numberOfFrames - 1;
            f fVar = new f(animationDrawable, z);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, i2);
            lx0.a(ofInt, true);
            ofInt.setDuration(fVar.a());
            ofInt.setInterpolator(fVar);
            this.b = z2;
            this.a = ofInt;
        }

        @Override // o.xi.g
        public boolean a() {
            return this.b;
        }

        @Override // o.xi.g
        public void b() {
            this.a.reverse();
        }

        @Override // o.xi.g
        public void c() {
            this.a.start();
        }

        @Override // o.xi.g
        public void d() {
            this.a.cancel();
        }
    }

    /* loaded from: classes.dex */
    public static class f implements TimeInterpolator {
        private int[] a;
        private int b;
        private int c;

        public f(AnimationDrawable animationDrawable, boolean z) {
            b(animationDrawable, z);
        }

        public int a() {
            return this.c;
        }

        public int b(AnimationDrawable animationDrawable, boolean z) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.b = numberOfFrames;
            int[] iArr = this.a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.a = new int[numberOfFrames];
            }
            int[] iArr2 = this.a;
            int i = 0;
            for (int i2 = 0; i2 < numberOfFrames; i2++) {
                int duration = animationDrawable.getDuration(z ? (numberOfFrames - i2) - 1 : i2);
                iArr2[i2] = duration;
                i += duration;
            }
            this.c = i;
            return i;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2;
            int i = (int) ((f * this.c) + 0.5f);
            int i2 = this.b;
            int[] iArr = this.a;
            int i3 = 0;
            while (i3 < i2) {
                int i4 = iArr[i3];
                if (i < i4) {
                    break;
                }
                i -= i4;
                i3++;
            }
            if (i3 < i2) {
                f2 = i / this.c;
            } else {
                f2 = 0.0f;
            }
            return (i3 / i2) + f2;
        }
    }

    public xi() {
        this(null, null);
    }

    @NonNull
    public static xi m(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws IOException, XmlPullParserException {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            xi xiVar = new xi();
            xiVar.n(context, resources, xmlPullParser, attributeSet, theme);
            return xiVar;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    private void o(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next != 1) {
                int depth2 = xmlPullParser.getDepth();
                if (depth2 >= depth || next != 3) {
                    if (next == 2 && depth2 <= depth) {
                        if (xmlPullParser.getName().equals("item")) {
                            q(context, resources, xmlPullParser, attributeSet, theme);
                        } else if (xmlPullParser.getName().equals("transition")) {
                            r(context, resources, xmlPullParser, attributeSet, theme);
                        }
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    private void p() {
        onStateChange(getState());
    }

    private int q(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable;
        int next;
        TypedArray s = na8.s(resources, theme, attributeSet, R$styleable.AnimatedStateListDrawableItem);
        int resourceId = s.getResourceId(R$styleable.AnimatedStateListDrawableItem_android_id, 0);
        int resourceId2 = s.getResourceId(R$styleable.AnimatedStateListDrawableItem_android_drawable, -1);
        if (resourceId2 > 0) {
            drawable = wj6.h().j(context, resourceId2);
        } else {
            drawable = null;
        }
        s.recycle();
        int[] k = k(attributeSet);
        if (drawable == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next == 2) {
                if (xmlPullParser.getName().equals("vector")) {
                    drawable = gl8.c(resources, xmlPullParser, attributeSet, theme);
                } else {
                    drawable = mx0.a(resources, xmlPullParser, attributeSet, theme);
                }
            } else {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
        }
        if (drawable != null) {
            return this.f679o.C(k, drawable, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    }

    private int r(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable;
        int next;
        TypedArray s = na8.s(resources, theme, attributeSet, R$styleable.AnimatedStateListDrawableTransition);
        int resourceId = s.getResourceId(R$styleable.AnimatedStateListDrawableTransition_android_fromId, -1);
        int resourceId2 = s.getResourceId(R$styleable.AnimatedStateListDrawableTransition_android_toId, -1);
        int resourceId3 = s.getResourceId(R$styleable.AnimatedStateListDrawableTransition_android_drawable, -1);
        if (resourceId3 > 0) {
            drawable = wj6.h().j(context, resourceId3);
        } else {
            drawable = null;
        }
        boolean z = s.getBoolean(R$styleable.AnimatedStateListDrawableTransition_android_reversible, false);
        s.recycle();
        if (drawable == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next == 2) {
                if (xmlPullParser.getName().equals("animated-vector")) {
                    drawable = zi.a(context, resources, xmlPullParser, attributeSet, theme);
                } else {
                    drawable = mx0.a(resources, xmlPullParser, attributeSet, theme);
                }
            } else {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
        }
        if (drawable != null) {
            if (resourceId != -1 && resourceId2 != -1) {
                return this.f679o.D(resourceId, resourceId2, drawable, z);
            }
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
    }

    private boolean s(int i) {
        int c2;
        int H;
        g bVar;
        g gVar = this.p;
        if (gVar != null) {
            if (i == this.q) {
                return true;
            }
            if (i == this.r && gVar.a()) {
                gVar.b();
                this.q = this.r;
                this.r = i;
                return true;
            }
            c2 = this.q;
            gVar.d();
        } else {
            c2 = c();
        }
        this.p = null;
        this.r = -1;
        this.q = -1;
        c cVar = this.f679o;
        int F = cVar.F(c2);
        int F2 = cVar.F(i);
        if (F2 == 0 || F == 0 || (H = cVar.H(F, F2)) < 0) {
            return false;
        }
        boolean J = cVar.J(F, F2);
        g(H);
        Drawable current = getCurrent();
        if (current instanceof AnimationDrawable) {
            bVar = new e((AnimationDrawable) current, cVar.I(F, F2), J);
        } else if (current instanceof zi) {
            bVar = new d((zi) current);
        } else {
            if (current instanceof Animatable) {
                bVar = new b((Animatable) current);
            }
            return false;
        }
        bVar.c();
        this.p = bVar;
        this.r = c2;
        this.q = i;
        return true;
    }

    private void t(TypedArray typedArray) {
        c cVar = this.f679o;
        cVar.d |= mx0.b(typedArray);
        cVar.y(typedArray.getBoolean(R$styleable.AnimatedStateListDrawableCompat_android_variablePadding, cVar.i));
        cVar.u(typedArray.getBoolean(R$styleable.AnimatedStateListDrawableCompat_android_constantSize, cVar.l));
        cVar.v(typedArray.getInt(R$styleable.AnimatedStateListDrawableCompat_android_enterFadeDuration, cVar.A));
        cVar.w(typedArray.getInt(R$styleable.AnimatedStateListDrawableCompat_android_exitFadeDuration, cVar.B));
        setDither(typedArray.getBoolean(R$styleable.AnimatedStateListDrawableCompat_android_dither, cVar.x));
    }

    @Override // o.in7, o.jw1
    public void h(@NonNull jw1.d dVar) {
        super.h(dVar);
        if (dVar instanceof c) {
            this.f679o = (c) dVar;
        }
    }

    @Override // o.in7, o.jw1, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // o.jw1, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        g gVar = this.p;
        if (gVar != null) {
            gVar.d();
            this.p = null;
            g(this.q);
            this.q = -1;
            this.r = -1;
        }
    }

    @Override // o.in7
    /* renamed from: l */
    public c j() {
        return new c(this.f679o, this, null);
    }

    @Override // o.in7, o.jw1, android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        if (!this.s && super.mutate() == this) {
            this.f679o.s();
            this.s = true;
        }
        return this;
    }

    public void n(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray s = na8.s(resources, theme, attributeSet, R$styleable.AnimatedStateListDrawableCompat);
        setVisible(s.getBoolean(R$styleable.AnimatedStateListDrawableCompat_android_visible, true), true);
        t(s);
        i(resources);
        s.recycle();
        o(context, resources, xmlPullParser, attributeSet, theme);
        p();
    }

    @Override // o.in7, o.jw1, android.graphics.drawable.Drawable
    public boolean onStateChange(@NonNull int[] iArr) {
        boolean z;
        int G = this.f679o.G(iArr);
        if (G != c() && (s(G) || g(G))) {
            z = true;
        } else {
            z = false;
        }
        Drawable current = getCurrent();
        if (current != null) {
            return z | current.setState(iArr);
        }
        return z;
    }

    @Override // o.jw1, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        g gVar = this.p;
        if (gVar != null && (visible || z2)) {
            if (z) {
                gVar.c();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }

    public xi(@Nullable c cVar, @Nullable Resources resources) {
        super(null);
        this.q = -1;
        this.r = -1;
        h(new c(cVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* loaded from: classes.dex */
    public static abstract class g {
        private g() {
        }

        public boolean a() {
            return false;
        }

        public abstract void c();

        public abstract void d();

        public void b() {
        }
    }
}
