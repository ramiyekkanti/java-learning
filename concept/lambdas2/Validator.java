package concept.lambdas2;

@FunctionalInterface
public interface Validator {
    boolean isValid(String text);

    default Validator and(Validator v2){
        return text -> this.isValid(text) && v2.isValid(text);
    }
}
