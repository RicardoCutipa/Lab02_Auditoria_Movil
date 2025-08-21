package com.wandoujia.em.common.proto;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import o.dr4;
import o.nz2;
import o.pm3;
import o.vu6;
import o.xj5;
/* loaded from: classes4.dex */
public final class ArtistList implements Externalizable, dr4, vu6 {
    static final ArtistList DEFAULT_INSTANCE = new ArtistList();
    private static final HashMap<String, Integer> __fieldMap;
    private List<ArtistMeta> artistMeta;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("artistMeta", 1);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static ArtistList getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static vu6 getSchema() {
        return DEFAULT_INSTANCE;
    }

    @Override // o.dr4
    public vu6 cachedSchema() {
        return DEFAULT_INSTANCE;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ArtistList.class == obj.getClass()) {
            return a(this.artistMeta, ((ArtistList) obj).artistMeta);
        }
        return false;
    }

    public List<ArtistMeta> getArtistMetaList() {
        return this.artistMeta;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            return null;
        }
        return "artistMeta";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.artistMeta});
    }

    @Override // o.vu6
    public boolean isInitialized(ArtistList artistList) {
        return true;
    }

    public String messageFullName() {
        return ArtistList.class.getName();
    }

    public String messageName() {
        return ArtistList.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setArtistMetaList(List<ArtistMeta> list) {
        this.artistMeta = list;
    }

    public String toString() {
        return "ArtistList{artistMeta=" + this.artistMeta + '}';
    }

    public Class<ArtistList> typeClass() {
        return ArtistList.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, ArtistList artistList) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b != 1) {
                pm3Var.a(b, this);
            } else {
                if (artistList.artistMeta == null) {
                    artistList.artistMeta = new ArrayList();
                }
                artistList.artistMeta.add(pm3Var.c(null, ArtistMeta.getSchema()));
            }
        }
    }

    @Override // o.vu6
    public ArtistList newMessage() {
        return new ArtistList();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, ArtistList artistList) throws IOException {
        List<ArtistMeta> list = artistList.artistMeta;
        if (list != null) {
            for (ArtistMeta artistMeta : list) {
                if (artistMeta != null) {
                    xj5Var.d(1, artistMeta, ArtistMeta.getSchema(), true);
                }
            }
        }
    }
}
