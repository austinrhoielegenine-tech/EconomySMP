package xyz.refinedev.libs.org.yaml.snakeyaml.scanner;

import xyz.refinedev.libs.org.yaml.snakeyaml.tokens.Token;

public interface Scanner {
   boolean checkToken(Token.ID... var1);

   Token peekToken();

   Token getToken();
}
