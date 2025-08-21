package kotlinx.serialization.json.internal;

import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.serialization.json.b;
import o.cr3;
import o.dd8;
import o.gw3;
import o.j37;
import o.nu3;
import o.o37;
import o.r36;
import o.t37;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public abstract class TreeJsonEncoderKt {
    public static final /* synthetic */ boolean a(j37 j37Var) {
        return b(j37Var);
    }

    public static final boolean b(j37 j37Var) {
        if (!(j37Var.d() instanceof r36) && j37Var.d() != o37.b.a) {
            return false;
        }
        return true;
    }

    public static final b c(nu3 nu3Var, Object obj, t37 t37Var) {
        cr3.f(nu3Var, "<this>");
        cr3.f(t37Var, "serializer");
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        new gw3(nu3Var, new vu2() { // from class: kotlinx.serialization.json.internal.TreeJsonEncoderKt$writeJson$encoder$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((b) obj2);
                return dd8.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void invoke(@NotNull b bVar) {
                cr3.f(bVar, "it");
                ref$ObjectRef.element = bVar;
            }
        }).n(t37Var, obj);
        T t = ref$ObjectRef.element;
        if (t == 0) {
            cr3.w(DbParams.KEY_CHANNEL_RESULT);
            return null;
        }
        return (b) t;
    }
}
