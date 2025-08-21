package com.snaptube.premium.search.local;

import com.snaptube.media.model.IMediaFile;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import o.cr3;
import o.ry6;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import rx.c;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class LocalSearchViewModel$querySecretMedia$3 extends FunctionReferenceImpl implements vu2 {
    public LocalSearchViewModel$querySecretMedia$3(Object obj) {
        super(1, obj, LocalSearchViewModel.class, "convertSearchModel", "convertSearchModel(Ljava/util/List;)Lrx/Observable;", 0);
    }

    @Override // o.vu2
    @NotNull
    public final c<List<ry6>> invoke(@NotNull List<? extends IMediaFile> list) {
        c<List<ry6>> f0;
        cr3.f(list, "p0");
        f0 = ((LocalSearchViewModel) this.receiver).f0(list);
        return f0;
    }
}
