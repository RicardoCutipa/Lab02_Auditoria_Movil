package com.snaptube.player.speed;

import android.content.Context;
import androidx.annotation.DrawableRes;
import com.snaptube.ui.library.R$drawable;
import com.wandoujia.base.R$string;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0001\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0016B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001d"}, d2 = {"Lcom/snaptube/player/speed/PlaySpeed;", "", "", "speed", "<init>", "(Ljava/lang/String;IF)V", "Landroid/content/Context;", "context", "", "showDetail", "", "getLabel", "(Landroid/content/Context;Z)Ljava/lang/String;", "", "getIcon", "()I", "b", "(ZLandroid/content/Context;)Ljava/lang/String;", "F", "getSpeed", "()F", "Companion", "a", "FAST_DOUBLE", "FAST_HALF", "FAST_QUARTER", "NORMAL", "SLOW_THREE_QUARTERS", "SLOW_HALF", "exoplayer_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public enum PlaySpeed {
    FAST_DOUBLE(2.0f),
    FAST_HALF(1.5f),
    FAST_QUARTER(1.25f),
    NORMAL(1.0f),
    SLOW_THREE_QUARTERS(0.75f),
    SLOW_HALF(0.5f);
    
    @NotNull
    public static final a Companion = new a(null);
    private final float speed;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final PlaySpeed a(float f) {
            PlaySpeed[] values;
            for (PlaySpeed playSpeed : PlaySpeed.values()) {
                if (playSpeed.getSpeed() == f) {
                    return playSpeed;
                }
            }
            return PlaySpeed.NORMAL;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PlaySpeed.values().length];
            try {
                iArr[PlaySpeed.FAST_DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlaySpeed.FAST_HALF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlaySpeed.FAST_QUARTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PlaySpeed.NORMAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PlaySpeed.SLOW_THREE_QUARTERS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PlaySpeed.SLOW_HALF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            a = iArr;
        }
    }

    PlaySpeed(float f) {
        this.speed = f;
    }

    @JvmStatic
    @NotNull
    public static final PlaySpeed from(float f) {
        return Companion.a(f);
    }

    public static /* synthetic */ String getLabel$default(PlaySpeed playSpeed, Context context, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            return playSpeed.getLabel(context, z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLabel");
    }

    public final String b(boolean z, Context context) {
        if (z) {
            String string = context.getString(R$string.video_play_speed_normal_format, context.getString(R$string.browser_tab_normal));
            cr3.e(string, "{\n      context.getStrin…tab_normal)\n      )\n    }");
            return string;
        }
        String string2 = context.getString(R$string.video_play_speed_normal);
        cr3.e(string2, "{\n      context.getStrin…_play_speed_normal)\n    }");
        return string2;
    }

    @DrawableRes
    public final int getIcon() {
        switch (b.a[ordinal()]) {
            case 1:
                return R$drawable.ic_speed_percent200;
            case 2:
                return R$drawable.ic_speed_percent150;
            case 3:
                return R$drawable.ic_speed_percent125;
            case 4:
                return R$drawable.ic_speed_percent100;
            case 5:
                return R$drawable.ic_speed_percent75;
            case 6:
                return R$drawable.ic_speed_percent50;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public final String getLabel(@NotNull Context context, boolean z) {
        cr3.f(context, "context");
        switch (b.a[ordinal()]) {
            case 1:
                String string = context.getString(R$string.video_play_speed_fast_double);
                cr3.e(string, "context.getString(com.wa…o_play_speed_fast_double)");
                return string;
            case 2:
                String string2 = context.getString(R$string.video_play_speed_fast_half);
                cr3.e(string2, "context.getString(com.wa…deo_play_speed_fast_half)");
                return string2;
            case 3:
                String string3 = context.getString(R$string.video_play_speed_fast_quarter);
                cr3.e(string3, "context.getString(com.wa…_play_speed_fast_quarter)");
                return string3;
            case 4:
                return b(z, context);
            case 5:
                String string4 = context.getString(R$string.video_play_speed_slow_three_quarters);
                cr3.e(string4, "context.getString(com.wa…peed_slow_three_quarters)");
                return string4;
            case 6:
                String string5 = context.getString(R$string.video_play_speed_slow_half);
                cr3.e(string5, "context.getString(com.wa…deo_play_speed_slow_half)");
                return string5;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final float getSpeed() {
        return this.speed;
    }
}
