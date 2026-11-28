/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.CQ;
import manthe.DX;
import manthe.pb_0;
import manthe.rz_0;
import manthe.vQ;
import manthe.y5;

/*
 * Renamed from manthe.zo
 */
public class zo_0
extends y5 {
    private final pb_0 w = new pb_0("Normal");
    private final pb_0 u = new pb_0("AntiCheat");
    private final DX v = DX.a((Object)this, "Mode", "NoFall method to prevent you from taking fall damage.\nNormal - Works on vanilla/some anti-cheats (Does not Bypass AntiCheat)\nAntiCheat - Works and bypasses on various anti-cheats", this.w, this.w, this.u);
    private float x;

    public zo_0() {
        super("NoFall", 8919359, CQ.f, "Prevents taking fall damage.\nThis may not bypass AntiCheats.");
        ((rz_0)this.v.c()).a(new vQ(this));
        this.a(this.v);
    }
}

