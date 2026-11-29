package com.jwebmp.core.base.angular.client.annotations.routing;

import com.jwebmp.core.base.angular.client.annotations.references.*;

import java.lang.annotation.*;

import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.RetentionPolicy.*;

@Target({TYPE})
@Retention(RUNTIME)
@Inherited
@NgImportReference(value = "RouterModule, ParamMap,Router", reference = "@angular/router")
public @interface NgRoutable {
    String path();

    String redirectTo() default "";

    String pathMatch() default "";

    /**
     * Only one parent allowed, set as an array to not enforce being set
     *
     * @return
     */
    Class<? extends com.jwebmp.core.base.angular.client.services.interfaces.IComponent<?>>[] parent() default {};

    int sortOrder() default 100;

    boolean ignoreComponent() default false;

    /**
     * The named router-outlet this route targets.
     * When empty (default), the route renders in the primary (unnamed) outlet.
     *
     * @return the outlet name, or empty for the primary outlet
     */
    String outlet() default "";

    /**
     * Marks this route as the default landing page.
     * When true, the boot component's empty-path redirect will target this route's path.
     * At most one route should be marked as default.
     *
     * @return true if this is the default route
     */
    boolean isDefault() default false;

    /**
     * Loads this route's component on demand with {@code loadComponent: () => import(...)}
     * instead of importing it statically into the routing module, so the Angular builder
     * emits it (and dependencies only it uses) as a separate lazy chunk.
     * <p>
     * The chunk is only split out when no other generated file imports the component
     * statically. Keep the default (first-paint) route eager.
     *
     * @return true to lazy-load this route's component
     */
    boolean lazy() default false;
}
