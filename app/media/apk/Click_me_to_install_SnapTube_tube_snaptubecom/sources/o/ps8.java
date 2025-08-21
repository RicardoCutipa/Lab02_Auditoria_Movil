package o;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.wandoujia.base.R$bool;
import o.os8;
/* loaded from: classes3.dex */
public class ps8 {
    public os8 a;
    public int b;

    /* loaded from: classes3.dex */
    public class a extends os8.c {
        @Override // o.os8.c
        public boolean m(View view, int i) {
            return false;
        }
    }

    public ps8(Context context, os8 os8Var) {
        this.b = 1;
        this.a = os8Var;
        int i = context.getResources().getBoolean(R$bool.is_right_to_left) ? 2 : 1;
        this.b = i;
        this.a.P(i);
    }

    public static ps8 a(ViewGroup viewGroup) {
        return new ps8(viewGroup.getContext(), os8.p(viewGroup, new a()));
    }

    public boolean b() {
        return this.a.D(this.b);
    }

    public boolean c(MotionEvent motionEvent) {
        return this.a.S(motionEvent);
    }
}
