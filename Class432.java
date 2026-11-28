/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Queue;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import manthe.Class281;
import manthe.Class409;
import manthe.Class458;
import manthe.Class493;
import manthe.Class680;

public class Class432
extends Class281 {
    public Class432(Object object) {
        super(object);
    }

    public Class493 j() {
        return new Class493(Class680.method_7(Class432.a.M().field_75, this.b));
    }

    public Class409 k() {
        return new Class409(Class680.method_8(Class432.a.M().field_75, this.b));
    }

    public Queue f() {
        return Class680.method_9(Class432.a.M().field_75, this.b);
    }

    public Queue i() {
        return Class680.method_10(Class432.a.M().field_75, this.b);
    }

    public void h() {
        Class680.method_11(Class432.a.M().field_75, this.b);
    }

    public void a(Class458 class458, Object[] objectArray) {
        Class680.method_12(Class432.a.M().field_75, this.b, class458.a(), objectArray);
    }

    public ReentrantReadWriteLock g() {
        return Class680.method_13(Class432.a.M().field_75, this.b);
    }
}

