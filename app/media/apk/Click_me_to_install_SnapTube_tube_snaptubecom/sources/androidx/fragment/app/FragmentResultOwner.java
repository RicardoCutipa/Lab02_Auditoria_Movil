package androidx.fragment.app;

import android.os.Bundle;
import androidx.annotation.NonNull;
import o.j24;
/* loaded from: classes.dex */
public interface FragmentResultOwner {
    void clearFragmentResult(@NonNull String str);

    void clearFragmentResultListener(@NonNull String str);

    void setFragmentResult(@NonNull String str, @NonNull Bundle bundle);

    void setFragmentResultListener(@NonNull String str, @NonNull j24 j24Var, @NonNull FragmentResultListener fragmentResultListener);
}
