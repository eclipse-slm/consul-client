# consul-client

Java client for [HashiCorp Consul](https://www.consul.io/) as used by Eclipse SLM.
It wraps the Consul HTTP API (KV store, ACL policies, roles, tokens, auth methods and binding rules,
nodes and services) and ships a Testcontainers based Consul for tests.

| Module | Artifact | Content |
|---|---|---|
| `consul.model` | `org.eclipse.slm:consul.model` | request and response models, exceptions |
| `consul.client` | `org.eclipse.slm:consul.client` | `ConsulClient` with `acl()`, `health()`, `kv()`, `nodes()`, `services()` and the `ConsulClientFactory` |
| `consul.testing.containers` | `org.eclipse.slm:consul.testing.containers` | `ConsulTestContainer` |
| `consul.testing.utils` | `org.eclipse.slm:consul.testing.utils` | test client factory and initializer for ACL and JWT auth |

Package: `org.eclipse.slm.consul.*`. Versions follow semantic versioning, starting with `1.0.0`.

```xml
<dependency>
    <groupId>org.eclipse.slm</groupId>
    <artifactId>consul.client</artifactId>
    <version>1.0.0-SNAPSHOT</version>
</dependency>
```

Snapshots are published to `https://central.sonatype.com/repository/maven-snapshots/`.

## Build

```
mvn verify -Dgpg.skip=true
```

The tests start a Consul container with Testcontainers and need a Docker daemon.

## Notes

- The HTTP errors of Consul are thrown as `org.eclipse.slm.consul.client.feign.FeignResponseException`, a copy
  of the class of the SLM core that keeps this library independent of it. Code that inspects the cause chain
  of a `ConsulRuntimeException` has to check for this class.
- A JWT auth method needs either a reachable `OIDCDiscoveryURL` or `JWTValidationPubKeys`; Consul checks the
  discovery URL when the auth method is created.

## History

The code was extracted with its history from `common/common.consul` of
[eclipse-slm/slm](https://github.com/eclipse-slm/slm).

## License

Apache License 2.0, see [LICENSE](LICENSE).
