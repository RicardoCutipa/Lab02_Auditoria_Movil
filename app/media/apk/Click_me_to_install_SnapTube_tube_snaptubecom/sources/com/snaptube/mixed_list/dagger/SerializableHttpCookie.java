package com.snaptube.mixed_list.dagger;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import o.p51;
/* loaded from: classes3.dex */
class SerializableHttpCookie implements Serializable {
    private static final long serialVersionUID = 6374381323722046732L;
    private transient p51 clientCookie;
    private final transient p51 cookie;

    public SerializableHttpCookie(p51 p51Var) {
        this.cookie = p51Var;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        p51.a b;
        long readLong = objectInputStream.readLong();
        String str = (String) objectInputStream.readObject();
        String str2 = (String) objectInputStream.readObject();
        boolean readBoolean = objectInputStream.readBoolean();
        boolean readBoolean2 = objectInputStream.readBoolean();
        boolean readBoolean3 = objectInputStream.readBoolean();
        objectInputStream.readBoolean();
        p51.a d = new p51.a().g((String) objectInputStream.readObject()).j((String) objectInputStream.readObject()).d(readLong);
        if (readBoolean3) {
            b = d.e(str);
        } else {
            b = d.b(str);
        }
        p51.a h = b.h(str2);
        if (readBoolean) {
            h = h.i();
        }
        if (readBoolean2) {
            h = h.f();
        }
        this.clientCookie = h.a();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(this.cookie.i());
        objectOutputStream.writeObject(this.cookie.o());
        objectOutputStream.writeLong(this.cookie.f());
        objectOutputStream.writeObject(this.cookie.e());
        objectOutputStream.writeObject(this.cookie.k());
        objectOutputStream.writeBoolean(this.cookie.m());
        objectOutputStream.writeBoolean(this.cookie.h());
        objectOutputStream.writeBoolean(this.cookie.g());
        objectOutputStream.writeBoolean(this.cookie.l());
    }

    public p51 getCookie() {
        p51 p51Var = this.cookie;
        p51 p51Var2 = this.clientCookie;
        if (p51Var2 != null) {
            return p51Var2;
        }
        return p51Var;
    }
}
