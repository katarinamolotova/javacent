package org.opensolutionlab.httpclients;

import org.testcontainers.containers.GenericContainer;
import org.testcontainers.utility.MountableFile;

public class CentrifugoTestContainer {

    public static final String DEFAULT_CENTRIFUGO_VERSION = "v6.10.3";

    private static final String IMAGE = "centrifugo/centrifugo:" +
            System.getProperty("centrifugo.version", DEFAULT_CENTRIFUGO_VERSION);

    public static GenericContainer<?> getTestContainer(final int port) {
        return new GenericContainer<>(IMAGE)
                .withExposedPorts(port)
                .withCopyFileToContainer(
                        MountableFile.forClasspathResource("config.json"),
                        "/centrifugo/config.json"
                );
    }
}
