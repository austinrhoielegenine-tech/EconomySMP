package xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.scanner;

import xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.tokens.Token;

public interface Scanner {
   boolean checkToken(Token.ID... var1);

   Token peekToken();

   Token getToken();
}
