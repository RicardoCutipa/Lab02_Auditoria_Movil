package com.google.android.exoplayer2.text.webvtt;

import android.text.Layout;
import com.google.android.exoplayer2.text.Cue;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import o.ga4;
import o.ju;
/* loaded from: classes2.dex */
public final class WebvttCue extends Cue {
    public final long p;
    public final long q;

    /* loaded from: classes2.dex */
    public static class Builder {
        public long a;
        public long b;
        public CharSequence c;
        public int d;
        public float e;
        public int f;
        public int g;
        public float h;
        public int i;
        public float j;

        @Documented
        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes2.dex */
        public @interface TextAlignment {
        }

        public Builder() {
            g();
        }

        public static float b(float f, int i) {
            int i2 = (f > (-3.4028235E38f) ? 1 : (f == (-3.4028235E38f) ? 0 : -1));
            if (i2 == 0 || i != 0 || (f >= 0.0f && f <= 1.0f)) {
                return i2 != 0 ? f : i == 0 ? 1.0f : -3.4028235E38f;
            }
            return 1.0f;
        }

        public static Layout.Alignment c(int i) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                ga4.i("WebvttCueBuilder", "Unknown textAlignment: " + i);
                                return null;
                            }
                        }
                    }
                    return Layout.Alignment.ALIGN_OPPOSITE;
                }
                return Layout.Alignment.ALIGN_CENTER;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        public static float d(int i, float f) {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        return f;
                    }
                    throw new IllegalStateException(String.valueOf(i));
                } else if (f <= 0.5f) {
                    return f * 2.0f;
                } else {
                    return (1.0f - f) * 2.0f;
                }
            }
            return 1.0f - f;
        }

        public static float e(int i) {
            if (i != 4) {
                return i != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        public static int f(int i) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        return i != 5 ? 1 : 2;
                    }
                    return 0;
                }
                return 2;
            }
            return 0;
        }

        public WebvttCue a() {
            this.e = b(this.e, this.f);
            if (this.h == -3.4028235E38f) {
                this.h = e(this.d);
            }
            if (this.i == Integer.MIN_VALUE) {
                this.i = f(this.d);
            }
            this.j = Math.min(this.j, d(this.i, this.h));
            return new WebvttCue(this.a, this.b, (CharSequence) ju.e(this.c), c(this.d), this.e, this.f, this.g, this.h, this.i, this.j);
        }

        public void g() {
            this.a = 0L;
            this.b = 0L;
            this.c = null;
            this.d = 2;
            this.e = -3.4028235E38f;
            this.f = 1;
            this.g = 0;
            this.h = -3.4028235E38f;
            this.i = Integer.MIN_VALUE;
            this.j = 1.0f;
        }

        public Builder h(long j) {
            this.b = j;
            return this;
        }

        public Builder i(float f) {
            this.e = f;
            return this;
        }

        public Builder j(int i) {
            this.g = i;
            return this;
        }

        public Builder k(int i) {
            this.f = i;
            return this;
        }

        public Builder l(float f) {
            this.h = f;
            return this;
        }

        public Builder m(int i) {
            this.i = i;
            return this;
        }

        public Builder n(long j) {
            this.a = j;
            return this;
        }

        public Builder o(CharSequence charSequence) {
            this.c = charSequence;
            return this;
        }

        public Builder p(int i) {
            this.d = i;
            return this;
        }

        public Builder q(float f) {
            this.j = f;
            return this;
        }
    }

    public boolean a() {
        if (this.d == -3.4028235E38f && this.g == 0.5f) {
            return true;
        }
        return false;
    }

    public WebvttCue(long j, long j2, CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3) {
        super(charSequence, alignment, f, i, i2, f2, i3, f3);
        this.p = j;
        this.q = j2;
    }
}
