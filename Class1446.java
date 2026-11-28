/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import manthe.Class1408;
import manthe.Class15;
import manthe.Class255;
import manthe.Class28;
import manthe.Class336;
import manthe.Class341;
import manthe.Class357;
import manthe.Class363;
import manthe.Class389;
import manthe.Class424;
import manthe.Class498;
import manthe.Class769;
import manthe.Class919;

public class Class1446
extends Class1408 {
    private final Class28 field_0 = new Class28();
    private Class341 field_1;
    private float field_2;
    private int field_3;
    private int field_4;
    private int field_5;
    private int field_6 = 0;

    public Class1446() {
        super("Clutch");
    }

    @Override
    public void s() {
        try {
            List<Integer> list = this.method_2();
            if (list.isEmpty()) {
                this.z();
                return;
            }
            Class336.k().aU().a(list.get(0));
            Class341 class341 = this.method_0();
            if (class341 == null) {
                this.z();
                return;
            }
            this.field_1 = class341;
            this.field_6 = 1;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    @Override
    public void J() {
        this.field_1 = null;
        this.field_3 = -1;
        this.field_4 = -1;
        this.field_5 = -1;
        this.field_6 = 0;
        this.field_2 = 0.0f;
    }

    @Override
    public void b(Class769 class769) {
        if (this.field_6 == 1) {
            float f10 = ThreadLocalRandom.current().nextFloat() * 1.5f;
            if (ThreadLocalRandom.current().nextFloat() > 0.5f) {
                f10 = -f10;
            }
            float f11 = ThreadLocalRandom.current().nextFloat() * 1.5f;
            Class919.a(this.field_2 + f10, 80.0f + f11);
            this.field_6 = 2;
            this.field_0.d();
        } else if (this.field_6 == 2) {
            Class389 class389 = Class336.s().s();
            Class389.a(class389.i(), true);
            Class389.a(class389.i());
            if (this.field_0.a(50L)) {
                Class389.a(class389.i(), false);
                this.z();
            }
        }
    }

    private Class341 method_0() {
        Class363 class363 = Class336.k();
        Class498 class498 = class363.i();
        int n = (int)class363.z();
        int n6 = (int)class363.l();
        int n10 = (int)class363.g();
        if (!Class255.field_1) {
            --n6;
            --n10;
        }
        this.field_4 = n6;
        this.field_3 = n + 1;
        this.field_5 = n10;
        Class341 class341 = this.method_1(class498, this.field_3, this.field_4, this.field_5);
        if (class341 != null) {
            this.field_2 = -90.0f;
            return class341;
        }
        this.field_3 = n - 1;
        this.field_5 = n10;
        class341 = this.method_1(class498, this.field_3, this.field_4, this.field_5);
        if (class341 != null) {
            this.field_2 = 90.0f;
            return class341;
        }
        this.field_3 = n;
        this.field_5 = n10 + 1;
        class341 = this.method_1(class498, this.field_3, this.field_4, this.field_5);
        if (class341 != null) {
            this.field_2 = 0.0f;
            return class341;
        }
        this.field_3 = n;
        this.field_5 = n10 - 1;
        class341 = this.method_1(class498, this.field_3, this.field_4, this.field_5);
        if (class341 != null) {
            this.field_2 = 180.0f;
            return class341;
        }
        return null;
    }

    private Class341 method_1(Class498 class498, int n, int n6, int n10) {
        Class341 class341 = class498.b(n, n6, n10);
        if (!class341.e() && !class341.h().a(Class357.h().h().a().getClass())) {
            return class341;
        }
        return null;
    }

    private List<Integer> method_2() {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        Class363 class363 = Class336.k();
        int n = 0;
        while (n <= 8) {
            String string;
            Class424 class424 = class363.aU().b(n);
            if (!(class424.e() || class424.k().e() || !class424.k().a(Class15.field_86) || (string = class424.k().a().toString()).contains("Colored") || string.contains("Lily"))) {
                arrayList.add(n);
            }
            ++n;
        }
        return arrayList;
    }
}

