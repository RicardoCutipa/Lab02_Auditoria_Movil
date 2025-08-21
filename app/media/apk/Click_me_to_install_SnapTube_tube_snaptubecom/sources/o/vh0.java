package o;

import android.view.View;
import android.widget.ImageView;
import com.snaptube.premium.R;
import com.snaptube.premium.log.video.VideoTracker;
import com.snaptube.premium.playback.detail.caption.State;
import kotlin.NoWhenBranchMatchedException;
/* loaded from: classes4.dex */
public final class vh0 implements o93 {
    public final ImageView a;
    public final a b;
    public final nh3 c;
    public State d;

    /* loaded from: classes4.dex */
    public interface a {
        void h(State state, boolean z);
    }

    /* loaded from: classes4.dex */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.ON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.OFF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.DISABLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public vh0(ImageView imageView, a aVar, nh3 nh3Var) {
        cr3.f(imageView, "captionView");
        cr3.f(aVar, "onChangedListener");
        cr3.f(nh3Var, "controller");
        this.a = imageView;
        this.b = aVar;
        this.c = nh3Var;
        this.d = State.DISABLED;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: o.uh0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                vh0.c(vh0.this, view);
            }
        });
    }

    public static final void c(vh0 vh0Var, View view) {
        cr3.f(vh0Var, "this$0");
        vh0Var.d();
    }

    @Override // o.o93
    public void a(boolean z, boolean z2) {
        State state;
        if (!z) {
            state = State.DISABLED;
        } else if (z2) {
            state = State.ON;
        } else {
            state = State.OFF;
        }
        e(state, false);
    }

    public final void d() {
        boolean z;
        State state = this.d;
        int i = b.a[state.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    q48.l(this.a.getContext(), R.string.no_captions_prompt);
                }
            } else {
                state = State.ON;
            }
        } else {
            state = State.OFF;
        }
        if (state != this.d) {
            if (state == State.ON) {
                z = true;
            } else {
                z = false;
            }
            VideoTracker.d(z, "expo", this.c.e());
        }
        e(state, true);
    }

    public final void e(State state, boolean z) {
        int i;
        int i2 = b.a[state.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    i = R.drawable.ic_caption_disabled;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = R.drawable.ic_caption_off;
            }
        } else {
            i = R.drawable.ic_caption_on;
        }
        this.a.setImageResource(i);
        if (this.d != state) {
            a aVar = this.b;
            if (aVar != null) {
                aVar.h(state, z);
            }
            this.d = state;
        }
    }

    @Override // o.o93
    public void setVisible(boolean z) {
        int i;
        ImageView imageView = this.a;
        if (!z) {
            i = 8;
        } else {
            i = 0;
        }
        imageView.setVisibility(i);
    }
}
