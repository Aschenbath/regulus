/**
 * Regulus canonical identity model. Every external identity protocol (OIDC, SAML,
 * mTLS, service-account JWT) plugs in as an {@link group.esploro.regulus.identity.spi.IdentityAdapter}
 * that mints the same internal {@link group.esploro.regulus.identity.Identity}: a
 * {@link group.esploro.regulus.identity.Principal} plus regulator-shaped
 * {@link group.esploro.regulus.identity.Claims} (tenant, jurisdiction, purpose codes,
 * lawful bases, roles) plus {@link group.esploro.regulus.identity.Identity.Provenance}.
 *
 * <p>This module is a true leaf: no Spring, no AOP. Audit, A2A, kill-switch and
 * policy modules can all import it without cycles.
 */
package group.esploro.regulus.identity;
