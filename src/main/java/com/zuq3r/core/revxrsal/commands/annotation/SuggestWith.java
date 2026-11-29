package com.zuq3r.core.revxrsal.commands.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import com.zuq3r.core.revxrsal.commands.autocomplete.BaseSuggestionProvider;

@Target({ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface SuggestWith {
   Class<? extends BaseSuggestionProvider> value();
}
