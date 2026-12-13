package group.esploro.regulus.agents.annotations;

import group.esploro.regulus.agents.autoconfigure.AiAgentsAutoConfiguration;
import org.springframework.context.annotation.Import;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(AiAgentsAutoConfiguration.class)
public @interface EnableAiAgents {
}
