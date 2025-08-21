package o;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
/* loaded from: classes2.dex */
public interface xy0 {
    public static final xy0 a = new xy0() { // from class: o.wy0
        @Override // o.xy0
        public final List a(ComponentRegistrar componentRegistrar) {
            return componentRegistrar.getComponents();
        }
    };

    List a(ComponentRegistrar componentRegistrar);
}
