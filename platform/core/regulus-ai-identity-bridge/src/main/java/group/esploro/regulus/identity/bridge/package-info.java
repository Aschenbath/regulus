/**
 * Bridges the canonical {@link group.esploro.regulus.identity.Identity} into the
 * two legacy {@code PolicyContext} shapes that policy guards and ADK plugins
 * currently consume.
 *
 * <p>Long-term direction: {@link group.esploro.regulus.policy.model.PolicyContext}
 * is the surviving type; {@link group.esploro.regulus.adk.plugins.PolicyContext}
 * is {@code @Deprecated} and will be removed once callers migrate. This module
 * is the one place that knows both shapes — keeping the dependency from leaking
 * into every consumer of {@code regulus-ai-identity}.
 */
package group.esploro.regulus.identity.bridge;
