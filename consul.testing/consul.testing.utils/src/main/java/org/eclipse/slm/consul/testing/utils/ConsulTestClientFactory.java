package org.eclipse.slm.consul.testing.utils;

import org.eclipse.slm.consul.client.ConsulClient;
import org.eclipse.slm.consul.client.ConsulClientFactory;
import org.eclipse.slm.consul.client.auth.ConsulTokenAuthentication;
import org.eclipse.slm.consul.testing.containers.ConsulTestContainer;

public class ConsulTestClientFactory {

    public static ConsulClient getConsulClient(ConsulTestContainer consulTestContainer) {
        return new ConsulClient(consulTestContainer.getUrl(), new ConsulTokenAuthentication(consulTestContainer.getRootToken()));
    }

    public static ConsulClientFactory getConsulClientFactory(ConsulTestContainer consulTestContainer) {
        return new ConsulClientFactory(consulTestContainer.getUrl(), consulTestContainer.getRootToken(), consulTestContainer.getDatacenter());
    }

}
