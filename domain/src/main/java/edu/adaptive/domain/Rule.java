package edu.adaptive.domain;

import edu.adaptive.api.Context;
import java.util.Optional;

public interface Rule {
    String name();
    /** Devuelve el id del plugin recomendado, o vacio si la regla no aplica. */
    Optional<String> evaluate(Context c);
}
