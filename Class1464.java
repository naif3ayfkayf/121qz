/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import manthe.Class106;
import manthe.Class1405;
import manthe.Class1430;
import manthe.Class1436;
import manthe.Class1453;
import manthe.Class15;
import manthe.Class194;
import manthe.Class266;
import manthe.Class276;
import manthe.Class28;
import manthe.Class323;
import manthe.Class329;
import manthe.Class336;
import manthe.Class363;
import manthe.Class389;
import manthe.Class393;
import manthe.Class404;
import manthe.Class424;
import manthe.Class455;
import manthe.Class749;
import manthe.Class769;
import manthe.Class938;

public class Class1464
extends Class1405 {
    public static Queue<Class329> field_0 = new ConcurrentLinkedQueue<Class329>();
    private final Class28 field_1 = new Class28();
    private Class1436 field_2;
    private boolean field_3 = false;
    private boolean field_4 = true;
    private boolean field_5 = false;
    private int field_6 = 0;
    private int field_7 = 0;

    public Class1464() {
        super("Macros", 0, 0, Class106.field_0, null);
        this.z();
    }

    @Override
    public void z() {
        this.d(true);
        if (!this.field_5) {
            this.field_5 = true;
            new Class276(this).start();
        }
    }

    @Override
    public void a(Class749 class749) {
        if (this.field_2 != null) {
            return;
        }
        if (class749.isDown()) {
            return;
        }
        List<Class1436> list = Class938.field_6.f().a(class749.getKey());
        if (list.isEmpty()) {
            return;
        }
        Iterator<Class1436> iterator = list.iterator();
        while (iterator.hasNext()) {
            Class1436 class1436 = iterator.next();
            if (this.field_2 != null) continue;
            this.a(class1436);
        }
        return;
    }

    public void a(Class1436 class1436) {
        if (class1436 instanceof Class1430) {
            Class336.k().a(class1436.l());
            return;
        }
        this.field_2 = class1436;
        if (this.method_0() == -1) {
            this.field_2 = null;
            return;
        }
        this.field_7 = Class336.k().aU().i();
        this.field_6 = Class194.a(this.field_2.m());
        this.field_4 = true;
        this.method_1();
    }

    public void W() throws Exception {
        if (this.field_2 == null) {
            return;
        }
        if (!this.field_3) {
            this.field_3 = true;
            this.method_2();
            this.field_1.d();
        }
        if (this.field_4) {
            if (this.field_1.a(this.field_6)) {
                if (this.field_2.q().u().booleanValue()) {
                    this.field_6 = Class194.a(this.field_2.k());
                    this.field_1.d();
                    this.field_4 = false;
                } else {
                    this.method_3();
                }
            }
        } else if (this.field_2 instanceof Class1453 && !this.field_1.a(this.field_6)) {
            Class404 class404;
            Class363 class363 = Class336.k();
            Class393 class393 = class363.aW();
            if (class363.d() && class393.d() && ((class404 = class363.aW().au()).d() && class404.a(Class15.field_32) || class393.at())) {
                this.method_2();
                Thread.sleep(Class194.a(30, 60));
                this.method_3();
            }
        } else if (this.field_1.a(this.field_6)) {
            this.method_2();
            Thread.sleep(Class194.a(30, 60));
            this.method_3();
        }
    }

    private int method_0() {
        try {
            for (int i = 0; i < 9; ++i) {
                Class424 class424 = Class336.k().aU().b(i);
                if (class424.a() == null || class424.k().a() == null) continue;
                if (String.valueOf(Class455.a(class424.k())).equals(this.field_2.l())) {
                    return i;
                }
                if (!class424.j().equalsIgnoreCase(this.field_2.l()) && !class424.k().a(class424).equalsIgnoreCase(this.field_2.l())) continue;
                return i;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return -1;
    }

    private void method_1() {
        Class336.k().aU().a(this.method_0());
    }

    private void method_2() throws Exception {
        Class329 class329;
        Class389 class389 = Class336.s().s();
        Class389.a(class389.i(), true);
        Class389.a(class389.i(), false);
        Class389.a(class389.i());
        if (!Class938.field_6.h()) {
            Class323.g().put(1, 1);
            class329 = Class329.h();
            class329.a(1);
            class329.c(true);
            field_0.add(class329);
        }
        Thread.sleep(Class194.a(10, 100));
        if (!Class938.field_6.h()) {
            Class323.g().put(1, 0);
            class329 = Class329.h();
            class329.a(1);
            class329.c(false);
            field_0.add(class329);
        }
    }

    private void method_3() {
        this.field_2 = null;
        this.field_4 = true;
        this.field_3 = false;
        Class336.k().aU().a(this.field_7);
    }

    @Override
    public void b(Class769 class769) {
        try {
            if (Class938.field_6.h()) {
                return;
            }
            while (field_0.peek() != null) {
                Class266.f().a(field_0.poll());
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

