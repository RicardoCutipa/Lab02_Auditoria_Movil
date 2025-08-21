package o;

import android.view.ViewGroup;
import androidx.transition.R$id;
/* loaded from: classes.dex */
public abstract class bu6 {
    public static bu6 a(ViewGroup viewGroup) {
        j58.a(viewGroup.getTag(R$id.transition_current_scene));
        return null;
    }

    public static void b(ViewGroup viewGroup, bu6 bu6Var) {
        viewGroup.setTag(R$id.transition_current_scene, bu6Var);
    }
}
