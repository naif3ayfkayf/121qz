/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import io.netty.util.concurrent.GenericFutureListener;
import java.util.Queue;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class281;
import manthe.Class489;
import manthe.Class64;

public class Class680
extends Class489 {
    private final Class64 field_0 = this.b("channel", true, Class15.field_69);
    private final Class64 field_1 = this.b("outboundPacketsQueue", true, Queue.class);
    private final Class228 field_2;
    private final Class228 field_3;
    private final Class228 field_4;
    public Class228 field_5;
    public Class228 field_6;
    private Class64 field_7;
    private Class64 field_8;
    private static Class281[] field_9;

    public Class680() {
        super(Class15.field_68);
        if (Class192.c() == 13) {
            this.field_7 = this.b("receivedPacketsQueue", true, Queue.class);
            this.field_6 = this.a("func_150725_a", false, Void.TYPE, new Class[]{Class15.field_64, GenericFutureListener[].class});
        } else {
            this.field_8 = this.b("field_181680_j", Class281.field_1, ReentrantReadWriteLock.class);
            this.field_6 = this.a("func_179290_a", Class281.field_1, Void.TYPE, new Class[]{Class15.field_64});
        }
        this.field_2 = this.a("getNetHandler", true, Class15.field_70, new Class[0]);
        this.field_3 = this.a("flushOutboundQueue", true, Void.TYPE, new Class[0]);
        this.field_4 = this.a("dispatchPacket", true, Void.TYPE, new Class[]{Class15.field_64, GenericFutureListener[].class});
        this.field_5 = this.a(Class281.field_1 ? "a" : "channelRead0", false, Void.TYPE, new Class[]{Class15.field_154, Class15.field_64});
        if (this.field_5.a() && Class281.field_1) {
            this.field_5 = this.a("channelRead0", true, Void.TYPE, new Class[]{Class15.field_154, Class15.field_64});
        }
    }

    private Object method_0(Object object) {
        return this.field_0.f(object);
    }

    private Object method_1(Object object) {
        return this.field_2.e(object, new Object[0]);
    }

    private Queue method_2(Object object) {
        return (Queue)this.field_7.f(object);
    }

    private Queue method_3(Object object) {
        return (Queue)this.field_1.f(object);
    }

    private void method_4(Object object) {
        this.field_3.p(object, new Object[0]);
    }

    private void method_5(Object object, Object object2, Object[] objectArray) {
        this.field_4.p(object, object2, objectArray);
    }

    private ReentrantReadWriteLock method_6(Object object) {
        return (ReentrantReadWriteLock)this.field_8.f(object);
    }

    static Object method_7(Class680 class680, Object object) {
        return class680.method_0(object);
    }

    static Object method_8(Class680 class680, Object object) {
        return class680.method_1(object);
    }

    static Queue method_9(Class680 class680, Object object) {
        return class680.method_2(object);
    }

    static Queue method_10(Class680 class680, Object object) {
        return class680.method_3(object);
    }

    static void method_11(Class680 class680, Object object) {
        class680.method_4(object);
    }

    static void method_12(Class680 class680, Object object, Object object2, Object[] objectArray) {
        class680.method_5(object, object2, objectArray);
    }

    static ReentrantReadWriteLock method_13(Class680 class680, Object object) {
        return class680.method_6(object);
    }

    public static void b(Class281[] class281Array) {
        field_9 = class281Array;
    }

    public static Class281[] d() {
        return field_9;
    }

    static {
        if (Class680.d() != null) {
            Class680.b(new Class281[4]);
        }
    }
}

