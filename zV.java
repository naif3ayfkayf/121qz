/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.CQ;
import manthe.DB;
import manthe.DD;
import manthe.ds_0;
import manthe.mD;
import manthe.y5;

public class zV
extends y5 {
    private final DB v = DB.a((Object)this, "Limit Items", false, "Limits to whitelisted items only.");
    private final DD w = DD.a((Object)this, "noslowdown-whitelist", "Whitelisted", DD.m, new mD("swords"));
    private boolean u;

    public zV() {
        super("NoSlowdown", 14828276, CQ.f, "Prevents slowing down when\nblocking or using items.");
        this.v.a(new ds_0[]{this.w});
        this.a(this.v, this.w);
    }
}

