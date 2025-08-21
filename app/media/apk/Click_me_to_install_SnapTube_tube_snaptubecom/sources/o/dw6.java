package o;

import android.view.View;
import com.trello.rxlifecycle.components.RxFragment;
/* loaded from: classes3.dex */
public abstract class dw6 extends bw0 implements jf3, za3 {
    public boolean y;

    public dw6(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        this.y = false;
    }

    public abstract jf3 Z0();

    @Override // o.jf3
    public void q() {
        this.y = true;
        Z0().q();
    }

    @Override // o.jf3
    public void z() {
        Z0().z();
    }
}
