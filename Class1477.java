/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class4;
import java.awt.Color;
import manthe.Class106;
import manthe.Class133;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class1516;
import manthe.Class193;
import manthe.Class336;
import manthe.Class363;
import manthe.Class389;
import manthe.Class394;
import manthe.Class762;
import manthe.Class763;
import manthe.Class938;
import org.lwjgl.input.Keyboard;

public class Class1477
extends Class1405 {
    private final Class133 field_0 = Class133.a((Object)this, "Inventory Only", false, "Only moves you when in inventory/pause screen.\nIgnores any chests/containers.");
    private final Class133 field_1 = Class133.a((Object)this, "Sneak", false, "Takes sneaking input");
    private final Class133 field_2 = Class133.a((Object)this, "Rotate", false, "Rotates your head with the arrow keys.");
    private boolean field_3;

    public Class1477() {
        super("InvWalk", new Color(193, 113, 0).getRGB(), Class106.field_4, "Walk and look around in UI's\nUse arrow keys to look around\nDoes not bypass some anti-cheats!");
        this.field_2.d(true);
        this.a(this.field_0);
        this.a(this.field_1);
        this.a(this.field_2);
    }

    @Override
    public boolean n() {
        return false;
    }

    private boolean method_0() {
        return Class336.x().d() && (!Keyboard.areRepeatEventsEnabled() && (this.field_0.u() == false || !Class336.x().a(Class15.field_29) || Class336.x().a(Class15.field_131)) || Class336.x().a().equals(Class4.getGuiObject())) && !Class938.field_6.H().b(Class1516.class).ah();
    }

    @Override
    public void J() {
        if (Class336.x().d()) {
            Class394 class394 = Class336.s();
            this.method_1(class394.j(), false);
            this.method_1(class394.A(), false);
            this.method_1(class394.g(), false);
            this.method_1(class394.n(), false);
            this.method_1(class394.l(), false);
            this.method_1(class394.u(), false);
        } else {
            this.method_3();
        }
    }

    @Override
    public void a(Class762 class762) {
        if (class762.c() && this.field_2.u().booleanValue()) {
            Class363 class363 = Class336.k();
            if (this.method_0()) {
                if (Keyboard.isKeyDown(200) && class363.K() - 3.0f > -90.0f) {
                    class363.d(Class193.a(class363.K() - 3.0f, -89.5f, 89.5f));
                }
                if (Keyboard.isKeyDown(208) && class363.K() + 3.0f < 90.0f) {
                    class363.d(Class193.a(class363.K() + 3.0f, -89.5f, 89.5f));
                }
                if (Keyboard.isKeyDown(203)) {
                    class363.i(class363.U() - 5.0f);
                }
                if (Keyboard.isKeyDown(205)) {
                    class363.i(class363.U() + 5.0f);
                }
            }
        }
    }

    private void method_1(Class389 class389, boolean bl) {
        Class389.a(class389.i(), bl);
        Class389.a(class389.i());
    }

    private void method_2(Class389 class389) {
        if (Keyboard.isKeyDown((int)class389.i())) {
            this.method_1(class389, true);
        } else if (class389.h()) {
            this.method_1(class389, false);
        }
    }

    private void method_3() {
        Class394 class394 = Class336.s();
        this.method_2(class394.j());
        this.method_2(class394.A());
        this.method_2(class394.g());
        this.method_2(class394.n());
        this.method_2(class394.l());
        this.method_2(class394.u());
    }

    @Override
    public void a(Class763 class763) {
        if (class763.getEntity().a(Class15.field_4)) {
            if (this.method_0()) {
                this.field_3 = true;
                Class394 class394 = Class336.s();
                this.method_2(class394.j());
                this.method_2(class394.A());
                this.method_2(class394.g());
                this.method_2(class394.n());
                this.method_2(class394.l());
                if (this.field_1.u().booleanValue()) {
                    this.method_2(class394.u());
                }
            } else {
                if (this.field_3) {
                    this.method_3();
                }
                this.field_3 = false;
            }
        }
    }
}

