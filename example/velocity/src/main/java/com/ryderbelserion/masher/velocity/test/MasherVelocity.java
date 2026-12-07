package com.ryderbelserion.masher.velocity.test;

import com.ryderbelserion.fusion.api.enums.Level;
import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.ryderbelserion.fusion.velocity.FusionVelocity;
import com.ryderbelserion.laser.core.objects.keys.LaserKey;
import com.ryderbelserion.masher.common.MasherCommon;
import net.kyori.adventure.audience.Audience;

public class MasherVelocity extends MasherCommon<Audience, FusionVelocity> {

    @Override
    public void init(final FusionVelocity fusion) {
        fusion.init();

        this.fusion = fusion;

        this.fusion.log(true, Level.warn, "<red>Example: %s", LaserKey.of("example").name());

        this.fusion.log(true, Level.warn, "<red>Fusion Key: %s", FusionKey.key("test", "test123"));
    }
}