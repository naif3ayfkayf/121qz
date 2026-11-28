/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Queue;
import java.util.Random;
import java.util.concurrent.LinkedBlockingDeque;
import manthe.Class106;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class175;
import manthe.Class193;
import manthe.Class336;
import manthe.Class346;
import manthe.Class363;
import manthe.Class389;
import manthe.Class390;
import manthe.Class404;
import manthe.Class763;
import manthe.Class938;
import manthe.Class971;
import org.lwjgl.input.Keyboard;

public class Class1482
extends Class1405 {
    private final Class175 field_0 = Class175.a((Object)this, "Active distance", "#.#", "", 0.0, 1.0, 3.5, 6.0, 0.1, "WTap will function only if targets distance is between these values");
    private final Class137 field_1 = Class137.a((Object)this, "Delay", "#", "", 0.0, 50.0, 1000.0, 1.0);
    private final Class137 field_2 = Class137.a((Object)this, "Post delay", "#", "", 0.0, 200.0, 1000.0, 1.0);
    private Queue<Boolean> field_3 = new LinkedBlockingDeque<Boolean>();
    private boolean field_4 = false;
    private boolean field_5;
    private Random field_6 = new Random();

    public Class1482() {
        super("WTap", -5632000, Class106.field_1);
        this.a(this.field_0, this.field_1, this.field_2);
        this.a(50L, true);
    }

    @Override
    public void a(Class763 class763) {
        if (!this.field_3.isEmpty()) {
            if (Class336.x().d()) {
                while (true) {
                    if (this.field_3.isEmpty()) {
                        return;
                    }
                    this.field_3.poll();
                }
            }
            Class389 class389 = Class336.s().j();
            boolean bl = this.field_3.poll();
            Class389.a(class389.i(), bl);
            Class389.a(class389.i());
        }
    }

    boolean method_0(Class363 class363, Class404 class404) {
        double d3 = class363.a(class404);
        return d3 < this.field_0.w() && d3 > this.field_0.s();
    }

    @Override
    public void q() {
        Class389 class389 = Class336.s().j();
        Class363 class363 = Class336.k();
        if (Class336.x().d()) {
            return;
        }
        if (!class363.v()) {
            return;
        }
        Class390 class390 = Class971.a(this.field_0.w(), 0.0f);
        if (class390 == null || class390.e()) {
            return;
        }
        if (!class390.a(Class15.field_32)) {
            return;
        }
        Class346 class346 = new Class346(class390);
        if (Class938.field_6.N().a(class346)) {
            return;
        }
        if (!Class971.a(class363, class346, 60.0)) {
            return;
        }
        if (this.method_0(class363, class346)) {
            if (this.field_4) {
                if (Keyboard.isKeyDown(17)) {
                    this.field_3.add(false);
                }
                try {
                    Thread.sleep((long)(this.field_1.a() + (double)Class193.a(this.field_6, 10, 20)));
                    this.field_3.add(true);
                    Thread.sleep((long)(this.field_1.a() + (double)Class193.a(this.field_6, 10, 20)));
                    this.field_3.add(false);
                    Thread.sleep((long)(this.field_1.a() + (double)Class193.a(this.field_6, 10, 20)));
                    this.field_3.add(true);
                    Thread.sleep((long)(this.field_1.a() + (double)Class193.a(this.field_6, 10, 20)));
                    if (!Keyboard.isKeyDown(17)) {
                        this.field_3.add(false);
                    }
                    Thread.sleep(this.field_2.a().longValue());
                }
                catch (Exception exception) {
                    // empty catch block
                }
                this.field_4 = false;
            } else if (class363.aM()) {
                this.field_4 = true;
            }
        }
    }
}

