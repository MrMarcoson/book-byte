import Keycloak from "keycloak-js";

const keycloak = new Keycloak({
    url: "http://host.docker.internal:8080",
    realm: "book-byte",
    clientId: "bookbyte-client",
    checkLoginIframe: false
});
   
export default keycloak;