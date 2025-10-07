import Keycloak from "keycloak-js";

const keycloak = new Keycloak({
  url: "http://localhost:8080",
  realm: "dev-abhi",
  clientId: "auth-client",
  pkceMethod: "S256",
});

export default keycloak;
