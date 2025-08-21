package o;

import androidx.activity.BackEventCompat;
import androidx.annotation.MainThread;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes.dex */
public abstract class af5 {
    @NotNull
    private final CopyOnWriteArrayList<ih0> cancellables = new CopyOnWriteArrayList<>();
    @Nullable
    private tu2 enabledChangedCallback;
    private boolean isEnabled;

    public af5(boolean z) {
        this.isEnabled = z;
    }

    @JvmName(name = "addCancellable")
    public final void addCancellable(@NotNull ih0 ih0Var) {
        cr3.f(ih0Var, "cancellable");
        this.cancellables.add(ih0Var);
    }

    @Nullable
    public final tu2 getEnabledChangedCallback$activity_release() {
        return this.enabledChangedCallback;
    }

    public abstract void handleOnBackPressed();

    @MainThread
    public void handleOnBackProgressed(@NotNull BackEventCompat backEventCompat) {
        cr3.f(backEventCompat, "backEvent");
    }

    @MainThread
    public void handleOnBackStarted(@NotNull BackEventCompat backEventCompat) {
        cr3.f(backEventCompat, "backEvent");
    }

    @MainThread
    public final boolean isEnabled() {
        return this.isEnabled;
    }

    @MainThread
    public final void remove() {
        for (ih0 ih0Var : this.cancellables) {
            ih0Var.cancel();
        }
    }

    @JvmName(name = "removeCancellable")
    public final void removeCancellable(@NotNull ih0 ih0Var) {
        cr3.f(ih0Var, "cancellable");
        this.cancellables.remove(ih0Var);
    }

    @MainThread
    public final void setEnabled(boolean z) {
        this.isEnabled = z;
        tu2 tu2Var = this.enabledChangedCallback;
        if (tu2Var != null) {
            tu2Var.invoke();
        }
    }

    public final void setEnabledChangedCallback$activity_release(@Nullable tu2 tu2Var) {
        this.enabledChangedCallback = tu2Var;
    }

    @MainThread
    public void handleOnBackCancelled() {
    }
}
