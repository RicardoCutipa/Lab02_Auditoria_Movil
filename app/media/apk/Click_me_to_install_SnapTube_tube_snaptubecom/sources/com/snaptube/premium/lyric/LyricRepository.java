package com.snaptube.premium.lyric;

import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.app.a;
import com.snaptube.premium.lyric.LyricRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.bl;
import o.cr3;
import o.dd8;
import o.fb1;
import o.pu2;
import o.vh7;
import o.vu2;
import o.w3;
import o.wu0;
import org.jetbrains.annotations.Nullable;
import retrofit2.Response;
import rx.c;
/* loaded from: classes4.dex */
public final class LyricRepository {
    public static final LyricRepository a = new LyricRepository();
    public static final bl b = ((a) fb1.a(PhoenixApplication.y())).h();

    public static final c f(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (c) vu2Var.invoke(obj);
    }

    public static final void g(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final List h(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (List) vu2Var.invoke(obj);
    }

    public final c d(List list) {
        bl blVar = b;
        ArrayList arrayList = new ArrayList(wu0.t(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(new SongRequst((String) it2.next()));
        }
        Response<SongResponse> execute = blVar.c(arrayList, "ALL").execute();
        if (execute.isSuccessful()) {
            c O = c.O(execute.body());
            cr3.e(O, "{\n      Observable.just(response.body())\n    }");
            return O;
        }
        c B = c.B(new Exception(execute.message()));
        cr3.e(B, "{\n      Observable.error…esponse.message()))\n    }");
        return B;
    }

    public final c e(List list, final boolean z) {
        cr3.f(list, "vids");
        vh7.f(z);
        c d = d(list);
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.lyric.LyricRepository$requestSongInfoSafe$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public final c<? extends ArrayList<SongEntity>> invoke(SongResponse songResponse) {
                SongEntity songEntity;
                List<Lyric> lyrics;
                if (songResponse.success()) {
                    vh7.g(z);
                    ArrayList<SongEntity> data = songResponse.getData();
                    if (data != null && (songEntity = (SongEntity) CollectionsKt___CollectionsKt.a0(data)) != null && (lyrics = songEntity.getLyrics()) != null && ((Lyric) CollectionsKt___CollectionsKt.a0(lyrics)) != null) {
                        boolean z2 = z;
                        ArrayList<SongEntity> data2 = songResponse.getData();
                        cr3.c(data2);
                        vh7.d(z2, ((SongEntity) CollectionsKt___CollectionsKt.X(data2)).isPrivate());
                    }
                    return c.O(songResponse.getData());
                }
                return c.B(new Exception(songResponse.getMessage()));
            }
        };
        c F = d.F(new pu2() { // from class: o.of4
            @Override // o.pu2
            public final Object call(Object obj) {
                rx.c f;
                f = LyricRepository.f(vu2.this, obj);
                return f;
            }
        });
        final vu2 vu2Var2 = new vu2() { // from class: com.snaptube.premium.lyric.LyricRepository$requestSongInfoSafe$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return dd8.a;
            }

            public final void invoke(Throwable th) {
                vh7.e(z);
            }
        };
        c v = F.v(new w3() { // from class: o.pf4
            @Override // o.w3
            public final void call(Object obj) {
                LyricRepository.g(vu2.this, obj);
            }
        });
        final LyricRepository$requestSongInfoSafe$3 lyricRepository$requestSongInfoSafe$3 = new vu2() { // from class: com.snaptube.premium.lyric.LyricRepository$requestSongInfoSafe$3
            @Override // o.vu2
            public final List<SongEntity> invoke(@Nullable ArrayList<SongEntity> arrayList) {
                return arrayList;
            }
        };
        c S = v.S(new pu2() { // from class: o.qf4
            @Override // o.pu2
            public final Object call(Object obj) {
                List h;
                h = LyricRepository.h(vu2.this, obj);
                return h;
            }
        });
        cr3.e(S, "isSilently: Boolean): Ob…      }\n      .map { it }");
        return S;
    }
}
