package o;

import android.view.View;
import com.trello.rxlifecycle.components.RxFragment;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class at4 extends h53 {
    public static final a J = new a(null);

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at4(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var, 20);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, "itemView");
        cr3.f(vc3Var, "actionListener");
        n1(8);
    }
}
