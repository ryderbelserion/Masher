package com.ryderbelserion.masher.velocity.test;

import com.ryderbelserion.fusion.velocity.FusionVelocity;
import com.ryderbelserion.masher.common.MasherCommon;
import net.kyori.adventure.audience.Audience;

public class MasherVelocity extends MasherCommon<Audience, FusionVelocity> {

    @Override
    public void init(final FusionVelocity fusion) {
        fusion.init();
    }
}