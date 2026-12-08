package com.ryderbelserion.masher.velocity.test;

import com.ryderbelserion.fusion.api.enums.Level;
import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.ryderbelserion.fusion.velocity.FusionVelocity;
import com.ryderbelserion.laser.core.objects.keys.LaserKey;
import com.ryderbelserion.masher.common.MasherCommon;
import com.ryderbelserion.masher.velocity.Masher;
import com.velocitypowered.api.proxy.ProxyServer;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.NonNull;
import java.nio.file.Path;

public class MasherVelocity extends MasherCommon<Audience, FusionVelocity> {

    private final ComponentLogger logger;
    private final ProxyServer server;
    private final Path path;

    public MasherVelocity(@NonNull final Masher instance) {
        super();

        this.server = instance.getServer();
        this.logger = instance.getLogger();
        this.path = instance.getPath();
    }

    @Override
    public void init(final FusionVelocity fusion) {
        this.fusion = new FusionVelocity(this.logger, "chatterbox", this.path);
        this.fusion.init();

        this.fusion.log(true, Level.warn, "<red>Example: %s", LaserKey.of("example").name());

        this.fusion.log(true, Level.warn, "<red>Fusion Key: %s", FusionKey.key("test", "test123"));
    }
}