package com.snaptube.media.model;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Date;
import java.util.List;
import o.ud1;
/* loaded from: classes3.dex */
public interface IPlaylist {

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes3.dex */
    public @interface SortType {
    }

    Date A();

    void B(Date date);

    void C(long j);

    boolean a();

    int b();

    void c(List list);

    void d(int i);

    void e(int i);

    List f();

    ud1 g();

    long getId();

    String getName();

    int getType();

    void h(String str);
}
