package o;

import android.widget.SeekBar;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public final class x74 implements SeekBar.OnSeekBarChangeListener {
    public static final a d = new a(null);
    public final yb3 a;
    public final jr2 b;
    public boolean c;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public x74(yb3 yb3Var, jr2 jr2Var) {
        cr3.f(yb3Var, "playController");
        cr3.f(jr2Var, "binding");
        this.a = yb3Var;
        this.b = jr2Var;
    }

    public final boolean a() {
        return this.c;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            long j = i * 1000;
            ProductionEnv.d("LocalVideoPreviewHelper", "user seek to " + j);
            this.a.seekTo(j);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        ProductionEnv.d("LocalVideoPreviewHelper", "onStartTrackingTouch ");
        this.c = true;
        this.a.pause();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        cr3.f(seekBar, "seekBar");
        boolean isActivated = this.b.n.isActivated();
        ProductionEnv.d("LocalVideoPreviewHelper", "onStopTrackingTouch icon Activated: " + isActivated);
        this.c = false;
        if (this.b.n.isActivated()) {
            this.a.play();
        }
    }
}
